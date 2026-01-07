package sockets.tcp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient {

	public static final String SERVER_IP = "localhost";
	public static final int SERVER_PORT = TCPServer.PORT;

	public static void main(String[] args) throws Exception {

		try (Socket socket = new Socket(SERVER_IP, SERVER_PORT)) {
			System.out.println("Connected to server at " + SERVER_IP + ":" + SERVER_PORT);

			BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

			out.println("Hello TCP server");
			System.out.println("Message sent to server");

			String response = in.readLine();
			System.out.println("Server response: " + response);
		}
		System.out.println("Client shutting down");
	}
}
