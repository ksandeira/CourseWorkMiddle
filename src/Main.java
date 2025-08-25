public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[10];
        employees[0] = new Employee("Журавлев Игорь Александрович", 1, 42000);
        employees[1] = new Employee("Боброва Евгения Викторовна", 2, 43500);
        employees[2] = new Employee("Мыслин Ярослав Владимирович", 3, 40000);
        employees[3] = new Employee("Гордеева Марина Петровна", 4, 39000);
        employees[4] = new Employee("Афонин Сергей Валерьевич", 5, 65000);
        employees[5] = new Employee("Морозова Татьяна Игоревна", 1, 62000);
        employees[6] = new Employee("Козырева Ирина Васильевна", 2, 59000);
        employees[7] = new Employee("Дуброва Елена Вячеславовна", 3, 55000);
        employees[8] = new Employee("Рыкова Мария Витальевна", 4, 53000);
        employees[9] = new Employee("Ислентьева Дарья Вадимовна", 5, 57000);

        EmployeeService service = new EmployeeService(employees);

        System.out.println("Все сотрудники:");
        service.printAllEmployees();

        System.out.println("Сумма затрат на ЗП в рублях: " + service.calculateTotalSalary());

        System.out.println("Сотрудник с минимальной ЗП в рублях: " + service.findEmployeeWithMinSalary());

        System.out.println("Сотрудник с максимальной ЗП в рублях: " + service.findEmployeeWithMaxSalary());

        System.out.println("Средняя ЗП в рублях: " + service.calculateAverageSalary());

        System.out.println("ФИО всех сотрудников:");
        service.printAllEmployeesNames();

        System.out.println("Индексация зарплат всех сотрудников на 10%");
        EmployeeService.indexAllSalaries(employees, 10);
        service.printAllEmployees();

        for (int department = 1; department <= 5; department++) {
            System.out.println("Отдел: " + department);
            Employee minEmployee = EmployeeService.findEmployeeWithMinSalaryInDepartment(employees, department);
            Employee maxEmployee = EmployeeService.findEmployeeWithMaxSalaryInDepartment(employees, department);
            int totalSalary = EmployeeService.calculateTotalSalaryInDepartment(employees, department);
            double averageSalary = EmployeeService.calculateAverageSalaryInDepartment(employees, department);

            System.out.println("Минимальная ЗП: " + (minEmployee != null ? minEmployee : "нет сотрудников"));
            System.out.println("Максимальная ЗП: " + (maxEmployee != null ? maxEmployee : "нет сотрудников"));
            System.out.println("Сумма затрат на ЗП: " + totalSalary + " руб.");
            System.out.println("Средняя ЗП: " + averageSalary + " руб.");
        }

        EmployeeService.employeesWithSalaryLow(employees, 60000);
        EmployeeService.employeesWithSalaryHigh(employees, 60000);

        System.out.println("Итоговая сумма затрат на ЗП: " + service.calculateTotalSalary() + " руб.");
        System.out.println("Итоговая средняя ЗП: " + service.calculateAverageSalary() + " руб.");
    }
}
