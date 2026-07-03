package task3;

import com.github.javafaker.Faker;

import java.util.*;
import java.util.stream.Collectors;

public class Main3 {
    public static void main(String[] args) {

        List <Employee> employees = genericEmploysees(500);

        Map<String, List<Employee>> groupByPosition =
                employees.stream().collect(Collectors.groupingBy(Employee::getPosition));

        groupByPosition.forEach((s, employees1) -> {
            Employee y = employees1.stream().min(Comparator.comparing(Employee::getAge)).get();
            Employee b = employees1.stream().max(Comparator.comparing(Employee::getAge)).get();
            System.out.println("\nPozitsiya: " + s);
            System.out.println("Eng yosh: " + y);
            System.out.println("Eng katta: " + b);
        });

        System.out.println();
        System.out.println("Maoshlar:");


        Map<String, List<Employee>> groupingBySalary = employees.stream()
                .collect(Collectors.groupingBy(Employee::getPosition, Collectors.collectingAndThen(Collectors.toList(), list -> list.stream()
                                        .sorted(Comparator.comparing(Employee::getSalary).reversed())
                                        .collect(Collectors.toList()))));

        groupingBySalary.forEach((s, employees1) -> {
            System.out.println("\n Position: " + s);
            employees1.forEach(System.out::println);
        });



        System.out.println("\n 40 yoshdan kattalar \n");
        List<Employee> e = employees.stream()
                .filter(employee -> employee.getAge() >= 40)
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(3)
                .collect(Collectors.toList());
        e.forEach(System.out::println);
    }



    public  static  List<Employee> genericEmploysees(int n){

        Faker faker = new Faker();

        Random random = new Random();

        List<Employee> list = new ArrayList<>();

        String[] genders = {"Ayol" , "Erkak"};

        for (int i = 0; i < n; i++) {
            Employee employee = new Employee();
            employee.setId(UUID.randomUUID().toString());
            employee.setFullName(faker.name().fullName());
            employee.setPosition(faker.job().position());
            employee.setSalary(random.nextDouble(1000,5000));
            employee.setAge(random.nextInt(18,50));
            employee.setGender(genders[random.nextInt(genders.length)]);

            list.add(employee);
        }
        return list;
    }
}
