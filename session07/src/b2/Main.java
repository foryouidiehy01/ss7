package b2;

public class Main {
    public static void main(String[] args) {

        Book book = new Book();

        book.setTitle("Lập trình Java căn bản");
        book.setAuthor("Nguyễn Văn A");
        book.setPrice(120000);

        System.out.println("Thông tin sách ban đầu:");
        book.display();

        System.out.println("Cập nhật giá hợp lệ:");
        book.setPrice(99000);
        book.display();


        System.out.println("Cập nhật giá không hợp lệ:");
        book.setPrice(-50000);
        book.display();
    }
}
