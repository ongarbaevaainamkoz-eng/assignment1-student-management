public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Harry Potter", "S001", "Computer Science");
        Student s2 = new Student("Peter Parker", "S002", "Smart Technologies");
        Student s3 = new Student("Mary Jane Watson", "S003", "Big Data Analysis");
        Student s4 = new Student("Tony Stark", "S004", "Cybersecurity");
        Student s5 = new Student("Mansur Taskali", "S005", "Mathematical and Computational Science");

        s1.updateGPA(3.85);
        s1.addCredits(45);

        s2.updateGPA(2.72);
        s2.addCredits(47);

        s3.updateGPA(3.70);
        s3.addCredits(37);

        s4.updateGPA(2.95);
        s4.addCredits(30);

        s5.updateGPA(1.67);
        s5.addCredits(67);

        Student[] studentList = {s1, s2, s3, s4, s5};

        System.out.println("=== All Students ===");
        for(Student s:studentList) {
            System.out.println(s.toString());
        }

        Course javaCourse = new Course("Object-Oriented Programming", "Dr. Smith", 5);
        for(int i=0; i<studentList.length; i++) {
            javaCourse.addStudent(studentList[i], i);
        }

        System.out.println("\n=== Course Summary ===");
        System.out.println(javaCourse.toString());
        System.out.println("Average Course GPA: " + String.format("%.2f", javaCourse.courseAverageGPA()));
        System.out.println("Highest Credit Student in Course: " + javaCourse.highestCreditStudent());

        System.out.println("\n=== Array Processing Results ===");
        System.out.println("Top Student (Highest GPA): " + getTopStudent(studentList));
        System.out.println("Number of Honors Students (GPA >= 3.5): " + countHonors(studentList));
        System.out.println("Total Credits Earned: " + totalCredits(studentList));
    }
    public static Student getTopStudent(Student[] arr) {
        if(arr==null || arr.length==0) {
            return null;
        }
        Student top = arr[0];
        for(Student s:arr) {
            if(s !=null && s.getGpa() > top.getGpa()) {
                top = s;
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if(arr==null) {
            return 0;
        }
        int count = 0;
        for(Student s:arr) {
            if(s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}