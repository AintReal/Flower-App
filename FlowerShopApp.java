import java.util.Scanner;

// الكلاس الرئيسي - هذا اللي يشغل البرنامج كله
// فيه قائمة للعميل وقائمة للادمن
// العميل يقدر: يتصفح الزهور، يطلب، يشوف طلباته، يعدل، يلغي
// الادمن يقدر: يشوف كل الطلبات، يرتبها بالسعر، يبحث بهوية العميل، يضيف/يحذف زهور
public class FlowerShopApp {
    static Scanner sc = new Scanner(System.in);
    static Inventory inventory = new Inventory(); // المخزون
    static OrderStack orders = new OrderStack();   // ستاك الطلبات

    // نقطة البداية - اول شي يتنفذ لما تشغل البرنامج
    public static void main(String[] args) {
        System.out.println("\n  Welcome to Blossom Flower Shop!\n");

        while (true) {
            System.out.println("  1. Customer");
            System.out.println("  2. Admin");
            System.out.println("  3. Exit");
            int ch = readInt("  Choice: ");

            if (ch == 1) customerMenu();
            else if (ch == 2) adminMenu();
            else if (ch == 3) { System.out.println("  Goodbye!"); break; }
            else System.out.println("  Invalid choice.");
        }
    }

    // -- قائمة العميل

    static void customerMenu() {
        while (true) {
            System.out.println("\n  -- Customer Menu --");
            System.out.println("  1. Browse Flowers");
            System.out.println("  2. Search Flowers");
            System.out.println("  3. Place Order");
            System.out.println("  4. View My Orders");
            System.out.println("  5. Edit Order");
            System.out.println("  6. Cancel Order");
            System.out.println("  7. Back");
            int ch = readInt("  Choice: ");

            if (ch == 1) { System.out.println(); inventory.displayAll(); }
            else if (ch == 2) {
                String kw = readStr("  Enter flower name: ");
                inventory.searchByName(kw);
            }
            else if (ch == 3) placeOrder();
            else if (ch == 4) viewMyOrders();
            else if (ch == 5) editOrder();
            else if (ch == 6) cancelOrder();
            else if (ch == 7) break;
            else System.out.println("  Invalid choice.");
        }
    }

    // تقديم طلب جديد - يعرض الزهور، العميل يختار وحدة، يختار الاضافات، يدخل بياناته
    static void placeOrder() {
        System.out.println("\n  -- Available Flowers --");
        inventory.displayAll();

        int id = readInt("\n  Enter flower ID: ");
        Flower f = inventory.findById(id); // يستخدم البحث الثنائي
        if (f == null) { System.out.println("  Flower not found."); return; }

        System.out.println("  Selected: " + f);

        boolean boxing = readYesNo("  Add gift boxing? (+$5) (yes/no): ");
        boolean message = readYesNo("  Add message card? (+$5) (yes/no): ");

        String name = readStr("  Your name: ");
        String phone = readStr("  Your phone: ");
        String custId = readStr("  Your ID number: ");

        // نضيف الطلب بالستاك (push)
        Order o = orders.push(f, boxing, message, name, phone, custId);
        if (o != null) {
            System.out.println("\n  Order placed!");
            o.print();
        }
    }

    // العميل يشوف طلباته برقم هويته
    static void viewMyOrders() {
        String custId = readStr("  Enter your ID number: ");
        orders.searchByCustomerId(custId);
    }

    // العميل يعدل طلب موجود (يغير الاضافات او بياناته)
    static void editOrder() {
        int oid = readInt("  Enter Order ID: ");
        Order o = orders.findByOrderId(oid);
        if (o == null) { System.out.println("  Order not found."); return; }

        o.print();
        System.out.println("  1. Change boxing  2. Change message card  3. Change name  4. Change phone  5. Cancel");
        int ch = readInt("  Choice: ");

        if (ch == 1) { o.boxing = readYesNo("  Gift boxing? (yes/no): "); o.recalculate(); }
        else if (ch == 2) { o.message = readYesNo("  Message card? (yes/no): "); o.recalculate(); }
        else if (ch == 3) o.custName = readStr("  New name: ");
        else if (ch == 4) o.custPhone = readStr("  New phone: ");
        else return;

        System.out.println("  Updated:");
        o.print();
    }

    // العميل يلغي طلب (يحذفه من الستاك)
    static void cancelOrder() {
        int oid = readInt("  Enter Order ID to cancel: ");
        if (orders.removeByOrderId(oid)) System.out.println("  Order cancelled.");
        else System.out.println("  Order not found.");
    }

    // -- قائمة الادمن

    static void adminMenu() {
        String pw = readStr("  Admin password: ");
        if (!pw.equals("admin123")) { System.out.println("  Wrong password."); return; }

        while (true) {
            System.out.println("\n  -- Admin Menu --");
            System.out.println("  1. View All Orders");
            System.out.println("  2. Sort Orders by Price");
            System.out.println("  3. Search by Customer ID");
            System.out.println("  4. Add Flower");
            System.out.println("  5. Remove Flower");
            System.out.println("  6. View Inventory");
            System.out.println("  7. Back");
            int ch = readInt("  Choice: ");

            if (ch == 1) orders.displayAll();
            else if (ch == 2) orders.displaySortedByPrice(); // ترتيب بالسعر (bubble sort)
            else if (ch == 3) {
                String cid = readStr("  Customer ID: ");
                orders.searchByCustomerId(cid);
            }
            else if (ch == 4) {
                // الادمن يضيف زهرة جديدة للمخزون
                String name = readStr("  Flower name: ");
                String color = readStr("  Flower color: ");
                double price = readDouble("  Price: ");
                inventory.add(name, color, price);
                System.out.println("  Flower added.");
            }
            else if (ch == 5) {
                // الادمن يحذف زهرة من المخزون
                inventory.displayAll();
                int id = readInt("  Flower ID to remove: ");
                if (inventory.remove(id)) System.out.println("  Removed.");
                else System.out.println("  Not found.");
            }
            else if (ch == 6) inventory.displayAll();
            else if (ch == 7) break;
            else System.out.println("  Invalid choice.");
        }
    }

    // -- ميثودات مساعدة للادخال (فيها معالجة اخطاء - exception handling) 

    // يقرا رقم صحيح من المستخدم، اذا كتب شي غلط يطلب منه مره ثانية
    static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.");
            }
        }
    }

    // يقرا رقم عشري (سعر مثلا)
    static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a valid number.");
            }
        }
    }

    // يقرا نص من المستخدم
    static String readStr(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    // يقرا اجابة نعم/لا من المستخدم
    static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String in = sc.nextLine().trim().toLowerCase();
            if (in.equals("yes") || in.equals("y")) return true;
            if (in.equals("no") || in.equals("n")) return false;
            System.out.println("  Please enter yes or no.");
        }
    }
}
