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
public class Person {
//------Attributes-----
    protected int id;
    protected String name;
     private static int personCount = 0;
//-----constructors------

    public Person() {
personCount++;
    }//end defult constructor

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
        personCount++;
    }//end constructor with arguments
    //-----Getters & Setters------

    public int getId() {
        return id;
    }//end getId

    public void setId(int id) {
       this.id= id ;
    }//end setId

    public String getName() {
       
        return name;
    }//end getName

    public void setName(String name) {
        for(int i = 0 ; i<name.length() ; i++){
        char letter = name.charAt(i);
        if (Character.isLetter(letter)){
        }
        else  {
               System.out.println("name can not contaib number"); 
                }
       }
        this.name = name;        
    }//end setName
    public static int getPersonCount() {
        return personCount;
    }//end getPersonCount
    
    //-----Methods------

    public void printDetails() {
        System.out.println(toString());
    }//end printDetails method

    @Override
    public String toString() {
        return "ID: " + getId() + "\nName: " + getName();
    }//end Override toString
}//end Person superclass

