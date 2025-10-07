package control;

import java.io.*;
import java.util.*;
import enums.*;
import exceptions.*;
import model.*;
import utils.*;

public class Hospital implements Serializable {
	private static final long serialVersionUID = 1L;

	private static Hospital instance;
	public HashMap<Integer, Department> departments;
	public HashMap<String, MedicalProblem> medicalProblems;
	public HashMap<Integer, StaffMember> staffMembers;
	public HashMap<Integer, Medication> medications;
	public HashMap<Integer, Patient> patients;
	public HashMap<Integer, Treatment> treatments;
	public HashMap<Integer, Visit> visits;
	public final static Date TODAY = UtilsMethods.parseDate("30/04/2024");
	public HashMap<Integer, String> credentials; // New map to store username-password pairs

	// private constructor
	private Hospital() {
		super();
		this.departments = new HashMap<>();
		this.medicalProblems = new HashMap<>();
		this.staffMembers = new HashMap<>();
		this.medications = new HashMap<>();
		this.patients = new HashMap<>();
		this.treatments = new HashMap<>();
		this.visits = new HashMap<>();
		this.credentials = new HashMap<>();
	}

	// getInstance
	public static Hospital getInstance() {
		if (instance == null) {
			instance = new Hospital();
		}
		return instance;
	}

	// Add methods
	public boolean addDoctorToDepartment(Department department, Doctor doctor) {
		if (department == null || doctor == null) {
			throw new NullPointerException();
		}
		if (!departments.containsKey(department.getNumber())) {
			throw new ObjectDoesNotExist(department.getNumber(), department.getClass().getSimpleName(),
					this.getClass().getSimpleName());
		}
		if (!staffMembers.containsKey(doctor.getId())) {
			throw new ObjectDoesNotExist(doctor.getId(), doctor.getClass().getSimpleName(),
					this.getClass().getSimpleName());
		}
		// Check if the doctor is already assigned to the department
	    if (doctor.getDepartments().contains(department)) {
	        System.out.println("Doctor is already part of the department.");
	        return false; // Or return true depending on the desired behavior
	    }
		return department.addDoctor(doctor);
	}

	public boolean addNurseToDepartment(Department department, Nurse nurse) {
		if (department == null || nurse == null) {
			throw new NullPointerException();
		}
		if (!departments.containsKey(department.getNumber())) {
			throw new ObjectDoesNotExist(department.getNumber(), department.getClass().getSimpleName(),
					this.getClass().getSimpleName());
		}
		if (!staffMembers.containsKey(nurse.getId())) {
			throw new ObjectDoesNotExist(nurse.getId(), nurse.getClass().getSimpleName(),
					this.getClass().getSimpleName());
		}
		return department.addNurse(nurse);
	}

	public boolean addDepartment(Department department) {
		if (department == null) {
			throw new NullPointerException();
		}
		if (departments.containsKey(department.getNumber())) {
			throw new ObjectAlreadyExistsException(department, this.getClass().getSimpleName());
		}
		return departments.put(department.getNumber(), department) == null;
	}

	public boolean addDisease(Disease disease) {
		return addMedicalProblem(disease);
	}

	public boolean addMedicalProblem(MedicalProblem medicalProblem) {
		if (medicalProblem == null) {
			throw new NullPointerException();
		}
		if (medicalProblems.containsKey(medicalProblem.getCode())) {
			throw new ObjectAlreadyExistsException(medicalProblem, this.getClass().getSimpleName());
		}
		boolean flag = true;
		for (Treatment treatment : medicalProblem.getTreatmentsList()) {
			if (!treatment.addMedicalProblem(medicalProblem)) {
				flag = false;
			}
		}
		if (flag == true) {
			flag = medicalProblems.put(medicalProblem.getCode(), medicalProblem) == null;
		}
		if (flag == false) {
			for (Treatment treatment : medicalProblem.getTreatmentsList()) {
				treatment.removeMedicalProblem(medicalProblem);
			}
		}
		return flag;
	}

