class Queue {
    int f = 0, r = -1;
    int[] q = new int[5];
    void enqueue(int x) {
        if (r == 4) return;
        q[++r] = x;
    }
    void dequeue() {
        if (f > r) return;
        f++;
    }
    void display() {
        for (int i = f; i <= r; i++)
            System.out.print(q[i] + " ");
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.enqueue(1);
        q.enqueue(2);
        q.display();
    }
}
