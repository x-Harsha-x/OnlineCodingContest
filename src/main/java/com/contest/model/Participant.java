package com.contest.model;
public class Participant extends User { public Participant(int id,String n,String e,String h){super(id,n,e,h);} @Override public String dashboardTitle(){return "Participant Dashboard";} }
