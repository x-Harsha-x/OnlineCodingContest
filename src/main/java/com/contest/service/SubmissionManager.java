package com.contest.service;
import com.contest.database.DatabaseConnection;import com.contest.utils.FileManager;import java.sql.*;import java.util.*;import java.util.concurrent.*;
public class SubmissionManager implements AutoCloseable {
 private final ExecutorService pool=Executors.newFixedThreadPool(3);private final Set<String> active=ConcurrentHashMap.newKeySet();
 public String submit(int user,int problem,String source)throws SQLException{return submit(user,problem,"Java 17",source);}
 public String submit(int user,int problem,String language,String source)throws SQLException{if(source==null||source.isBlank())throw new IllegalArgumentException("Source code cannot be empty.");String id=UUID.randomUUID().toString();try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO submissions(submission_id,user_id,problem_id,language,source_code,status) VALUES(?,?,?,?,?,'QUEUED')")){p.setString(1,id);p.setInt(2,user);p.setInt(3,problem);p.setString(4,language);p.setString(5,source);p.executeUpdate();}active.add(id);pool.submit(()->{try{new SubmissionEvaluator(id,problem,source).run();}finally{active.remove(id);}});FileManager.log("Submission queued: "+id+" by user "+user);return id;}
 public List<String[]> history(int user)throws SQLException{List<String[]>a=new ArrayList<>();try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT submission_id,problem_id,language,status,COALESCE(score,0),submitted_at FROM submissions WHERE user_id=? ORDER BY submitted_at DESC")){p.setInt(1,user);try(ResultSet r=p.executeQuery()){while(r.next())a.add(new String[]{r.getString(1),r.getString(2),r.getString(3),r.getString(4),r.getString(5),r.getString(6)});}}return a;}
 public List<String[]> leaderboard()throws SQLException{
  class Score { final String name; int total=0; final Set<Integer> solved=new HashSet<>(); Score(String n){name=n;} }
  Map<Integer,Score> scores=new HashMap<>();
  String q="SELECT u.id,u.name,s.problem_id,s.status,s.score FROM users u LEFT JOIN submissions s ON u.id=s.user_id WHERE u.role='PARTICIPANT'";
  try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(q);ResultSet r=p.executeQuery()){while(r.next()){int uid=r.getInt(1);Score sc=scores.computeIfAbsent(uid,k->new Score(readName(r,2)));String status=r.getString(4);int problem=r.getInt(3);if("ACCEPTED".equals(status)&&!r.wasNull()&&sc.solved.add(problem)){int value=r.getInt(5);sc.total+=value;}}}
  PriorityQueue<Score> ranked=new PriorityQueue<>(Comparator.comparingInt((Score x)->x.total).reversed().thenComparing((Score x)->x.solved.size(),Comparator.reverseOrder()).thenComparing(x->x.name,String.CASE_INSENSITIVE_ORDER));
  ranked.addAll(scores.values());List<String[]> result=new ArrayList<>();while(!ranked.isEmpty()){Score s=ranked.poll();result.add(new String[]{s.name,String.valueOf(s.total),String.valueOf(s.solved.size())});}return result;
 }
 private static String readName(ResultSet r,int column){try{return r.getString(column);}catch(SQLException e){throw new IllegalStateException(e);}}
 public void shutdown(){pool.shutdown();} @Override public void close(){shutdown();}
}
