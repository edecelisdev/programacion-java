package ud07.herencia.ej5;

public class Teacher extends Person {
    private int numCourses;
    private String[] courses;
    private static final int MAX_COURSES = 5;

    public Teacher(String name, String address) {
        super(name, address);
        this.numCourses = 0;
        this.courses = new String[MAX_COURSES];
    }
    
    public boolean addCourse(String course) {
        boolean puede = true;
        for (int i = 0; i < numCourses; i++) {
            if (course.equals(courses[i])) {
                puede = false;
                break;
            }
        }

        if (puede) {
            courses[numCourses] = course;
            numCourses++;
        }

        return puede;
    }

    
}
