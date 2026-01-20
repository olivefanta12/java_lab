package com.mtcoding.ex11;

import com.google.gson.Gson;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Setter @Getter @Data
class User{
    private Integer id;
    private String name;
    private String username;
    private String email;
    private String phone;
    private String website;
    private Company company;

@Setter @Getter @Data
    class Company{
        private String name;
        private String catchPhrase;
        private String bs;
    }
}

public class UserApp {
    public static void main(String[] args) {
        try{
            // 1. 다운로드 (Repository의 함수 호출)
            // 2. 다운로드확인
            Repository rp = new Repository();
            String json = rp.download("https://jsonplaceholder.typicode.com/users/1");

            // 3. 오브젝트로 변환 (json = class) gson
            // 4. 변환 확인
            Gson gson = new Gson();
            User u = gson.fromJson(json, User.class);

            // 5. 콘솔에 유저 정보 출력
            System.out.println(u);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
