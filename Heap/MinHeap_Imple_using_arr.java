 class MinHeap {
    private int[] arr;
    private int size;

    MinHeap(int capacity) {
        arr = new int[capacity];
        size = 0;
    }

    public void upheapify(int idx) {
        if (idx == 0) return;
        int parent = (idx - 1) / 2;
        if (arr[idx] < arr[parent]) {
            swap(idx, parent);
            upheapify(parent);
        }
    }

    public void add(int num) throws Exception {
        if (size == arr.length) throw new Exception("Heap is full");
        arr[size++] = num;
        upheapify(size - 1);
    }

    public void swap(int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public int peek() throws Exception {
        if (size == 0) throw new Exception("Heap is empty.");
        return arr[0];
    }

    public int size() {
        return size;
    }
}

class MinHeap_Imple_using_arr {
    public static void main(String[] args) throws Exception {
        MinHeap pq = new MinHeap(10);

        System.out.println("Initial Size: " + pq.size());

        pq.add(2);
        pq.add(4);
        pq.add(6);
        pq.add(8);

        System.out.println("Peek : " + pq.peek());

        pq.add(10);
        pq.add(12);

        System.out.println("Final Peek: " + pq.peek());
        System.out.println("Final Size: " + pq.size());
    }
}
