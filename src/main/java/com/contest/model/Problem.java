package com.contest.model;
public record Problem(int id,int contestId,String title,String description,String sampleInput,String sampleOutput,int marks,String demoSolution) { @Override public String toString(){return title+" ("+marks+" marks)";} }
