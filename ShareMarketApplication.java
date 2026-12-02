//Practical no :9 share market application
//develop a multithreading application to purchase shares of a company for multiple buyers. use concepts of 
//multithreading. the company has limited no of shares available multiple buyers attempt to purchase shares simultaneously since 
//all buyers access the same share inventory synchronization must be used so that
//1. two buyers cannot purchase the same share
//2. the available share count is updated  
//3. buyer cannot purchase more shares than available shares
//4. the final no of available shares is always consistent
//Synchronization - it ensures that only one thread at a time can execute the critical section of code. We use synchronized keyword to 
//to make sure that only one thread can access the critical section at atime
//Race condition - multiple threads accessing or modifying shared data concurrently can lead to inconsistent or unexpected results. 
//This is known as a race condition. 

class ShareMarketApplication {
    private int availableShares=100;
    void buyShares(String buyer, int quantity){
        System.out.println(buyer+" wants to buy "+quantity+" shares");
        if(quantity <= availableShares){
            System.out.println("Order Processing for "+buyer);
            availableShares = availableShares - quantity;
            System.out.println(buyer+" purchase "+quantity+" shares");
            System.out.println("Available Shares: "+availableShares);
        }else {
            System.out.println("Order Failed for "+buyer);
        }

    }

}

