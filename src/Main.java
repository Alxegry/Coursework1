public class Main {
    public static void main(String[] args) {
        Employee worker1 = new Employee("Name1", 1, 50);
        Employee worker2 = new Employee("Name2", 2, 100);
        Employee worker3 = new Employee("Name3", 3, 150);
        Employee worker4 = new Employee("Name4", 4, 200);
        Employee worker5 = new Employee("Name5", 5, 250);
        Employee worker6 = new Employee("Name6", 1, 300);
        Employee worker7 = new Employee("Name7", 2, 350);
        Employee worker8 = new Employee("Name8", 3, 400);
        Employee worker9 = new Employee("Name9", 4, 450);
        Employee worker10 = new Employee("Name10", 5, 150);
        Employee worker11 = new Employee("Name11", 1, 150);
        EmployeeBook employeeBook = new EmployeeBook();
        System.out.println(worker6.getName());
        worker2.setDepartment(4);
        System.out.println(employeeBook.addEmployee(worker1));
        employeeBook.addEmployee(worker2);
        employeeBook.addEmployee(worker3);
        employeeBook.addEmployee(worker4);
        employeeBook.addEmployee(worker5);
        employeeBook.addEmployee(null);
        employeeBook.addEmployee(worker7);
        employeeBook.addEmployee(worker8);
        employeeBook.addEmployee(worker9);
        employeeBook.addEmployee(worker10);
        employeeBook.addEmployee(worker11);
        employeeBook.printEmployeesList();
        employeeBook.calculateAverageSalary();
        employeeBook.calculateTaxes("PROPORTIONAL");
        employeeBook.calculateTaxes("PROGRESSIVE");
        employeeBook.indexSalary(1, 20);
        employeeBook.printEmployeesList();
        employeeBook.findBySalary(5, 100);
        employeeBook.findByWage(250, 5);
        System.out.println(employeeBook.findByEquals(worker2));
        System.out.println(employeeBook.findById(3));
    }
}