package OOP_Package.sheet3;
public class Stock {
    String symbol="";
    String name="";
    double previousClosingPrice=0;
    double currentPrice=0;
    double ChangePercent(){
        return ((currentPrice - previousClosingPrice) / previousClosingPrice) * 100;
    }
}