	public boolean addFracture(Fracture fracture) {
		return addMedicalProblem(fracture);
	}

	public boolean addInjury(Injury injury) {
		return addMedicalProblem(injury);
	}

	public boolean addMedication(Medication medication) {
		if (medication == null) {
			return false;
		}
		if (medications.containsKey(medication.getCode())) {
			throw new ObjectAlreadyExistsException(medication, this.getClass().getSimpleName());
		}
		return medications.put(medication.getCode(), medication) == null;
	}

	public boolean addStaffMember(StaffMember staffMember) {
		if (staffMember == null) {
			throw new NullPointerException();
		}
		if (staffMembers.containsKey(staffMember.getId())) {
			throw new ObjectAlreadyExistsException(staffMember, this.getClass().getSimpleName());
		}
		return staffMembers.put(staffMember.getId(), staffMember) == null;
	}

	public void addCredentials(int username, String password) {
		password = password.trim(); // Trim any spaces
		credentials.put(username, password);
		System.out.println("Credentials added - Username: " + username + ", Password: " + password);
		System.out.println("Credentials map: " + credentials);

	}

	public boolean validateCredentials(int username, String password) {
		password = password.trim(); // Trim any spaces
		System.out.println("Validating credentials for Username: " + username + " with Password: [" + password + "]");
		System.out.println("Password length: " + password.length()); // Print length of password
		System.out.println("Current Credentials Map: " + credentials);

		if (credentials.containsKey(username)) {
			String storedPassword = credentials.get(username);
			System.out.println("Stored Password: [" + storedPassword + "] Length: " + storedPassword.length());

			if (storedPassword.equals(password)) {
				System.out.println("Login successful for Username: " + username);
				return true;
			} else {
				System.out.println("Password mismatch for Username: " + username);
				return false;
			}
		} else {
			System.out.println("Username not found: " + username);
			return false;
		}
	}

	public boolean addDoctor(Doctor doctor) {
		
		return addStaffMember(doctor);
	}

	public boolean addIntensiveCareDoctor(IntensiveCareDoctor doctor) {
		return addStaffMember(doctor);
	}

	public boolean addNurse(Nurse nurse) {
		return addStaffMember(nurse);
	}

	public boolean addIntensiveCareNurse(IntensiveCareNurse nurse) {
		return addStaffMember(nurse);
	}

	public boolean addPatient(Patient patient) {
		if (patient == null) {
			throw new NullPointerException();
		}
		if (patients.containsKey(patient.getId())) {
			throw new ObjectAlreadyExistsException(patient, this.getClass().getSimpleName());
		}
		return patients.put(patient.getId(), patient) == null;
	}

	public boolean addTreatment(Treatment treatment) {
		if (treatment == null) {
			throw new NullPointerException();
		}
		if (treatments.containsKey(treatment.getSerialNumber())) {
			throw new ObjectAlreadyExistsException(treatment, this.getClass().getSimpleName());
		}
		return treatments.put(treatment.getSerialNumber(), treatment) == null;
	}

	public boolean addVisit(Visit visit) {
		if (visit == null) {
			throw new NullPointerException();
		}
		if (visits.containsKey(visit.getNumber())) {
			throw new ObjectAlreadyExistsException(visit, this.getClass().getSimpleName());
		}
		if (visit.getPatient().addVisit(visit))
			return visits.put(visit.getNumber(), visit) == null;
		return false;
	}

	// remove methods
	public boolean removeDepartment(Department department) {
		if (department == null) {
			throw new NullPointerException();
		}
		if (!departments.containsKey(department.getNumber())) {
			throw new ObjectDoesNotExist(department.getNumber(), department.getClass().getSimpleName(),
					this.getClass().getSimpleName());
		}
		for (StaffMember staffMember : department.getStaffMembersList()) {
			staffMember.removeDepartment(department);
		}
		for (MedicalProblem medicalProblem : medicalProblems.values()) {
			if (medicalProblem.getDepartment().equals(department)) {
				medicalProblem.setDepartment(null);
			}
		}
		return departments.remove(department.getNumber()) != null;
	}

