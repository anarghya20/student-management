
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
public class StudentTest {
	 @Test
	    public void testStudentId() {
	        Student student =
	            new Student(101, "Rahul", "Java");

	        assertEquals(101, student.getId());
	    }

	    @Test
	    public void testStudentName() {
	        Student student =
	            new Student(102, "Priya", "Python");

	        assertEquals("Priya", student.getName());
	    }

	    @Test
	    public void testStudentCourse() {
	        Student student =
	            new Student(103, "Amit", "DevOps");

	        assertEquals("DevOps", student.getCourse());
	    }
	}
