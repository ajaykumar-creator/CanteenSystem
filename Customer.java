package CanteenSystem;

public class Customer{
    private int customerId;//order
    //    private int billAmount;//order
    private int quantity;//cus
    private String foodType;//cus
    private VegOrder vegorder;//version2
    private NonVegOrder nonvegorder;//version2

    public Customer(int quantity,String foodType){
        this.quantity=quantity;
        this.foodType=foodType;
    }
    public Customer(){

    }


    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
//
//    public int getBillAmount() {
//        return billAmount;
//    }
//
//    public void setBillAmount(int billAmount) {
//        this.billAmount = billAmount;
//    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public VegOrder getVegorder() {
        return vegorder;
    }

    public void setVegorder(VegOrder vegorder) {
        this.vegorder = vegorder;
    }

    public NonVegOrder getNonvegorder() {
        return nonvegorder;
    }

    public void setNonvegorder(NonVegOrder nonvegorder) {
        this.nonvegorder = nonvegorder;
    }
}



