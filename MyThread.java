// A multithread is a lightweight subprocessor that allows multiple taske to run / exceute parallely java provides in built support for multi threading 
// there are two common ways to create thread 
// 1. By extending the Thread class
// 2. by implementing runable interface  
// some common methods:
// 1. To start the execution of the thread .
// 2. run contains code executed by thread 
// 3. () to suspend or pause the current thread for specfied time
// 4. join () waits for thread to finish its execution  
// 5. getname() return the name of the thread
// 6. setName() to change the name of the thread  
// first approach : by extending thread class 
class MyThread extends Thread{
    public void run(){
        for(int i=0;i<=5;i++){
            // System.out.println("Thread: "+i);
            System.out.println(getName()+" : "+ i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}


