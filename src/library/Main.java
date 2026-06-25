package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookManager manager = new BookManager();
        Scanner scanner = new Scanner(System.in);

        // 테스트용 데이터 미리 입력 (시간 절약)
        manager.addBook(new Book("자바의 정석", "남궁성"));
        manager.addBook(new Magazine("이달의 IT", "테크기자", 6));

        while (true) {
            System.out.println("\n--- 도서 대여 시스템 메뉴 ---");
            System.out.println("1. 도서 목록 보기");
            System.out.println("2. 도서 대여하기");
            System.out.println("3. 종료");
            System.out.print("메뉴 선택: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // 버퍼 비우기

            if (choice == 1) {
                manager.printAllBooks(); // 출력 화면 캡처용
            } else if (choice == 2) {
                System.out.print("대여할 도서 제목 입력: ");
                String title = scanner.nextLine(); // 입력(Input) 구현
                manager.rentBook(title);
            } else if (choice == 3) {
                System.out.println("프로그램을 종료합니다.");
                break;
            } else {
                System.out.println("잘못된 입력입니다.");
            }
        }
        scanner.close();
    }
}
