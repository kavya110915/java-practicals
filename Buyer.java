public class Buyer extends Thread{
    private int quantity;
    private ShareMarketApplication market;
    Buyer(ShareMarketApplication market, String name, int quantity){
        super(name);
        this.market=market;
        this.quantity=quantity;
    }
    @Override
    public void run() {
        market.buyShares(getName(),quantity);
        }
}