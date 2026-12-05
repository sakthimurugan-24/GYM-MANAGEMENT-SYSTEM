
package com.wipro.gms.main;

import java.util.ArrayList;
import java.util.Scanner;
import com.wipro.gms.entity.*;
import com.wipro.gms.service.GymService;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Member> members = new ArrayList<>();
        members.add(new Member("M001", "Rahul Sharma", "Standard", 5));
        members.add(new Member("M002", "Anita Verma", "Premium", 10));

        ArrayList<Trainer> trainers = new ArrayList<>();
        trainers.add(new Trainer("T101", "Karan Patel", "Strength Training", 3, 0));
        trainers.add(new Trainer("T102", "Meera Joshi", "Yoga", 2, 0));

        ArrayList<SessionBooking> sessions = new ArrayList<>();

        GymService service = new GymService(members, trainers, sessions);

        while (true) {

            System.out.println("\n===== GYM MANAGEMENT SYSTEM =====");
            System.out.println("1. Book Session");
            System.out.println("2. Cancel Session");
            System.out.println("3. View Member Session History");
            System.out.println("4. Check Trainer Availability");
            System.out.println("5. Register Member");
            System.out.println("6. Add Trainer");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            try {
                switch (choice) {

                    case "1":
                        System.out.print("Enter Member ID: ");
                        String memberId = sc.nextLine();

                        System.out.print("Enter Trainer ID: ");
                        String trainerId = sc.nextLine();

                        System.out.print("Enter Date (YYYY-MM-DD): ");
                        String date = sc.nextLine();

                        System.out.print("Enter Time: ");
                        String time = sc.nextLine();

                        SessionBooking sb = service.bookSession(
                            memberId, trainerId, date, time
                        );

                        System.out.println("Session Booked Successfully!");
                        System.out.println("Booking ID: " + sb.getBookingId());
                        break;

                    case "2":
                        System.out.print("Enter Booking ID: ");
                        String bookingId = sc.nextLine();

                        service.cancelSession(bookingId);
                        System.out.println("Session Cancelled Successfully!");
                        break;

                    case "3":
                        System.out.print("Enter Member ID: ");
                        String id = sc.nextLine();

                        service.validateMember(id);
                        service.printMemberSessions(id);
                        break;

                    case "4":
                        System.out.print("Enter Trainer ID: ");
                        String tid = sc.nextLine();

                        if (service.checkTrainerAvailability(tid)) {
                            System.out.println("Trainer is available!");
                        }
                        break;

                    case "5":
                        System.out.print("Enter Member ID: ");
                        String mid = sc.nextLine();

                        System.out.print("Enter Member Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Membership Type: ");
                        String type = sc.nextLine();

                        System.out.print("Enter Number of Sessions: ");
                        int count = Integer.parseInt(sc.nextLine());

                        if (count <= 0 || members.stream().anyMatch(
                                m -> m.getMemberId().equals(mid))) {
                            System.out.println("Invalid session count or duplicate ID.");
                            break;
                        }

                        members.add(new Member(mid, name, type, count));

                        System.out.println("Member Registered Successfully!");
                        break;

                    case "6":
                        System.out.print("Enter Trainer ID: ");
                        String newTid = sc.nextLine();

                        System.out.print("Enter Trainer Name: ");
                        String tname = sc.nextLine();

                        System.out.print("Enter Specialization: ");
                        String specialization = sc.nextLine();

                        System.out.print("Enter Maximum Clients: ");
                        int max = Integer.parseInt(sc.nextLine());

                        if (max <= 0 || trainers.stream().anyMatch(
                                t -> t.getTrainerId().equals(newTid))) {
                            System.out.println("Invalid capacity or duplicate ID.");
                            break;
                        }

                        trainers.add(new Trainer(
                            newTid, tname, specialization, max, 0
                        ));

                        System.out.println("Trainer Added Successfully!");
                        break;

                    case "7":
                        System.out.println("Thank you for using Gym Management System!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e);
            }
        }
    }
}
