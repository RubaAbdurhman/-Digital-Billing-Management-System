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
public class Employee extends Person {

    //------Attributes-----
    private String department;
    private static int employeeCount = 0;
    //-----constructors------

    public Employee() {
        super();
        employeeCount++;
    }//end defult constructor

    public Employee(int id, String name, String department) {
        super(id, name);
        this.department = department;
        employeeCount++;
    }//end constructor with arguments

    //-----Getters & Setters------
    public String getDepartment() {
        return department;
    }//end getDepartment 

    public void setDepartment(String department) {
        this.department = department;
    }//end setDepartment 

    public static int getEmployeeCount() {
        return employeeCount;
    }//end getEmployeeCount 

    //-----Methods------
 

    @Override
    public String toString() {
        return super.toString() + "\nDepartment: " + getDepartment();
    }//end Override toString
}//end superclass Employee


