// كلاس المخزون - يخزن كل الزهور في مصفوفة (array)
// يستخدم عمليات المصفوفات من المادة: اضافة بالنهاية، حذف مع الازاحة،
// بحث خطي بالاسم، بحث ثنائي بالرقم
public class Inventory {
    Flower[] flowers; // المصفوفة اللي تخزن الزهور
    int size;         // عدد الزهور الحالي (نفس اسم المتغير بالمادة)
    int nextId;       // الرقم اللي بنعطيه للزهرة الجاية

    public Inventory() {
        flowers = new Flower[50];
        size = 0;
        nextId = 1;

        // زهور جاهزة محملة مسبقا عشان المحل ما يكون فاضي
        add("Rose", "Red", 10);
        add("Rose", "White", 10);
        add("Rose", "Pink", 10);
        add("Tulip", "Yellow", 8);
        add("Tulip", "Purple", 8);
        add("Sunflower", "Yellow", 7);
        add("Lily", "White", 12);
        add("Orchid", "Purple", 15);
        add("Daisy", "White", 5);
        add("Jasmine", "White", 9);
    }

    // اضافة عنصر في نهاية المصفوفة (من الكود الوهمي بالمادة):
    // arr[size] = item, size = size + 1
    public void add(String name, String color, double price) {
        if (size >= flowers.length) {
            System.out.println("Inventory full.");
            return;
        }
        flowers[size] = new Flower(nextId++, name, color, price);
        size = size + 1;
    }

    // حذف عنصر من المصفوفة - نلاقيه اول، بعدين نزيح العناصر لليسار عشان نسد الفراغ
    // من الكود الوهمي بالمادة: for j = index to size-1: arr[j] = arr[j+1], بعدين size--
    public boolean remove(int id) {
        // اول شي نلاقي العنصر
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (flowers[i].id == id) {
                index = i;
                break;
            }
        }
        if (index == -1) return false;
        // نزيح العناصر لليسار عشان نسد مكان اللي انحذف
        for (int j = index; j < size - 1; j++) {
            flowers[j] = flowers[j + 1];
        }
        size--;
        flowers[size] = null;
        return true;
    }

    // البحث الثنائي - نفس الكود الوهمي بالمادة بالضبط:
    // result = -1, low = 0, high = size-1
    // while(result == -1 && low <= high)
    //   mid = low + (high - low) / 2
    //   اذا list[mid] == target نحط result = mid
    //   اذا list[mid] < target نرفع low = mid + 1
    //   غير كذا ننزل high = mid - 1
    // return result
    // ملاحظة: يشتغل لان ارقام الزهور دايم مرتبة تصاعدي
    public int binarySearchById(int target) {
        int result = -1;
        int low = 0;
        int high = size - 1;
        int mid;
        while (result == -1 && low <= high) {
            mid = low + ((high - low) / 2);
            if (flowers[mid].id == target)
                result = mid;
            else if (flowers[mid].id < target)
                low = mid + 1;
            else
                high = mid - 1;
        }
        return result;
    }

    // يرجع الزهرة حسب رقمها باستخدام البحث الثنائي، او null اذا ما لقاها binary search
    public Flower findById(int id) {
        int index = binarySearchById(id);
        return (index == -1) ? null : flowers[index];
    }

    // البحث الخطي - نفس اسلوب المادة: linear search
    // for i = 0 to size: if list[i] == target -> return i
    // return -1
    public int linearSearch(String keyword) {
        for (int i = 0; i < size; i++) {
            if (flowers[i].name.equalsIgnoreCase(keyword))
                return i;
        }
        return -1;
    }

    // بحث بالاسم (جزئي، يطبع كل النتايج)
    public void searchByName(String keyword) {
        boolean found = false;
        for (int i = 0; i < size; i++) {
            if (flowers[i].name.toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println("  " + flowers[i]);
                found = true;
            }
        }
        if (!found) System.out.println("  No flowers found.");
    }

    // يعرض كل الزهور الموجودة بالمخزون
    public void displayAll() {
        for (int i = 0; i < size; i++) {
            System.out.println("  " + flowers[i]);
        }
    }
}
