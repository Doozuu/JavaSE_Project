package workshop.person.entity;

public class PersonEntity {
	private String name;
	private char gender;
	private String ssn;
	private String address;
	private String phone;
	
	// default constructor
	public PersonEntity() {
		
	}
	
	public PersonEntity(String name, String ssn, String address, String phone) {
		this.name = name;
		// 주민번호를 세팅할 때 성별을 함께 세팅하기 위해 setSsn 메서드 호출
		// this.ssn = ssn;
		setSsn(ssn); // 주민번호, 성별 세팅
		this.address = address;
		this.phone = phone;
		
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	public String getSsn() {
		return ssn;
	}

	public void setSsn(String ssn) {
		this.ssn = ssn;
		
		// 주민번호에서 성별 가져오기
		char genderVal = ssn.charAt(6);
		
		// 1이나 3이면 남, 2나 4면 여로 설정
		if(genderVal == '1' || genderVal == '3') {
			setGender('남');
		}else {
			setGender('여');
		}
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

}
