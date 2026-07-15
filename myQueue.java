public class myQueue implements Queue{
    private class Node {
        public QueueItem item;
        public Node next;

        public Node(QueueItem item, Node next)
        {
            this.item = item;
            this.next = next;
        }
    }
    private Node startNode;
    private Node endNode;

    //wont go below zero
    private int qSize;

    public myQueue()
    {
        startNode = null;
        endNode = null;
        qSize =0;
    }
    @Override
    public int size() {
        return qSize;
    }

    @Override
    public void enqueue(QueueItem thing) {
        Node temp = new Node(thing,startNode);
        startNode = temp;
        if(qSize == 0)
            endNode = temp;
        qSize++;

    }

    @Override
    public QueueItem dequeue() {
        Node value = endNode;
        if(qSize <= 1) //either returns null or the one node
        {
            if(qSize == 1)//empty out the last node
            {
                qSize = 0;
                startNode = null;
                endNode = null;
                return value.item;
            }
            return null;//nothing in the que
        }
        //if there is more than 1 item in the list we got work to do

        Node temp = startNode;
        while(temp.next != endNode)
            temp = temp.next;

        temp.next = null;
        endNode = temp;
        qSize--;
        return value.item;
    }

    @Override
    public QueueItem peek(int index) {
        if(qSize == 0 || qSize < index)
            return null;

        Node temp = startNode;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp.item;
    }

    @Override
    public QueueItem peekAtEnd() {
        if(qSize == 0)
            return null;
        return endNode.item;
    }
}
