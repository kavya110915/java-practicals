class MyTask implements Runnable{
   public void run(){
    Thread.currentThread().getName();
    System.out.println("Implemented using Runnable");
   } 
}