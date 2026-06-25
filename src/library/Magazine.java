package library;

public class Magazine extends Book {
    private int issueMonth; // 잡지만의 고유 속성 (발행월)

    // 자식 생성자: 부모 생성자를 super()로 호출
    public Magazine(String title, String author, int issueMonth) {
        super(title, author);
        this.issueMonth = issueMonth;
    }

    // 오버라이딩 (Method Overriding): 잡지는 일주일만 대여 가능하다는 규칙 추가
    @Override
    public void rentBook() {
        if (!isRented()) {
            setRented(true);
            System.out.println("   [성공] '" + getTitle() + "' (" + issueMonth + "월호) 잡지가 대여되었습니다. (대여기간: 7일)");
        } else {
            System.out.println("   [실패] 이미 대여 중인 잡지입니다.");
        }
    }

    public int getIssueMonth() { return issueMonth; }
}
