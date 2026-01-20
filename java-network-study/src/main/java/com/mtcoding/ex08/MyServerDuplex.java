package com.mtcoding.ex08;

import com.google.gson.Gson;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

class A implements Runnable{

    String UsernameA = "늙은이";
    String UsernameB = "젊은이";

    @Override
    public void run() {

    }
}

public class MyServerDuplex {

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(20000);
            System.out.println("[server] 대기중...");

            Socket socket = ss.accept();
            System.out.println("[server] 연결됨: " + socket.getInetAddress());
            System.out.println();

            Scanner socketSc = new Scanner(socket.getInputStream()); // 읽기
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true); //쓰기
            Scanner keyboardSc = new Scanner(System.in); //읽기

            Gson gson = new Gson();
            A usera = new A();
            var ref = new Object() {
                String a = "";
            };
            String line1 = socketSc.nextLine();
            User us = gson.fromJson(line1, User.class);

            System.out.println(us.getName()+"님이 입장하셨습니다.");

            if (us.getAge() > 20){
                ref.a = usera.UsernameA;
            } else if (us.getAge() <=20) {
                ref.a = usera.UsernameB;
            }

            // 1) 수신 스레드: 클라이언트 -> 서버
            Thread receiver = new Thread(() -> {
                try {
                    while (socketSc.hasNextLine()) {
                        String line = socketSc.nextLine();
                        System.out.println("❉ "+ref.a +" ❉ "+"\n"+
                                            us.getName()+": "+ line);

                        // 자동 응답도 가능
                        // pw.println("ok: " + line);

                        if ("quit".equalsIgnoreCase(line)) {
                            try { socket.close(); } catch (Exception ignored) {}
                            break;
                        }
                    }
                } catch (Exception e){
                        System.out.println("[server] receiver 종료: " + e.getMessage());
                }
            }
                );

            // 2) 송신 스레드: 서버 -> 클라이언트 (서버 키보드 입력)
            Thread sender = new Thread(() -> {
                try {
                    while (true) {
                        String msg = keyboardSc.nextLine();
                        pw.println(msg);

                        if ("quit".equalsIgnoreCase(msg)) {
                            System.out.println("서버가 종료되었습니다.");
                            try { socket.close(); } catch (Exception ignored) {}
                            break;
                        }
                    }
                } catch (Exception e) {
                    System.out.println("[server] sender 종료: " + e.getMessage());
                }
            });

            receiver.start();
            sender.start();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}