	public boolean removeMedicalProblem(MedicalProblem medicalProblem) {
		if (medicalProblem == null) {
			throw new NullPointerException();
		}
		if (!medicalProblems.containsKey(medicalProblem.getCode())) {
			throw new ObjectDoesNotExist(medicalProblem.getCode(), medicalProblem.getClass().getSimpleName(),
					this.getClass().getSimpleName());
		}
		for (Treatment t : medicalProblem.getTreatmentsList()) {
			t.removeMedicalProblem(medicalProblem);
		}
		for (Visit v : visits.values()) {
			v.removeMedicalProblem(medicalProblem);
		}
		return medicalProblems.remove(medicalProblem.getCode()) != null;
	}

	public boolean removeDisease(Disease disease) {
		return removeMedicalProblem(disease);
	}

	public boolean removeFracture(Fracture fracture) {
		return removeMedicalProblem(fracture);
	}

	public boolean removeInjury(Injury injury) {
		return removeMedicalProblem(injury);
	}

	public boolean removeMedication(Medication medication) {
		if (medication == null) {
			throw new NullPointerException();
		}
		if (!medications.containsKey(medication.getCode())) {
			throw new ObjectDoesNotExist(medication.getCode(), medication.getClass().getSimpleName(),
					this.getClass().getSimpleName());
		}
		for (Treatment treatment : treatments.values()) {
			treatment.removeMedication(medication);
		}
		return medications.remove(medication.getCode()) != null;
	}

	public boolean removeStaffMember(StaffMember staffMember) {
		if (staffMember == null) {
			throw new NullPointerException();
		}
		if (!staffMembers.containsKey(staffMember.getId())) {
			throw new ObjectDoesNotExist(staffMember.getId(), staffMember.getClass().getSimpleName(),
					this.getClass().getSimpleName());
		}
		for (Department d : staffMember.getDepartments()) {
			d.removeStaffMember(staffMember);
			if (d.getmanager().equals(staffMember)) {
				d.setmanager(null);
			}
		}
		return staffMembers.remove(staffMember.getId()) != null;
	}

	public boolean removeDoctor(Doctor doctor) {
	    if (doctor == null) {
	        throw new NullPointerException();
	    }
	    if (!staffMembers.containsKey(doctor.getId())) {
	        throw new ObjectDoesNotExist(doctor.getId(), doctor.getClass().getSimpleName(), this.getClass().getSimpleName());
	    }

	    System.out.println("Removing Doctor with ID: " + doctor.getId());

	    // Remove the doctor from all departments they are associated with
	    for (Department department : departments.values()) {
	        if (department.getStaffMembersList().contains(doctor)) {
	            System.out.println("Removing Doctor from Department ID: " + department.getNumber());
	            department.removeDoctor(doctor);
	        }
	    }

	    // Remove credentials if they exist
	    credentials.remove(doctor.getId());
	    System.out.println("Credentials removed for Doctor ID: " + doctor.getId());

	    boolean removed = removeStaffMember(doctor);
	    System.out.println("Doctor removed from staffMembers: " + removed);
	    return removed;
	}


	public boolean removeNurse(Nurse nurse) {
	    if (nurse == null) {
	        throw new NullPointerException();
	    }
	    if (!staffMembers.containsKey(nurse.getId())) {
	        throw new ObjectDoesNotExist(nurse.getId(), nurse.getClass().getSimpleName(),
	                this.getClass().getSimpleName());
	    }

	    // Remove the nurse from all departments they are associated with
	    for (Department department : departments.values()) {
	        department.removeNurse(nurse); // Ensure this method is defined in the Department class
	    }

	    // Remove credentials if they exist
	    credentials.remove(nurse.getId());
	    System.out.println("Credentials removed for Nurse ID: " + nurse.getId());

	    return removeStaffMember(nurse);
	}


