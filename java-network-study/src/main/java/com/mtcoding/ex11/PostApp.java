package com.mtcoding.ex11;

import com.google.gson.Gson;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
class Post{
    private Integer userId;
    private Integer id;
    private String title;
    private String body;
}
//Gson 라이브러리 작동 방법
//gson은 생성자를 생성한다.
//다른 생성자를 만들면 충돌이 난다.

public class PostApp {
    public static void main(String[] args) {
        String json = """
                {
                "userId": 1,
                "id": 1,
                "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
                "body": "quia et suscipit suscipit recusandae consequuntur expedita et cum reprehenderit molestiae ut ut quas totam nostrum rerum est autem sunt rem eveniet architecto"
                }
                """;

        // 1. Post 객체를 new Default생성자를 new 한다.
        // 2. Post 객체에 setter를 호출한다.
        Gson gson = new Gson();
        Post p = gson.fromJson(json, Post.class); //gson = json파일을 post.class로 변환해준다.
        System.out.println(1);

    }
}
