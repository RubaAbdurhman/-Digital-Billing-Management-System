/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package cp115programing;

import java.util.Date;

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
public class Invoice {

 private int invoiceID;
    private Date date;
    private double amount;
    private String status;
    private static int invoiceCount = 0;

    Invoice(){}
    public Invoice(double amount, String status) {
        invoiceCount++;
        this.invoiceID = invoiceCount;
        this.date = new Date();
        this.amount = amount;
        this.status = status;
    }

    public int getInvoiceID() {
        return invoiceID;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String displayInvoice() {
          return  "\n========================================\n=========================================\n=Invoice ID: " + invoiceID+ "\n=Date: " + date+ "\n=Amount: " + amount+ "\n=Status: " + status+"\n=========================================\n=========================================\n"  ;
    }

    @Override
    public String toString() {
        return "Invoice ID: " + invoiceID
                + "\nDate: " + date
                + "\nAmount: " + amount
                + "\nStatus: " + status;
    }//end method override to string 
}//end Invoice class
