package b1;

public class Main {
    public static void main(String[] args) {
        Rectangle defaultRectangle = new Rectangle();
        System.out.println("Hình chữ nhật mặc định:");
        defaultRectangle.display();

        Rectangle customRectangle = new Rectangle(5.5, 3.2);
        System.out.println("Hình chữ nhật với kích thước tùy chỉnh:");
        customRectangle.display();
    }
}

