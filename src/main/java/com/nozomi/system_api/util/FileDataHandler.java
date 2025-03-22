package com.nozomi.system_api.util;

import org.springframework.stereotype.Component;

import javax.sql.rowset.serial.SerialBlob;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.sql.Blob;
import java.sql.SQLException;

@Component
public class FileDataHandler {


    public String extractActualFileName(InputStreamReader data) {
        StringBuilder result = new StringBuilder();
        try (BufferedReader bufReader = new BufferedReader(data)) {
            String line;
            while ((line = bufReader.readLine()) != null) {
                result.append(line);
            }
        } catch (IOException exception) {
            throw new RuntimeException("Error reading file name", exception);
        }
        return result.toString().trim();
    }


    public String stringToBinary(String input) {
        if (input == null || input.isEmpty()) return "Input string is empty";

        StringBuilder binaryStringBuilder = new StringBuilder();
        for (char c : input.toCharArray()) {
            String binary = String.format("%8s", Integer.toBinaryString(c)).replace(' ', '0'); // Ensure 8-bit format
            binaryStringBuilder.append(binary).append(" ");
        }
        return binaryStringBuilder.toString().trim();
    }


    public byte[] blobToByteArray(Blob blob){
        if (blob == null) return new byte[0];

        try (InputStream inputStream = blob.getBinaryStream();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[(int) blob.length()];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            return outputStream.toByteArray();
        }catch (IOException | SQLException e) {
            throw new RuntimeException("Error reading blob", e);
        }
    }


    public Blob byteArrayToBlob(byte[] byteArray) throws SQLException {
        if (byteArray == null || byteArray.length == 0) return null;

        return new SerialBlob(byteArray);
    }


    public String blobToString(Blob blob) {
        if (blob == null) return null;

        StringBuilder stringBuilder = new StringBuilder();
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(blob.getBinaryStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                stringBuilder.append(line);
            }
        } catch (SQLException | IOException e) {
            throw new RuntimeException("Error converting Blob to String", e);
        }
        return stringBuilder.toString().trim();
    }


    public String byteArrayToString(byte[] byteArray) {
        if (byteArray == null || byteArray.length == 0) return null;

        return new String(byteArray, StandardCharsets.UTF_8);
    }
}
