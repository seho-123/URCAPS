package com.wsi.NG4Cobot.program;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.*;
import java.io.*;

public class UdpCom extends JFrame {
	
	private JTextField ipAddressField, portField, controlport, sendDataField, receiveDataField;
	private JTextArea logTextArea;
	private DatagramSocket socket;
	private String recvString ;
	private boolean conn = true;
	
	public UdpCom() {
	    //super("UDP Hex Data Transfer");
	    //setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    //setSize(600, 400);
	    //setLayout(new BorderLayout());
	
	    //JPanel inputPanel = new JPanel(new FlowLayout());
	    //inputPanel.add(new JLabel("IP Address:"));
	    ipAddressField = new JTextField("192.168.10.15", 10);
	    //inputPanel.add(ipAddressField);
	    //inputPanel.add(new JLabel("Port:"));
	    portField = new JTextField("1700", 5);
	    controlport = new JTextField("30689", 5);
	    //inputPanel.add(portField);
	    //add(inputPanel, BorderLayout.NORTH);
	
	    //JPanel dataPanel = new JPanel(new GridLayout(2, 2));
	    //dataPanel.add(new JLabel("Send Hex Data:"));
	    sendDataField = new JTextField();
	    //dataPanel.add(sendDataField);
	    //dataPanel.add(new JLabel("Receive Hex Data:"));
	    receiveDataField = new JTextField(10);
	    receiveDataField.setEditable(false);
	    //dataPanel.add(receiveDataField);
	    //add(dataPanel, BorderLayout.CENTER);
	    
	    //JButton sendButton = new JButton("Send");
	    //sendButton.addActionListener(new ActionListener() {
	    //    @Override
	    //    public void actionPerformed(ActionEvent e) {
	     //       sendHexData();
	    //    }
	//    }
	//);
	    //add(sendButton, BorderLayout.SOUTH);
	
	    logTextArea = new JTextArea();
	    //JScrollPane logScrollPane = new JScrollPane(logTextArea);
	    //add(logScrollPane, BorderLayout.EAST);
	
	    try {
	        socket = new DatagramSocket();
	        startReceiving();
	    } catch (SocketException e) {
	   //    log("Error creating socket: " + e.getMessage());
	    }
	
	    //setVisible(true);
	}
	
	public void sendHexData(int port, String hexString) {
	    String ipAddress = ipAddressField.getText();
	    //int port = Integer.parseInt(portField.getText());
	    //String hexString = "01";//sendDataField.getText();

	    try {
	        byte[] data = hexStringToByteArray(hexString);
	        InetAddress address = InetAddress.getByName(ipAddress);
	        DatagramPacket packet = new DatagramPacket(data, data.length, address, port);
	        socket.send(packet);
	      
	     //   log("Sent: " + hexString + " to " + ipAddress + ":" + port);
		    	
	    } catch (Exception e) {
	  //      log("Error sending data: " + e.getMessage());
	    }
	}
	
	public void startReceiving() {
	    new Thread(new Runnable() {
	        @Override
	        public void run() {
	            byte[] buffer = new byte[1024];
	            while (conn) {
	                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
	                //log(" RECIEVED OFFSET: " + packet.getOffset());
	                try {
	                    socket.receive(packet);
	                   
	                    byte[] receivedData = packet.getData();
	                    int length = packet.getLength();
	                  
	                    byte[] trimmedData = new byte[length];
	                    System.arraycopy(receivedData, 0, trimmedData, 0, length);
	                    recvString = byteArrayToHexString(trimmedData);
	                    receiveDataField.setText(recvString);
	                    //log("Received: " + recvString + " from " + packet.getAddress().getHostAddress() + ":" + packet.getPort());
	                } catch (IOException e) {
	                    log("Error receiving data: " + e.getMessage());
	                    }
	                }
	            }
	        }).start();
	    }
	
	   public static byte[] hexStringToByteArray(String s) {
	        int len = s.length();
	        byte[] data = new byte[len / 2];
	        for (int i = 0; i < len; i += 2) {
	            data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4)
	                                 + Character.digit(s.charAt(i+1), 16));
	        }
	        return data;
	    }
	     public static String byteArrayToHexString(byte[] bytes) {
	        StringBuilder sb = new StringBuilder();
	        for (byte b : bytes) {
	            sb.append(String.format("%02X", b));
	    }
	    return sb.toString();
	}
	     
	     private void log(String message) {
			logTextArea.append(message + "\n");
	        logTextArea.setCaretPosition(logTextArea.getDocument().getLength());
	   }
	

	public JTextField getreceived() {
		
		try {
			Thread.sleep(200);
			return receiveDataField;
		}catch (InterruptedException e) {
			return receiveDataField;
		}
		
	
		
	}
    @Override
    public void dispose()  {
    	
    	socket.close();
    	
    	conn = false;
	}
	
    //public static void main(String[] arg) {
    //    SwingUtilities.invokeLater(new Runnable() {
    //        public void run() {
    //            new UdpCom();
     //       }
     //   });
    //}
	

}
