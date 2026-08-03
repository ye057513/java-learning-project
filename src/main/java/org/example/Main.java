package org.example;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.IntBinaryOperator;
import java.util.function.Supplier;

public class Main {
    public static <T extends Comparable<T>> T max(T a, T b) {
        return a.compareTo(b) > 0 ? a : b;
    }

    public static void printList(List<?> list) {
        for (Object item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    public static int getElement(int[] arr, int index) throws ArrayIndexOutOfBoundsException {
        return arr[index];
    }

    public static void divide(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("除数不能为0");
        }
        System.out.println(a / b);
    }

    public static void checkScore(int score) throws ScoreException {
        if (score < 0 || score > 100) {
            throw new ScoreException("成绩无效");
        }
    }

    public static void main(String[] args) {
        int score = 85;
        String grade;
        if (score >= 90) {
            grade = "优秀";
        } else if (score >= 70) {
            grade = "良好";
        } else if (score >= 60) {
            grade = "及格";
        } else {
            grade = "不及格";
        }
        System.out.printf("成绩：%d，评级：%s%n", score, grade);
        for (int i = 1; i <= 10; i++) {
            System.out.printf("第%d次循环%n", i);
        }
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%dX%d=%d ", i, j, i * j);
            }
            System.out.println();
        }
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("星期一");
                break;
            case 2:
                System.out.println("星期二");
                break;
            case 3:
                System.out.println("星期三");
                break;
            case 4:
                System.out.println("星期四");
                break;
            case 5:
                System.out.println("星期五");
                break;
            case 6:
                System.out.println("星期六");
                break;
            case 7:
                System.out.println("星期日");
                break;
            default:
                System.out.println("无效");
                break;
        }
        switch (day) {
            case 1 -> System.out.println("星期一");  // 箭头自动 break，不会掉
            case 2 -> System.out.println("星期二");
            case 3 -> System.out.println("星期三");
            case 4 -> System.out.println("星期四");
            case 5 -> System.out.println("星期五");
            case 6 -> System.out.println("星期六");
            case 7 -> System.out.println("星期日");
            default -> System.out.println("无效");
        }

        int[] scores = {80, 90, 75, 95, 88};
        int total = 0;
        for (int i = 0; i < scores.length; i++) {
            total += scores[i];
        }
        double avg = (double) total / scores.length;
        System.out.printf("总成绩为：%d%n,平均成绩为：%.1f%n", total, avg);

        Arrays.sort(scores);
        System.out.println(Arrays.toString(scores));

        int max = scores[0];
        int min = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > max) {
                max = scores[i];
            }
            if (scores[i] < min) {
                min = scores[i];
            }
        }
        Person p = new Student("左惠君", 22, 85);
        p.introduce();
        Student.printSchoolName();
        Student s2 = new Student("王五", 22, 92);
        System.out.println(s2);
        Student s3 = new Student();
        System.out.println(s3);

        String raw = "Java,Python,C++,JavaScript,Go";
        String[] language = raw.split(",");
        for (int i = 0; i < language.length; i++) {
            System.out.printf("语言：%s ", language[i]);
        }
        System.out.println();
        String replaced = raw.replace("Java", "Kotlin");
        System.out.println(replaced);

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append("序号" + i).append(",");
        }
        String n1 = sb.toString();
        System.out.println(n1);

        Integer score1 = 85;
        int parsed = Integer.parseInt(score1.toString());
        System.out.println(parsed);
        LocalDate localDate = LocalDate.now();
        String LocalDateString = localDate.format(DateTimeFormatter.ofPattern("yyyy年MM月dd日"));
        System.out.println(LocalDateString);
        //任务9：集合框架
        List<Student> students = new ArrayList<>();
        students.add(new Student("张三", 22, 80));
        students.add(new Student("李四", 22, 90));
        students.add(new Student("王五", 22, 70));
        students.add(new Student("赵六", 22, 60));
        students.add(new Student("王二", 22, 50));

        HashSet<String> hashSet = new HashSet<>();
        for (Student student : students) {
            hashSet.add(student.getGrade());
        }
        System.out.println(hashSet);

        HashMap<String, List<Student>> hashMap = new HashMap<>();
        for (Student student : students) {
            String grade1 = student.getGrade();
            hashMap.computeIfAbsent(grade1, k -> new ArrayList<>()).add(student);
        }
        System.out.println(hashMap);

        Collections.sort(students, (o1, o2) -> Integer.compare(o2.getScore(), o1.getScore()));
        System.out.println(students);

        for (Student student1 : students) {
            System.out.println(student1);
        }
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student1 = iterator.next();
            if (student1.getScore() < 60) {
                iterator.remove();
            }
        }
        students.stream().forEach(student1 -> System.out.println(student1));

        // ========== 任务10：泛型与Lambda ==========
        Box<String> box1 = new Box<>("Java");
        Box<Integer> box2 = new Box<>(2026);
        System.out.println(box1.getValue());
        System.out.println(box2.getValue());

        System.out.println(max(85, 92));
        System.out.println(max("Java", "Python"));


        List<String> list1 = new ArrayList<>(Arrays.asList("Java", "Python", "C++", "JavaScript", "Go"));
        List<Integer> list2 = new ArrayList<>(Arrays.asList(85, 92, 70, 60, 50));
        printList(list1);
        printList(list2);

        List<Student> list3 = new ArrayList<>();
        list3.add(new Student("Alice", 22, 85));
        list3.add(new Student("Bob", 22, 92));
        list3.add(new Student("Charlie", 22, 70));
        list3.add(new Student("David", 22, 60));
        list3.sort((a, b) -> Integer.compare(a.getScore(), b.getScore()));
        System.out.println(list3);

        list3.stream().filter(s -> s.getScore() >= 60).forEach(System.out::println);

        IntBinaryOperator func = Math::max;
        System.out.println(func.applyAsInt(85, 92));
        list3.forEach(System.out::println);
        Supplier<Student> supplier = Student::new;
        Student s = supplier.get();
        System.out.println(s);

        // ========== 任务11：异常处理 ==========
        try {
            int[] arr = {1, 2, 3, 4, 5};
            int element = getElement(arr, 10);
            System.out.println(element);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("数组索引超出范围");
        } finally {
            System.out.println("执行结束");
        }

        try {
            divide(10, 0);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
        try {
            checkScore(150);
        } catch (ScoreException e) {
            System.out.println(e.getMessage());
        }
        try {
            System.out.print("85:");
            checkScore(85);
        } catch (ScoreException e) {
            System.out.println(e.getMessage());
        }
        try (BufferedReader br = new BufferedReader(new FileReader("test.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        // ========== 任务12：IO流 ==========
        File dir = new File("E:/learning");
        File[] files = dir.listFiles();
        if (files!=null) {
            for (File file : files) {
                System.out.println(file.getName());
            }
        }

        try (FileInputStream fis = new FileInputStream("E:/learning/test.txt");
             FileOutputStream fos = new FileOutputStream("E:/learning/test_copy.txt")) {
            byte[] bytes = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(bytes)) != -1) {
                fos.write(bytes, 0, bytesRead);
            }
        }catch (IOException e) {
            System.out.println("文件复制失败"+e.getMessage());
        }

        try (FileWriter fw=new FileWriter("E:/learning/hello.txt")) {
            fw.write("Hello, World!\n");
            fw.write("第二行");
        } catch (IOException e) {
            System.out.println("文件写入失败"+e.getMessage());
        }
        try (FileReader fr=new FileReader("E:/learning/hello.txt")) {
            int ch;
            while ((ch=fr.read())!=-1) {
                System.out.print((char)ch);
            }
        } catch (IOException e) {
            System.out.println("文件读取失败"+e.getMessage());
        }

        try (BufferedWriter bw=new BufferedWriter(new FileWriter("E:/learning/hello.txt"))) {
            bw.write("Hello, World!");
            bw.newLine();
            bw.write("第二行");
        } catch (IOException e) {
            System.out.println("文件写入失败"+e.getMessage());
        }
        try (BufferedReader br=new BufferedReader(new FileReader("E:/learning/hello.txt"))) {
            String line;
            while ((line=br.readLine())!=null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("文件读取失败"+e.getMessage());
        }

        try (ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("E:/learning/student.txt"))) {
            oos.writeObject(students);
            System.out.println("文件写入成功"+students);
        } catch (IOException e) {
            System.out.println("文件写入失败"+e.getMessage());
        }
        try (ObjectInputStream ois=new ObjectInputStream(new FileInputStream("E:/learning/student.txt"))) {
            List<Student> students1=(List<Student>)ois.readObject();
            System.out.println("文件读取成功"+students1);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("类未找到"+e.getMessage());
        }

    }
}