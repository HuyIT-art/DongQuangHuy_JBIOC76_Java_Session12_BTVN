package Session12;


import java.util.*;

// ===== Interface =====
interface IPromotion {
    void applyDiscount(double percentage);
}

// ===== Abstract Class =====
abstract class Drink implements IPromotion {
    private String id;
    private String name;
    private double price;

    public Drink() {}

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getter / Setter (Encapsulation)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract void prepare();

    public void input(Scanner sc) {
        System.out.print("Nhập ID: ");
        id = sc.nextLine();
        System.out.print("Nhập tên: ");
        name = sc.nextLine();
        System.out.print("Nhập giá: ");
        price = sc.nextDouble();
        sc.nextLine();
    }

    public void display() {
        System.out.printf("ID: %s | Tên: %s | Giá: %.0f | Cách pha: ",
                id, name, price);
        prepare(); // đa hình
    }

    @Override
    public void applyDiscount(double percentage) {
        price = price - (price * percentage / 100);
    }
}

// ===== Coffee =====
class Coffee extends Drink {

    @Override
    public void prepare() {
        System.out.println("Pha bằng máy");
    }
}

// ===== FruitTea =====
class FruitTea extends Drink {

    @Override
    public void prepare() {
        System.out.println("Lắc với đá và trái cây tươi");
    }
}

// ===== Main =====
public class LT3{
public class Main {
    static ArrayList<Drink> menu = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Thêm món");
            System.out.println("2. Hiển thị menu");
            System.out.println("3. Áp dụng giảm giá");
            System.out.println("4. Xóa món");
            System.out.println("5. Thống kê giá trung bình");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addDrink(sc);
                    break;
                case 2:
                    showMenu();
                    break;
                case 3:
                    applyDiscount(sc);
                    break;
                case 4:
                    deleteDrink(sc);
                    break;
                case 5:
                    averagePrice();
                    break;
                case 6:
                    System.out.println("Thoát!");
                    break;
                default:
                    System.out.println("Sai lựa chọn!");
            }
        } while (choice != 6);
    }

    // ===== Thêm =====
    static void addDrink(Scanner sc) {
        System.out.println("1. Coffee");
        System.out.println("2. Fruit Tea");
        System.out.print("Chọn: ");
        int type = sc.nextInt();
        sc.nextLine();

        Drink d;

        if (type == 1) {
            d = new Coffee();
        } else {
            d = new FruitTea();
        }

        d.input(sc);
        menu.add(d);
        System.out.println("Thêm thành công!");
    }

    // ===== Hiển thị =====
    static void showMenu() {
        if (menu.isEmpty()) {
            System.out.println("Menu rỗng!");
            return;
        }

        for (Drink d : menu) {
            d.display(); // polymorphism
        }
    }

    // ===== Giảm giá =====
    static void applyDiscount(Scanner sc) {
        System.out.print("Nhập % giảm giá: ");
        double percent = sc.nextDouble();
        sc.nextLine();

        for (Drink d : menu) {
            d.applyDiscount(percent);
        }

        System.out.println("Đã áp dụng giảm giá!");
    }

    // ===== Xóa =====
    static void deleteDrink(Scanner sc) {
        System.out.print("Nhập ID cần xóa: ");
        String id = sc.nextLine();

        Iterator<Drink> it = menu.iterator();

        while (it.hasNext()) {
            Drink d = it.next();
            if (d.getId().equalsIgnoreCase(id)) {
                it.remove(); // xóa an toàn
                System.out.println("Xóa thành công!");
                return;
            }
        }

        System.out.println("Không tìm thấy!");
    }

    // ===== Thống kê =====
    static void averagePrice() {
        if (menu.isEmpty()) {
            System.out.println("Menu rỗng!");
            return;
        }

        double sum = 0;
        for (Drink d : menu) {
            sum += d.getPrice();
        }

        double avg = sum / menu.size();
        System.out.println("Giá trung bình: " + avg);
    }
}
}
