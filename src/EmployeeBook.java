public class EmployeeBook {
    private final Employee[] employeeBook = new Employee[10];

    public void printEmployeesList() {
        for (Employee worker : employeeBook) {
            if (worker != null) {
                System.out.println(worker);
            }
        }
    }

    public void calculateAverageSalary() {
        int sum = 0;
        int count = 0;
        for (Employee worker : employeeBook) {
            if (worker == null) {
                break;
            } else {
                sum += worker.getSalary();
                count++;
            }
        }
        if (count != 0) {
            System.out.println(sum / count);
        } else {
            System.out.println("Lack of data");
        }
    }

    public void calculateTaxes(String tax) {
        float result = 0;
        switch (tax) {
            case "PROPORTIONAL":
                for (Employee worker : employeeBook) {
                    if (worker != null) {
                        result = (float) (worker.getSalary() * 0.13);
                        System.out.println(result);
                    }
                }
                break;
            case "PROGRESSIVE":
                for (Employee worker : employeeBook) {
                    if (worker != null) {
                        if (worker.getSalary() > 0 && worker.getSalary() <= 150) {
                            result = (float) (worker.getSalary() * 0.13);
                        } else if (worker.getSalary() > 150 && worker.getSalary() <= 350) {
                            result = (float) (worker.getSalary() * 0.17);
                        } else if (worker.getSalary() > 350) {
                            result = (float) (worker.getSalary() * 0.21);
                        }
                        System.out.println(result);
                    }
                }
                break;
            default:
                System.out.println("Data entry error");
                break;
        }
    }

    public void indexSalary(int department, int index) {
        for (Employee worker : employeeBook) {
            if (worker == null || worker.getDepartment() != department) {
                continue;
            }
            worker.setSalary((int) (worker.getSalary() * (1 + ((float) index / 100))));
        }
    }

    public void findBySalary(int department, int salary) {
        for (Employee worker : employeeBook) {
            if (worker == null || worker.getDepartment() != department || worker.getSalary() < salary) {
                continue;
            }
            worker.printShortInfo();
            System.out.println(" " + worker.getId());
            break;
        }
    }

    public void findByWage(int wage, int employeeNumber) {
        int i = 0;
        int count = 0;
        while (i < employeeBook.length) {
            if (employeeBook[i] == null) {
                i++;
                continue;
            }
            if (employeeBook[i].getSalary() < wage) {
                System.out.println(employeeBook[i].toString());
                count++;
            }
            if (count == employeeNumber) {
                break;
            }
            i++;
        }
        if (count < employeeNumber) {
            System.out.println("There are not enough employees matching the parameters");
        }
    }

    public boolean findByEquals(Employee employee) {
        for (Employee worker : employeeBook) {
            if (worker == null) {
                continue;
            }
            if (employee.equals(worker)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(Employee employee) {
        if (employee == null) {
            return false;
        }
        for (int i = 0; i < employeeBook.length; i++) {
            if (employeeBook[i] == null) {
                employeeBook[i] = employee;
                return true;
            }
        }
        return false;
    }

    public Employee findById(int id) {
        for (Employee worker : employeeBook) {
            if (worker == null) {
                continue;
            }
            if (worker.getId() == id) {
                return worker;
            }
        }
        System.out.println("The employee was not found");
        return null;
    }
}