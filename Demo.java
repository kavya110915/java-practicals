public class Demo{
public static void main(String[] args){
    MyThread t1= new MyThread(); // creating object of MyThread Class
    MyThread t2= new MyThread();
    t1.setName("Thread-A");
    t2.setName("Thread-B");
    t1.setPriority(Thread.MAX_PRIORITY);
    t2.setPriority(Thread.NORM_PRIORITY);
    t1.start();
    t2.start();
    

}
}