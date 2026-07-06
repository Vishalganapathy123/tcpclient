package com.network.tcp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    public static void main(String[] args) {

        try {

          
            Socket socket = new Socket("localhost", 5000);

          
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            output.println("Hello Server!");

          
            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String reply = input.readLine();
            System.out.println("Server: " + reply);

          
            input.close();
            output.close();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}