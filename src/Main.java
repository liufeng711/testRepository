import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("张三", 18, 91, "北京"),
                new Student("李四", 20, 76, "上海"),
                new Student("王五", 19, 88, "北京"),
                new Student("赵六", 22, 63, "广州"),
                new Student("钱七", 21, 95, "上海")
        );

        example01CreateOptional();
        example02FindStudent(students);
        example03IfPresent(students);
        example04OrElse(students);
        example05OrElseGet(students);
        example06OrElseThrow(students);
        example07Map(students);
        example08Filter(students);
        example09AvoidNullPointer();
        example10CommonMistake(students);
    }

    private static void example01CreateOptional() {
        title("1. 创建 Optional");

        // Optional 表示：一个值可能存在，也可能不存在。
        // Optional.of(value)：value 不能是 null，否则会直接报 NullPointerException。
        Optional<String> name1 = Optional.of("张三");
        System.out.println("of 创建：" + name1);

        // Optional.ofNullable(value)：value 可以是 null。
        // 如果 value 是 null，会得到 Optional.empty。
        String nullableName = null;
        Optional<String> name2 = Optional.ofNullable(nullableName);
        System.out.println("ofNullable 创建：" + name2);

        // Optional.empty()：明确创建一个空的 Optional。
        Optional<String> name3 = Optional.empty();
        System.out.println("empty 创建：" + name3);
    }

    private static void example02FindStudent(List<Student> students) {
        title("2. 用 Optional 表示查询结果");

        // findFirst 返回 Optional<Student>。
        // 因为查询结果可能找得到，也可能找不到。
        Optional<Student> student = findStudentByName(students, "王五");
        System.out.println("查询王五：" + student);

        Optional<Student> notFound = findStudentByName(students, "不存在的人");
        System.out.println("查询不存在的人：" + notFound);
    }

    private static void example03IfPresent(List<Student> students) {
        title("3. ifPresent：有值才执行");

        Optional<Student> student = findStudentByName(students, "张三");

        // ifPresent 的意思是：如果 Optional 里面有值，就执行括号里的 Lambda。
        student.ifPresent(value -> System.out.println("找到了学生：" + value));

        Optional<Student> notFound = findStudentByName(students, "不存在的人");

        // 这里不会打印，因为 Optional 是空的。
        notFound.ifPresent(value -> System.out.println("这行不会执行：" + value));
    }

    private static void example04OrElse(List<Student> students) {
        title("4. orElse：没有值时给默认值");

        Student defaultStudent = new Student("默认学生", 0, 0, "未知");

        Student student1 = findStudentByName(students, "李四")
                .orElse(defaultStudent);
        System.out.println("找到李四：" + student1);

        Student student2 = findStudentByName(students, "不存在的人")
                .orElse(defaultStudent);
        System.out.println("找不到时返回默认学生：" + student2);
    }

    private static void example05OrElseGet(List<Student> students) {
        title("5. orElseGet：没有值时再创建默认值");

        // orElseGet 和 orElse 都能提供默认值。
        // 区别：orElseGet 只有在 Optional 为空时，才会执行 Lambda 创建默认值。
        Student student = findStudentByName(students, "不存在的人")
                .orElseGet(() -> new Student("临时创建的学生", 0, 0, "未知"));

        System.out.println(student);
    }

    private static void example06OrElseThrow(List<Student> students) {
        title("6. orElseThrow：没有值时抛异常");

        try {
            Student student = findStudentByName(students, "孙八")
                    .orElseThrow(() -> new IllegalArgumentException("学生不存在"));
            System.out.println(student);
        } catch (IllegalArgumentException e) {
            System.out.println("异常信息：" + e.getMessage());
        }
    }

    private static void example07Map(List<Student> students) {
        title("7. map：把 Optional 里面的值转换成另一个值");

        // map 可以在有值时转换数据。
        // Optional<Student> 可以转换成 Optional<String>。
        Optional<String> city = findStudentByName(students, "钱七")
                .map(Student::getCity);
        System.out.println("钱七所在城市：" + city.orElse("未知城市"));

        Optional<String> nameAndScore = findStudentByName(students, "张三")
                .map(student -> student.getName() + "：" + student.getScore() + "分");
        System.out.println("姓名和分数：" + nameAndScore.orElse("没有这个学生"));
    }

    private static void example08Filter(List<Student> students) {
        title("8. filter：对 Optional 里面的值继续判断");

        // filter 表示：如果有值，并且满足条件，就保留；否则变成 Optional.empty。
        String result1 = findStudentByName(students, "张三")
                .filter(student -> student.getScore() >= 90)
                .map(student -> student.getName() + " 是优秀学生")
                .orElse("不是优秀学生，或者学生不存在");
        System.out.println(result1);

        String result2 = findStudentByName(students, "李四")
                .filter(student -> student.getScore() >= 90)
                .map(student -> student.getName() + " 是优秀学生")
                .orElse("不是优秀学生，或者学生不存在");
        System.out.println(result2);
    }

    private static void example09AvoidNullPointer() {
        title("9. 用 Optional 避免空指针");

        Student student = null;

        // 传统写法需要手动判断 null。
        String city1;
        if (student == null) {
            city1 = "未知城市";
        } else {
            city1 = student.getCity();
        }
        System.out.println("传统 null 判断：" + city1);

        // Optional 写法把“可能为空”这件事放进链式调用里。
        String city2 = Optional.ofNullable(student)
                .map(Student::getCity)
                .orElse("未知城市");
        System.out.println("Optional 写法：" + city2);
    }

    private static void example10CommonMistake(List<Student> students) {
        title("10. 常见错误：不要直接 get");

        Optional<Student> student = findStudentByName(students, "不存在的人");

        // 不推荐这样写：
        // Student value = student.get();
        // 如果 Optional 是空的，get() 会直接报 NoSuchElementException。

        // 推荐使用 orElse、orElseGet、orElseThrow、ifPresent、map 等方法。
        Student safeStudent = student.orElse(new Student("安全默认值", 0, 0, "未知"));
        System.out.println("安全写法：" + safeStudent);
    }

    private static Optional<Student> findStudentByName(List<Student> students, String name) {
        return students.stream()
                .filter(student -> student.getName().equals(name))
                .findFirst();
    }

    private static void title(String text) {
        System.out.println();
        System.out.println("========== " + text + " ==========");
    }

    static class Student {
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

        @Override
        public String toString() {
            return "Student{" +
                    "name='" + name + '\'' +
                    ", age=" + age +
                    ", score=" + score +
                    ", city='" + city + '\'' +
                    '}';
        }
    }
}
