package com.contest.model;
import java.time.LocalDateTime;
public record Contest(int id,String title,String description,LocalDateTime startAt,LocalDateTime endAt,boolean active) { @Override public String toString(){return title+" (#"+id+")";} }
