import java.util.*;
import java.util.stream.Collectors;


public class test {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("张三", 18, 91, "北京"),
                new Student("李四", 20, 76, "上海"),
                new Student("王五", 19, 88, "北京"),
                new Student("赵六", 22, 63, "广州"),
                new Student("钱七", 21, 95, "上海"),
                new Student("孙八", 18, 76, "北京")
        );

        // 1. 查出所有分数 >= 80 的学生，返回 List<StreamExamples.Student>
        List<String> result = students.stream()
                .filter(student -> student.getScore() >= 80)
                .map(Student::getName)
                .collect(Collectors.toList());
        result.forEach(System.out::println);


        // 2. 查出所有学生姓名，返回 List<String>
        List<String> names = students.stream()
                .map(Student::getName)
                .collect(Collectors.toList());
        System.out.println( names);

        // 3. 查出所有来自北京的学生姓名，返回 List<String>
        List<String> beijingNames = students.stream()
                .filter(student -> "北京".equals(student.getCity()))
                .map(Student::getName)
                .collect(Collectors.toList());


        // 4. 查出所有城市，并去重，返回 List<String>
        List<String> cities = students.stream()
                .map(Student::getCity)
                .distinct()
                .collect(Collectors.toList());

        // 5. 按分数从高到低排序所有学生，返回 List<Student>
        List<String> sortedStudents = students.stream()
                .sorted(Comparator.comparingInt(Student::getScore).reversed())
                .map(student -> student.getName()+":"+student.getScore())
                .collect(Collectors.toList());
        System.out.println(sortedStudents);

        // 6. 找出分数最高的学生，返回 Optional<Student>
        Optional<String> topStudent = students.stream()
                .max(Comparator.comparingInt(Student::getScore))
                .map(Student::getName);
        System.out.println(topStudent.orElse("无"));
        // 7. 统计分数 >= 90 的学生人数，返回 long
        Long count = students.stream()
                .filter(student -> student.getScore() >= 90)
                .count();
        System.out.println( count);

        // 8. 计算所有学生的平均分，返回 double

        // 9. 判断是否所有学生都成年，也就是年龄 >= 18，返回 boolean
        boolean ifAllAdult = students.stream()
                .allMatch(student -> student.getAge()>=18);
        System.out.println(ifAllAdult);

        // 10. 按城市分组，返回 Map<String, List<Student>>
    }

    }

    class Student {
        private final String name;
        private final int age;
        private final int score;
        private final String city;

        Student(String name, int age, int score, String city) {
            this.name = name;
            this.age = age;
            this.score = score;
            this.city = city;
        }

        String getName() {
            return name;
        }

        int getAge() {
            return age;
        }

        int getScore() {
            return score;
        }

        String getCity() {
            return city;
        }
}
