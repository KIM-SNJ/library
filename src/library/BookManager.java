package library;

public class BookManager {
    // 다형성(Polymorphism): 부모 타입(Book) 배열에 일반 도서와 잡지를 모두 저장 가능
    private Book[] books = new Book[10];
    private int count = 0;

    // 도서 추가 메서드
    public void addBook(Book book) {
        if (count < books.length) {
            books[count++] = book;
            System.out.println("=> '" + book.getTitle() + "' 등록 완료.");
        } else {
            System.out.println("=> 더 이상 등록할 수 없습니다.");
        }
    }

    // 도서 대여 메서드
    public void rentBook(String title) {
        for (int i = 0; i < count; i++) {
            if (books[i].getTitle().equals(title)) {
                // 다형성: 실제 객체가 Magazine이면 Magazine의 rentBook()이 자동으로 호출됨
                books[i].rentBook();
                return;
            }
        }
        System.out.println("   [에러] 해당 제목의 도서를 찾을 수 없습니다.");
    }

    // 전체 도서 목록 출력
    public void printAllBooks() {
        System.out.println("\n========== [ 도서 목록 ] ==========");
        for (int i = 0; i < count; i++) {
            String status = books[i].isRented() ? "대여중" : "대여가능";
            System.out.println((i+1) + ". " + books[i].getTitle() + " - " + books[i].getAuthor() + " [" + status + "]");
        }
        System.out.println("=================================");
    }
}
