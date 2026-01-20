package com.mtcoding.ex02;


import java.io.*;

// 파일 쓰기
public class File01 {
    public static void main(String[] args) {
//        OutputStream out = new FileOutputStream("파일명");
//        OutputStreamWriter ow = new OutputStreamWriter(out);
        try {
            FileWriter fw = new FileWriter("socket.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("ABC");
            bw.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
