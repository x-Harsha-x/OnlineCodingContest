package com.contest.model;
public class Admin extends User { public Admin(int id,String n,String e,String h){super(id,n,e,h);} @Override public String dashboardTitle(){return "Administrator Dashboard";} }
