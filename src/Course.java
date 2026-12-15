public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        if (size > 0) {
            this.students = new Student[size];
        } else {
            this.students = new Student[5];
        }
    }

    public void addStudent(Student s, int index) {
        if(index >= 0 && index < students.length && s != null) {
            students[index] = s;
        } else {
            System.out.println("Ошибка: неверный индекс" + index + " или пустой студент.");

        }
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        if(count == 0) {
            return 0.0;
        }
        return sum/count;
    }

    public Student highestCreditStudent() {
        Student topStudent = null;

        for(Student s:students) {
            if(s != null) {
                if(topStudent == null || s.getCredits() > topStudent.getCredits()) {
                    topStudent = s;
                }
            }
        }
        return topStudent;
    }

    @Override
    public String toString() {
        int enrolledCount = 0;
        for(Student s:students) {
            if(s != null) {
                enrolledCount++;
            }
        }
        return "Course{courseName = '" + courseName + "', instructor = '" + instructor + "', enrolledStudents =" + enrolledCount +"/" + students.length +", averageGPA =" + String.format("%.2f", courseAverageGPA()) + "}";
    }
}


