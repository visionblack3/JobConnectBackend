package com.jobApp.demo.Service;

public class NotificationTemplates {

    // --- User Management Templates ---

    public static String registrationWelcome(String name) {
        return "Hi " + name + ", welcome to JobConnect! Your account has been created. Start applying for your dream jobs today!";
    }

    public static String loginAlert(String name) {
        return "Security Alert: New login detected for " + name + ". If this wasn't you, please secure your account.";
    }

    // --- Job Related Templates ---

    public static String jobPostedSuccess(String profile) {
        return "Success! Your job posting for '" + profile + "' is now live on JobConnect and visible to candidates.";
    }

    public static String jobDeleted(String profile) {
        return "Notification: Your job post for '" + profile + "' has been removed from our platform.";
    }

    public static String applicationReceived(String applicantName, String jobProfile) {
        return "Good news! " + applicantName + " has just applied for your '" + jobProfile + "' position.";
    }
}