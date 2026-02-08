package com.bank.util;

import java.io.*;

public class FileUtil {

    private FileUtil() {}

    public static void writeObjectToFile(Object object, String filePath) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(object);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write data to file", e);
        }
    }

    @SuppressWarnings("unchecked")
    public static <T> T readObjectFromFile(String filePath) {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(filePath))) {
            return (T) ois.readObject();
        } catch (FileNotFoundException e) {
            return null; // first run case
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Failed to read data from file", e);
        }
    }
}
