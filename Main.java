package CanteenSystem;


/* entities- customer,vegorder,nonvegorder.(created java file)
1.customer file-have 4 variables known(foodtype,quantity), unknown(customer id, bill amount)
create setters and getters
2.vegorder file hvae 2 variables known(billamount,customerid)
create setters and getters
3.non vegorder file hvae 2 variables known(billamount,customerid)
create setters and getters
4.create userdefined and default constructor for all clases .
5. unique methods created on both veg and nonveg


 */
public class Main{
    public static void main(String[] args){
        Customer customer=new Customer(3,"Veg");//user defined
        Customer customer1=new Customer();//default constructor
        customer1.setQuantity(4);
        customer1.setFoodType("Non Veg");

        if(customer.getFoodType()=="Veg"){
            VegOrder vegorder =new VegOrder(1234);//object creation
            customer.setVegorder(vegorder);//saying customer this is the vegorder
            vegorder.setCustomer(customer);//saying vegorder this is the customer
            System.out.println("Customer Veg");
            vegorder.placeOrder();
            vegorder.addSalad();
        }


        if(customer1.getFoodType()=="Non Veg"){
            NonVegOrder nonvegorder=new NonVegOrder();
            nonvegorder.setCustomerId(123);
            customer1.setNonvegorder(nonvegorder);//saying this is the non veg order to customer
            nonvegorder.setCustomer(customer1);//saying nonvegorder this is the customer
            System.out.println("Customer1 NonVeg");
            nonvegorder.placeOrder();//parameter is removed as it holds the customer itself so it takes from that
            nonvegorder.addExtraChicken();

        }
    }
}
