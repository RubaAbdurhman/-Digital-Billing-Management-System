/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cp115programing;

/**
 *
 * @author nawra
 */
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // create ArrayList fo employees and customers
        ArrayList<Employee> employeesList = new ArrayList<>();
        ArrayList<Customer> customersList = new ArrayList<>();
        Organization org = null;
        System.out.println("-----------------------------------");
        System.out.println("Welcome to the Management System");
        System.out.println("-----------------------------------");
        // organization menu
        while (true) {
            mainMenu();//print organization menu
            // check letter or digit
            if (!input.hasNextInt()) {
                System.out.println("invalid choice must be (1,2,3)");
                input.nextLine();
            }//end if statement the input is not int

            int mainChoice = input.nextInt();
            input.nextLine(); // clear memory
            System.out.println("-----------------------------------");
            if (mainChoice == 1) {
                // create organization
                org = createOrganization(input);//inoke method tho create organization object

                System.out.println("-----------------------------------");
                System.out.println("Organization Created Successfully");
                System.out.println("-----------------------------------\n");
                // organization details menu
                boolean organizationDetailsMenu = true;
                while (organizationDetailsMenu) {
                    subMenu(org); // method to print sub menu
                    // check if the input digit or not 
                    if (!input.hasNextInt()) {
                        System.out.println("️Invalid input enter choose from 1 to 6: ");
                        input.next();
                    }//end if statement the input is not int
                    int subChoice = input.nextInt();
                    input.nextLine(); // clear memory

                    if (subChoice == 1) {
                        createEmployee(input, employeesList, org);//invoke method to creat employee object and add it to the arraylist

                    }//end if statement to add employee
                    else if (subChoice == 2) {
                        Customer cust = createCustomer(input, customersList, org);////invoke method to creat customer object and add it to the arraylist
                        System.out.println("-----------------------------------");
                        System.out.println("Customer added successfully");
                        System.out.println("-----------------------------------\n\n");
                        // choose service 
                        double totalAmount = 0;
                        boolean choosingServices = true;

                        while (choosingServices) {
                            System.out.println("-----------------------------------\nAvailable Services: \n-----------------------------------");
                            System.out.println("1. Water Desalination (Price: 1000)");
                            System.out.println("2. Sewage (Price: 2000)");
                            System.out.println("3. Done (Finish and Generate Invoice)");
                            System.out.print("Choose a service: ");

                            while (!input.hasNextInt()) {
                                System.out.println(" Invalid input enter service number (1, 2, or 3): ");
                                input.next();
                            }
                            int serviceChoice = input.nextInt();

                            if (serviceChoice == 1 || serviceChoice == 2) {
                                Service selectedService = Service.chooseService(serviceChoice);
                                if (selectedService != null) {
                                    totalAmount += selectedService.getPrice();
                                    System.out.println("-----------------------------------");
                                    System.out.println(">> Added: " + selectedService.getServiceName() + " to the invoice ");
                                }//end condition add service

                            }//end condition choose condition 
                            else if (serviceChoice == 3) {
                                choosingServices = false;
                            }//end condition choice exit service
                            else {
                                System.out.println("Invalid service choice!");
                            }//end condition invalid choice
                        }// end menu choose service

                        // generate invoice
                        if (totalAmount > 0) {
                            Invoice invoice = new Invoice(totalAmount, "paid");
                            cust.setInvoice(invoice);
                            //invoice choice loop
                            boolean inInvoiceMenu = true;
                            while (inInvoiceMenu) {
                                InvoiceMenu();
                                while (!input.hasNextInt()) {
                                    System.out.println("Invalid Input! Enter option (1, 2, or 3): ");
                                    input.next();
                                }//end if statement invalid input
                                int invOp = input.nextInt();

                                if (invOp == 1) {
                                    if (cust.getInvoice() != null) {
                                        input.nextLine();
                                        boolean payingAnswer = true;
                                        while (payingAnswer) {
                                            System.out.println("---------------------------------");
                                            System.out.println("Are you sure you want to pay ?");
                                            System.out.println("---------------------------------");
                                            String answer = input.nextLine().trim();
                                            if (answer.equalsIgnoreCase("yes")) {
                                                System.out.println(cust.getInvoice().displayInvoice());
                                                payingAnswer = false;
                                            }//end condition answer yes 
                                            else if (answer.equalsIgnoreCase("no")) {
                                                System.out.println("\n!!you cannot create invoice without paying!!");
                                            }//end condition answer no
                                        }//end loop payiing
                                    } // end there is invoice condition
                                    else {
                                        System.out.println("No invoice found.");
                                    }// end there is NO invoice condition

                                }// end choice 1 condition
                                else if (invOp == 2) {
                                    System.out.println("\n-----------------------------------");
                                    System.out.println("Exiting Invoice Menu");
                                    System.out.println("-----------------------------------");

                                    inInvoiceMenu = false;
                                } else {
                                    System.out.println("Invalid option please enter 1, 2,3");
                                }
                            }//end invoice choice loop 
                        } else {
                            System.out.println("No services selected. No invoice generated.");
                        }

                    } else if (subChoice == 3) {
                        viewEmployee(employeesList);
                    }// veiw alll employees choise
                    else if (subChoice == 4) {
                        viewCustomers(customersList);
                    }// veiw alll customers choise
                    else if (subChoice == 5) {
                        System.out.println("Enter employee name to remove");
                        String x = input.next();
                        org.removeEmployee(employeesList, x);
                    } else if (subChoice == 6) {

                        organizationDetailsMenu = false;

                    }// end sub menu
                    else {
                        System.out.println("Invalid choice choose from 1 to 6");
                    }// Inalid choice
                }// end sub menu

            }// end main choice create organization
            else if (mainChoice == 2) {

                veiwOrganization(org);// view organization details
            } //end condition view organization choice
            else if (mainChoice != 1 && mainChoice != 2 && mainChoice != 3) {
                System.out.println("️ Invalid choice enter your choice again (1, 2,3): ");
            }//end condition invalid choice
            else if (mainChoice == 3) {
                System.out.println("Exiting System... Goodbye!");
                break;
            }//end condition exit choice
        }//end loop the program
    }//end main method

    public static void mainMenu() {
        System.out.println("\nMain menu : ");
        System.out.println("1.Create Organization");
        System.out.println("2.View Organization Information");
        System.out.println("3.Exit");
        System.out.println("Enter your choice:");

    }//end main menu

    public static void InvoiceMenu() {
        System.out.println("\n-----------------------------------");
        System.out.println("        Invoice Options         ");
        System.out.println("-----------------------------------");

        System.out.println("1. Print/View Invoice");
        System.out.println("2. Skip (Exit Invoice Menu)");
        System.out.print("Enter option: ");
    }//end InvoiceMenu

    public static void subMenu(Organization org) {
        System.out.println("\n-----------------------------------");

        System.out.println("   welcome to " + org.getOrganizationName() + " organization ");
        System.out.println("-----------------------------------");

        System.out.println("1.Add Employee");
        System.out.println("2.Add Customer");
        System.out.println("3.View All Employees");
        System.out.println("4.View All Customers");
        System.out.println("5.remove employee");
        System.out.println("6.Back to Main Menu");
        System.out.print("Enter your choice: ");

    }//end subMenu

    public static void checkOrganizationIDcondition(String orgID, Scanner input) {
        while (!orgID.startsWith("ORG") || orgID.length() != 8) {
            System.out.println("Organization ID must be 8 digits and start with \"ORG\"");
            orgID = input.nextLine();
        }
    }//end method check Organization ID condition

    public static Organization createOrganization(Scanner input) {
        System.out.print("Enter Organization Name: ");
        String orgName = input.nextLine();
        System.out.print("Enter Location: ");
        String location = input.nextLine();
        System.out.print("Enter Organization ID (Must be 8 digits & start with ORG): ");
        String orgID = input.nextLine();

        while (!orgID.startsWith("ORG") || orgID.length() != 8) {
            System.out.println("Organization ID must be 8 digits and start with \"ORG\"");
            orgID = input.nextLine();
        }
        return new Organization(orgName, location, orgID);
    } //end method create organization 

    public static void createEmployee(Scanner input, ArrayList<Employee> employeesList, Organization org) {
        System.out.println("-----------------------------------\nAdding Employee: \n-----------------------------------");
        System.out.print("Enter Employee Name: ");
        String empName = input.nextLine();

        System.out.print("Enter Employee ID (9 digits): ");
        int empId = checkIDCondition(input);// invoke method to check id condition
        System.out.print("Enter Department: ");
        String dept = input.nextLine();

        Employee emp = new Employee(empId, empName, dept);
        employeesList.add(emp);
        org.addEmployee(empName, empId, dept);

    }//end method to create employee object and add it to arraylist

    public static Customer createCustomer(Scanner input, ArrayList<Customer> customersList, Organization org) {
        System.out.println("-----------------------------------\nAdding Customer: \n-----------------------------------");
        System.out.print("Enter Customer ID (9 digits): ");

        int custId = checkIDCondition(input);// invoke method to check id condition

        System.out.print("Enter Customer Name: ");
        String custName = input.nextLine();
        System.out.print("Enter Address: ");
        String address = input.nextLine();

        Customer cust = new Customer(custId, custName, address);
        customersList.add(cust);
        return cust;
    }//end method to create customer object and add it to arraylist

    public static int checkIDCondition(Scanner input) {
        // check before reading 
        while (!input.hasNextInt()) {
            System.out.println("invalid please enter 9 digit ");
            input.nextLine();
        }
        int id = input.nextInt();
        input.nextLine();

        while (String.valueOf(id).length() != 9) {
            System.out.println("invalid please enter 9 digit ");

            while (!input.hasNextInt()) {
                System.out.println("invalid please enter 9 digit ");
                input.nextLine();
            }//check if the id is digits after checking length
            id = input.nextInt();
            input.nextLine();
        }// check if the id 9 digit

        return id;
    }// end checkIDCondition method

    public static void viewEmployee(ArrayList<Employee> employeesList) {
        System.out.println("\n-----------------------------------");

        System.out.println("\n  Employees List (Total: " + Employee.getEmployeeCount() + ") ---");
        System.out.println("-----------------------------------");

        if (employeesList.isEmpty()) {
            System.out.println("No employees in this organization yet.");
        }//end condition there is NO employee
        else {
            for (int i = 0; i < employeesList.size(); i++) {
                Employee e = employeesList.get(i);
                e.printDetails();
                System.out.println("");
            }//end for loop to print customers details

        }//end condition there is employee
    } //END VIEW EMPLOYEE METHOD

    public static void viewCustomers(ArrayList<Customer> customersList) {
        System.out.println("\n-----------------------------------");

        System.out.println("\n   Customers List (Total: " + Customer.getCustomerCount() + ") ---");
        System.out.println("-----------------------------------");

        if (customersList.isEmpty()) {
            System.out.println("No customers registered yet.");
        }//end condition there is NO customer
        else {
            for (int i = 0; i < customersList.size(); i++) {
                Customer c = customersList.get(i);
                c.printDetails();
                System.out.println("");

            }//end for loop to print customers details
        }//end condition there is customer
    }//END VIEW CUSTOMER METHOD

    public static void veiwOrganization(Organization org) {
        if (org == null) {
            System.out.println("\n No organization created yet please create one first");
        }//end condition there is NO organization
        else {
            System.out.println("\n-----------------------------------");

            System.out.println("   Organization Details ");
            System.out.println("-----------------------------------");

            org.printDetails();
        }//end condition there is organization
    }//end method veiwOrganization
}//end main class 
