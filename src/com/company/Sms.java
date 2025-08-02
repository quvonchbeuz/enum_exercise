package com.company;

import com.company.enums.SmsStatus;

import java.time.LocalDateTime;

public class Sms implements Comparable<Sms> {
    private String phone;
    private Integer sms;
    private LocalDateTime date;
    private SmsStatus smsStatus;
    public Sms(String phone, int sms) {
        this.phone = phone;
        this.sms = sms;
        this.date = LocalDateTime.now();
        this.smsStatus = SmsStatus.SEND;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getSms() {
        return sms;
    }

    public void setSms(int sms) {
        this.sms = sms;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public SmsStatus getSmsStatus() {
        return smsStatus;
    }

    public void setSmsStatus(SmsStatus smsStatus) {
        this.smsStatus = smsStatus;
    }

    @Override
    public int compareTo(Sms o) {
        return this.getDate().compareTo(o.getDate());
    }

    @Override
    public String toString() {
        return "Sms{" +
                "phone='" + phone + '\'' +
                ", sms=" + sms +
                ", date=" + date +
                ", smsStatus=" + smsStatus +
                '}';
    }
}
