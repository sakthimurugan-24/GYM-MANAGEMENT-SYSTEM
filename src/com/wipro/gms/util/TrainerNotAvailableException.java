package com.wipro.gms.util;

public class TrainerNotAvailableException extends Exception{

    @Override
    public String toString(){
        return "Trainer is not available.";
    }
}