package com.company;

public class Manager {
    ProfileService profileService = new ProfileService();
    public void start(){
        profileService.initial();
        int smsCode = profileService.profileRegistration("Ali", "998", "New", "998");
        String confirm = profileService.confirm("998", String.valueOf(smsCode));
        System.out.println(confirm);

        System.out.println(profileService.authorization("New", "998"));
        profileService.blockProfile("998", "999");
        System.out.println(profileService.getProfileByPhone("998"));

        profileService.printSmsList();
    }
}
