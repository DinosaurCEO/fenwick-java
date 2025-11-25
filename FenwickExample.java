public class FenwickExample {

    public static class FenwickTree {
        private final int n;
        private final long[] bit;

        public FenwickTree(int size) {
            this.n = size;
            this.bit = new long[n + 1];
        }

        public void build(int[] arr) {
            for (int i = 1; i <= n; i++) {
                bit[i] = arr[i - 1];
            }
            for (int i = 1; i <= n; i++) {
                int j = i + (i & -i);
                if (j <= n) {
                    bit[j] += bit[i];
                }
            }
        }

        public void update(int index, int delta) {
            int i = index + 1;
            while (i <= n) {
                bit[i] += delta;
                i += i & -i;
            }
        }

        public long prefixSum(int index) {
            if (index < 0) return 0;
            int i = index + 1;
            long res = 0;
            while (i > 0) {
                res += bit[i];
                i -= i & -i;
            }
            return res;
        }

        public long rangeSum(int left, int right) {
            if (left > right) return 0;
            return prefixSum(right) - prefixSum(left - 1);
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, -1, 6, 5, 4, -3, 1};

        FenwickTree ft = new FenwickTree(arr.length);
        ft.build(arr);

        System.out.println(ft.prefixSum(3));
        System.out.println(ft.rangeSum(2, 5));

        ft.update(3, 4);

        System.out.println(ft.prefixSum(3));
        System.out.println(ft.rangeSum(0, 7));
    }
}
