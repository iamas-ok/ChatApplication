package ChatApplication;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ClientChat extends JFrame{
    private JTextArea chatArea;
	private JTextField inputField;
	private PrintWriter out;
	
	public ClientChat() {
		setTitle("Client side chat Application");
		setSize(400,400);
		
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		chatArea = new JTextArea();
		chatArea.setEditable(false);
		add(new JScrollPane(chatArea), BorderLayout.CENTER);
		
		inputField = new JTextField();
		add(inputField, BorderLayout.SOUTH);
		
		inputField.addActionListener(e -> {
			String message = inputField.getText();
			chatArea.append("Ashok: " + message + "\n");
			out.println(message);
			inputField.setText("");
		});
			
		setVisible(true);
		
		try {
			Socket Socket = new Socket("localhost",12455);
			
			BufferedReader in = new BufferedReader(new InputStreamReader(Socket.getInputStream()));
			out = new PrintWriter(Socket.getOutputStream(), true);
			
			String message;
			while ((message = in.readLine()) != null) {
				chatArea.append("Rakesh: " + message + "\n");
			}
			
			
		} catch (IOException ex) { 
			ex.printStackTrace();
		}
		
	}

	public static void main(String[] args) {
		new ClientChat();
		

	}
    
}
