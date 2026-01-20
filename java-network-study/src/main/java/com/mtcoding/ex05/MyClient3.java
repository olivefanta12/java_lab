package com.mtcoding.ex05;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class MyClient3 {
    public static void main(String[] args) {
        try{
            Socket socket = new Socket("127.0.0.1", 20000); // IP, Port

//            InputStream keyStream = System.in; //16번과 동일
//            InputStreamReader keyReader = new InputStreamReader(keyStream);
//            BufferedReader keyBuf = new BufferedReader(keyReader);

            Scanner sc = new Scanner(System.in);

//            OutputStream out = socket.getOutputStream(); // 22번과 동일
//            OutputStreamWriter ow = new OutputStreamWriter(out);
//            BufferedWriter bw = new BufferedWriter(ow);

            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
//            BufferedReader br = new BufferedReader( // 26번과 동일
//                    new InputStreamReader(socket.getInputStream())
//            );
            Scanner sc1 = new Scanner(socket.getInputStream());

            while(true){
                String keyboardData = sc.nextLine();
                pw.println(keyboardData); // ln이 \n이고 autoflush가 된다.
                String recv = sc1.nextLine();
                System.out.println("서버로 부터 받은 메세지" + recv);
//                bw.write(keyboardData);
//                bw.write("\n");
//                bw.flush();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
