package sockets.tcp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {

	public static final int PORT = 5000;

	public static void main(String[] args) throws Exception {

		try (ServerSocket serverSocket = new ServerSocket(PORT)) {
			System.out.println("Server listening on port " + PORT);

			Socket clientSocket = serverSocket.accept();
			System.out.println("Client connected");

			BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
			PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

			String message = in.readLine();
			System.out.println("Received from client: " + message);

			out.println("Hello TCP client");
			System.out.println("Response sent to client");

			clientSocket.close();
			System.out.println("Client disconnected");
		}
		System.out.println("Server shutting down");
	}
}
