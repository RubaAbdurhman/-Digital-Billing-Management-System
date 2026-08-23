/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package cp115programing;

import java.util.ArrayList;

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
    
    public class Organization {
    
    //------Attributes-----
    private String organizationName;
    private String location;
    private String organizationID;
    private static int organizationCount = 0;
    //-----constructors------

    public Organization() {
        organizationCount++;
    }//end defult constructor

    public Organization(String organizationName, String location, String organizationID) {
        this.organizationName = organizationName;
        this.location = location;
       this.organizationID= organizationID;
     
        organizationCount++;
    }//end constructor with arguments

    //-----Getters & Setters------
    public String getOrganizationName() {
        return organizationName;
    }//end getOrganizationName method

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }//end setOrganizationName method

    public String getLocation() {
        return location;
    }//end getLocation method

    public void setLocation(String location) {
        this.location = location;
    }//end setLocation method

    public String getOrganizationID() {
        return organizationID;
    }//end getOrganizationID method

    public void setOrganizationID(String organizationID) {
            this.organizationID= organizationID ;
    }//end setOrganizationID method

    public static int getOrganizationCount() {
        return organizationCount;
    }//end getOrganizationCount method

    //-----Methods------
//displayOrganizationInfo()method -same meaning
    public void printDetails() {
        System.out.println(toString());

    }//end printDetails method

    public void addEmployee(String empName , int empId ,String dept ) {
                  System.out.println("****************************************");
        System.out.println("*Employee added successfully");
             System.out.println("****************************************");
        System.out.println(  "*the name of the employee is: "+ empName);
        System.out.println(  "*the ID of the employee is: "+  empId);
         System.out.println( "*the department of the employee is: "+  dept);
              System.out.println("****************************************\n");
    }//end addEmployee method

    public void removeEmployee(ArrayList<Employee>employeesList , String nameToRemove) {
        boolean isRemove = false ;
       
        for(int i = 0 ; i<employeesList.size() ; i++){
            if ((employeesList.get(i).getName()).equals(nameToRemove) && !isRemove ){
            employeesList.remove(i);
            isRemove = true ;
                System.out.println("employee"+ nameToRemove + "is removed");
            }
            if(!isRemove){
             System.out.println("there is no employee with" + nameToRemove + "name" );
        }}
        
    }//end removeEmployee method

    @Override
    public String toString() {
        return "Organization Name: " + getOrganizationName() + "\nLocation: " + getLocation() + "\nID: " + getOrganizationID();
    }//end override toSring
}//end Organization class
