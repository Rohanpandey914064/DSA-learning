public class QueuesByArray {
    static class Queues{
        static int arr[];
        static int size;
        static int rear = -1;

        Queues(int n){
            arr = new int[n];
            size = n;
        }

    //is empty function
    public boolean isEmpty(){
        return rear == -1;
    }

    //add function(enque)
    public void add(int data){
        if(rear == size -1){
            System.out.println("Queues is full.");
        }
        rear +=1;
        arr[rear]= data;
    }

    //remove function (Dequeue)
    public int remove(){
        if(isEmpty()){
            return -1;
        }
        int front = arr[0];
        for(int i=0;i<rear ;i++){
            arr[i] = arr[i+1] ;
        }
        rear -=1;
        return front;
    }

    //peek function (front)
    public int peek(){
        if(isEmpty()){
            return -1;
        }
        return arr[0];
    }
    }
    public static void main(String[] args) {
        Queues q = new Queues(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.remove();
        while(!q.isEmpty()){
            System.out.println(q.peek()+" ");
            q.remove();
        }
    }
}
