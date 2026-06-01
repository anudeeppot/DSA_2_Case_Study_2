class SegmentTree {

    private int[] tree;
    private int[] arr;
    private int n;

    public SegmentTree(int[] input) {
        n = input.length;
        arr = input.clone();

        tree = new int[4 * n];
        build(0, 0, n - 1);
    }

    // Build Segment Tree
    private void build(int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(2 * node + 1, start, mid);
        build(2 * node + 2, mid + 1, end);

        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    // Range Sum Query
    public int query(int left, int right) {
        return query(0, 0, n - 1, left, right);
    }

    private int query(int node, int start, int end,
                      int left, int right) {

        // No overlap
        if (right < start || left > end)
            return 0;

        // Complete overlap
        if (left <= start && end <= right)
            return tree[node];

        // Partial overlap
        int mid = (start + end) / 2;

        int p1 = query(2 * node + 1, start, mid, left, right);
        int p2 = query(2 * node + 2, mid + 1, end, left, right);

        return p1 + p2;
    }

    // Update value at index
    public void update(int index, int newValue) {
        update(0, 0, n - 1, index, newValue);
        arr[index] = newValue;
    }

    private void update(int node, int start, int end,
                        int index, int value) {

        if (start == end) {
            tree[node] = value;
            return;
        }

        int mid = (start + end) / 2;

        if (index <= mid)
            update(2 * node + 1, start, mid, index, value);
        else
            update(2 * node + 2, mid + 1, end, index, value);

        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    public static void main(String[] args) {

        int[] usage = {18, 5, 14, 9, 7, 11, 6, 10};

        SegmentTree st = new SegmentTree(usage);

        // Q1 = sum(1,5)
        int q1 = st.query(1, 5);
        System.out.println("Q1: sum(1,5) = " + q1);

        // Q2 = update index 2 from 14 to 20
        st.update(2, 20);
        System.out.println("Updated index 2 from 14 to 20");

        // Q3 = sum(1,5)
        int q3 = st.query(1, 5);
        System.out.println("Q3: sum(1,5) = " + q3);
    }
}