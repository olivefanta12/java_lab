package com.mtcoding.ex01;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Buf02 {
    public static void main(String[] args) {
        // 1. 바이트 스트림 연결
        InputStream in = System.in;
        // 2. 불편한점 : 글자 하나씩 들어감(버퍼), 출력이 아스키코드로 나옴(char)
        // 배열을 가질 수 있고, 문자로 캐스팅 해줌
        InputStreamReader ir = new InputStreamReader(in);
        char[] buf = new char[3];


        // 버퍼 : 크기가 고정되어있는 배열
        try {
            ir.read(buf); // 키보드 입력 대기중 \n
            for (char c : buf){
                System.out.print(c+" ,");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
