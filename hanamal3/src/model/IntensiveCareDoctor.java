package model;

import java.io.Serializable;
import java.net.NoRouteToHostException;
import java.util.Date;
import java.util.HashSet;

import control.Hospital;
import enums.Specialization;

public class IntensiveCareDoctor extends Doctor implements IntensiveCareStaffMember,Serializable{

	/**
	 * 
	 */
	
	private static final long serialVersionUID = 1L;

	public IntensiveCareDoctor(int id, String firstName, String lastName, Date birthDate, String address,
			String phoneNumber, String email, String gender, Date workStartDate, double salary, int licenseNumber,
			boolean isFinishInternship) {
		super(id, firstName, lastName, birthDate, address, phoneNumber, email, gender, workStartDate, salary, licenseNumber,
				isFinishInternship, Specialization.IntensiveCare);
		/*Department department= Hospital.getInstance().searchDepartmentBySpecialization(Specialization.IntensiveCare);
		if (department != null) {
            if (!getDepartments().contains(department)) { // Check if this nurse is already in the department
                department.addDoctor(this);
                addDepartment(department);
            } else {
                System.out.println("Nurse is already part of the Intensive Care Department.");
            }
        } else {
            System.out.println("Intensive Care Department not found.");
        }*/

	}
	
	public IntensiveCareDoctor(int id, String firstName, String lastName, Date birthDate, String address, String phoneNumber,String email,
			String gender, Date workStartDate,HashSet<Department> departments,
			double salary,int licenseNumber, boolean isFinishInternship) {
		super(id, firstName, lastName, birthDate, address, phoneNumber, email, gender, workStartDate,departments, salary, licenseNumber,
				isFinishInternship, Specialization.IntensiveCare);
		/*Department department= Hospital.getInstance().searchDepartmentBySpecialization(Specialization.IntensiveCare);
		if (department != null) {
            if (!getDepartments().contains(department)) { // Check if this nurse is already in the department
                department.addDoctor(this);
                addDepartment(department);
            } else {
                System.out.println("Nurse is already part of the Intensive Care Department.");
            }
        } else {
            System.out.println("Intensive Care Department not found.");
        }*/
	}
	
	@Override
	public void setSpecialization(Specialization specialization) {
		//Automatically assigns the specialty to intensive care
		super.setSpecialization(Specialization.IntensiveCare);
	}
	
	@Override
	public boolean removeDepartment(Department department) {
		//The method prevents deletion of the department if it is an intensive care department
		if(department==null||department.getSpecialization().equals(Specialization.IntensiveCare)) {
			return false;
		}
		return super.removeDepartment(department);
	}

	@Override
	public String toString() {
		return "IntensiveCare" + super.toString();
	}

	@Override
	public Department getIntensiveCareDepartment() {
		// TODO Auto-generated method stub
		return super.getDepartmentBySpecialization(Specialization.IntensiveCare);
	}
	
	

}
