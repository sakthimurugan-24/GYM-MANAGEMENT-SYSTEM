package com.wipro.gms.service;

import java.util.ArrayList;
import com.wipro.gms.entity.*;
import com.wipro.gms.util.*;

public class GymService{
    private ArrayList<Member>members;
    private ArrayList<Trainer>trainers;
    private ArrayList<SessionBooking>sessions;
    private static int bookingCounter =1001;

    public GymService(ArrayList<Member> members,ArrayList<Trainer> trainers,ArrayList<SessionBooking> sessions){
        this.members =members;
        this.trainers =trainers;
        this.sessions =sessions;
    }
    
    public boolean validateMember(String memberId)throws InvalidMemberException {
        for(Member m : members){
            if(m.getMemberId().equals(memberId))
                return true;
        }
        throw new InvalidMemberException();
    }

    public boolean checkTrainerAvailability(String trainerId)throws TrainerNotAvailableException {
        for(Trainer t : trainers){
            if(t.getTrainerId().equals(trainerId)){
                if(t.getCurrentClients()<t.getMaxClientsPerSession())
                    return true;
                throw new TrainerNotAvailableException();
            }
        }
        throw new TrainerNotAvailableException();
    }
    
    public SessionBooking bookSession(String memberId,String trainerId,String date,String time)throws Exception {
    	validateMember(memberId);
        checkTrainerAvailability(trainerId);
        Member member =null;
        Trainer trainer =null;
        for(Member m : members){
            if(m.getMemberId().equals(memberId))
                member =m;
        }
        for(Trainer t : trainers){
            if(t.getTrainerId().equals(trainerId))
                trainer =t;
        }
        if(member.getRemainingSessions()<=0)
            throw new SessionException();
        
        String bookingId ="B" + bookingCounter++;
        SessionBooking sb =new SessionBooking(bookingId,memberId,trainerId,date,time);
        sessions.add(sb);
        trainer.setCurrentClients(trainer.getCurrentClients() + 1);
        member.setRemainingSessions(member.getRemainingSessions() - 1);
        return sb;
    }
    
    public boolean cancelSession(String bookingId)
            throws SessionException {
        SessionBooking booking =null;
        for(SessionBooking sb : sessions){
            if(sb.getBookingId().equals(bookingId)){
                booking =sb;
                break;
            }
        }
        if(booking==null)
            throw new SessionException();
        for(Trainer t : trainers) {
            if(t.getTrainerId().equals(booking.getTrainerId())) {
                t.setCurrentClients(t.getCurrentClients()-1);
            }
        }
        for(Member m : members){
            if(m.getMemberId().equals(booking.getMemberId())){
                m.setRemainingSessions(m.getRemainingSessions()+1);
            }
        }
        sessions.remove(booking);
        return true;
    }
    public void printMemberSessions(String memberId){
        for(SessionBooking sb : sessions){
            if(sb.getMemberId().equals(memberId)){
                System.out.println("Booking ID : "+sb.getBookingId());
                System.out.println("Trainer ID : "+sb.getTrainerId());
                System.out.println("Date : "+sb.getSessionDate());
                System.out.println("Time : "+sb.getSessionTime());
            }
        }
    }
}