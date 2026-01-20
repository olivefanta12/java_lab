package com.mtcoding.ex10;

import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class UrlConnectionReader {
    public static void main(String[] args) {
        try {
            // 1. IP와 Port를 통해 소켓을 만들고 스트림을 연결한다.
            URL url = new URL("https://search.naver.com/search.naver?where=nexearch&sm=top_hty&fbm=0&ie=utf8&query=%EB%82%A0%EC%94%A8&ackey=1n8ekf8u");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            // 2. 버퍼를 알아야한다.
            Scanner sc = new Scanner(conn.getInputStream());
            String html = "";
            while (sc.hasNextLine()){
                String line = sc.nextLine();
                if (line == null) break;
                html = html + line;
            }
            System.out.println(html);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
