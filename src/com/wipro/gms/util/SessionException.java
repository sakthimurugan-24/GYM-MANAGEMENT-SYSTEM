package com.wipro.gms.util;

public class SessionException extends Exception{

    @Override
    public String toString(){
        return "Invalid Session Operation.";
    }
}