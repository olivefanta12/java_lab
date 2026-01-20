package com.mtcoding.ex10;

import com.google.gson.Gson;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Scanner;

public class TempApp {
    public static void main(String[] args) {
        try {
            // 1. IP와 Port를 통해 소켓을 만들고 스트림을 연결한다.
            URL url = new URL("https://apis.data.go.kr/1360000/VilageFcstInfoService_2.0/getUltraSrtNcst?serviceKey=46f336d55b7434d42c2048e60dcfb0a5d271e0db97cd6564c1136f6f609ec475&pageNo=1&numOfRows=1000&dataType=JSON&base_date=20251219&base_time=1200&nx=98&ny=75");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            // 2. 버퍼를 알아야한다.
            Scanner sc = new Scanner(conn.getInputStream());
            String json = "";
            while (sc.hasNextLine()){
                String line = sc.nextLine();
                if (line == null) break;
                json = json + line;
            }
//            System.out.println(json);

            Gson gson = new Gson();
            // 1. (String 타입의 json을 -> Hello 오브젝트로 변경) // 통신으로 데이터 다운받을때
            Hello hello = gson.fromJson(json, Hello.class);

            List<Hello.Response.Body.Items.Item> list =hello.getResponse().getBody().getItems().getItem();
            String temp = list.get(3).getObsrValue();
            System.out.println(temp);

            // 2. (Hello 오브젝트를 -> String 타입의 json)
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
