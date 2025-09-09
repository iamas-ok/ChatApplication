package ChatApplication;
import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ServerChat extends JFrame{
    private JTextArea chatArea;
	private JTextField inputField;
	private PrintWriter out;
	
	public ServerChat() {
		setTitle("Server side chat Application");
		setSize(400,400);
		
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		chatArea = new JTextArea();
		chatArea.setEditable(false);
		add(new JScrollPane(chatArea), BorderLayout.CENTER);
		
	
		inputField = new JTextField();
		add(inputField, BorderLayout.SOUTH);
		
		inputField.addActionListener(e -> {
			String message = inputField.getText();
			chatArea.append("Rakesh: " + message + "\n");
			out.println(message);
			inputField.setText("");
		});
			
		
		setVisible(true);
		
		try {
			ServerSocket serverSocket = new ServerSocket(12455);
			chatArea.append("Server started, waiting for client... \n");
			Socket socket = serverSocket.accept();
			chatArea.append("Ashok Kumar connected \n");
			
			BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			out = new PrintWriter(socket.getOutputStream(), true);
			
			String message;
			while ((message = in.readLine()) != null) {
				chatArea.append("Ashok Kumar: " + message + "\n");
			}
			
		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}

	public static void main(String[] args) {
		new ServerChat();
		

	}

    
}
