package com.mtcoding.product;

import java.util.Scanner;

public class ProductApp {
    public static void main(String[] args) {
        ProductRepository prepo = new ProductRepository();
        Scanner sc = new Scanner(System.in);
        System.out.println("번호를 선택해 주세요 1: 넣기 2: update 3: delete");
        Integer co = sc.nextInt();
        sc.nextLine();

        if (co == 1){
            System.out.print("id 값 입력 : ");
            int a = sc.nextInt();

            System.out.print("상품명 입력 : ");
            String b = sc.nextLine();
            sc.nextLine();

            System.out.print("상품가격 입력 : ");
            int c = sc.nextInt();

            System.out.print("상품 갯수 입력 : ");
            int d = sc.nextInt();

            int result = prepo.insert(a, b, c, d);
            System.out.println("결과 : "+result);
        } else if (co == 2) {


            System.out.print("바꿀이름 : ");
            String b = sc.nextLine();


            System.out.print("id : ");
            int a = sc.nextInt();

            int result = prepo.update(b, a);
            System.out.println(result);
        } else if (co == 3) {
            System.out.println("삭제할 아이디 : ");
            int a = sc.nextInt();

            int result = prepo.delete(a);
            System.out.println(result);
        }else
            System.out.println("번호 잘못 선택");
        }






    }