	public boolean removePatient(Patient patient) {
		if (patient == null) {
			throw new NullPointerException();
		}
		if (!patients.containsKey(patient.getId())) {
			throw new ObjectDoesNotExist(patient.getId(), patient.getClass().getSimpleName(),
					this.getClass().getSimpleName());
		}
		for (Visit visit : patient.getVisitsList()) {
			visit.setPatient(null);
		}
		return patients.remove(patient.getId()) != null;
	}

	public boolean removeTreatment(Treatment treatment) {
	    if (treatment == null) {
	        throw new NullPointerException("Treatment cannot be null.");
	    }
	    if (!treatments.containsKey(treatment.getSerialNumber())) {
	        throw new ObjectDoesNotExist(treatment.getSerialNumber(), treatment.getClass().getSimpleName(),
	                this.getClass().getSimpleName());
	    }

	    // Remove the treatment from any associated medical problems
	    for (MedicalProblem medicalProblem : treatment.getMedicalProblemsList()) {
	        medicalProblem.removeTreatment(treatment);
	    }

	    // Removed the loop that removes treatment from visits since it is unnecessary

	    // Finally, remove the treatment from the hospital's collection
	    return treatments.remove(treatment.getSerialNumber()) != null;
	}


	public boolean removeVisit(Visit visit) {
		if (visit == null) {
			throw new NullPointerException();
		}
		if (!visits.containsKey(visit.getNumber())) {
			throw new ObjectDoesNotExist(visit.getNumber(), visit.getClass().getSimpleName(),
					this.getClass().getSimpleName());
		}
		if (visit.getPatient() != null) {
			visit.getPatient().removeVisit(visit);
		}
		return visits.remove(visit.getNumber()) != null;
	}

	// getReal methods
	public Department getRealDepartment(Integer number) {
		if (!departments.containsKey(number)) {
			throw new ObjectDoesNotExist(number, "Department", this.getClass().getSimpleName());
		}
		return departments.get(number);
	}

	public MedicalProblem getMedicalProblem(String code) {
		if (!medicalProblems.containsKey(code)) {
			throw new ObjectDoesNotExist(code, "MedicalProblem", this.getClass().getSimpleName());
		}
		return medicalProblems.get(code);
	}

	public Disease getRealDisease(String code) {
		return (Disease) getMedicalProblem(code);
	}

	public Fracture getRealFracture(String code) {
		return (Fracture) getMedicalProblem(code);
	}

	public Injury getRealInjury(String code) {
		return (Injury) getMedicalProblem(code);
	}

	public StaffMember getStaffMember(Integer id) {
		if (!staffMembers.containsKey(id)) {
			throw new ObjectDoesNotExist(id, "StaffMember", this.getClass().getSimpleName());
		}
		return staffMembers.get(id);
	}

	public Doctor getRealDoctor(int id) {
		return (Doctor) getStaffMember(id);
	}

	public Nurse getRealNurse(int id) {
		return (Nurse) getStaffMember(id);
	}

	public Patient getRealPatient(Integer id) {
		if (!patients.containsKey(id)) {
			throw new ObjectDoesNotExist(id, "Patient", this.getClass().getSimpleName());
		}
		return patients.get(id);
	}

	public Medication getRealMedication(Integer code) {
		if (!medications.containsKey(code)) {
			throw new ObjectDoesNotExist(code, "Medication", this.getClass().getSimpleName());
		}
		return medications.get(code);
	}

	public Treatment getRealTreatment(Integer number) {
		if (!treatments.containsKey(number)) {
			throw new ObjectDoesNotExist(number, "Treatment", this.getClass().getSimpleName());
		}
		return treatments.get(number);
	}

	public Visit getRealVisit(Integer number) {
		if (!visits.containsKey(number)) {
			throw new ObjectDoesNotExist(number, "Visit", this.getClass().getSimpleName());
		}
		return visits.get(number);
	}

	// Queries
	public int countMedications(double min_dosage, double max_dosage) {
		// Returns the number of medications that have bigger dosage then the min and
		// smaller then the max
		int count = 0;
		for (Medication medication : medications.values()) {
			if (medication.getDosage() >= min_dosage && medication.getDosage() <= max_dosage) {
				count++;
			}
		}
		return count;
	}

