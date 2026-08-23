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
public class Service {
    //------Attributes-----

    private String serviceID;
    private String serviceName;
    private double price;
    private static int serviceCount = 0;

    //-----constructors------
    public Service() {}//end defult constructor

    public Service(String serviceID, String serviceName, double price) {
        this.serviceID = serviceID;
        this.serviceName = serviceName;
        this.price = price;
      
    }//end constructor with arguments

    //-----Getters & Setters------
    public String getServiceID() {
        return serviceID;
    }//end getServiceID 

    public String getServiceName() {
        return serviceName;
    }//end getServiceName

   

    public double getPrice() {
        return price;
    }//end getPrice


    //-----Methods------
    

    public void printDetails() {
        System.out.println(toString());
    }//printDetails method

  public static Service chooseService(int choice) {

        if(choice == 1){
            return new Service("WD0001", "WATER DESALINATION", 1000);
        }

        else if(choice == 2){
            return new Service("S00002", "SEWAGE", 2000);
        }

        else{
            return null;
        }
    }//choose service method

    
    @Override
    public String toString() {
        return "Service ID: " + serviceID + "\nService Name: " + serviceName + "\nPrice: " + price;
    }//end Override toString

}//end Service class
