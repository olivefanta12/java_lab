package com.mtcoding.Port;

import com.google.gson.Gson;

import java.util.HashMap;
import java.util.List;

public class PortApp {
    public static void main(String[] args) {
        // 1. 공항정보 다운로드(완)
        try{
            PortRepository pr = new PortRepository();
            String portJson = pr.download("https://apis.data.go.kr/1613000/DmstcFlightNvgInfoService/getArprtList?serviceKey=46f336d55b7434d42c2048e60dcfb0a5d271e0db97cd6564c1136f6f609ec475&_type=json");
//            System.out.println(1);

        // 2. PortDTO에 파싱(완)
            Gson gson = new Gson();
            PortDTO port = gson.fromJson(portJson, PortDTO.class);
//            System.out.println(2);

        // 3. HashMap에 옮기기(완)
            List<PortDTO.Item> list = port.getResponse().getBody().getItems().getItem();
            HashMap<String, String> map = new HashMap<>();
//            map.put("무안", "NAARKJB");
//            map.put("광주", "NAARKJJ");

            for (PortDTO.Item item : list){
                String key = item.getAirportNm(); //무안
                String value = item.getAirportId(); //NAARKJJ
                map.put(key, value);
//                map.put(item.getAirportNm(), item.getAirportId());
            }
//            System.out.println(3);

            // 4. 출발지(김해) 목적지(김포) 출발시간(20251220) 키보드로 입력받기(완)
            String dep = "김해";
            String arr = "김포";
            String time = "20251220";

//            System.out.println(4);

            // 5. HashMap에서 김해 Value 김포 Value(완)
            String depId = map.get(dep);
            String arrID = map.get(arr);

//            System.out.println(5);

            // 6. 항공스케쥴 주소 만들기(완)
            String site = "https://apis.data.go.kr/1613000/DmstcFlightNvgInfoService/getFlightOpratInfoList?serviceKey=46f336d55b7434d42c2048e60dcfb0a5d271e0db97cd6564c1136f6f609ec475&pageNo=1&numOfRows=10&_type=json&depAirportId="+depId+"&arrAirportId="+arrID+"&depPlandTime="+time;
            System.out.println(6);

            // 7. 항공스케쥴 다운로드(완)
            String scheduleJson = pr.download(site);
            System.out.println(7);

            // 8. 자바오브젝트로 변환 gson - scheduledto class로 파싱 (완)
            ScheduleDTO schedule = gson.fromJson(scheduleJson, ScheduleDTO.class);
            System.out.println(8);

            // 9. 항공스케쥴 출력
            List<ScheduleDTO.Item> list2 = schedule.getResponse().getBody().getItems().getItem();

            for (ScheduleDTO.Item item : list2){
                System.out.println("출발지 : "+item.getDepAirportNm());
                System.out.println("도착지 : "+item.getArrAirportNm());
                System.out.println("출발시간 : "+item.getDepPlandTime());
                System.out.println("도착시간 : "+item.getArrPlandTime());
//                int charge = item.getEconomyCharge() == null ? 0 : item.getEconomyCharge(); // 삼학연산자 ? 뒤에일땐 true : 뒤엔 false
                if (item.getEconomyCharge() == null){
                    System.out.println("항공권이 없습니다.");
                    System.out.println();
                    continue;
                }
                System.out.println("이코노미 가격 : "+item.getEconomyCharge());
                System.out.println();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
