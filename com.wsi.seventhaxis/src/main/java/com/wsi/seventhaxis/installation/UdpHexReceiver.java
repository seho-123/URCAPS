package com.wsi.seventhaxis.installation;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Arrays;

public class UdpHexReceiver extends JFrame {
	private JTextArea textArea;

    public UdpHexReceiver() {
        super("Socket Hex Data Receiver");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        // Start a new thread to listen for socket connections
        new Thread(this::startServer).start();
    }

    private void startServer() {
        try (ServerSocket serverSocket = new ServerSocket(12345)) {
            textArea.append("Server started. Listening on port 12345...\n");

            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                     InputStream inputStream = clientSocket.getInputStream()) {

                    textArea.append("Client connected: " + clientSocket.getInetAddress() + "\n");

                    byte[] buffer = new byte[1024];
                    int bytesRead;
                    while ((bytesRead = inputStream.read(buffer)) != -1) {
                        byte[] receivedBytes = Arrays.copyOf(buffer, bytesRead);
                        String hexData = bytesToHex(receivedBytes);
                        textArea.append("Received Hex Data: " + hexData + "\n");
                    }

                    textArea.append("Client disconnected.\n");

                } catch (IOException e) {
                    textArea.append("Error handling client connection: " + e.getMessage() + "\n");
                }
            }

        } catch (IOException e) {
            textArea.append("Error starting server: " + e.getMessage() + "\n");
        }
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder hexStringBuilder = new StringBuilder();
        for (byte b : bytes) {
            hexStringBuilder.append(String.format("%02X ", b));
        }
        return hexStringBuilder.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
        	UdpHexReceiver frame = new UdpHexReceiver();
            frame.setVisible(true);
        });
    }
}
