package src;

import java.util.*;
import java.util.stream.Collectors;

public class BookManager {
    public static void main(String[] args) {
        List<Book> listBook = new ArrayList<>();
        Scanner x = new Scanner(System.in);
        String msg = """
            Chuong trinh quan ly sach
            1. Them 1 cuon sach
            2. Xoa 1 cuon sach
            3. Thay doi thong tin cuon sach
            4. Xuat thong tin tat ca cac cuon sach
            5. Tim sach "Lap trinh"
            6. Lay sach theo gia
            7. Tim kiem theo tac gia
            0. Thoat
            Chon chuc nang: """;
        int chon = 0;
            do {
                System.out.print("\n");
                System.out.print(msg);
                String input = x.nextLine().trim();
                if (!input.matches("\\d+")) {
                    System.out.println("Vui lòng nhập số chức năng hợp lệ!");
                    continue;
                }
                chon = Integer.parseInt(input);
                switch (chon) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input();
                    listBook.add(newBook);
                }
                case 2 -> {
                    System.out.print("Nhap ma sach can xoa: ");
                    int bookid = Integer.parseInt(x.nextLine());
                    Book find = listBook.stream().filter(p -> p.getId() == bookid).findFirst().orElse(null);
                    if (find != null) {
                        listBook.remove(find);
                        System.out.println("Da xoa sach thanh cong!");
                    } else {
                        System.out.println("Khong tim thay sach!");
                    }
                }
                case 3 -> {
                    System.out.print("Nhap vao ma sach can dieu chinh: ");
                    int bookid = Integer.parseInt(x.nextLine());
                    Book find = listBook.stream().filter(p -> p.getId() == bookid).findFirst().orElse(null);
                    if (find != null) {
                        find.input();
                        System.out.println("Da cap nhat sach!");
                    } else {
                        System.out.println("Khong tim thay sach!");
                    }
                }
                case 4 -> {
                    System.out.println("\nXuat thong tin danh sach sach");
                    if (listBook.isEmpty()) {
                        System.out.println("Khong co sach");
                    } else {
                        listBook.forEach(Book::output);
                    }
                }
                case 5 -> {
                    List<Book> list5 = listBook.stream()
                        .filter(u -> u.getTitle().toLowerCase().contains("lap trinh"))
                        .collect(Collectors.toList());
                    if (list5.isEmpty()) {
                        System.out.println("Khong co sach");
                    } else {
                        list5.forEach(Book::output);
                    }
                }
                case 6 -> {
                    System.out.print("Nhap so luong K: ");
                    int k = Integer.parseInt(x.nextLine());
                    System.out.print("Nhap gia sach toi đa P: ");
                    double p = Double.parseDouble(x.nextLine());
                    List<Book> result = listBook.stream()
                        .filter(b -> b.getPrice() <= p)
                        .limit(k)
                        .collect(Collectors.toList());
                    if (result.isEmpty()) {
                        System.out.println("Khong co sach phu hop");
                    } else {
                        result.forEach(Book::output);
                    }
                }
                case 7 -> {
                    System.out.print("Nhap danh sach tac gia (cach nhau boi dau phay): ");
                    String[] authors = x.nextLine().split(",");
                    Set<String> authorSet = Arrays.stream(authors)
                        .map(a -> a.trim().toLowerCase())
                        .collect(Collectors.toSet());
                    List<Book> result = listBook.stream()
                        .filter(b -> authorSet.contains(b.getAuthor().toLowerCase()))
                        .collect(Collectors.toList());
                    if (result.isEmpty()) {
                        System.out.println("Khong co sach phu hop");
                    } else {
                        result.forEach(Book::output);
                    }
                }
                case 0 -> System.out.println("Thoat chương trinh.");
                default -> System.out.println("Chuc nang khong hop le!");
            }
        } while (chon != 0);
    }
}
