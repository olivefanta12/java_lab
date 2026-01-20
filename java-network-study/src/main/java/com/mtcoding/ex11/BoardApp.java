package com.mtcoding.ex11;

import com.google.gson.Gson;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter @Setter
class Common{
    private Integer status;
    private String msg;
    private List<Body> body;

    @Getter @Setter
    static class Body{
        private Integer id;
        private String title;
        private String content;
        private String author;
    }
}


public class BoardApp {
    public static void main(String[] args) {
        try {
            // 1. 다운로드
            // 1-1 확인
            Repository rpo = new Repository();
            String data = rpo.download("http://192.168.0.99:8080/api/boards");
//            System.out.println(1);

            // 2.Gson만들어서 gson파일을 javaclass로 옮기기
            // 2-1 확인
            Gson gson = new Gson();
            Common c = gson.fromJson(data, Common.class);
//            System.out.println(1);

            // 3. 출력
            System.out.println(c.getStatus());
            System.out.println(c.getMsg());

            // 반복배열을 담음
            List<Common.Body> BodyList = c.getBody();

            // 전체 출력
            for (int i = 0; i < BodyList.size(); i++) {
                System.out.println(BodyList.get(i).getId());
                System.out.println(BodyList.get(i).getTitle());
                System.out.println(BodyList.get(i).getContent());
                System.out.println(BodyList.get(i).getAuthor());
                System.out.println();
            }


        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}
