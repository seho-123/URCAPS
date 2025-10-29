package com.wsi.seventhaxis.installation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Arrays;

public class UdpHexSender extends JFrame {

    private JTextField ipAddressField;
    private JTextField portField;
    private JTextField hexDataField;
    private JTextArea responseArea;

    public UdpHexSender() {
        setTitle("UDP Hex Data Sender");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        inputPanel.add(new JLabel("IP Address:"));
        ipAddressField = new JTextField("127.0.0.1");
        inputPanel.add(ipAddressField);
        inputPanel.add(new JLabel("Port:"));
        portField = new JTextField("8080");
        inputPanel.add(portField);
        inputPanel.add(new JLabel("Hex Data (e.g., 0A1B2C):"));
        hexDataField = new JTextField();
        inputPanel.add(hexDataField);

        add(inputPanel, BorderLayout.NORTH);

        JButton sendButton = new JButton("Send");
        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendHexData();
            }
        });
        add(sendButton, BorderLayout.CENTER);

         responseArea = new JTextArea();
        responseArea.setEditable(false);
        add(new JScrollPane(responseArea), BorderLayout.SOUTH);
    }

    private void sendHexData() {
         String ipAddress = ipAddressField.getText();
        int port = Integer.parseInt(portField.getText());
        String hexData = hexDataField.getText();

        try {
            byte[] data = hexStringToByteArray(hexData);
            InetAddress address = InetAddress.getByName(ipAddress);
            DatagramPacket packet = new DatagramPacket(data, data.length, address, port);
            DatagramSocket socket = new DatagramSocket();
            socket.send(packet);
            socket.close();
            responseArea.setText("Sent: " + Arrays.toString(data) + " to " + ipAddress + ":" + port);
        } catch (NumberFormatException e) {
           responseArea.setText("Invalid port number.");
        }
        catch (UnknownHostException e) {
            responseArea.setText("Unknown host: " + ipAddress);
        }
        catch (Exception e) {
            responseArea.setText("Error sending data: " + e.getMessage());
        }
    }
    
     private byte[] hexStringToByteArray(String hexString) {
        int len = hexString.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(hexString.charAt(i), 16) << 4)
                    + Character.digit(hexString.charAt(i + 1), 16));
        }
        return data;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new UdpHexSender().setVisible(true);
            }
        });
    }
}
