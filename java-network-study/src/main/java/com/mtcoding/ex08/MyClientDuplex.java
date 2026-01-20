package com.mtcoding.ex08;

import com.google.gson.Gson;

import java.io.PrintWriter;
import java.net.Socket;
import java.sql.SQLOutput;
import java.util.Scanner;

public class MyClientDuplex {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1", 20000);

            Scanner keyboardSc = new Scanner(System.in);
            Scanner socketSc = new Scanner(socket.getInputStream());
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);

            User us = new User("홍길동", 20, 1542);
            Gson gson = new Gson();
            String json = gson.toJson(us);
            pw.println(json);
            System.out.println("유저 정보가 입력됩니다.");

            // 1) 수신 스레드: 서버 -> 클라이언트
            Thread receiver = new Thread(() -> {
                try {
                    while (socketSc.hasNextLine()) {
                        String recv = socketSc.nextLine();
                        System.out.println("Server : " + recv);
                    }
                } catch (Exception e) {
                    System.out.println("Server : " + e.getMessage());
                }
            });

            // 2) 송신 스레드: 클라이언트 -> 서버 (키보드)
            Thread sender = new Thread(() -> {
                try {
                    while (true) {
                        String msg = keyboardSc.nextLine(); // 블로킹
                        pw.println(msg); // autoFlush=true

                        // 종료 명령 예시
                        if ("quit".equalsIgnoreCase(msg)) {
                            System.out.println("유저가 대화방을 나갔습니다.");
                            try { socket.close(); } catch (Exception ignored) {}
                            break;
                        }
                    }
                } catch (Exception e) {
                    System.out.println("[client] sender 종료: " + e.getMessage());
                }
            });

            receiver.start();
            sender.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}