package library;

public class Book {
    // 접근제한자 private을 사용하여 데이터를 보호 (캡슐화)
    private String title;
    private String author;
    private boolean isRented;

    // 생성자 (Constructor)
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isRented = false; // 초기 상태는 대여 가능
    }

    // 대여 메서드 (자식 클래스에서 오버라이딩할 예정)
    public void rentBook() {
        if (!isRented) {
            isRented = true;
            System.out.println("   [성공] '" + title + "' 도서가 대여되었습니다.");
        } else {
            System.out.println("   [실패] 이미 대여 중인 도서입니다.");
        }
    }

    // Getter 및 Setter (접근제한자 때문에 필요)
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isRented() { return isRented; }
    public void setRented(boolean rented) { isRented = rented; }
}
