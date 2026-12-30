package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {
	public static void main(String[] args) {
		try {
			// 학생 인스턴스 생성
			Student student = new Student("id123", "김민수", "컴퓨터공학", 3);
			
			// 학번, 이름, 전공, 학년 변경
			student.setStudentId("id234");
			student.setName("이주희");
			student.setMajor("기계공학");
			student.setGrade(4);
			
			// 학생 정보 출력
			System.out.println("학번은 " + student.getStudentId() + "입니다.");
			System.out.println("이름은 " + student.getName() + "입니다.");
			System.out.println("전공은 " + student.getMajor() + "입니다.");
			System.out.println("학년은 " + student.getGrade() + "학년입니다.");
			
			// 5학년으로 변경
			student.setGrade(5);
		}catch(InvalidGradeException e) {
			System.err.println("error: " + e.getMessage());
		}
	}
}
