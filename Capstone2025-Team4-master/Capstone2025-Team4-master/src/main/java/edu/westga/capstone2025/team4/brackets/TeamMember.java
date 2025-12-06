package edu.westga.capstone2025.team4.brackets;

public class TeamMember extends User {
    private String codeName;
    
	public TeamMember(String firstName, String lastName, int age, String codeName) {
		super(firstName, lastName, age);
		this.setCodeName(codeName);
	}
	
	public String getCodeName() {
		return codeName;
	}
	
	public void setCodeName(String codeName) {
		this.codeName = codeName;
		
	}

}
