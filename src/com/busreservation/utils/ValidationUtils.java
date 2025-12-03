package com.busreservation.utils;

/**
 * Form validasyon yardımcı sınıfı.
 */
public class ValidationUtils {

    /**
     * TC Kimlik Numarası validasyonu.
     * - 11 haneli olmalı
     * - Tüm karakterler rakam olmalı
     * - Luhn algoritması kontrolü
     */
    public static boolean isValidTCNumber(String tcNumber) {
        // Boş kontrol
        if (tcNumber == null || tcNumber.trim().isEmpty()) {
            return false;
        }

        // 11 haneli kontrol
        if (tcNumber.length() != 11) {
            return false;
        }

        // Tüm karakterler rakam mı?
        if (!tcNumber.matches("\\d{11}")) {
            return false;
        }

        // İlk karakter 0 olamaz
        if (tcNumber.charAt(0) == '0') {
            return false;
        }

        // Luhn algoritması
        int[] digits = new int[11];
        for (int i = 0; i < 11; i++) {
            digits[i] = Character.getNumericValue(tcNumber.charAt(i));
        }

        // 10. ve 11. haneleri kontrol et
        int oddSum = 0, evenSum = 0;

        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                oddSum += digits[i];
            } else {
                evenSum += digits[i];
            }
        }

        int tenthDigit = (oddSum + evenSum * 7) % 10;
        if (tenthDigit != digits[9]) {
            return false;
        }

        int eleventhDigit = (oddSum + evenSum) % 10;
        return eleventhDigit == digits[10];
    }

    /**
     * Telefon numarası validasyonu.
     * - Ülke kodu olmadan 10 haneli
     * - Sadece rakamlardan oluşmalı
     */
    public static boolean isValidPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.trim().isEmpty()) {
            return false;
        }

        // Sadece rakamları al
        String digits = phoneNumber.replaceAll("\\D", "");

        // 10 haneli mi?
        return digits.length() == 10 && digits.matches("\\d{10}");
    }

    /**
     * Telefon numarasını formatla.
     * Input: "5551234567" → Output: "+90 555 123 4567"
     */
    public static String formatPhoneNumber(String phoneNumber, String countryCode) {
        String digits = phoneNumber.replaceAll("\\D", "");

        if (digits.length() != 10) {
            return phoneNumber;
        }

        // Ülke kodu seçimine göre format
        if ("90".equals(countryCode)) {
            // Türkiye: +90 555 123 4567
            return String.format("+90 %s %s %s",
                    digits.substring(0, 3),
                    digits.substring(3, 6),
                    digits.substring(6, 10));
        } else if ("1".equals(countryCode)) {
            // USA: +1 (555) 123-4567
            return String.format("+1 (%s) %s-%s",
                    digits.substring(0, 3),
                    digits.substring(3, 6),
                    digits.substring(6, 10));
        }

        return phoneNumber;
    }

    /**
     * Ad-Soyad validasyonu.
     * - Boş olamaz
     * - En az 2 karakter
     * - Türkçe karakterler desteklenir
     */
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        String trimmed = name.trim();
        return trimmed.length() >= 2 && trimmed.matches("[a-zA-ZçğıöşüÇĞİÖŞÜ ]+");
    }

    /**
     * Email validasyonu (opsiyonel kullanım için)
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
    }
}