	public double differenceBetweenTheLongestAndShortestVisit(Patient patient) {
		// Returns the difference Between The Longest And Shortest Visit of the patient
		double longestVisit = Double.MIN_VALUE;
		double shortestVisit = Double.MAX_VALUE;
		for (Visit v : patient.getVisitsList()) {
			if (v.visitLength() > longestVisit) {
				longestVisit = v.visitLength();
			}
			if (v.visitLength() < shortestVisit) {
				shortestVisit = v.visitLength();
			}
		}
		return longestVisit - shortestVisit;
	}

	public void printHowManyFinishInternship() {
		// print the number of doctors that finish internship
		int count = 0;
		for (StaffMember staffMember : staffMembers.values()) {
			if (staffMember instanceof Doctor) {
				Doctor doctor = (Doctor) staffMember;
				if (doctor.isFinishInternship()) {
					count++;
				}
			}
		}
		MyFileLogWriter.println("The number of doctors that finish internship is: " + count);
	}

	public int howManyVisitBefore(Date date) {
		// Returns how many patients have a visit that end before the date
		int count = 0;
		for (Patient patient : patients.values()) {
			boolean hasVisitBefore = false;
			for (Visit v : patient.getVisitsList()) {
				if (hasVisitBefore == false) {
					hasVisitBefore = v.getEndDate().before(date);
				}
			}
			if (hasVisitBefore) {
				count++;
			}
		}
		return count;
	}

	public void printOldestNurse() {
		// Prints the details of the nurse that have works the longest time
		Nurse oldestNurse = null;
		double oldestAge = Double.MIN_VALUE;
		for (StaffMember staffMember : staffMembers.values()) {
			if (staffMember instanceof Nurse) {
				if (oldestAge < staffMember.getWorkTime()) {
					oldestAge = staffMember.getWorkTime();
					oldestNurse = (Nurse) staffMember;
				}
			}
		}
		MyFileLogWriter.println("The oldest Nurse in the job is : " + oldestNurse);
	}

	public HashMap<StaffMember, ArrayList<Department>> staffMembersThatWorksInMoreThenOneDepartment() {
		// Returns the StaffMembers that have more then one Department
		HashMap<StaffMember, ArrayList<Department>> result = new HashMap<StaffMember, ArrayList<Department>>();
		for (StaffMember staffMember : staffMembers.values()) {
			if (staffMember.getDepartments().size() > 1) {
				result.put(staffMember, new ArrayList<Department>(staffMember.getDepartments()));
			}
		}
		return result;
	}

	public HashMap<Department, HashMap<MedicalProblem, ArrayList<Treatment>>> getTreatmentsByMedicalProblemsByDepartment() {
		// Returns for each Department the MedicalProblems that treatments in it and
		// their Treatments
		HashMap<Department, HashMap<MedicalProblem, ArrayList<Treatment>>> result = new HashMap<Department, HashMap<MedicalProblem, ArrayList<Treatment>>>();
		for (Department department : departments.values()) {
			result.put(department, new HashMap<MedicalProblem, ArrayList<Treatment>>());
		}
		for (MedicalProblem medicalProblem : medicalProblems.values()) {
			result.get(medicalProblem.getDepartment()).put(medicalProblem,
					new ArrayList<Treatment>(medicalProblem.getTreatmentsList()));
		}
		return result;
	}

	public HashMap<Specialization, Integer> getNumberOfDoctorsBySpecialization() {
		// Returns for each Specialization the Number of Doctors that Specialize in it
		HashMap<Specialization, Integer> result = new HashMap<Specialization, Integer>();
		for (Specialization specialization : Specialization.values()) {
			result.put(specialization, 0);
		}
		for (StaffMember staffMember : staffMembers.values()) {
			if (staffMember instanceof Doctor) {
				Doctor doctor = (Doctor) staffMember;
				int x = result.get(doctor.getSpecialization());
				// if(doctor.getSpecialization().equals(Specialization.IntensiveCare))
				// System.out.println("a");
				result.put(doctor.getSpecialization(), x + 1);
				// System.out.println(result.get(Specialization.IntensiveCare));
			}
		}
		return result;
	}

