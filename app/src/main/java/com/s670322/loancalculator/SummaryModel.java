package com.s670322.loancalculator;

public class SummaryModel {
    public String name;
    public double principal;
    public int duration;
    public double rate;
    public double interest;

    public SummaryModel(String name, double principal, int duration, double rate, double interest) {
        this.name = name;
        this.principal = principal;
        this.duration = duration;
        this.rate = rate;
        this.interest = interest;
    }
}