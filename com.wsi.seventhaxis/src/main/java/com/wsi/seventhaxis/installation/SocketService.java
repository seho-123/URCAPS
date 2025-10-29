package com.wsi.seventhaxis.installation;

import java.io.*;
import java.net.*;

import javax.swing.JOptionPane;

public class SocketService {

    public void sendHexData(String ipAddress, int port, String hexString) {
        try (Socket socket = new Socket(ipAddress, port)) {
            OutputStream outputStream = socket.getOutputStream();
            byte[] byteArray = hexStringToByteArray(hexString);
            outputStream.write(byteArray);
            outputStream.flush();
            JOptionPane.showMessageDialog(null, "Hex data sent successfully!");
        } catch (UnknownHostException e) {
            JOptionPane.showMessageDialog(null, "Error: Unknown host - " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error sending data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static byte[] hexStringToByteArray(String hexString) {
        int len = hexString.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hexString.charAt(i), 16) << 4) + Character.digit(hexString.charAt(i + 1), 16));
        }
        return data;
    }

    //public static void main(String[] args) {
      //  String ipAddress = "127.0.0.1"; // Replace with the target IP address
      //  int port = 12345; // Replace with the target port
      //  String hexString = "48656c6c6f20576f726c64"; // Example: "Hello World" in hex
      //  sendHexData(ipAddress, port, hexString);
//    }
}