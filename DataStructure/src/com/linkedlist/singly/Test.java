package com.linkedlist.singly;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Employee {
    int id;
    String name;
    int age;
    String gender;
    String department;
    int yearOfJoining;
    double salary;

    public Employee(int id, String name, int age, String gender, String department, int yearOfJoining, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.department = department;
        this.yearOfJoining = yearOfJoining;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getYearOfJoining() {
        return yearOfJoining;
    }

    public void setYearOfJoining(int yearOfJoining) {
        this.yearOfJoining = yearOfJoining;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", department='" + department + '\'' +
                ", yearOfJoining=" + yearOfJoining +
                ", salary=" + salary +
                '}';
    }
}

public class Test {

    public static List<Employee> employees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(111, "Jiya Brein", 32, "Female", "HR", 2011, 25000.0));
        employees.add(new Employee(122, "Paul Niksui", 25, "Male", "Sales And Marketing", 2015, 13500.0));
        employees.add(new Employee(133, "Martin Theron", 29, "Male", "Infrastructure", 2012, 18000.0));
        employees.add(new Employee(144, "Murali Gowda", 28, "Male", "Product Development", 2014, 32500.0));
        employees.add(new Employee(155, "Nima Roy", 27, "Female", "HR", 2013, 22700.0));
        employees.add(new Employee(166, "Iqbal Hussain", 43, "Male", "Security And Transport", 2016, 10500.0));
        employees.add(new Employee(177, "Manu Sharma", 35, "Male", "Account And Finance", 2010, 27000.0));
        employees.add(new Employee(188, "Wang Liu", 31, "Male", "Product Development", 2015, 34500.0));
        employees.add(new Employee(199, "Amelia Zoe", 24, "Female", "Sales And Marketing", 2016, 11500.0));
        employees.add(new Employee(200, "Jaden Dough", 38, "Male", "Security And Transport", 2015, 11000.5));
        employees.add(new Employee(211, "Jasna Kaur", 27, "Female", "Infrastructure", 2014, 15700.0));
        employees.add(new Employee(222, "Nitin Joshi", 25, "Male", "Product Development", 2016, 28200.0));
        employees.add(new Employee(233, "Jyothi Reddy", 27, "Female", "Account And Finance", 2013, 21300.0));
        employees.add(new Employee(244, "Nicolus Den", 24, "Male", "Sales And Marketing", 2017, 10700.5));
        employees.add(new Employee(255, "Ali Baig", 23, "Male", "Infrastructure", 2018, 12700.0));
        employees.add(new Employee(266, "Sanvi Pandey", 26, "Female", "Product Development", 2015, 28900.0));
        employees.add(new Employee(277, "Anuj Chettiar", 31, "Male", "Product Development", 2012, 35700.0));
        return employees;
    }

    public static void main(String[] args) {

        //How many male and female employees are there in the organization?
        //Map<String, Long> countGender = employees().stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        //System.out.println(countGender);


        // Print the name of all departments in the organization?
        //employees().stream().map(Employee::getDepartment).distinct().collect(Collectors.toList()).forEach(System.out::println);

        //What is the average age of male and female employees?
        //Map<String, Double> averageAge = employees().stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingInt(Employee::getAge)));
        //System.out.println(averageAge);

        //Get the details of highest paid employee in the organization?
        //Optional<Employee> highestPaid = employees().stream().collect(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)));
        //System.out.println(highestPaid.get().name);

        //Get the names of all employees who have joined after 2015?
        //employees().stream().filter(e -> e.yearOfJoining > 2015).map(Employee::getName).forEach(System.out::println);

        //Count the number of employees in each department?

        //Map<String, Long> employeeCountByDepartment = employees().stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        //Set<Map.Entry<String, Long>> employeeSet = employeeCountByDepartment.entrySet();
        //for (Map.Entry entry : employeeSet) {
        //   System.out.println(entry.getKey() + "::::" + entry.getValue());
        //}

        //What is the average salary of each department?
        // Map<String, Double> avgSalaryOfDepartments = employees().stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        //for (Map.Entry entry : avgSalaryOfDepartments.entrySet()) {
        //  System.out.println(entry.getKey() + "::::" + entry.getValue());
        //}

        //Get the details of youngest male employee in the product development department?
        //Optional<Employee> youngestMale = employees().stream().filter(employee -> employee.getGender() == "Male" && employee.getDepartment() == "Product Development").min(Comparator.comparing(Employee::getAge));
        //System.out.println(youngestMale.get());

        //Who has the most working experience in the organization?
        //Optional<Employee> max = employees().stream().sorted(Comparator.comparing(Employee::getYearOfJoining)).findFirst();
        //System.out.println(max.get());

        //How many male and female employees are there in the sales and marketing team?
        //Map<String, Long> marketing = employees().stream().filter(employee -> employee.getDepartment() == "Sales And Marketing").collect(Collectors.groupingBy(Employee::getGender, Collectors.counting()));
        //System.out.println(marketing);

        //What is the average salary of male and female employees?
        //Map<String, Double> salaryAvg = employees().stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingDouble(Employee::getSalary)));
        //System.out.println(salaryAvg);

        //List down the names of all employees in each department?
        //Map<String, List<Employee>> deptEmp = employees().stream().collect(Collectors.groupingBy(Employee::getDepartment));
        //for (Map.Entry entry:deptEmp.entrySet()){
        //  System.out.println(entry.getKey()+"   "+entry.getValue());
        //}

        //What is the average salary and total salary of the whole organization?
        //DoubleSummaryStatistics collect = employees().stream().collect(Collectors.summarizingDouble(Employee::getSalary));
        //System.out.println(collect);

        //Separate the employees who are younger or equal to 25 years from those employees who are older than 25 years.
        //employees().stream().filter(employee -> employee.getAge()==25).forEach(System.out::println);
        //Map<Boolean, List<Employee>> collect = employees().stream().collect(Collectors.partitioningBy(employee -> employee.getAge() > 25));
        //Set<Map.Entry<Boolean, List<Employee>>> entries = collect.entrySet();
        //for (Map.Entry entry:entries){
        //    System.out.println();
        //}

        //Who is the oldest employee in the organization? What is his age and which department he belongs to?

        // Optional<Employee> max = employees().stream().max(Comparator.comparingInt(Employee::getAge));
        //System.out.println(max.get());

        /*List<String> names = new ArrayList<>();
        names.add("David");
        names.add("Johnson");
        names.add("Samontika");
        names.add("Brijesh");
        names.add("John");*/

        //names.stream().filter((String name)->name.length()>5).skip(1).forEach(System.out::println);
        //names.parallelStream().filter((String name)->name.length()>5).skip(2).forEach(System.out::println);

       List<String> names = new ArrayList<>();
        names.add("David");
        names.add("Johnson");
        names.add("Samontika");
        names.add("Brijesh");
        names.add("John");
        long count = names.stream().filter((String name) -> name.length() > 5).count();
        System.out.println(count);

        //names.stream().sorted((a,b)->a.length()-b.length()).forEach(System.out::println);

        //int reduce = Arrays.stream(new int[]{1, 2, 3, 4, 5}).reduce(1, (a, b) -> a * b);
        //System.out.println(reduce);

        //int asInt = Arrays.stream(new int[]{1, 2, 3, 4, 5}).max().getAsInt();
        //System.out.println(asInt);


    }
}