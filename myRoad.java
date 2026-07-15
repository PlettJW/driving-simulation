// CLASS: myRoad
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: implements Road using a Queue
//          it also has all the Queue methods
//-----------------------------------------
public class myRoad implements Road, Queue{
    private Queue que;
    public myRoad() {
        que = new myQueue();
    }
    @Override
    public Vehicle getVehicleAt(int position) {
        int i = 0;
        Vehicle temp = null;
        while(i < size() ) {
            temp = (myVehicle)que.peek(i);
            if(temp != null) {
                if(temp.getPosition() == position) {
                    return temp;
                }
            }
            i++;
        }
        return null;
    }

    @Override
    public void addVehicle(Vehicle v) {
        que.enqueue(v);
    }

    @Override
    public int size() {
        return que.size();
    }

    @Override
    public void enqueue(QueueItem thing) {
        que.enqueue(thing);
    }

    @Override
    public QueueItem dequeue() {
        return que.dequeue();
    }

    @Override
    public QueueItem peek(int index) {
        return que.peek(index);
    }

    @Override
    public QueueItem peekAtEnd() {
        return que.peekAtEnd();
    }
}
