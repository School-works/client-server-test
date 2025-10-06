package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws UnknownHostException, IOException{
        Scanner scanner = new Scanner(System.in);
        int port = 0;
        String ip = "";
        System.out.println("Inserire indirizzo ip");
       ip = scanner.nextLine();
        System.out.println("Inserire porta");
        port = Integer.parseInt(scanner.nextLine());
        Socket s = new Socket(ip, port);
        System.out.println("Connesso");

        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        String version = in.readLine();
        System.out.println("Inserire una stringa");
        String string = scanner.nextLine();
        out.println(string);
        string = in.readLine();
        System.out.println("Stringa transformata : " + string);
        s.close();

        
    }
}