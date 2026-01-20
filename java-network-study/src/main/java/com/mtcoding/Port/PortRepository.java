package com.mtcoding.Port;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

// 책임 : 저장소(다른사람, 하드디스크, DB)에서 데이터 가져오기
public class PortRepository {

    // 책임 : 통신해서 다운로드하는 책임
    public String download(String site) throws Exception{

        // 1. socket 연결 완료
        URL url = new URL(site);
        HttpURLConnection socket = (HttpURLConnection) url.openConnection();

        // 2. BufferedReader 연결
        BufferedReader br = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
        );

        // 3. download
        String json = "";
        while (true){
            String line = br.readLine(); // = 값이 없으면 Null을 준다.
            if (line == null){
                break;
            }
            json = json + line; // {}null이 붙을수도 있음.
        }
        return json;
    }
}
