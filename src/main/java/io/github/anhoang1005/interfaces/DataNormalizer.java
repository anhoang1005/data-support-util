package io.github.anhoang1005.interfaces;

public interface DataNormalizer {
    String normalizeEmail(String email);

    String normalizePhoneNumber(String phoneNumber);

    String normalizeName(String name);

    String normalizeUrl(String url);

    String normalizeIpAddress(String ipAddress);

    String normalizeZipCode(String zipCode);

    String normalizeLicensePlate(String licensePlate);

    String normalizeLicensePlateState(String licensePlateState);

    String normalizeAddress(String address);

    String normalizeSlug(String slug);
}
