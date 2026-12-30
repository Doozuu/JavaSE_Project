package chapter5.oop.good;

public class FlexibleCompanyDemo {
    public static void main(String[] args) {
    	// Cannot instantiate the type Employee
    	// Employee e = new Employee();
    	
    	// Polymorphism(다형성)
    	// 하나의 타입으로 여러 형태의 객체를 다룰 수 있음
        Employee mereClerk1 = new MereClerk("철수", 100);
        Employee mereClerk2 = new MereClerk("영희", 100);
        
        Employee manager = new Manager("홍길동", 200, "인사부");
        System.out.println(manager.getName() + " " + manager.getSalary());
        
        // Employee에는 없고 Manager에만 있는 getDepartment 메서드를 쓰기 위해 Manager로 형변환
        Manager m = (Manager)manager; // Employee 타입을 Manage 타입으로 형변환
        m.getDepartment(); // Manager만 가진 메서드 사용 가능
        System.out.println(((Manager)manager).getDepartment()); // 위의 두 줄을 합쳐서 한 줄로 쓸 수도 있음.
        
        Manager manager2 = new Manager("둘리", 200, "기획부");
        System.out.println(manager2.getDepartment() + " " + manager2.getSalary());
        
        // Heterogeneous Collection
        // 다른 종류 클래스들의 집합
        Employee[] emps = new Employee[3];
        emps[0] = new MereClerk("철수", 100);
        emps[1] = new MereClerk("영희", 100);
        emps[2] = new Manager("홍길동", 200, "인사부");
        
        // 아래 반복되는 코드 최적화
        for (Employee emp : emps) {
        	System.out.println("현재 월급입니다.");
        	// Manager에만 있는 getDepartment 메서드를 쓰기 위해 Manage로 형변환
        	// MereClerk에는 getDepartment 메서드가 없으므로 체크해주어야 함.
        	if(emp instanceof Manager) {
        		System.out.print("부서명 = " + ((Manager)emp).getDepartment() + "\t");        		
        	}
        	System.out.println(emp.getName() + "의 현재 월급은 " + emp.getSalary() + " 만원 입니다.");
        	System.out.println("");
        	
        	System.out.println("올린 후의 월급입니다.");
        	emp.manageSalary(10);
        	System.out.println(emp.getName() + "의 현재 월급은 " + emp.getSalary() + " 만원 입니다.");
        	System.out.println("");
		}
        
//        System.out.println(mereClerk1.getName() + "의 현재 월급은 " + mereClerk1.getSalary() + " 만원 입니다.");
//        System.out.println(mereClerk2.getName() + "의 현재 월급은 " + mereClerk2.getSalary() + " 만원 입니다.");
//        System.out.println(manager.getName() + "의 현재 월급은 " + manager.getSalary() + " 만원 입니다.");        
     
//        mereClerk1.manageSalary(10);
//        System.out.println(mereClerk1.getName() + "의 현재 월급은 " + mereClerk1.getSalary() + " 만원 입니다.");
//        
//        mereClerk2.manageSalary(10);
//        System.out.println(mereClerk2.getName() + "의 현재 월급은 " + mereClerk2.getSalary() + " 만원 입니다.");
//        
//        manager.manageSalary(10);
//        System.out.println(manager.getName() + "의 현재 월급은 " + manager.getSalary() + " 만원 입니다.");
//        
   }
}

