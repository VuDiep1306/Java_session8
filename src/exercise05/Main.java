package exercise05;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CategoryManagement categoryManagement = new CategoryManagement();
        int choice;
        do {
            System.out.println("Menu:");
            System.out.println("1: Thêm danh mục");
            System.out.println("2: Hiển thị danh mục");
            System.out.println("3: Cập nhật danh mục");
            System.out.println("4: Xóa danh mục");
            System.out.println("5: Thoát");
            System.out.print("Nhập lựa chọn: ");
            choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1:
                    System.out.println("Nhap ID danh muc: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    System.out.println("Nhap ten danh muc: ");
                    String name = scanner.nextLine();
                    System.out.println("Nhap mo ta danh muc: ");
                    String description = scanner.nextLine();
                    categoryManagement.addCategory(new Category(id, name, description));
                    System.out.println("Danh muc da duoc them");
                    break;
                case 2:
                    Category[] categories = categoryManagement.findAll();
                    if (categories.length == 0) {
                        System.out.println("Danh sach danh muc trong.");
                        break;
                    }
                    System.out.println("Danh sach danh muc:");
                    for (Category category : categories) {
                        System.out.println(category);
                    }
                    break;
                case 3:
                    System.out.println("Nhap ID can cap nhat: ");
                    int updateId = Integer.parseInt(scanner.nextLine().trim());
                    System.out.println("Nhap ten moi: ");
                    String newName = scanner.nextLine();
                    System.out.println("Nhap mo ta moi: ");
                    String newDescription = scanner.nextLine();
                    categoryManagement.updateCategory(new Category(updateId, newName, newDescription));
                    System.out.println("Danh muc da duoc cap nhat");
                    break;
                case 4:
                    System.out.println("Nhap ID danh muc can xoa");
                    int deleteId = Integer.parseInt(scanner.nextLine().trim());
                    categoryManagement.deleteById(deleteId);
                    break;
                case 5:
                    System.out.println("Thoat khoi chuong trinh");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại.");
            }
        } while (choice != 5);
        scanner.close();
    }
}
