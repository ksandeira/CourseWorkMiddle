public class EmployeeService {
    private final Employee[] employees;

    public EmployeeService(Employee[] employees) {
        this.employees = employees;
    }

    public void printAllEmployees() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    public int calculateTotalSalary() {
        int total = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                total += employee.getSalary();
            }
        }
        return total;
    }

    public Employee findEmployeeWithMinSalary() {
        Employee minEmployee = null;
        for (Employee employee : employees) {
            if (employee != null) {
                if (minEmployee == null || employee.getSalary() < minEmployee.getSalary()) {
                    minEmployee = employee;
                }
            }
        }
        return minEmployee;
    }

    public Employee findEmployeeWithMaxSalary() {
        Employee maxEmployee = null;
        for (Employee employee : employees) {
            if (employee != null) {
                if (maxEmployee == null || employee.getSalary() > maxEmployee.getSalary()) {
                    maxEmployee = employee;
                }
            }
        }
        return maxEmployee;
    }

    public double calculateAverageSalary() {
        int total = calculateTotalSalary();
        int count = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                count++;
            }
        }
        return count > 0 ? (double) total / count : 0;
    }

    public void printAllEmployeesNames() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.getFullName());
            }
        }
    }

    public static void indexAllSalaries(Employee[] employees, double percentage) {
        for (Employee employee : employees) {
            if (employee != null) {
                int currentSalary = employee.getSalary();
                int newSalary = (int) (currentSalary * (1 + percentage / 100));
                employee.setSalary(newSalary);
            }
        }
    }

    public static Employee findEmployeeWithMinSalaryInDepartment(Employee[] employees, int department) {
        Employee minEmployee = null;
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == department) {
                if (minEmployee == null || employee.getSalary() < minEmployee.getSalary()) {
                    minEmployee = employee;
                }
            }
        }
        return minEmployee;
    }

    public static Employee findEmployeeWithMaxSalaryInDepartment(Employee[] employees, int department) {
        Employee maxEmployee = null;
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == department) {
                if (maxEmployee == null || employee.getSalary() > maxEmployee.getSalary()) {
                    maxEmployee = employee;
                }
            }
        }
        return maxEmployee;
    }

    public static int calculateTotalSalaryInDepartment(Employee[] employees, int department) {
        int total = 0;
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == department) {
                total += employee.getSalary();
            }
        }
        return total;
    }

    public static double calculateAverageSalaryInDepartment(Employee[] employees, int department) {
        int total = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == department) {
                total += employee.getSalary();
                count++;
            }
        }
        return count > 0 ? (double) total / count : 0;
    }

    public static void indexSalariesInDepartment(Employee[] employees, int department, double percentage) {
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == department) {
                int currentSalary = employee.getSalary();
                int newSalary = (int) (currentSalary * (1 + percentage / 100));
                employee.setSalary(newSalary);
            }
        }
    }

    public static void employeesInDepartment(Employee[] employees, int department) {
        for (Employee employee : employees) {
            if (employee != null && employee.getDepartment() == department) {
                System.out.println("ID: " + employee.getId() +
                        ", ФИО:" + employee.getFullName() +
                        ", ЗП:" + employee.getSalary());
            }
        }
    }

    public static void employeesWithSalaryLow(Employee[] employees, int salaryLow) {
        System.out.println("Сотрудники с ЗП меньше " + salaryLow + ":");
        for (Employee employee : employees) {
            if (employee != null && employee.getSalary() < salaryLow) {
                System.out.println("ID: " + employee.getId() +
                        ", ФИО:" + employee.getFullName() +
                        ", ЗП:" + employee.getSalary());
            }
        }
    }

    public static void employeesWithSalaryHigh(Employee[] employees, int salaryHigh) {
        System.out.println("Сотрудники с большей или равно ЗП " + salaryHigh + ":");
        for (Employee employee : employees) {
            if (employee != null && employee.getSalary() >= salaryHigh) {
                System.out.println("ID: " + employee.getId() +
                        ", ФИО:" + employee.getFullName() +
                        ", ЗП:" + employee.getSalary());
            }
        }
    }
}