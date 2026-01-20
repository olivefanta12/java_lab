package com.mtcoding.ex06;

import com.google.gson.Gson;

import java.io.PrintWriter;
import java.net.Socket;
import java.util.Arrays;
import java.util.Scanner;

public class MyClient4 {
    public static void main(String[] args) {
        try{
            String keyboardData;
            String recv;

            Socket socket = new Socket("127.0.0.1", 20000); // IP, Port

            // 키보드
            Scanner sc = new Scanner(System.in);

            // server 읽기
            Scanner sr = new Scanner(socket.getInputStream());

            // 서버에 쓰기
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);


            Person person = new Person(1, "홍길동",10, Arrays.asList("축구","농구"));

            Gson gson = new Gson();
            String json = gson.toJson(person);
            pw.println(json); // ln이 \n이고 autoflush가 된다.
            System.out.println("홍길동 정보가 입력되었습니다.");



            while(true){
                recv = sr.nextLine();
                System.out.println("서버로 부터 받은 메세지 : " + recv);
                keyboardData = sc.nextLine();
                pw.println(keyboardData);
            }




        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
