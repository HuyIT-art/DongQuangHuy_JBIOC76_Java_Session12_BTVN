package Session12;


import java.util.*;

// ===== Abstract Class =====
abstract class Asset {
    protected String assetCode;
    protected String name;
    protected double purchasePrice;

    public Asset() {}

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    public abstract double getMarketValue();

    public void input(Scanner sc) {
        System.out.print("Nhập mã tài sản: ");
        assetCode = sc.nextLine();
        System.out.print("Nhập tên: ");
        name = sc.nextLine();
        System.out.print("Nhập giá mua: ");
        purchasePrice = sc.nextDouble();
        sc.nextLine();
    }

    public void display() {
        System.out.printf("Mã: %s | Tên: %s | Giá mua: %.0f | Giá trị hiện tại: %.0f",
                assetCode, name, purchasePrice, getMarketValue());
    }

    public String getAssetCode() {
        return assetCode;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double price) {
        this.purchasePrice = price;
    }
}

// ===== Computer =====
class Computer extends Asset {
    private int ram;
    private String cpu;

    public Computer() {}

    public Computer(String assetCode, String name, double price, int ram, String cpu) {
        super(assetCode, name, price); // dùng super()
        this.ram = ram;
        this.cpu = cpu;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice * 0.8; // khấu hao 20%
    }

    @Override
    public void input(Scanner sc) {
        super.input(sc);
        System.out.print("Nhập RAM (GB): ");
        ram = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhập CPU: ");
        cpu = sc.nextLine();
    }

    @Override
    public void display() {
        System.out.print("[Computer] ");
        super.display();
        System.out.println(" | RAM: " + ram + "GB | CPU: " + cpu);
    }
}

// ===== NetworkDevice =====
class NetworkDevice extends Asset {
    private int numberOfPorts;

    public NetworkDevice() {}

    public NetworkDevice(String assetCode, String name, double price, int ports) {
        super(assetCode, name, price);
        this.numberOfPorts = ports;
    }

    @Override
    public double getMarketValue() {
        return purchasePrice * 0.9; // khấu hao 10%
    }

    @Override
    public void input(Scanner sc) {
        super.input(sc);
        System.out.print("Nhập số cổng: ");
        numberOfPorts = sc.nextInt();
        sc.nextLine();
    }

    @Override
    public void display() {
        System.out.print("[NetworkDevice] ");
        super.display();
        System.out.println(" | Ports: " + numberOfPorts);
    }
}

// ===== Main =====
public class LT2 {
    public class Main {
        static ArrayList<Asset> list = new ArrayList<>();

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n===== MENU =====");
                System.out.println("1. Nhập tài sản");
                System.out.println("2. Xuất báo cáo");
                System.out.println("3. Tìm theo mã");
                System.out.println("4. Tìm theo giá > x");
                System.out.println("5. Sửa giá mua");
                System.out.println("6. Thoát");
                System.out.print("Chọn: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        addAsset(sc);
                        break;
                    case 2:
                        report();
                        break;
                    case 3:
                        searchByCode(sc);
                        break;
                    case 4:
                        searchByPrice(sc);
                        break;
                    case 5:
                        updatePrice(sc);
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
        static void addAsset(Scanner sc) {
            System.out.println("1. Computer");
            System.out.println("2. Network Device");
            System.out.print("Chọn: ");
            int type = sc.nextInt();
            sc.nextLine();

            Asset a;

            if (type == 1) {
                a = new Computer();
            } else {
                a = new NetworkDevice();
            }

            a.input(sc);
            list.add(a);
            System.out.println("Thêm thành công!");
        }

        // ===== Polymorphism =====
        static void showValue(Asset a) {
            a.display();
            System.out.println();
        }

        // ===== Báo cáo =====
        static void report() {
            if (list.isEmpty()) {
                System.out.println("Danh sách rỗng!");
                return;
            }

            for (Asset a : list) {
                showValue(a); // đa hình
            }
        }

        // ===== Overloading =====
        static void search(String code) {
            for (Asset a : list) {
                if (a.getAssetCode().equalsIgnoreCase(code)) {
                    a.display();
                    System.out.println();
                    return;
                }
            }
            System.out.println("Không tìm thấy!");
        }

        static void search(double price) {
            boolean found = false;
            for (Asset a : list) {
                if (a.getPurchasePrice() > price) {
                    a.display();
                    System.out.println();
                    found = true;
                }
            }
            if (!found) {
                System.out.println("Không có tài sản phù hợp!");
            }
        }

        static void searchByCode(Scanner sc) {
            System.out.print("Nhập mã: ");
            String code = sc.nextLine();
            search(code); // overload
        }

        static void searchByPrice(Scanner sc) {
            System.out.print("Nhập giá: ");
            double price = sc.nextDouble();
            sc.nextLine();
            search(price); // overload
        }

        // ===== Cập nhật =====
        static void updatePrice(Scanner sc) {
            System.out.print("Nhập mã cần sửa: ");
            String code = sc.nextLine();

            for (Asset a : list) {
                if (a.getAssetCode().equalsIgnoreCase(code)) {
                    System.out.print("Nhập giá mới: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    a.setPurchasePrice(price);
                    System.out.println("Cập nhật thành công!");
                    return;
                }
            }
            System.out.println("Không tìm thấy!");
        }
    }
}
