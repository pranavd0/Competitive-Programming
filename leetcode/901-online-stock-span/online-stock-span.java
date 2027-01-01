class Node
{
    int span;
    Node next;
    int price;

    public Node(int span, Node next, int price)
    {
        this.next = next;
        this.price = price;
        this.span = span;
    }
}

class StockSpanner {
    Node last;

    public StockSpanner() {
        this.last = null;
    }
    
    public int next(int price) {
        int currspan = 1;

        while(last!=null && price>=last.price)
        {
            currspan+=last.span;
            last = last.next;
        }

        Node newn = new Node(currspan, last, price);

        last = newn;

        return currspan;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */
