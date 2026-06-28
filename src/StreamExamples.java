import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamExamples {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("张三", 18, 91, "北京"),
                new Student("李四", 20, 76, "上海"),
                new Student("王五", 19, 88, "北京"),
                new Student("赵六", 22, 63, "广州"),
                new Student("钱七", 21, 95, "上海"),
                new Student("孙八", 18, 76, "北京")
        );

        filterExample(students);
        mapExample(students);
        sortedExample(students);
        distinctExample(students);
        limitAndSkipExample(students);
        collectExample(students);
        countAndMatchExample(students);
        findExample(students);
        maxMinExample(students);
        reduceExample(students);
        groupingExample(students);
        statisticsExample(students);
    }

    private static void filterExample(List<Student> students) {
        title("1. filter：过滤数据");

        // filter 用来保留符合条件的数据。
        // 下面的代码表示：只保留分数大于等于 80 的学生。
        List<Student> result = students.stream()
                .filter(student -> student.getScore() >= 80)
                .collect(Collectors.toList());

        System.out.println(result);
    }

    private static void mapExample(List<Student> students) {
        title("2. map：转换数据");

        // map 用来把一种数据转换成另一种数据。
        // 下面的代码表示：把 Student 对象转换成学生姓名。
        List<String> names = students.stream()
                .map(Student::getName)
                .collect(Collectors.toList());

        System.out.println(names);

        // 也可以转换成自定义字符串。
        List<String> nameAndScoreList = students.stream()
                .map(student -> student.getName() + "：" + student.getScore() + "分")
                .collect(Collectors.toList());

        System.out.println(nameAndScoreList);
    }

    private static void sortedExample(List<Student> students) {
        title("3. sorted：排序");

        // 按年龄升序排序。
        List<Student> byAgeAsc = students.stream()
                .sorted(Comparator.comparingInt(Student::getAge))
                .collect(Collectors.toList());
        System.out.println("按年龄升序：" + byAgeAsc);

        // 按分数降序排序。
        List<Student> byScoreDesc = students.stream()
                .sorted(Comparator.comparingInt(Student::getScore).reversed())
                .collect(Collectors.toList());
        System.out.println("按分数降序：" + byScoreDesc);
    }

    private static void distinctExample(List<Student> students) {
        title("4. distinct：去重");

        // distinct 会根据元素本身去重。
        // 如果是 String、Integer 这类类型，可以直接去重。
        List<String> cities = students.stream()
                .map(Student::getCity)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("去重后的城市：" + cities);
    }

    private static void limitAndSkipExample(List<Student> students) {
        title("5. limit / skip：截取数据");

        // limit(n)：只取前 n 个。
        List<Student> firstThree = students.stream()
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("前 3 个学生：" + firstThree);

        // skip(n)：跳过前 n 个。
        List<Student> afterThree = students.stream()
                .skip(3)
                .collect(Collectors.toList());
        System.out.println("跳过前 3 个学生：" + afterThree);

        // 两者经常配合分页使用。
        int pageNumber = 2;
        int pageSize = 2;
        List<Student> page = students.stream()
                .skip((long) (pageNumber - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
        System.out.println("第 2 页，每页 2 条：" + page);
    }

    private static void collectExample(List<Student> students) {
        title("6. collect：收集结果");

        // collect(Collectors.toList())：收集成 List。
        List<String> nameList = students.stream()
                .map(Student::getName)
                .collect(Collectors.toList());
        System.out.println("List：" + nameList);

        // collect(Collectors.toSet())：收集成 Set，可以去重。
        Set<String> citySet = students.stream()
                .map(Student::getCity)
                .collect(Collectors.toSet());
        System.out.println("Set：" + citySet);

        // joining：把多个字符串拼接成一个字符串。
        String joinedNames = students.stream()
                .map(Student::getName)
                .collect(Collectors.joining(", "));
        System.out.println("拼接姓名：" + joinedNames);
    }

    private static void countAndMatchExample(List<Student> students) {
        title("7. count / anyMatch / allMatch / noneMatch");

        // count：统计数量。
        long highScoreCount = students.stream()
                .filter(student -> student.getScore() >= 90)
                .count();
        System.out.println("90 分以上人数：" + highScoreCount);

        // anyMatch：是否至少有一个满足条件。
        boolean hasBeijingStudent = students.stream()
                .anyMatch(student -> "北京".equals(student.getCity()));
        System.out.println("是否有北京学生：" + hasBeijingStudent);

        // allMatch：是否全部满足条件。
        boolean allAdult = students.stream()
                .allMatch(student -> student.getAge() >= 18);
        System.out.println("是否全部成年：" + allAdult);

        // noneMatch：是否全部不满足条件。
        boolean noFailStudent = students.stream()
                .noneMatch(student -> student.getScore() < 60);
        System.out.println("是否没有不及格学生：" + noFailStudent);
    }

    private static void findExample(List<Student> students) {
        title("8. findFirst / findAny：查找一个元素");

        // findFirst：找第一个符合条件的元素，返回 Optional。
        Optional<Student> firstShanghaiStudent = students.stream()
                .filter(student -> "上海".equals(student.getCity()))
                .findFirst();
        System.out.println("第一个上海学生：" + firstShanghaiStudent.orElse(null));

        // findAny：找任意一个符合条件的元素。普通串行流中通常和 findFirst 结果一样。
        Optional<Student> anyHighScoreStudent = students.stream()
                .filter(student -> student.getScore() >= 90)
                .findAny();
        System.out.println("任意一个高分学生：" + anyHighScoreStudent.orElse(null));
    }

    private static void maxMinExample(List<Student> students) {
        title("9. max / min：最大值和最小值");

        Optional<Student> topStudent = students.stream()
                .max(Comparator.comparingInt(Student::getScore));
        System.out.println("最高分学生：" + topStudent.orElse(null));

        Optional<Student> youngestStudent = students.stream()
                .min(Comparator.comparingInt(Student::getAge));
        System.out.println("年龄最小学生：" + youngestStudent.orElse(null));
    }

    private static void reduceExample(List<Student> students) {
        title("10. reduce：归约计算");

        // reduce 用来把多个值合并成一个值。
        // 下面的代码表示：从 0 开始，把每个学生的分数累加起来。
        Integer totalScore = students.stream()
                .map(Student::getScore)
                .reduce(0, (sum, score) -> sum + score);

        System.out.println("总分：" + totalScore);

        // Integer::sum 是 (a, b) -> a + b 的方法引用写法。
        Integer totalScore2 = students.stream()
                .map(Student::getScore)
                .reduce(0, Integer::sum);

        System.out.println("总分，方法引用写法：" + totalScore2);
    }

    private static void groupingExample(List<Student> students) {
        title("11. groupingBy：分组");

        // 按城市分组，Map 的 key 是城市，value 是这个城市的学生列表。
        Map<String, List<Student>> groupByCity = students.stream()
                .collect(Collectors.groupingBy(Student::getCity));
        System.out.println("按城市分组：" + groupByCity);

        // 按城市统计人数。
        Map<String, Long> countByCity = students.stream()
                .collect(Collectors.groupingBy(Student::getCity, Collectors.counting()));
        System.out.println("按城市统计人数：" + countByCity);
    }

    private static void statisticsExample(List<Student> students) {
        title("12. mapToInt / summaryStatistics：数值统计");

        // mapToInt 会把 Stream<Student> 转成 IntStream，适合做数值计算。
        int sum = students.stream()
                .mapToInt(Student::getScore)
                .sum();
        System.out.println("总分：" + sum);

        double average = students.stream()
                .mapToInt(Student::getScore)
                .average()
                .orElse(0);
        System.out.println("平均分：" + average);

        IntSummaryStatistics statistics = students.stream()
                .mapToInt(Student::getScore)
                .summaryStatistics();
        System.out.println("统计信息：" + statistics);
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
