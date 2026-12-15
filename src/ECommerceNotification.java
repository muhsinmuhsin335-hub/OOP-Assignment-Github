package org.example.OOPAssignment;

public class ECommerceNotification {

    static class Notification {
        protected String recipient;
        protected String message;

        public Notification(String recipient, String message) {
            this.recipient = recipient;
            this.message = message;
        }

        public String send() {
            return "Sending notification to " + recipient + ": " + message;
        }
    }

    static class EmailNotification extends Notification {
        private String subject;

        public EmailNotification(String recipient, String subject, String message) {
            super(recipient, message);
            this.subject = subject;
        }

        @Override
        public String send() {
            return "Sending EMAIL to " + recipient + " | Subject: " + subject
                    + " | Body: " + message;
        }
    }

    static class SMSNotification extends Notification {
        private String phoneNumber;

        public SMSNotification(String recipient, String phoneNumber, String message) {
            super(recipient, message);
            this.phoneNumber = phoneNumber;
        }

        @Override
        public String send() {
            String truncatedMessage = message;
            if (message != null && message.length() > 20) {
                truncatedMessage = message.substring(0, 17) + "...";
            }
            return "Sending SMS to " + phoneNumber + " (" + recipient + "): " + truncatedMessage;
        }
    }

    static class NotificationService {
        public static int processBatch(Notification[] notifications) {
            if (notifications == null) {
                return 0;
            }
            int count = 0;
            for (int i = 0; i < notifications.length; i++) {
                if (notifications[i] != null) {
                    System.out.println(notifications[i].send());
                    count++;
                }
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Notification[] batch = new Notification[] {
                new EmailNotification("Aimar@mail.com", "Promo", "Diskon 70% untuk Anda!"),
                new SMSNotification("Lily", "08123456789", "Kode OTP Anda adalah 6767"),
                new Notification("Alice", "Selamat datang di aplikasi kami")
        };
        int totalSent = NotificationService.processBatch(batch);
        System.out.println("Total diproses: " + totalSent);

        System.out.println(NotificationService.processBatch(null));
    }
}