	public int howManyIntensiveCareStaffMembers() {
		// Returns the number of StaffMembers that are IntensiveCareStaffMembers
		int count = 0;
		for (StaffMember staffMember : staffMembers.values()) {
			if (staffMember instanceof IntensiveCareStaffMember) {
				count++;
			}
		}
		return count;
	}

	public double avgSalary() {
	    if (staffMembers.isEmpty()) {
	        return 0.0; // or handle the case differently if needed
	    }

	    double sum = 0.0;
	    int count = 0;

	    for (StaffMember staffMember : staffMembers.values()) {
	        if (staffMember != null) {
	            System.out.println("Adding salary: " + staffMember.getSalary()); // Debug information
	            sum += staffMember.getSalary();
	            count++;
	        }
	    }

	    double average = count > 0 ? sum / count : 0.0;
	    System.out.println("Total salary sum: " + sum); // Debug information
	    System.out.println("Number of staff members: " + count); // Debug information
	    System.out.println("Calculated average salary: " + average); // Debug information
	    
	    return average;
	}


	public boolean isCompliesWithTheMinistryOfHealthStandard() {
		/*
		 * Checks if the hospital complies with the ministry of health standard. a.k.a:
		 * a. more then 50% IntensiveCareStaffMembers b. the average salary of all the
		 * StaffMembers is higher then 10,000
		 */
		double requiredSalary = 10000;
		double requiredPercentOfIntensiveCareStaffMembers = 0.5;
		return (avgSalary() >= requiredSalary && (howManyIntensiveCareStaffMembers()
				/ staffMembers.size()) >= requiredPercentOfIntensiveCareStaffMembers);
	}

	public Doctor AppointANewManager(Department department) {
	    if (department == null) {
	        return null;
	    }

	    // Log current manager details before removal
	    Doctor oldManager = department.getmanager();
	    if (oldManager != null) {
	        System.out.println("Attempting to remove current manager: " + oldManager.getId() + " from Department ID: " + department.getNumber());

	        // Ensure the old manager is in the department's staff list
	        if (department.getStaffMembersList().contains(oldManager)) {
	            System.out.println("Manager is in the staff list. Proceeding with removal.");
	            department.setmanager(null);  // Clear manager field
	            department.removeDoctor(oldManager);  // Remove old manager
	        } else {
	            System.out.println("Manager was not found in the staff list. Skipping removal.");
	        }
	    }

	    // Find the new manager
	    Doctor newManager = getOldestDoctor(department);
	    if (newManager == null) {
	        System.out.println("No suitable new manager found for Department ID: " + department.getNumber());
	        return null;
	    }

	    System.out.println("Appointing new manager with ID: " + newManager.getId() + " for Department ID: " + department.getNumber());
	    newManager.setSalary(newManager.getSalary() + 5000);  // Increase the new manager's salary
	    department.setmanager(newManager);                    // Set the new manager in the department

	    return newManager;
	}



	public Doctor getOldestDoctor(Department department) {
		/*
		 * Finds the doctor from the department that is works the most time, that have
		 * finish internship and them specialization much the department specialization
		 */
		Doctor oldestdoctor = null;
		double oldestAge = Double.MIN_VALUE;
		for (StaffMember staffMember : department.getStaffMembersList()) {
			if (staffMember instanceof Doctor) {
				Doctor doctor = (Doctor) staffMember;
				if (doctor.getSpecialization().equals(department.getSpecialization()) && doctor.isFinishInternship()) {
					if (oldestAge < doctor.getWorkTime()) {
						oldestAge = doctor.getWorkTime();
						oldestdoctor = doctor;
					}
				}
			}
		}
		return oldestdoctor;
	}

	// getters
	public HashMap<Integer, Department> getDepartments() {
		return departments;
	}

