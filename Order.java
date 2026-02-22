// كلاس الطلب - يمثل طلب عميل واحد
// يحتوي على: الزهرة اللي اختارها، الاضافات (تغليف/بطاقة)، بيانات العميل، والمبلغ الاجمالي
// يستخدم كلاس Flower عشان يخزن الزهرة المختارة
public class Order {
    int orderId;       // رقم الطلب
    Flower flower;     // الزهرة اللي اختارها العميل
    boolean boxing;    // هل يبي تغليف هدية؟ (+$5)
    boolean message;   // هل يبي بطاقة رسالة؟ (+$5)
    String custName;   // اسم العميل
    String custPhone;  // رقم جوال العميل
    String custId;     // رقم هوية العميل
    double total;      // المبلغ الاجمالي (سعر الزهرة + الاضافات)

    // الكونستركتر - يسوي طلب جديد ويحسب التوتال تلقائي
    public Order(int orderId, Flower flower, boolean boxing, boolean message,
                 String custName, String custPhone, String custId) {
        this.orderId = orderId;
        this.flower = flower;
        this.boxing = boxing;
        this.message = message;
        this.custName = custName;
        this.custPhone = custPhone;
        this.custId = custId;
        this.total = flower.price + (boxing ? 5 : 0) + (message ? 5 : 0);
    }

    // يعيد حساب التوتال بعد ما العميل يعدل الاضافات
    public void recalculate() {
        this.total = flower.price + (boxing ? 5 : 0) + (message ? 5 : 0);
    }

    // يطبع تفاصيل الطلب كامله (زي الفاتورة)
    public void print() {
        System.out.println("  Order #" + orderId);
        System.out.println("  Customer: " + custName + " | Phone: " + custPhone + " | ID: " + custId);
        System.out.println("  Flower: " + flower.name + " (" + flower.color + ") - $" + flower.price);
        System.out.println("  Boxing: " + (boxing ? "Yes (+$5)" : "No"));
        System.out.println("  Message Card: " + (message ? "Yes (+$5)" : "No"));
        System.out.println("  Total: $" + total);
        System.out.println("  ----------------------");
    }

    // يطبع ملخص الطلب بسطر واحد (يستخدم بالقوائم)
    public String toString() {
        return "Order#" + orderId + " | " + custName + " | " + flower.name + " | $" + total;
    }
}
