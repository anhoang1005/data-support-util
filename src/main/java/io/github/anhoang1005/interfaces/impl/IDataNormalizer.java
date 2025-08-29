package io.github.anhoang1005.interfaces.impl;

import io.github.anhoang1005.interfaces.DataNormalizer;
import io.github.anhoang1005.utils.Constants;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IDataNormalizer implements DataNormalizer {

    public String normalizeEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email không được để trống");
        }
        String normalized = email.trim().toLowerCase();
        if (!Pattern.compile(Constants.EMAIL_PATTERN).matcher(normalized).matches()) {
            throw new IllegalArgumentException("Email không đúng định dạng: " + email);
        }
        return normalized;
    }

    @Override
    public String normalizePhoneNumber(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Số điện thoại không được để trống");
        }
        String digits = phone.replaceAll("[^0-9+]", "").trim();
        //Nếu đã có + và match e164 -> giữ
        if (digits.startsWith("+")){
            if(!Pattern.compile(Constants.PHONE_PATTERN).matcher(digits).matches()){
                throw new IllegalArgumentException("Số điện thoại không đúng định dạng: "+ phone);
            }
            return digits;
        }
        if (digits.startsWith("0")&&digits.length() == 10){
            return "+84" + digits.substring(1);
        }
        if (digits.startsWith("84") && digits.length() == 11){
            return "+" + digits;
        }
        throw new IllegalArgumentException("Số điện thoại không đúng định dạng: "+ phone);
    }

    public String normalizeName(String name) {
        if(name == null || name.isEmpty()){
            throw new IllegalArgumentException("Name không được để trống!");
        }

        //Loại bỏ khoảng trắng đầu/cuối và nhiều khoảng trắng liên tiếp
        String normalized = name.trim().replaceAll("\\s+", " ");

        //Loại bỏ ký tự không phải chữ cái Unicode và dấu cách
        normalized = normalized.replaceAll("[^\\p{L}\\s]", ""); // \p{L} = tất cả chữ cái Unicode

        //Viết hoa chữ cái đầu mỗi từ
        String[] words = normalized.split(" ");
        StringBuilder sb = new StringBuilder();
        for(String word : words){
            if(!word.isEmpty()){
                sb.append(Character.toUpperCase(word.charAt(0))); // chữ đầu viết hoa
                if(word.length() > 1){
                    sb.append(word.substring(1).toLowerCase()); // phần còn lại viết thường
                }
                sb.append(" ");
            }
        }

        //Trả về kết quả, bỏ khoảng trắng thừa cuối cùng
        return sb.toString().trim();
    }

    @Override
    public String normalizeUrl(String url) {
        if(url == null || url.isEmpty()){
            throw new IllegalArgumentException("Url không được để trống!");
        }

        String normalized = url.trim().replaceAll("\\s+", " ");

        try {
            new URL(normalized); // sẽ ném MalformedURLException nếu URL không hợp lệ
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("URL không hợp lệ: " + url);
        }

        return normalized;
    }

    @Override
    public String normalizeIpAddress(String ipAddress) {
        if(ipAddress == null || ipAddress.isEmpty()) {
            throw new IllegalArgumentException("IP Address không được để trống!");
        }

        //Loại bỏ khoảng trắng đầu/cuối
        String normalized = ipAddress.trim();

        //Regex IPv4
        String ipv4Pattern = "^((25[0-5]|2[0-4]\\d|1\\d{2}|[1-9]?\\d)(\\.|$)){4}$";
        //Regex IPv6 (chuẩn rút gọn)
        String ipv6Pattern = "^(?:[\\da-fA-F]{1,4}:){7}[\\da-fA-F]{1,4}$|" +  // đầy đủ
                "^(?:[\\da-fA-F]{1,4}:){1,7}:$|" +              // rút gọn dấu ::
                "^:(?::[\\da-fA-F]{1,4}){1,7}$|" +             // bắt đầu với ::
                "^(?:[\\da-fA-F]{1,4}:){1,6}:[\\da-fA-F]{1,4}$"; // các dạng rút gọn khác

        if(Pattern.matches(ipv4Pattern, normalized)) {
            return normalized; // IPv4 hợp lệ
        } else if(Pattern.matches(ipv6Pattern, normalized)) {
            return normalized.toLowerCase(); // IPv6 hợp lệ, chuẩn hóa thành chữ thường
        } else {
            throw new IllegalArgumentException("IP Address không hợp lệ: " + ipAddress);
        }
    }


    @Override
    public String normalizeZipCode(String zipCode) {
        return "";
    }

    @Override
    public String normalizeLicensePlate(String licensePlate) {
        return "";
    }

    @Override
    public String normalizeLicensePlateState(String licensePlateState) {
        return "";
    }

    @Override
    public String normalizeAddress(String address) {
        return "";
    }

    @Override
    public String normalizeSlug(String slug) {
        return "";
    }


}
