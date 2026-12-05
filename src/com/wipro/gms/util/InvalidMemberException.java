package com.wipro.gms.util;

public class InvalidMemberException extends Exception{

    @Override
    public String toString(){
        return "Member does not exist.";
    }
}