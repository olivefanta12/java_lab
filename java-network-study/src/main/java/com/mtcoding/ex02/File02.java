package com.mtcoding.ex02;


import java.io.*;

// 읽기 쓰기
public class File02 {
    public static void main(String[] args) {
//        OutputStream out = new FileOutputStream("파일명");
//        OutputStreamWriter ow = new OutputStreamWriter(out);
        try {
            FileReader fr = new FileReader("socket.txt");
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();
            System.out.println(line);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
