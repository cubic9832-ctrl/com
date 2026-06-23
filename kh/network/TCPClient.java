package com.kh.network;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class TCPClient {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		PrintWriter pw = null;
		BufferedReader br = null;
		
		//1)요청하고자 하는 서버의 IP
		String serverIP = "192.168.10.21";
		int port = 3000;
	
		try {
			Socket socket = new Socket(serverIP, port);
			
			if(socket != null) {
				br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
				
				pw = new PrintWriter(socket.getOutputStream());
				
				while(true) {
					System.out.println("보낼 내용 : ");
					String sendMEssage = sc.nextLine();
					
					pw.println(sendMEssage);
					pw.flush();
					
					String message = br.readLine();
					System.out.println("클라이언트 : " + message);
				}
			}
		}catch(IOException e) {
			e.printStackTrace();
		}
	}
	

	

}
