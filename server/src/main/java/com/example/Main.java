package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Hello world!");
        ServerSocket myServerSocket = new ServerSocket(3000);
        Socket s = myServerSocket.accept();
        System.out.println("Connesso");
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        out.println("Welcome | v1.0.0");
        String receivedString = in.readLine();

        String upperString = receivedString.toUpperCase();
        out.println(upperString);        
        }
}