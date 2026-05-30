
class FenwickTree {
    int[] tree;
    int n;

    FenwickTree(int n) {
        this.n = n;
        tree = new int[n + 1];
    }

    void update(int i, int delta) {
        for (; i <= n; i += i & (-i))
            tree[i] += delta;
    }

    int query(int i) {
        int sum = 0;
        for (; i > 0; i -= i & (-i))
            sum += tree[i];
        return sum;
    }

    int rangeQuery(int l, int r) {
        return query(r) - query(l - 1);
    }

}

public class StudentMarksQuery {

    public static void main(String[] args) {

        int[] marks = {0, 78, 85, 62, 55, 90, 47, 73, 68};
        int n = 8;

        FenwickTree ft = new FenwickTree(n);

        System.out.println("Building Fenwick Tree with student marks...");
        System.out.println("Student: [1]  [2]  [3]  [4]  [5]  [6]  [7]  [8]");
        System.out.println("Marks:    78   85   62   55   90   47   73   68");

        for (int i = 1; i <= n; i++)
            ft.update(i, marks[i]);

        System.out.println("\nFenwick Tree built successfully.");

        System.out.println("\n--- Range Sum Queries ---");
        System.out.println("Total marks student 1 to 3 : " + ft.rangeQuery(1, 3));
        System.out.println("Total marks student 2 to 6 : " + ft.rangeQuery(2, 6));
        System.out.println("Total marks student 1 to 8 : " + ft.rangeQuery(1, 8));
        System.out.println("Total marks student 4 to 7 : " + ft.rangeQuery(4, 7));

        System.out.println("\n--- Point Update ---");
        System.out.println("Re-evaluation: Student 4 mark updated from 55 to 90");
        int oldMark = 55;
        int newMark = 90;
        ft.update(4, newMark - oldMark);

        System.out.println("\n--- Range Sum Queries After Update ---");
        System.out.println("Total marks student 1 to 8 : " + ft.rangeQuery(1, 8));
        System.out.println("Total marks student 4 to 7 : " + ft.rangeQuery(4, 7));

    }
}
