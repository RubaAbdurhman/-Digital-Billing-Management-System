/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package cp115programing;

/**
 *
 * @author The following has evaluated to null or missing:
==> Nawii  [in template "Templates/Classes/Class.java" at line 24, column 14]

----
Tip: If the failing expression is known to legally refer to something that's sometimes null or missing, either specify a default value like myOptionalVar!myDefault, or use <#if myOptionalVar??>when-present<#else>when-missing</#if>. (These only cover the last step of the expression; to cover the whole expression, use parenthesis: (myOptionalVar.foo)!myDefault, (myOptionalVar.foo)??
----

----
FTL stack trace ("~" means nesting-related):
	- Failed at: ${Nawii}  [in template "Templates/Classes/Class.java" at line 24, column 12]
----
 */
public class Customer extends Person  {

    //------Attributes----- 
    private Invoice invoice ;
    private String address;
    private static int customerCount = 0;
    //-----constructors------

    public Customer() {
        super();
        customerCount++;
    }//end defult constructor

    public Customer(int id,String name,String address) {
         super(id,name);
        this.address = address;
        customerCount++;
    }//end constructor with arguments
    //-----Getters & Setters------

    public String getAddress() {
        return address;
    }//end getAddress 

    public void setAddress(String address) {
        this.address = address;
    }//end setAddress 

    public static int getCustomerCount() {
        return customerCount;
    }//end getCustomerCount 
    
    
   public Invoice getInvoice() {
        return invoice;
    }//end getInvoice
   public void setInvoice(Invoice invoice){
   this.invoice=invoice;
   }
    //-----Methods------
  
   @Override
public String toString() {
    String info = super.toString() + "\nAddress: " + getAddress();
    
    
    if (invoice != null) {
        info += "\nInvoice Amount: " + invoice.getAmount() + "\nInvoice Status: " + invoice.getStatus();
    } else {
        info += "\nInvoice Status: No Invoice Generated";
    }
    return info;
}//end Override toString
}//end Customer subclass
