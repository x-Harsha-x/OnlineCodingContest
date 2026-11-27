package com.contest.service;
import com.contest.database.DatabaseConnection;import java.sql.*;
/** Safe classroom evaluator: exact source-template matching only; it never runs participant code. */
public class SubmissionEvaluator implements Runnable {
 private final String submissionId,source;private final int problemId;
 public SubmissionEvaluator(String id,int problem,String source){submissionId=id;problemId=problem;this.source=source;}
 @Override public void run(){try{update("PROCESSING",null,"Evaluation started");Thread.sleep(900);String reference;try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT demo_solution,marks FROM problems WHERE id=?")){p.setInt(1,problemId);try(ResultSet r=p.executeQuery()){if(!r.next())throw new SQLException("Problem not found");reference=r.getString(1);}}boolean accepted=reference!=null&&!reference.isBlank()&&normalize(reference).equals(normalize(source));int score=accepted?marks():0;update(accepted?"ACCEPTED":"WRONG_ANSWER",score,accepted?"Demo reference matched":"Source did not match the stored demo reference solution");}catch(Exception e){try{update("ERROR",0,e.getMessage()==null?"Evaluation failed":e.getMessage());}catch(Exception ignored){}}}
 private int marks()throws SQLException{try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT marks FROM problems WHERE id=?")){p.setInt(1,problemId);try(ResultSet r=p.executeQuery()){return r.next()?r.getInt(1):0;}}}
 private static String normalize(String s){return s.replace("\r\n","\n").trim().replaceAll("\\s+"," ");}
 private void update(String status,Integer score,String message)throws SQLException{try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE submissions SET status=?,score=?,result_message=? WHERE submission_id=?")){p.setString(1,status);if(score==null)p.setNull(2,Types.INTEGER);else p.setInt(2,score);p.setString(3,message);p.setString(4,submissionId);p.executeUpdate();}}
}
