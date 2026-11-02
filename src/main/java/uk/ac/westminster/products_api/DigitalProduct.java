package uk.ac.westminster.products_api;

public class DigitalProduct extends Product
        implements Discountable{

    private double discountedPrice;
    private String downloadUrl;
    private double fileSizeMB;

    public DigitalProduct(){}

    public DigitalProduct(Long id, String name, double price, String downloadUrl, Double fileSizeMB){
        super(id, name, price);
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;

    }

    public String getDownloadUrl(){
        return downloadUrl;
    }

    public Double getFileSizeMB(){
        return fileSizeMB;
    }

    @Override
    public String getSummary(){
        return "Digital: " + getName() + " | Download: " + downloadUrl;
    }

    @Override
    public void applyDiscount( double rate){
        //nothing is shaped, so the full rate applies.
        this.discountedPrice = discountedPrice * (1 - rate);
    }

    @Override
    public double getDiscountedPrice(){
        return discountedPrice;
    }
}

