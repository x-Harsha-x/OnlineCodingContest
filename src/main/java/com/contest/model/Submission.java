package com.contest.model;
import java.time.LocalDateTime;
public record Submission(String id,int participantId,int problemId,String language,String source,String status,Integer score,String message,LocalDateTime submittedAt) { }
