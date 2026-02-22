// كلاس الزهرة - يمثل زهرة وحدة في المحل، فيه رقمها واسمها ولونها وسعرها
// هذا الكلاس يستخدمه كلاس المخزون Inventory وكلاس الطلب Order
public class Flower {
    int id;       // رقم الزهرة (معرف فريد)
    String name;  // اسم الزهرة مثل Rose, Tulip
    String color; // لون الزهرة
    double price; // سعر الزهرة بالدولار

    // الكونستركتر - يتنفذ لما نسوي زهرة جديدة بـ new Flower(...)
    public Flower(int id, String name, String color, double price) {
        this.id = id;
        this.name = name;
        this.color = color;
        this.price = price;
    }

    // تطبع بيانات الزهرة بشكل مرتب لما نستخدم println
    public String toString() {
        return "ID: " + id + " | " + name + " | " + color + " | $" + price;
    }
}
