package Session12;



import java.util.*;

// ===== Interface =====
interface ICapability {
    void checkPerformance();
}

// ===== Abstract Class =====
abstract class Staff implements ICapability {
    protected String id;
    protected String name;
    protected double baseSalary;

    public Staff() {}

    public Staff(String id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public abstract double calculateTotalSalary();

    public void input(Scanner sc) {
        System.out.print("Nhập ID: ");
        id = sc.nextLine();
        System.out.print("Nhập tên: ");
        name = sc.nextLine();
        System.out.print("Nhập lương cơ bản: ");
        baseSalary = sc.nextDouble();
        sc.nextLine();
    }

    public void display() {
        System.out.printf("ID: %s | Tên: %s | LCB: %.0f | Lương thực nhận: %.0f",
                id, name, baseSalary, calculateTotalSalary());
    }

    public String getId() {
        return id;
    }
}

// ===== Lecturer =====
class Lecturer extends Staff {
    private int teachingHours;

    public Lecturer() {}

    @Override
    public double calculateTotalSalary() {
        return baseSalary + teachingHours * 200000;
    }

    @Override
    public void input(Scanner sc) {
        super.input(sc);
        System.out.print("Nhập số giờ dạy: ");
        teachingHours = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void display() {
        System.out.print("[Giảng viên] ");
        super.display();
        System.out.println(" | Giờ dạy: " + teachingHours);
    }

    @Override
    public void checkPerformance() {
        if (teachingHours > 50)
            System.out.println("Hiệu suất tốt");
        else
            System.out.println("Hiệu suất trung bình");
    }
}

// ===== AdminStaff =====
class AdminStaff extends Staff {
    private double bonus;

    public AdminStaff() {}

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void input(Scanner sc) {
        super.input(sc);
        System.out.print("Nhập bonus: ");
        bonus = sc.nextDouble();
        sc.nextLine();
    }

    @Override
    public void display() {
        System.out.print("[Hành chính] ");
        super.display();
        System.out.println(" | Bonus: " + bonus);
    }

    @Override
    public void checkPerformance() {
        if (bonus > 2000000)
            System.out.println("Hiệu suất tốt");
        else
            System.out.println("Hiệu suất bình thường");
    }
}

// ===== Main =====
public class LT1 {
    public class Main {
        static ArrayList<Staff> list = new ArrayList<>();

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Thêm nhân viên");
                System.out.println("2. Hiển thị danh sách");
                System.out.println("3. Cập nhật");
                System.out.println("4. Xóa");
                System.out.println("5. Thoát");
                System.out.print("Chọn: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        addStaff(sc);
                        break;
                    case 2:
                        displayList();
                        break;
                    case 3:
                        updateStaff(sc);
                        break;
                    case 4:
                        deleteStaff(sc);
                        break;
                    case 5:
                        System.out.println("Thoát chương trình!");
                        break;
                    default:
                        System.out.println("Chọn sai!");
                }
            } while (choice != 5);
        }

        // ===== Thêm =====
        static void addStaff(Scanner sc) {
            System.out.println("1. Giảng viên");
            System.out.println("2. Nhân viên hành chính");
            System.out.print("Chọn: ");
            int type = sc.nextInt();
            sc.nextLine();

            Staff st;

            if (type == 1) {
                st = new Lecturer();
            } else {
                st = new AdminStaff();
            }

            st.input(sc);
            list.add(st);
            System.out.println("Thêm thành công!");
        }

        // ===== Hiển thị =====
        static void displayList() {
            if (list.isEmpty()) {
                System.out.println("Danh sách rỗng!");
                return;
            }

            for (Staff st : list) {
                st.display(); // polymorphism
                st.checkPerformance();
            }
        }

        // ===== Tìm theo ID =====
        static Staff findById(String id) {
            for (Staff st : list) {
                if (st.getId().equalsIgnoreCase(id)) {
                    return st;
                }
            }
            return null;
        }

        // ===== Cập nhật =====
        static void updateStaff(Scanner sc) {
            System.out.print("Nhập ID cần sửa: ");
            String id = sc.nextLine();

            Staff st = findById(id);

            if (st == null) {
                System.out.println("Không tìm thấy!");
            } else {
                System.out.println("Nhập lại thông tin:");
                st.input(sc);
                System.out.println("Cập nhật thành công!");
            }
        }

        // ===== Xóa =====
        static void deleteStaff(Scanner sc) {
            System.out.print("Nhập ID cần xóa: ");
            String id = sc.nextLine();

            Staff st = findById(id);

            if (st == null) {
                System.out.println("Không tìm thấy!");
            } else {
                list.remove(st);
                System.out.println("Xóa thành công!");
            }
        }
    }
}


