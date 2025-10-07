// HW3_345210470_213515547
package view;

import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.Image;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;

import model.Department;
import model.Disease;
import model.Fracture;
import model.Injury;
import model.IntensiveCareNurse;
import model.MedicalProblem;
import model.Medication;
import model.Nurse;
import model.Patient;
import model.Treatment;
import model.Visit;
import utils.UtilsMethods;
import control.Hospital;
import enums.BiologicalSex;
import enums.HealthFund;
import java.awt.Color;

public class NursePanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private Nurse nurse;
	private JFrame mainFrame;
	private Hospital hospital;
	private JLabel profilePictureLabel;

	// UI components
	private JTextField txtNurseID;
	private JTextField txtNursePhnNum;
	private JTextField txtNurseEmail;
	private JTextField txtNurseBirthday;
	private JTextField txtNurseAddress;
	private JTextField txtNurseStartWorkDate;
	private JTextField txtNurseDept;
	private JTextField txtNurseLicenseNum;

	private JLabel lblNurseFullName;
	private JLabel lblNurseImage;

	private JRadioButton rdbtnYesIntCareNurse;
	private JRadioButton rdbtnNoIntCareNurse;
	private JTextField txtNurseGender;

	public NursePanel(Nurse nurse) {
		this.nurse = nurse;
		this.hospital = Hospital.getInstance();
		System.out.println("Initializing NursePanel for Nurse: " + nurse.getId());

		initialize(); // Ensure all components are initialized
		loadNurseDetails(); // Load details after initialization
	}

	private void initialize() {
		setLayout(null);

		// Load image based on gender
        ImageIcon profilePicture = null;
        if (nurse.getGender().equalsIgnoreCase("M")) {
            profilePicture = new ImageIcon(getClass().getResource("/profileImages/aMaleNurse.jpg"));
        } else if (nurse.getGender().equalsIgnoreCase("F")) {
            profilePicture = new ImageIcon(getClass().getResource("/profileImages/aFemaleNurse.jpg"));
        }
        
        JPanel imageNursePanel = new JPanel();
        imageNursePanel.setBackground(new Color(21, 77, 77));
        imageNursePanel.setBounds(55, 55, 210, 210);
        add(imageNursePanel);
        imageNursePanel.setLayout(null);

        // Create a label to hold the image
        profilePictureLabel = new JLabel(profilePicture);
        profilePictureLabel.setBounds(5, 5, 200, 200);
        imageNursePanel.add(profilePictureLabel);
        profilePictureLabel.setHorizontalAlignment(JLabel.CENTER);

		JLabel lblNurseHeader = new JLabel("WELCOME, NURSE!");
		lblNurseHeader.setBounds(540, 35, 300, 40);
		lblNurseHeader.setHorizontalAlignment(SwingConstants.CENTER);
		lblNurseHeader.setFont(new Font("Baskerville Old Face", Font.PLAIN, 30));
		add(lblNurseHeader);

		JButton btnAddPatient = new JButton("Add Patient");
		btnAddPatient.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnAddPatient.setBounds(980, 200, 250, 35);
		btnAddPatient.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addPatient();
			}
		});
		add(btnAddPatient);

		JButton btnViewData = new JButton("View Data");
		btnViewData.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnViewData.setBounds(980, 350, 250, 35);
		btnViewData.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				viewData();
			}
		});
		add(btnViewData);

		lblNurseFullName = new JLabel("FirstName LastName");
		lblNurseFullName.setBounds(285, 125, 600, 85);
		lblNurseFullName.setVerticalAlignment(SwingConstants.BOTTOM);
		lblNurseFullName.setFont(new Font("Baskerville Old Face", Font.BOLD, 48));
		lblNurseFullName.setHorizontalAlignment(SwingConstants.LEFT);
		add(lblNurseFullName);

		JLabel lblNurseID = new JLabel("ID :");
		lblNurseID.setBounds(330, 270, 205, 20);
		lblNurseID.setHorizontalAlignment(SwingConstants.LEFT);
		lblNurseID.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblNurseID);

		JLabel lblNursePhoneNumber = new JLabel("Phone Number :");
		lblNursePhoneNumber.setBounds(330, 300, 205, 20);
		lblNursePhoneNumber.setHorizontalAlignment(SwingConstants.LEFT);
		lblNursePhoneNumber.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblNursePhoneNumber);

		JLabel lblNurseEmail = new JLabel("Email :");
		lblNurseEmail.setBounds(330, 330, 205, 20);
		lblNurseEmail.setHorizontalAlignment(SwingConstants.LEFT);
		lblNurseEmail.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblNurseEmail);

		JLabel lblNurseBirthday = new JLabel("Birthday :");
		lblNurseBirthday.setBounds(330, 360, 205, 20);
		lblNurseBirthday.setHorizontalAlignment(SwingConstants.LEFT);
		lblNurseBirthday.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblNurseBirthday);

		JLabel lblNurseAddress = new JLabel("Address :");
		lblNurseAddress.setBounds(330, 390, 205, 20);
		lblNurseAddress.setHorizontalAlignment(SwingConstants.LEFT);
		lblNurseAddress.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblNurseAddress);

		JLabel lblNurseGender = new JLabel("Gender :");
		lblNurseGender.setBounds(330, 420, 205, 20);
		lblNurseGender.setHorizontalAlignment(SwingConstants.LEFT);
		lblNurseGender.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblNurseGender);

		JLabel lblNursePersonalDetails = new JLabel("Personal Details :");
		lblNursePersonalDetails.setBounds(310, 232, 190, 28);
		lblNursePersonalDetails.setHorizontalAlignment(SwingConstants.LEFT);
		lblNursePersonalDetails.setFont(new Font("Baskerville Old Face", Font.PLAIN, 25));
		add(lblNursePersonalDetails);

		JLabel lblNurseProfetionalDetails = new JLabel("Professional Details :");
		lblNurseProfetionalDetails.setBounds(310, 452, 225, 28);
		lblNurseProfetionalDetails.setHorizontalAlignment(SwingConstants.LEFT);
		lblNurseProfetionalDetails.setFont(new Font("Baskerville Old Face", Font.PLAIN, 25));
		add(lblNurseProfetionalDetails);

		JLabel lblNurseStartedWorkingOn = new JLabel("Started Working On :");
		lblNurseStartedWorkingOn.setBounds(330, 490, 205, 20);
		lblNurseStartedWorkingOn.setHorizontalAlignment(SwingConstants.LEFT);
		lblNurseStartedWorkingOn.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblNurseStartedWorkingOn);

		JLabel lblNurseDept = new JLabel("Department :");
		lblNurseDept.setBounds(330, 520, 205, 20);
		lblNurseDept.setHorizontalAlignment(SwingConstants.LEFT);
		lblNurseDept.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblNurseDept);

		JLabel lblNurseLicenseNum = new JLabel("License Number :");
		lblNurseLicenseNum.setBounds(330, 550, 205, 20);
		lblNurseLicenseNum.setHorizontalAlignment(SwingConstants.LEFT);
		lblNurseLicenseNum.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblNurseLicenseNum);

		JLabel lblIntensiveCareNurse = new JLabel("Is an Intensive Care Nurse :");
		lblIntensiveCareNurse.setBounds(330, 580, 205, 20);
		lblIntensiveCareNurse.setHorizontalAlignment(SwingConstants.LEFT);
		lblIntensiveCareNurse.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblIntensiveCareNurse);

		txtNurseID = new JTextField();
		txtNurseID.setBounds(545, 270, 205, 20);
		txtNurseID.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(txtNurseID);
		txtNurseID.setColumns(10);

		txtNursePhnNum = new JTextField();
		txtNursePhnNum.setBounds(545, 300, 205, 20);
		txtNursePhnNum.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtNursePhnNum.setColumns(10);
		add(txtNursePhnNum);

		txtNurseEmail = new JTextField();
		txtNurseEmail.setBounds(545, 330, 205, 20);
		txtNurseEmail.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtNurseEmail.setColumns(10);
		add(txtNurseEmail);

		txtNurseBirthday = new JTextField();
		txtNurseBirthday.setBounds(545, 360, 205, 20);
		txtNurseBirthday.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtNurseBirthday.setColumns(10);
		add(txtNurseBirthday);

		txtNurseAddress = new JTextField();
		txtNurseAddress.setBounds(545, 390, 205, 20);
		txtNurseAddress.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtNurseAddress.setColumns(10);
		add(txtNurseAddress);

		txtNurseGender = new JTextField();
		txtNurseGender.setBounds(545, 420, 205, 20);
		txtNurseGender.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtNurseGender.setColumns(10);
		add(txtNurseGender);

		txtNurseStartWorkDate = new JTextField(); // Initialize this to avoid NullPointerException
		txtNurseStartWorkDate.setBounds(545, 490, 205, 20);
		txtNurseStartWorkDate.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtNurseStartWorkDate.setColumns(10);
		add(txtNurseStartWorkDate);

		txtNurseDept = new JTextField(); // Initialize this to avoid NullPointerException
		txtNurseDept.setBounds(545, 520, 205, 20);
		txtNurseDept.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtNurseDept.setColumns(10);
		add(txtNurseDept);

		txtNurseLicenseNum = new JTextField(); // Initialize this to avoid NullPointerException
		txtNurseLicenseNum.setBounds(545, 550, 205, 20);
		txtNurseLicenseNum.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtNurseLicenseNum.setColumns(10);
		add(txtNurseLicenseNum);

		rdbtnYesIntCareNurse = new JRadioButton("YES");
		rdbtnYesIntCareNurse.setBounds(545, 580, 55, 20);
		rdbtnYesIntCareNurse.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		add(rdbtnYesIntCareNurse);

		rdbtnNoIntCareNurse = new JRadioButton("NO");
		rdbtnNoIntCareNurse.setBounds(600, 580, 50, 20);
		rdbtnNoIntCareNurse.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		add(rdbtnNoIntCareNurse);

		JButton btnAddVisitToPatient = new JButton("Add Visit to Patient");
		btnAddVisitToPatient.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnAddVisitToPatient.setBounds(980, 250, 250, 35);
		btnAddVisitToPatient.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				addVisit();
			}
		});
		add(btnAddVisitToPatient);

		JButton btnCheckVisitsBeforeDate = new JButton("Check Visits before Date");
		btnCheckVisitsBeforeDate.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnCheckVisitsBeforeDate.setBounds(980, 300, 250, 35);
		btnCheckVisitsBeforeDate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Date date = getDateFromUser();
					int count = hospital.howManyVisitBefore(date);
					JOptionPane.showMessageDialog(null, "Number of visits before " + date + ": " + count);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		add(btnCheckVisitsBeforeDate);

		JButton btnUpdateDetails = new JButton("Update Details");
		btnUpdateDetails.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateDetails();
			}
		});
		btnUpdateDetails.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnUpdateDetails.setBounds(92, 300, 140, 35);
		add(btnUpdateDetails);

		JButton btnLogOut = new JButton("Log Out");
		btnLogOut.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnLogOut.setBounds(92, 345, 140, 35); // Positioning the button
		btnLogOut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				logOut(); // Call the logOut method when the button is clicked
			}
		});
		add(btnLogOut);
	}

	private void logOut() {
	    try {
	        // Save the state of the hospital before logging out
	        hospital.saveState("hospital_state.dat");

	        // Retrieve the parent frame dynamically
	        JFrame parentFrame = (JFrame) SwingUtilities.getWindowAncestor(this);

	        if (parentFrame != null && parentFrame instanceof MainFrame) {
	            // Dispose of the current MainFrame
	            parentFrame.dispose();

	            // Create a new instance of MainFrame and make it visible
	            MainFrame newMainFrame = new MainFrame();
	            newMainFrame.setVisible(true);
	        } else {
	            JOptionPane.showMessageDialog(this, "Parent frame not found!", "Error", JOptionPane.ERROR_MESSAGE);
	        }

	        JOptionPane.showMessageDialog(this, "You have been logged out successfully!");
	    } catch (Exception e) {
	        JOptionPane.showMessageDialog(this, "An error occurred during log out: " + e.getMessage(), "Log Out Error",
	                JOptionPane.ERROR_MESSAGE);
	    }
	}


	private Date getDateFromUser() {
		String dateStr = JOptionPane.showInputDialog("Enter Date (dd/MM/yyyy):");
		return UtilsMethods.parseDate(dateStr);
	}

	private void loadNurseDetails() {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");

		lblNurseFullName.setText(nurse.getFirstName() + " " + nurse.getLastName());
		txtNurseID.setText(String.valueOf(nurse.getId()));
		txtNursePhnNum.setText(nurse.getPhoneNumber());
		txtNurseEmail.setText(nurse.getEmail());
		txtNurseBirthday.setText(dateFormat.format(nurse.getBirthDate()));
		txtNurseAddress.setText(nurse.getAddress());
		txtNurseStartWorkDate.setText(dateFormat.format(nurse.getWorkStartDate()));
		txtNurseDept.setText(nurse.getDepartments() != null && !nurse.getDepartments().isEmpty()
				? nurse.getDepartments().iterator().next().getName()
				: "");
		txtNurseLicenseNum.setText(String.valueOf(nurse.getLicenseNumber()));

		// Load the nurse's gender into the text field
		txtNurseGender.setText(nurse.getGender());

		rdbtnYesIntCareNurse.setSelected(nurse instanceof IntensiveCareNurse);
		rdbtnNoIntCareNurse.setSelected(!(nurse instanceof IntensiveCareNurse));

	}

	private void addPatient() {
		try {
			// Gather patient information
			int id = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Patient ID:"));
			String firstName = JOptionPane.showInputDialog(this, "Enter Patient First Name:");
			String lastName = JOptionPane.showInputDialog(this, "Enter Patient Last Name:");
			String birthDateString = JOptionPane.showInputDialog(this, "Enter Patient Birth Date (dd/MM/yyyy):");
			String address = JOptionPane.showInputDialog(this, "Enter Patient Address:");
			String phoneNumber = JOptionPane.showInputDialog(this, "Enter Patient Phone Number:");
			String email = JOptionPane.showInputDialog(this, "Enter Patient Email:");

			// Convert the birth date string to a Date object
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date birthDate = dateFormat.parse(birthDateString);

			// Select the patient's health fund and biological sex
			HealthFund[] healthFunds = HealthFund.values();
			HealthFund healthFund = (HealthFund) JOptionPane.showInputDialog(this, "Select Health Fund:", "Health Fund",
					JOptionPane.QUESTION_MESSAGE, null, healthFunds, healthFunds[0]);

			BiologicalSex[] biologicalSexes = BiologicalSex.values();
			BiologicalSex biologicalSex = (BiologicalSex) JOptionPane.showInputDialog(this, "Select Biological Sex:",
					"Biological Sex", JOptionPane.QUESTION_MESSAGE, null, biologicalSexes, biologicalSexes[0]);

			// Convert BiologicalSex to a String for the gender field
			String gender = biologicalSex.toString();

			// Create a new patient instance
			Patient newPatient = new Patient(id, firstName, lastName, birthDate, address, phoneNumber, email, gender,
					healthFund, biologicalSex);

			// Add the patient to the hospital
			if (hospital.addPatient(newPatient)) {
				JOptionPane.showMessageDialog(this, "Patient added successfully!\n" + newPatient);
			} else {
				JOptionPane.showMessageDialog(this, "Failed to add Patient. The ID might already exist.");
			}
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Invalid input! Please enter numeric values where required.");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage());
		}
	}

	private void addVisit() {
		try {
			int visitNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter Visit Number:"));
			Patient patient = getExistingPatientFromUser(); // Method to get patient from user input
			Date startDate = UtilsMethods
					.parseDate(JOptionPane.showInputDialog("Enter Visit Start Date (dd/MM/yyyy):"));
			Date endDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Visit End Date (dd/MM/yyyy):"));

			if (patient == null) {
				JOptionPane.showMessageDialog(null, "Patient not found!", "Error", JOptionPane.ERROR_MESSAGE);
				return;
			}

			HashSet<MedicalProblem> medicalProblemsList = new HashSet<>(); // Optionally, add medical problems
			HashSet<Treatment> treatmentsList = new HashSet<>(); // Optionally, add treatments

			Visit visit = new Visit(visitNumber, patient, startDate, endDate, medicalProblemsList, treatmentsList);
			boolean success = hospital.addVisit(visit);

			if (success) {
				JOptionPane.showMessageDialog(null, "Visit added successfully.");
			} else {
				JOptionPane.showMessageDialog(null, "Failed to add Visit.");
			}
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void viewData() {
		try {
			// Retrieve all system data excluding staff member details
			StringBuilder data = new StringBuilder();

			// Add hospital name and basic information
			data.append("Hospital Data Overview:\n");
			data.append("===================================================\n");

			// Add departments information
			data.append("Departments:\n");
			data.append("---------------------------------------------------\n");
			for (Department department : hospital.getDepartments().values()) {
				data.append("Department ID: ").append(department.getNumber()).append("\n");
				data.append("Name: ").append(department.getName()).append("\n");
				data.append("Location: ").append(department.getLocation()).append("\n");
				data.append("Specialization: ").append(department.getSpecialization()).append("\n");
				data.append("Manager: ")
						.append(department.getmanager() != null ? department.getmanager().getFirstName() : "None")
						.append("\n");
				data.append("---------------------------------------------------\n");
			}

			// Add detailed medical problems information
			data.append("Medical Problems:\n");
			data.append("---------------------------------------------------\n");
			for (MedicalProblem medicalProblem : hospital.getMedicalProblems().values()) {
				data.append("Problem ID: ").append(medicalProblem.getCode()).append("\n");
				data.append("Name: ").append(medicalProblem.getName()).append("\n");
				data.append("Department: ").append(medicalProblem.getDepartment().getName()).append("\n");

				if (medicalProblem instanceof Injury) {
					data.append("Location: ").append(((Injury) medicalProblem).getLocation()).append("\n");
					data.append("Recovery Time: ").append(((Injury) medicalProblem).getCommonRecoveryTime())
							.append(" days\n");
				} else if (medicalProblem instanceof Fracture) {
					data.append("Fracture Location: ").append(((Fracture) medicalProblem).getLocation()).append("\n");
					data.append("Requires Cast: ").append(((Fracture) medicalProblem).isRequiresCast() ? "Yes" : "No")
							.append("\n");
				} else if (medicalProblem instanceof Disease) {
					data.append("Description: ").append(((Disease) medicalProblem).getDescription()).append("\n");
				}
				data.append("---------------------------------------------------\n");
			}

			// Add medications information
			data.append("Medications:\n");
			data.append("---------------------------------------------------\n");
			for (Medication medication : hospital.getMedications().values()) {
				data.append("Medication Code: ").append(medication.getCode()).append("\n");
				data.append("Name: ").append(medication.getName()).append("\n");
				data.append("Dosage: ").append(medication.getDosage()).append(" mg\n");
				data.append("Number of Doses: ").append(medication.getNumberOfDose()).append("\n");
				data.append("---------------------------------------------------\n");
			}

			// Add detailed patient information
			data.append("Patients:\n");
			data.append("---------------------------------------------------\n");
			for (Patient patient : hospital.getPatients().values()) {
				data.append("Patient ID: ").append(patient.getId()).append("\n");
				data.append("Name: ").append(patient.getFirstName()).append(" ").append(patient.getLastName())
						.append("\n");
				data.append("Address: ").append(patient.getAddress()).append("\n");
				data.append("Phone Number: ").append(patient.getPhoneNumber()).append("\n");
				data.append("Email: ").append(patient.getEmail()).append("\n");
				data.append("Health Fund: ").append(patient.getHealthFund()).append("\n");
				data.append("Biological Sex: ").append(patient.getBiologicalSex()).append("\n");
				data.append("---------------------------------------------------\n");
			}

			// Add detailed treatments information
			data.append("Treatments:\n");
			data.append("---------------------------------------------------\n");
			for (Treatment treatment : hospital.getTreatments().values()) {
				data.append("Treatment Serial Number: ").append(treatment.getSerialNumber()).append("\n");
				data.append("Description: ").append(treatment.getDescription()).append("\n");
				if (!treatment.getMedicationsList().isEmpty()) {
					data.append("Medications:\n");
					for (Medication medication : treatment.getMedicationsList()) {
						data.append(" - ").append(medication.getName()).append(", Dosage: ")
								.append(medication.getDosage()).append(" mg\n");
					}
				}
				data.append("---------------------------------------------------\n");
			}

			// Add visits information
			data.append("Visits:\n");
			data.append("---------------------------------------------------\n");
			for (Visit visit : hospital.getVisits().values()) {
				data.append("Visit Number: ").append(visit.getNumber()).append("\n");
				data.append("Patient: ").append(visit.getPatient().getFirstName()).append(" ")
						.append(visit.getPatient().getLastName()).append("\n");
				data.append("Start Date: ").append(visit.getStartDate()).append("\n");
				data.append("End Date: ").append(visit.getEndDate()).append("\n");
				data.append("Medical Problems:\n");
				for (MedicalProblem problem : visit.getMedicalProblemsList()) {
					data.append(" - ").append(problem.getName()).append("\n");
				}
				data.append("Treatments:\n");
				for (Treatment treatment : visit.getTreatmentsList()) {
					data.append(" - ").append(treatment.getDescription()).append("\n");
				}
				data.append("---------------------------------------------------\n");
			}

			// Create a larger JTextArea to display the data
			JTextArea textArea = new JTextArea(40, 100); // Increased to 40 rows, 100 columns
			textArea.setText(data.toString());
			textArea.setEditable(false); // Make the text area read-only

			// Add the JTextArea to a larger JScrollPane
			JScrollPane scrollPane = new JScrollPane(textArea);
			scrollPane.setPreferredSize(new java.awt.Dimension(800, 600)); // Set preferred size for the scroll pane

			// Display the data in a larger scrollable dialog
			JOptionPane.showMessageDialog(this, scrollPane, "System Data", JOptionPane.INFORMATION_MESSAGE);
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "An error occurred while retrieving data: " + ex.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void updateDetails() {
		try {
			// Retrieve and validate the updated information
			String phoneNumber = txtNursePhnNum.getText().trim();
			String email = txtNurseEmail.getText().trim();
			String address = txtNurseAddress.getText().trim();
			int licenseNumber = Integer.parseInt(txtNurseLicenseNum.getText().trim());

			// Parse the birthdate and start work date from the text fields
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date birthDate = dateFormat.parse(txtNurseBirthday.getText().trim());
			Date workStartDate = dateFormat.parse(txtNurseStartWorkDate.getText().trim());

			// Select the nurse's biological sex
			BiologicalSex[] biologicalSexes = BiologicalSex.values();
			BiologicalSex biologicalSex = (BiologicalSex) JOptionPane.showInputDialog(this, "Select Biological Sex:",
					"Biological Sex", JOptionPane.QUESTION_MESSAGE, null, biologicalSexes, biologicalSexes[0]);

			// Derive gender from biological sex
			String gender = biologicalSex.toString();

			// Update the nurse's details
			nurse.setPhoneNumber(phoneNumber);
			nurse.setEmail(email);
			nurse.setAddress(address);
			nurse.setGender(gender);
			nurse.setBirthDate(birthDate);
			nurse.setWorkStartDate(workStartDate);
			nurse.setLicenseNumber(licenseNumber);

			// Update intensive care nurse status if applicable
			if (nurse instanceof IntensiveCareNurse && rdbtnNoIntCareNurse.isSelected()) {
				// Handle changing from IntensiveCareNurse to regular Nurse if needed
			} else if (!(nurse instanceof IntensiveCareNurse) && rdbtnYesIntCareNurse.isSelected()) {
				// Handle changing from regular Nurse to IntensiveCareNurse if needed
			}

			// Save the updated state of the hospital
			hospital.saveState("hospital_state.dat");

			// Refresh the displayed information
			loadNurseDetails();

			// Provide feedback to the user
			JOptionPane.showMessageDialog(this, "Details updated and saved successfully!");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "An error occurred while updating details: " + ex.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private Patient getExistingPatientFromUser() {
		try {
			String patientIdStr = JOptionPane.showInputDialog(this, "Enter Patient ID:");
			int patientId = Integer.parseInt(patientIdStr);
			Patient patient = hospital.getRealPatient(patientId);

			if (patient == null) {
				JOptionPane.showMessageDialog(this, "Patient not found!", "Error", JOptionPane.ERROR_MESSAGE);
			}

			return patient;
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Invalid Patient ID!", "Error", JOptionPane.ERROR_MESSAGE);
			return null;
		}
	}

}
