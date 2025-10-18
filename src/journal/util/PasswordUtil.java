package journal.util;

import java.io.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Utility for password hashing and verification.
 * Simple SHA-256 hash stored in file.
 */
public class PasswordUtil {
    private static final String PASSWORD_FILE = "password.hash";
    private static final String DEFAULT_PASSWORD = "password";

    public PasswordUtil() {
        if (!new File(PASSWORD_FILE).exists()) {
            setPassword(DEFAULT_PASSWORD);
        }
    }

    public void setPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PASSWORD_FILE))) {
                oos.writeObject(hash);
            }
        } catch (NoSuchAlgorithmException | IOException ex) {
            throw new RuntimeException("Failed to set password: " + ex.getMessage(), ex);
        }
    }

    public boolean verifyPassword(String input) {
        try {
            byte[] storedHash = loadHash();
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] inputHash = md.digest(input.getBytes());
            return java.util.Arrays.equals(storedHash, inputHash);
        } catch (Exception ex) {
            return false;
        }
    }

    private byte[] loadHash() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(PASSWORD_FILE))) {
            return (byte[]) ois.readObject(); // No @SuppressWarnings needed here
        } catch (IOException | ClassNotFoundException ex) {
            throw new RuntimeException("Failed to load password hash: " + ex.getMessage(), ex);
        }
    }
}