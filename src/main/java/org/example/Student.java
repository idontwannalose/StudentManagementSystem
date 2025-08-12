package org.example;

public class Student {
    private String id;
    private String name;
    private double score;

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public double getScore() { return score; }

    public void setName(String name) { this.name = name; }
    public void setScore(double score) { this.score = score; }


    public String getRank() {
        if (score >= 9.0) return "Excellent";
        else if (score >= 7.5) return "Very Good";
        else if (score >= 6.5) return "Good";
        else if (score >= 5.0) return "Medium";
        else return "Fail";
    }


    @Override
    public String toString() {
        return id + " - " + name + " - Score: " + score + " - Rank: " + getRank();
    }
}
