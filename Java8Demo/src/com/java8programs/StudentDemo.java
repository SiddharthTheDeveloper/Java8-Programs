package com.java8programs;

import java.util.Map;

public class StudentDemo{
	

	    @Override
	public String toString() {
		return "StudentDemo [id=" + id + ", name=" + name + ", subjectMarks=" + subjectMarks + "]";
	}

		private int id;
	    private String name;
	    private Map<String, Integer> subjectMarks;

	    public StudentDemo(int id, String name, Map<String, Integer> subjectMarks) {
	        this.id = id;
	        this.name = name;
	        this.subjectMarks = subjectMarks;
	    }

	    public int getId() {
	        return id;
	    }

	    public String getName() {
	        return name;
	    }

	    public Map<String, Integer> getSubjectMarks() {
	        return subjectMarks;
	    }

	    
	}

