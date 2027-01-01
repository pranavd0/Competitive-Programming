class Node
{
    Node next;
    int price;

    public Node()
    {
        this.next = null;
        this.price = 0;
    }
}

class StockSpanner {

    Node head;
    int span;

    public StockSpanner() {
        this.head = null;
    }
    
    public int next(int price) {
        int span = 1;
        
        if(head == null)
        {
            Node newn = new Node();
            newn.next = head;
            newn.price = price;
            head = newn;
            return span;
        }

        if(price>=head.price)
        {
            Node temp = head;
            while(temp!=null && price>=temp.price)
            {
                span++;
                temp = temp.next;
            }
        }
        else
        {
            span = 1;
        }

        Node newn = new Node();
        newn.next = head;
        newn.price = price;
        head = newn;

        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */
