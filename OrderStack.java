// كلاس ستاك الطلبات - يخزن طلبات العملاء بطريقة الستاك (LIFO)
// الستاك يعني اخر طلب دخل هو اول طلب يطلع (زي كومة صحون)
// يستخدم مصفوفة من الداخل. الاضافة والحذف من الفوق (top)
// فيه ميثودات اضافية للبحث والحذف والترتيب لان المشروع يطلبها
public class OrderStack {
    Order[] orders;    // المصفوفة اللي تخزن الطلبات
    int top;           // يأشر على اعلى عنصر بالستاك (-1 يعني فاضي)
    int nextOrderId;   // رقم الطلب الجاي

    public OrderStack() {
        orders = new Order[100];
        top = -1;
        nextOrderId = 1000;
    }

    // push - يضيف طلب جديد فوق الستاك
    public Order push(Flower flower, boolean boxing, boolean message,
                      String name, String phone, String custId) {
        if (top >= orders.length - 1) {
            System.out.println("Order stack full.");
            return null;
        }
        Order o = new Order(nextOrderId++, flower, boxing, message, name, phone, custId);
        orders[++top] = o;
        return o;
    }

    // pop - يشيل ويرجع الطلب اللي فوق
    public Order pop() {
        if (top == -1) return null;
        Order o = orders[top];
        orders[top--] = null;
        return o;
    }

    // peek - يشوف الطلب اللي فوق بدون ما يشيله
    public Order peek() {
        return (top == -1) ? null : orders[top];
    }

    // يرجع true اذا الستاك فاضي
    public boolean isEmpty() { return top == -1; }
    // يرجع عدد الطلبات
    public int size() { return top + 1; }

    // بحث خطي عن طلب برقم الطلب
    public Order findByOrderId(int orderId) {
        for (int i = 0; i <= top; i++)
            if (orders[i].orderId == orderId) return orders[i];
        return null;
    }

    // بحث عن كل طلبات عميل معين برقم هويته
    public void searchByCustomerId(String custId) {
        boolean found = false;
        for (int i = 0; i <= top; i++) {
            if (orders[i].custId.equals(custId)) {
                orders[i].print();
                found = true;
            }
        }
        if (!found) System.out.println("  No orders found for that ID.");
    }

    // حذف طلب معين برقمه - يلاقيه ويزيح العناصر (نفس طريقة المادة)
    public boolean removeByOrderId(int orderId) {
        for (int i = 0; i <= top; i++) {
            if (orders[i].orderId == orderId) {
                // ازاحة العناصر لليسار عشان نسد الفراغ
                for (int j = i; j < top; j++)
                    orders[j] = orders[j + 1];
                orders[top--] = null;
                return true;
            }
        }
        return false;
    }

    // ترتيب الطلبات بالسعر من الاعلى للاقل (bubble sort)
    // يسوي نسخة ويرتبها عشان ما يغير الترتيب الاصلي
    public void displaySortedByPrice() {
        if (top == -1) { System.out.println("  No orders."); return; }
        // نسوي نسخة من المصفوفة
        Order[] sorted = new Order[top + 1];
        for (int i = 0; i <= top; i++) sorted[i] = orders[i];

        // bubble sort - نقارن كل عنصرين جنب بعض ونبدلهم اذا الترتيب غلط
        for (int i = 0; i < sorted.length - 1; i++)
            for (int j = 0; j < sorted.length - 1 - i; j++)
                if (sorted[j].total < sorted[j + 1].total) {
                    Order tmp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = tmp;
                }

        for (Order o : sorted) System.out.println("  " + o);
    }

    // يعرض كل الطلبات (من الاحدث للاقدم)
    public void displayAll() {
        if (top == -1) { System.out.println("  No orders yet."); return; }
        for (int i = top; i >= 0; i--) System.out.println("  " + orders[i]);
    }
}
