package com.wipro.gms.entity;

public class Member{
    private String memberId;
    private String memberName;
    private String membershipPlan;
    private int remainingSessions;

    public Member(String memberId, String memberName, String membershipPlan, int remainingSessions){
        this.memberId =memberId;
        this.memberName =memberName;
        this.membershipPlan =membershipPlan;
        this.remainingSessions =remainingSessions;
    }
    public String getMemberId(){
        return memberId;
    }
    public void setMemberId(String memberId){
        this.memberId= memberId;
    }
    public String getMemberName(){
        return memberName;
    }
    public void setMemberName(String memberName){
        this.memberName= memberName;
    }
    public String getMembershipPlan(){
        return membershipPlan;
    }
    public void setMembershipPlan(String membershipPlan){
        this.membershipPlan= membershipPlan;
    }
    public int getRemainingSessions(){
        return remainingSessions;
    }
    public void setRemainingSessions(int remainingSessions){
        this.remainingSessions= remainingSessions;
    }
}