	public HashMap<String, MedicalProblem> getMedicalProblems() {
		return medicalProblems;
	}

	public HashMap<Integer, StaffMember> getStaffMembers() {
		return staffMembers;
	}

	public HashMap<Integer, Medication> getMedications() {
		return medications;
	}

	public HashMap<Integer, Patient> getPatients() {
		return patients;
	}

	public HashMap<Integer, Treatment> getTreatments() {
		return treatments;
	}

	public HashMap<Integer, Visit> getVisits() {
		return visits;
	}

	public Department searchDepartmentBySpecialization(Specialization specialization) {
		// search Department that it's specialization much the required specialization
		for (Department department : departments.values()) {
			if (department.getSpecialization().equals(specialization)) {
				return department;
			}
		}
		return null;
	}

	public HashMap<Integer, String> getCredentials() {
		return credentials;
	}

	// setters
	public void setDepartments(HashMap<Integer, Department> departments) {
		this.departments = departments;
	}

	public void setMedicalProblems(HashMap<String, MedicalProblem> medicalProblems) {
		this.medicalProblems = medicalProblems;
	}

	public void setStaffMembers(HashMap<Integer, StaffMember> staffMembers) {
		this.staffMembers = staffMembers;
	}

	public void setMedications(HashMap<Integer, Medication> medications) {
		this.medications = medications;
	}

	public void setPatients(HashMap<Integer, Patient> patients) {
		this.patients = patients;
	}

	public void setTreatments(HashMap<Integer, Treatment> treatments) {
		this.treatments = treatments;
	}

	public void setVisits(HashMap<Integer, Visit> visits) {
		this.visits = visits;
	}

	public void saveState(String filename) {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
			oos.writeObject(instance);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public static void loadState(String filename) {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
			instance = (Hospital) ois.readObject();
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
			instance = new Hospital();
		}
	}

	public String getAllSystemData() {
		StringBuilder allData = new StringBuilder();

		allData.append("Departments:\n");
		for (Department department : departments.values()) {
			allData.append(department.toString()).append("\n");
		}

		allData.append("\nDoctors:\n");
		for (StaffMember staffMember : staffMembers.values()) {
			if (staffMember instanceof Doctor) {
				allData.append(staffMember.toString()).append("\n");
			}
		}

		allData.append("\nNurses:\n");
		for (StaffMember staffMember : staffMembers.values()) {
			if (staffMember instanceof Nurse) {
				allData.append(staffMember.toString()).append("\n");
			}
		}

		allData.append("\nMedications:\n");
		for (Medication medication : medications.values()) {
			allData.append(medication.toString()).append("\n");
		}

		allData.append("\nPatients:\n");
		for (Patient patient : patients.values()) {
			allData.append(patient.toString()).append("\n");
		}

		allData.append("\nTreatments:\n");
		for (Treatment treatment : treatments.values()) {
			allData.append(treatment.toString()).append("\n");
		}

		allData.append("\nVisits:\n");
		for (Visit visit : visits.values()) {
			allData.append(visit.toString()).append("\n");
		}
		allData.append("\nDiseases:\n");
		for (MedicalProblem problem : medicalProblems.values()) {
			if (problem instanceof Disease) {
				allData.append(problem.toString()).append("\n");
			}
		}
		allData.append("\nFractures:\n");
		for (MedicalProblem problem : medicalProblems.values()) {
			if (problem instanceof Fracture) {
				allData.append(problem.toString()).append("\n");
			}
		}

		allData.append("\nInjuries:\n");
		for (MedicalProblem problem : medicalProblems.values()) {
			if (problem instanceof Injury) {
				allData.append(problem.toString()).append("\n");
			}
		}

		return allData.toString();
	}

	public void clearAllData() {
		// Clear all the data structures
		departments.clear();
		medicalProblems.clear();
		staffMembers.clear();
		medications.clear();
		patients.clear();
		treatments.clear();
		visits.clear();
		credentials.clear();

		// Log the action
		System.out.println("All hospital data has been cleared.");
	}

}
