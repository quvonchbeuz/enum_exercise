package com.company;

import com.company.enums.SmsStatus;
import com.company.enums.Status;
import com.company.enums.UserRole;
import com.company.exceptions.MethodNotAllowedException;
import com.company.exceptions.NotAllowedException;
import com.company.exceptions.UserNotFoundException;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class ProfileService {
    List<Profile> profiles = new LinkedList<>();
    Scanner scanner = new Scanner(System.in);
    List<Sms> smss = new ArrayList<>();
    Random rand = new Random();
    public void initial(){
        Profile profile = new Profile();
        profile.setName("Admin");
        profile.setLogin("admin");
        profile.setPassword("admin");
        profile.setPhone("999");
        profile.setStatus(Status.ACTIVE);
        profile.setRole(UserRole.ADMIN);
        profiles.add(profile);
    }
    public Integer profileRegistration(String name, String phone, String login, String password) {
        for (Profile profile : profiles) {
            if (profile.getLogin().equals(login) || profile.getPhone().equals(phone)) {
                System.out.println("Profile already exists");
                return -1;
            }
        }
        Profile profile = new Profile(name, phone, login, password);
        profiles.add(profile);
        int smsNumber = rand.nextInt(10000, 99999);
        smss.add(new Sms(phone, smsNumber));
        return smsNumber;
    }

    public String confirm(String phone, String sms) {
        Profile user = null;
        for (Profile profile : profiles) {
            if (profile.getPhone().equals(phone)) {
                user = profile;
            }
        }
        if (user == null) {
            throw new UserNotFoundException();
        }
        for (Sms s : smss) {
            if (s.getPhone().equals(phone) && s.getSms().toString().equals(sms)) {
                if (LocalDateTime.now().isBefore(s.getDate().plusMinutes(1))) {
                    s.setSmsStatus(SmsStatus.USED);
                    user.setStatus(Status.REGISTERED);
                    return "Successfully register";
                }
            }
        }
        return null;
    }

    public Profile authorization(String login, String password) {
        Profile user = null;
        for (Profile profile : profiles) {
            if (profile.getLogin().equals(login) && profile.getPassword().equals(password)) {
                user = profile;
            }
        }
        if (user == null) {
            throw new UserNotFoundException();
        }
        if (user.getStatus() == Status.BLOCKED) {
            throw new NotAllowedException();
        }
        System.out.println("Successfully logged in");
        return user;
    }


    public Boolean blockProfile(String userPhone, String adminPhone) {
        Profile adminUser = getProfileByPhone(adminPhone);
        Profile user = getProfileByPhone(userPhone);
        if (adminUser == null || user == null) {
            throw new UserNotFoundException();
        }
        if (adminUser.getRole() != UserRole.ADMIN) {
            throw new MethodNotAllowedException();
        }
        user.setStatus(Status.BLOCKED);
        return true;
    }

    public List<Profile> getAllProfileByStatus(String statusStr) {
//        List<Profile> users = new LinkedList<>();
//        System.out.print("Enter login: ");
//        String login = scanner.nextLine();
//        System.out.print("Enter password: ");
//        String password = scanner.nextLine();
//        Profile user = authorization(login, password);
//        if (user.getRole() != UserRole.ADMIN) {
//            throw new MethodNotAllowedException();
//        }
//        for (Profile profile : profiles) {
//            if (profile.getStatus().name().equals(statusStr.toUpperCase())) {
//                users.add(profile);
//            }
//        }
//        return users;
        return profiles.stream()
                .filter(user ->user.getStatus().name().equals(statusStr.toUpperCase()))
                .collect(Collectors.toList());
    }

    public void printSmsList() {
        for (Sms sms : smss) {
            System.out.println(sms);
        }

    }

    public Profile getProfileByPhone(String phone) {
        return profiles.stream()
                .filter(profile -> profile.getPhone().equals(phone))
                .findFirst()
                .orElse(null);
    }
}
