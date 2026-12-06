//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner input = new Scanner(System.in);

    Account acc1 = new Account("12000001", "abdulwahah", 100000);
    Account acc2 = new Account("12000002", "fahad", 765990);
    Account acc3 = new Account("12000003", "rawaaf", 4000);
    Account acc4 = new Account("12000003", "jone");

    System.out.println();
    System.out.println("-------------Accounts Details------------");
    System.out.println();

    System.out.println(acc1);
    System.out.println(acc2);
    System.out.println(acc3);
    System.out.println(acc4);

    System.out.println();
    System.out.println("---------------------------------");
    System.out.println();

    acc1.transferTo(acc4, 100);
    acc2.debit(50000);
    acc4.credit(5000);
    acc3.debit(-300);

    System.out.println(acc1);
    System.out.println(acc2);
    System.out.println(acc3);
    System.out.println(acc4);

    System.out.println();
    System.out.println("==================================================");
    System.out.println();


    Employee emp1 = new Employee("100001", "abdulwahab", 5468);
    Employee emp2 = new Employee("100002", "khalid", 8970);
    Employee emp3 = new Employee("100003", "yasser", 1234);
    Employee emp4 = new Employee("100004", "nasser", 1287);

    System.out.println();
    System.out.println("-------------Employee Details------------");
    System.out.println();

    System.out.println(emp1);
    System.out.println(emp2);
    System.out.println(emp3);
    System.out.println(emp4);

    System.out.println();
    System.out.println("---------------------------------");
    System.out.println();

    emp1.AnnualSalary();
    emp2.AnnualSalary();
    emp3.AnnualSalary();

    emp1.raisedSalary(-50);
    emp2.raisedSalary(400);
    emp3.raisedSalary(1000);

    System.out.println(emp1);
    System.out.println(emp2);
    System.out.println(emp3);
    System.out.println(emp4);


}




