public class CircularQueueByArray {
    static class Queues{
        static int arr[];
        static int size;
        static int rear = -1;
        static int front = -1;

        Queues(int n){
            arr = new int[n];
            size = n;
        }

    //is empty function
    public boolean isEmpty(){
        return rear == -1 && front == -1;
    }

    //is full function
    public boolean isFull(){
        return (rear+1)%size == front;
    }

    //add function(enque)
    public void add(int data){
        if(isFull()){
            System.out.println("Queues is full.");
            return;
        }

        //first element adding time 
        if(front == -1){
            front = 0;
        }
        rear = (rear + 1) % size; //rear updation process
        arr[rear]= data;
    }

    //remove function (Dequeue)
    public int remove(){
        if(isEmpty()){
            return -1;
        }
        int result = arr[front];

        //last element deletion time
        if(rear == front ){
            rear = front = -1;
        }else{
            front = (front + 1) % size; //fornt updation process
        }
        
        return result;
    }

    //peek function (front)
    public int peek(){
        if(isEmpty()){
            return -1;
        }
        return arr[front];
    }
    }
    public static void main(String[] args) {
        Queues q = new Queues(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        while(!q.isEmpty()){
            System.out.println(q.remove()+" ");
        }
    }
}
