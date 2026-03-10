package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Payment 
{
    @Id
    private int id;
    private String n;
    private String d;
    private String s;
    private double a;

    public Payment(){}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getN() { return n; }
    public void setN(String n) { this.n = n; }

    public String getD() { return d; }
    public void setD(String d) { this.d = d; }

    public String getS() { return s; }
    public void setS(String s) { this.s = s; }

    public double getA() { return a; }
    public void setA(double a) { this.a = a; }
}