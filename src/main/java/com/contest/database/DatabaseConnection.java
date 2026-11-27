package com.contest.database;
import java.io.*;import java.nio.file.*;import java.sql.*;import java.util.Properties;
public final class DatabaseConnection {
 private static final Properties P=new Properties();
 static { Path p=Path.of("config.properties"); if(Files.exists(p)){try(InputStream in=Files.newInputStream(p)){P.load(in);}catch(IOException e){System.err.println("Could not read config.properties: "+e.getMessage());}} }
 private DatabaseConnection(){}
 public static Connection getConnection() throws SQLException {
  String url=P.getProperty("db.url",System.getenv().getOrDefault("OCC_DB_URL","jdbc:mysql://localhost:3306/online_coding_contest?serverTimezone=Asia/Kolkata"));
  String user=P.getProperty("db.user",System.getenv().getOrDefault("OCC_DB_USER","root"));
  String pass=P.getProperty("db.password",System.getenv().getOrDefault("OCC_DB_PASSWORD",""));
  return DriverManager.getConnection(url,user,pass);
 }
}
