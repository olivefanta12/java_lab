package com.mtcoding.ex06;

import com.google.gson.Gson;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class MyServer4 {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(20000);
            System.out.println("서버 동작중");
            Socket socket = ss.accept();
            System.out.println("연결 완료");
            //읽기 버퍼
            Scanner sc = new Scanner(socket.getInputStream());
            //쓰기 버퍼
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
            Gson gson = new Gson();
            String line = sc.nextLine(); // 엔터키(\n)까지 읽기
            Person p = gson.fromJson(line, Person.class); //json을 받은것을 다시 자바 클래스로 변환
                                                          //object로 바꾸는일

            System.out.println("넘버 : "+p.getNo());
            System.out.println("이름: "+p.getName());
            System.out.println("나이 : "+p.getAge());
            System.out.println("취미 : "+p.getHobby().get(0)+", "+p.getHobby().get(1)); //hobby는 배열이니 get 0번지가 필요

            if (p.getAge() >= 20){
                pw.println("나이가 많다");
            }else if (p.getAge() < 20){
                pw.println("나이가 적다");
            }


            while(true){
                line = sc.nextLine(); // 엔터키(\n)까지 읽기
                if (line.equals("close")){
                    pw.println("시스템이 종료됩니다.");
                    break;
                }else {
                    pw.println("ok");
                }
                System.out.println("[server] " + line);

            }


        } catch (Exception e) {
            e.printStackTrace(); // 보고서 처럼 출력
        }
    }
}
