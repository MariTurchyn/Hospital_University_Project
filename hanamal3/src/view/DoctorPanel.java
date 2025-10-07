// HW3_345210470_213515547
package view;

import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import model.Department;
import model.Disease;
import model.Doctor;
import model.Fracture;
import model.Injury;
import model.IntensiveCareDoctor;
import model.MedicalProblem;
import model.Medication;
import model.Patient;
import model.Treatment;
import model.Visit;
import control.Hospital;
import enums.BiologicalSex;
import enums.Specialization;
import exceptions.NegativeDosageException;
import exceptions.NegativeNumberOfDosesException;
import java.awt.Color;

public class DoctorPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private Doctor doctor;
	private JFrame mainFrame;
	private Hospital hospital;
	private JLabel profilePictureLabel;

	// UI components
	private JTextField txtDocID;
	private JTextField txtDocPhnNum;
	private JTextField txtDocEmail;
	private JTextField txtDocBirthday;
	private JTextField txtDocAddress;
	private JTextField txtDocStartWorkDate;
	private JTextField txtDocDept;
	private JTextField txtDocLicenseNum;
	private JTextField txtDocSpecialization;
	private JTextField txtDocGender;

	private JLabel lblDocFullName;
	private JLabel lblDocImage;

	private JRadioButton rdbtnFinInternship;
	private JRadioButton rdbtnNotFinInternship;
	private JRadioButton rdbtnYesIntCareDoc;
	private JRadioButton rdbtnNoIntCareDoc;

	public DoctorPanel(Doctor doctor) {
		this.doctor = doctor;
		this.hospital = Hospital.getInstance();
		System.out.println("Initializing DoctorPanel for Doctor: " + doctor.getId());

		initialize(); // Ensure all components are initialized
		loadDoctorDetails(); // Load details after initialization
	}

	private void initialize() {
		setLayout(null);

		// Load image based on gender
        ImageIcon profilePicture = null;
        if (doctor.getGender().equalsIgnoreCase("M")) {
            profilePicture = new ImageIcon(getClass().getResource("/profileImages/aMaleDoctor.jpg"));
        } else if (doctor.getGender().equalsIgnoreCase("F")) {
            profilePicture = new ImageIcon(getClass().getResource("/profileImages/aFemaleDoctor.jpg"));
        }
        
        JPanel imageDocPanel = new JPanel();
        imageDocPanel.setBackground(new Color(21, 77, 77));
        imageDocPanel.setBounds(55, 55, 210, 210);
        add(imageDocPanel);
        imageDocPanel.setLayout(null);

        // Create a label to hold the image
        profilePictureLabel = new JLabel(profilePicture);
        profilePictureLabel.setBounds(5, 5, 200, 200);
        imageDocPanel.add(profilePictureLabel);
        profilePictureLabel.setHorizontalAlignment(JLabel.CENTER);

		JLabel lblDocHeader = new JLabel("WELCOME, DOCTOR!");
		lblDocHeader.setBounds(525, 30, 300, 39);
		lblDocHeader.setHorizontalAlignment(SwingConstants.CENTER);
		lblDocHeader.setFont(new Font("Baskerville Old Face", Font.PLAIN, 26));
		add(lblDocHeader);

		JButton btnAddTreatmentToMedicalProblem = new JButton("Add Treatment To Medical Problem");
		btnAddTreatmentToMedicalProblem.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnAddTreatmentToMedicalProblem.setBounds(980, 300, 270, 35);
		btnAddTreatmentToMedicalProblem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addTreatmentToMedicalProblem();
			}
		});
		add(btnAddTreatmentToMedicalProblem);

		JButton btnAddMedicationToTreatment = new JButton("Add Medication to Treatment");
		btnAddMedicationToTreatment.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnAddMedicationToTreatment.setBounds(980, 450, 270, 35);
		btnAddMedicationToTreatment.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addMedicationToTreatment();
			}
		});
		add(btnAddMedicationToTreatment);

		JButton btnAddMedicalProblemToVisit = new JButton("Add Medical Problem to Visit");
		btnAddMedicalProblemToVisit.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnAddMedicalProblemToVisit.setBounds(980, 200, 270, 35);
		btnAddMedicalProblemToVisit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addMedicalProblemToVisit();
			}
		});
		add(btnAddMedicalProblemToVisit);

		JButton btnAddMedication = new JButton("Add Medication");
		btnAddMedication.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnAddMedication.setBounds(980, 400, 270, 35);
		btnAddMedication.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addMedication(); // Correct method name reflecting its purpose
			}
		});
		add(btnAddMedication);

		JButton btnViewData = new JButton("View Data");
		btnViewData.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnViewData.setBounds(980, 550, 270, 35);
		btnViewData.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				viewData();
			}
		});
		add(btnViewData);

		lblDocFullName = new JLabel("FirstName LastName");
		lblDocFullName.setBounds(285, 125, 600, 85);
		lblDocFullName.setVerticalAlignment(SwingConstants.BOTTOM);
		lblDocFullName.setFont(new Font("Baskerville Old Face", Font.BOLD, 48));
		lblDocFullName.setHorizontalAlignment(SwingConstants.LEFT);
		add(lblDocFullName);

		JLabel lblDocID = new JLabel("ID :");
		lblDocID.setBounds(330, 270, 205, 20);
		lblDocID.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocID.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocID);

		JLabel lblDocPhoneNumber = new JLabel("Phone Number :");
		lblDocPhoneNumber.setBounds(330, 300, 205, 20);
		lblDocPhoneNumber.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocPhoneNumber.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocPhoneNumber);

		JLabel lblDocEmail = new JLabel("Email :");
		lblDocEmail.setBounds(330, 330, 205, 20);
		lblDocEmail.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocEmail.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocEmail);

		JLabel lblDocBirthday = new JLabel("Birthday :");
		lblDocBirthday.setBounds(330, 360, 205, 20);
		lblDocBirthday.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocBirthday.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocBirthday);

		JLabel lblDocAddress = new JLabel("Address :");
		lblDocAddress.setBounds(330, 390, 205, 20);
		lblDocAddress.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocAddress.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocAddress);

		JLabel lblDocGender = new JLabel("Gender :");
		lblDocGender.setBounds(330, 420, 205, 20);
		lblDocGender.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocGender.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocGender);

		JLabel lblDocPersonalDetails = new JLabel("Personal Details :");
		lblDocPersonalDetails.setBounds(310, 232, 190, 28);
		lblDocPersonalDetails.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocPersonalDetails.setFont(new Font("Baskerville Old Face", Font.PLAIN, 25));
		add(lblDocPersonalDetails);

		JLabel lblDocProfetionalDetails = new JLabel("Professional Details :");
		lblDocProfetionalDetails.setBounds(310, 452, 245, 28);
		lblDocProfetionalDetails.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocProfetionalDetails.setFont(new Font("Baskerville Old Face", Font.PLAIN, 25));
		add(lblDocProfetionalDetails);

		JLabel lblDocStartedWorkingOn = new JLabel("Started Working On :");
		lblDocStartedWorkingOn.setBounds(330, 490, 205, 20);
		lblDocStartedWorkingOn.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocStartedWorkingOn.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocStartedWorkingOn);

		JLabel lblDocDept = new JLabel("Department :");
		lblDocDept.setBounds(330, 520, 205, 20);
		lblDocDept.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocDept.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocDept);

		JLabel lblDocLicenseNum = new JLabel("License Number :");
		lblDocLicenseNum.setBounds(330, 550, 205, 20);
		lblDocLicenseNum.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocLicenseNum.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocLicenseNum);

		JLabel lblDocFinishedInternship = new JLabel("Finished Internship :");
		lblDocFinishedInternship.setBounds(330, 580, 205, 20);
		lblDocFinishedInternship.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocFinishedInternship.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocFinishedInternship);

		JLabel lblDocSpecialization = new JLabel("Specialization :");
		lblDocSpecialization.setBounds(330, 610, 205, 20);
		lblDocSpecialization.setHorizontalAlignment(SwingConstants.LEFT);
		lblDocSpecialization.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblDocSpecialization);

		JLabel lblIntensiveCareDoc = new JLabel("Is an Intensive Care Doctor :");
		lblIntensiveCareDoc.setBounds(330, 640, 205, 20);
		lblIntensiveCareDoc.setHorizontalAlignment(SwingConstants.LEFT);
		lblIntensiveCareDoc.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(lblIntensiveCareDoc);

		txtDocID = new JTextField();
		txtDocID.setBounds(545, 270, 205, 20);
		txtDocID.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		add(txtDocID);
		txtDocID.setColumns(10);

		txtDocPhnNum = new JTextField();
		txtDocPhnNum.setBounds(545, 300, 205, 20);
		txtDocPhnNum.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtDocPhnNum.setColumns(10);
		add(txtDocPhnNum);

		txtDocEmail = new JTextField();
		txtDocEmail.setBounds(545, 330, 205, 20);
		txtDocEmail.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtDocEmail.setColumns(10);
		add(txtDocEmail);

		txtDocBirthday = new JTextField();
		txtDocBirthday.setBounds(545, 360, 205, 20);
		txtDocBirthday.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtDocBirthday.setColumns(10);
		add(txtDocBirthday);

		txtDocAddress = new JTextField();
		txtDocAddress.setBounds(545, 390, 205, 20);
		txtDocAddress.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtDocAddress.setColumns(10);
		add(txtDocAddress);

		txtDocStartWorkDate = new JTextField();
		txtDocStartWorkDate.setBounds(545, 490, 205, 20);
		txtDocStartWorkDate.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtDocStartWorkDate.setColumns(10);
		add(txtDocStartWorkDate);

		txtDocDept = new JTextField();
		txtDocDept.setBounds(545, 520, 205, 20);
		txtDocDept.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtDocDept.setColumns(10);
		add(txtDocDept);

		txtDocLicenseNum = new JTextField();
		txtDocLicenseNum.setBounds(545, 550, 205, 20);
		txtDocLicenseNum.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtDocLicenseNum.setColumns(10);
		add(txtDocLicenseNum);

		rdbtnFinInternship = new JRadioButton("YES");
		rdbtnFinInternship.setBounds(545, 580, 55, 20);
		rdbtnFinInternship.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		add(rdbtnFinInternship);

		rdbtnNotFinInternship = new JRadioButton("NO");
		rdbtnNotFinInternship.setBounds(600, 580, 50, 20);
		rdbtnNotFinInternship.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		add(rdbtnNotFinInternship);

		txtDocSpecialization = new JTextField();
		txtDocSpecialization.setBounds(545, 610, 205, 20);
		txtDocSpecialization.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtDocSpecialization.setColumns(10);
		add(txtDocSpecialization);

		txtDocGender = new JTextField();
		txtDocGender.setBounds(545, 420, 205, 20);
		txtDocGender.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		txtDocGender.setColumns(10);
		add(txtDocGender);

		rdbtnYesIntCareDoc = new JRadioButton("YES");
		rdbtnYesIntCareDoc.setBounds(545, 640, 55, 20);
		rdbtnYesIntCareDoc.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		add(rdbtnYesIntCareDoc);

		rdbtnNoIntCareDoc = new JRadioButton("NO");
		rdbtnNoIntCareDoc.setBounds(600, 640, 50, 20);
		rdbtnNoIntCareDoc.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		add(rdbtnNoIntCareDoc);

		JButton btnAddTreatment = new JButton("Add Treatment");
		btnAddTreatment.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnAddTreatment.setBounds(980, 250, 270, 35);
		btnAddTreatment.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addTreatment();
			}
		});
		add(btnAddTreatment);

		JButton btnAddTreatmentToVisit = new JButton("Add Treatment to Visit");
		btnAddTreatmentToVisit.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnAddTreatmentToVisit.setBounds(980, 350, 270, 35);
		btnAddTreatmentToVisit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addTreatmentToVisit();
			}
		});
		add(btnAddTreatmentToVisit);

		JButton btnCountMedicationsByDosage = new JButton("Count Medications by Dosage");
		btnCountMedicationsByDosage.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnCountMedicationsByDosage.setBounds(980, 500, 270, 35);
		btnCountMedicationsByDosage.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					double minDosage = getDoubleFromUser("Enter minimum dosage:");
					double maxDosage = getDoubleFromUser("Enter maximum dosage:");
					int count = hospital.countMedications(minDosage, maxDosage);
					JOptionPane.showMessageDialog(null, "Number of medications within dosage range: " + count);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		add(btnCountMedicationsByDosage);

		JButton btnAddMedicalProblem = new JButton("Add Medical Problem");
		btnAddMedicalProblem.setFont(new Font("Baskerville Old Face", Font.PLAIN, 16));
		btnAddMedicalProblem.setBounds(980, 150, 270, 35);
		btnAddMedicalProblem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				addMedicalProblem();
			}
		});
		add(btnAddMedicalProblem);

		JButton btnUpdateDetails = new JButton("Update Details");
		btnUpdateDetails.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				updateDetails();
			}
		});
		btnUpdateDetails.setFont(new Font("Baskerville Old Face", Font.PLAIN, 13));
		btnUpdateDetails.setBounds(92, 300, 140, 35);
		add(btnUpdateDetails);

		JButton btnLogOut = new JButton("Log Out");
		btnLogOut.setFont(new Font("Baskerville Old Face", Font.PLAIN, 13));
		btnLogOut.setBounds(92, 345, 140, 35);
		btnLogOut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				logOut();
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


	private void loadDoctorDetails() {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		lblDocFullName.setText(doctor.getFirstName() + " " + doctor.getLastName());
		txtDocID.setText(String.valueOf(doctor.getId()));
		txtDocPhnNum.setText(doctor.getPhoneNumber());
		txtDocEmail.setText(doctor.getEmail());

		// Use SimpleDateFormat to format the dates
		txtDocBirthday.setText(dateFormat.format(doctor.getBirthDate()));
		txtDocAddress.setText(doctor.getAddress());
		txtDocStartWorkDate.setText(dateFormat.format(doctor.getWorkStartDate()));

		txtDocDept.setText(doctor.getDepartments() != null && !doctor.getDepartments().isEmpty()
				? doctor.getDepartments().iterator().next().getName()
				: "");

		txtDocLicenseNum.setText(String.valueOf(doctor.getLicenseNumber()));
		rdbtnFinInternship.setSelected(doctor.isFinishInternship());
		rdbtnNotFinInternship.setSelected(!doctor.isFinishInternship());
		txtDocSpecialization.setText(doctor.getSpecialization().name());
		txtDocGender.setText(doctor.getGender());
		rdbtnYesIntCareDoc.setSelected(doctor instanceof IntensiveCareDoctor);
		rdbtnNoIntCareDoc.setSelected(!(doctor instanceof IntensiveCareDoctor));
	}

	private Fracture createFracture() {
		String name = JOptionPane.showInputDialog(this, "Enter Fracture Name:");
		String location = JOptionPane.showInputDialog(this, "Enter Fracture Location:");
		boolean requiresCast = JOptionPane.showConfirmDialog(this, "Requires Cast?", "Fracture Details",
				JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
		Department department = selectDepartment();

		// Create and return a new Fracture instance
		return new Fracture(name, department, location, requiresCast);
	}

	private Injury createInjury() {
		String name = JOptionPane.showInputDialog(this, "Enter Injury Name:");
		String location = JOptionPane.showInputDialog(this, "Enter Injury Location:");
		double recoveryTime = Double.parseDouble(JOptionPane.showInputDialog(this, "Enter Common Recovery Time:"));
		Department department = selectDepartment();

		// Create and return a new Injury instance
		return new Injury(name, department, recoveryTime, location);
	}

	private Disease createDisease() {
		String name = JOptionPane.showInputDialog(this, "Enter Disease Name:");
		String description = JOptionPane.showInputDialog(this, "Enter Disease Description:");
		Department department = selectDepartment();

		// Create and return a new Disease instance
		return new Disease(name, department, description);
	}

	// Helper method to select the department
	private Department selectDepartment() {
		Department department = null;
		if (doctor.getDepartments() != null && !doctor.getDepartments().isEmpty()) {
			department = doctor.getDepartments().iterator().next();
		}
		return department;
	}

	private void updateDetails() {
		try {
			// Retrieve and validate the updated information
			String phoneNumber = txtDocPhnNum.getText().trim();
			String email = txtDocEmail.getText().trim();
			String address = txtDocAddress.getText().trim();
			String specialization = txtDocSpecialization.getText().trim();
			int licenseNumber = Integer.parseInt(txtDocLicenseNum.getText().trim());
			boolean isFinishInternship = rdbtnFinInternship.isSelected();

			// Parse the birthdate and start work date from the text fields
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
			Date birthDate = dateFormat.parse(txtDocBirthday.getText().trim());
			Date workStartDate = dateFormat.parse(txtDocStartWorkDate.getText().trim());

			// Select the doctor's biological sex
			BiologicalSex[] biologicalSexes = BiologicalSex.values();
			BiologicalSex biologicalSex = (BiologicalSex) JOptionPane.showInputDialog(this, "Select Biological Sex:",
					"Biological Sex", JOptionPane.QUESTION_MESSAGE, null, biologicalSexes, biologicalSexes[0]);

			// Derive gender from biological sex
			String gender = biologicalSex.toString();

			// Update the doctor's details
			doctor.setPhoneNumber(phoneNumber);
			doctor.setEmail(email);
			doctor.setAddress(address);
			doctor.setGender(gender);
			doctor.setBirthDate(birthDate);
			doctor.setWorkStartDate(workStartDate);
			doctor.setLicenseNumber(licenseNumber);
			doctor.setFinishInternship(isFinishInternship);
			doctor.setSpecialization(Specialization.valueOf(specialization));

			// Save the updated state of the hospital
			hospital.saveState("hospital_state.dat");

			// Refresh the displayed information
			loadDoctorDetails();

			// Provide feedback to the user
			JOptionPane.showMessageDialog(this, "Details updated and saved successfully!");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "An error occurred while updating details: " + ex.getMessage(), "Error",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	private void addTreatment() {
		// Prompt for Treatment details
		int serialNumber = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Treatment Serial Number:"));
		String description = JOptionPane.showInputDialog(this, "Enter Treatment Description:");

		// Create a new Treatment instance
		Treatment treatment = new Treatment(serialNumber, description);

		if (hospital.addTreatment(treatment)) {
			JOptionPane.showMessageDialog(this, "Treatment added successfully!\n" + treatment);
		} else {
			JOptionPane.showMessageDialog(this, "Failed to add Treatment.");
		}
	}

	private void addTreatmentToMedicalProblem() {
		MedicalProblem selectedMedicalProblem = selectMedicalProblem();

		if (selectedMedicalProblem == null) {
			JOptionPane.showMessageDialog(this, "Medical Problem not found!");
			return;
		}

		Treatment selectedTreatment = selectTreatment();

		if (selectedTreatment == null) {
			JOptionPane.showMessageDialog(this, "Treatment not found!");
			return;
		}

		if (selectedMedicalProblem.addTreatment(selectedTreatment)) {
			JOptionPane.showMessageDialog(this,
					"Treatment added to Medical Problem successfully!\n" + selectedTreatment);
		} else {
			JOptionPane.showMessageDialog(this,
					"Failed to add Treatment to Medical Problem. It may already be associated.");
		}
	}

	// Helper method to select an existing Treatment
	private Treatment selectTreatment() {
		String treatmentCodeStr = JOptionPane.showInputDialog(this, "Enter Treatment Serial Number:");
		try {
			int treatmentCode = Integer.parseInt(treatmentCodeStr);
			Treatment selectedTreatment = hospital.getTreatments().get(treatmentCode);
			if (selectedTreatment != null) {
				return selectedTreatment;
			} else {
				JOptionPane.showMessageDialog(this, "Treatment not found!");
				return null;
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Invalid serial number entered!");
			return null;
		}
	}

	private void addMedication() {
		// Prompt for Medication details
		try {
			int code = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Medication Code:"));
			String name = JOptionPane.showInputDialog(this, "Enter Medication Name:");
			double dosage = Double.parseDouble(JOptionPane.showInputDialog(this, "Enter Medication Dosage:"));
			int numberOfDose = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Number of Doses:"));

			// Create a new Medication instance
			Medication medication = new Medication(code, name, dosage, numberOfDose);

			// Add the medication to the hospital
			if (hospital.addMedication(medication)) {
				JOptionPane.showMessageDialog(this, "Medication added successfully!\n" + medication);
			} else {
				JOptionPane.showMessageDialog(this, "Failed to add Medication. The code might already exist.");
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Invalid input! Please enter numeric values where required.");
		} catch (NegativeDosageException | NegativeNumberOfDosesException e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}

	private Medication selectMedication() {

		String[] options = { "Select Existing", "Create New" };
		int choice = JOptionPane.showOptionDialog(this,
				"Would you like to select an existing medication or create a new one?", "Select Medication",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

		if (choice == 0) {
			String medicationCodeStr = JOptionPane.showInputDialog(this, "Enter Medication Code:");
			try {
				int medicationCode = Integer.parseInt(medicationCodeStr);
				Medication selectedMedication = hospital.getMedications().get(medicationCode);
				if (selectedMedication != null) {
					return selectedMedication;
				} else {
					JOptionPane.showMessageDialog(this, "Medication not found!");
					return null;
				}
			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(this, "Invalid code entered!");
				return null;
			}

		} else if (choice == 1) {
			try {
				int code = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Medication Code:"));
				String name = JOptionPane.showInputDialog(this, "Enter Medication Name:");
				double dosage = Double.parseDouble(JOptionPane.showInputDialog(this, "Enter Medication Dosage:"));
				int numberOfDose = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter Number of Doses:"));

				Medication newMedication = new Medication(code, name, dosage, numberOfDose);
				if (hospital.addMedication(newMedication)) {
					JOptionPane.showMessageDialog(this, "New medication created successfully!");
					return newMedication;
				} else {
					JOptionPane.showMessageDialog(this, "Failed to add medication. Code might already exist.");
					return null;
				}
			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(this, "Invalid input! Please try again.");
				return null;
			} catch (NegativeDosageException | NegativeNumberOfDosesException e) {
				JOptionPane.showMessageDialog(this, e.getMessage());
				return null;
			}
		}

		return null; // If the user cancels or no valid choice is made
	}

	private MedicalProblem selectMedicalProblem() {

		String[] options = { "Select Existing", "Create New" };
		int choice = JOptionPane.showOptionDialog(this,
				"Would you like to select an existing medical problem or create a new one?", "Select Medical Problem",
				JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

		if (choice == 0) {
			String problemCodeStr = JOptionPane.showInputDialog(this, "Enter Medical Problem Code:");
			MedicalProblem selectedMedicalProblem = hospital.getMedicalProblems().get(problemCodeStr);
			if (selectedMedicalProblem != null) {
				return selectedMedicalProblem;
			} else {
				JOptionPane.showMessageDialog(this, "Medical problem not found!");
				return null;
			}

		} else if (choice == 1) {
			String[] problemTypes = { "Fracture", "Injury", "Disease" };
			String type = (String) JOptionPane.showInputDialog(this, "Select the type of Medical Problem:",
					"Medical Problem Type", JOptionPane.QUESTION_MESSAGE, null, problemTypes, problemTypes[0]);

			if (type == null) {
				JOptionPane.showMessageDialog(this, "Operation canceled.");
				return null;
			}

			String name = JOptionPane.showInputDialog(this, "Enter Medical Problem Name:");
			Department department = selectDepartment();

			if (type.equals("Fracture")) {
				String location = JOptionPane.showInputDialog(this, "Enter Fracture Location:");
				boolean requiresCast = JOptionPane.showConfirmDialog(this, "Requires Cast?", "Fracture Details",
						JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
				return new Fracture(name, department, location, requiresCast);
			} else if (type.equals("Injury")) {
				String location = JOptionPane.showInputDialog(this, "Enter Injury Location:");
				double recoveryTime = Double
						.parseDouble(JOptionPane.showInputDialog(this, "Enter Common Recovery Time:"));
				return new Injury(name, department, recoveryTime, location);
			} else if (type.equals("Disease")) {
				String description = JOptionPane.showInputDialog(this, "Enter Disease Description:");
				return new Disease(name, department, description);
			}
		}

		return null;
	}

	private void addMedicalProblemToVisit() {
		String visitNumberStr = JOptionPane.showInputDialog(this, "Enter Visit Number:");
		Visit selectedVisit;

		try {
			int visitNumber = Integer.parseInt(visitNumberStr);
			selectedVisit = hospital.getVisits().get(visitNumber);
			if (selectedVisit == null) {
				JOptionPane.showMessageDialog(this, "Visit not found!");
				return;
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Invalid visit number!");
			return;
		}

		MedicalProblem medicalProblem = selectMedicalProblem();

		if (medicalProblem != null) {
			if (selectedVisit.getMedicalProblemsList().contains(medicalProblem)) {
				JOptionPane.showMessageDialog(this, "Medical Problem already exists in the Visit.");
			} else {
				// Add the Medical Problem to the selected Visit
				if (selectedVisit.addMedicalProblem(medicalProblem)) {
					JOptionPane.showMessageDialog(this,
							"Medical Problem added to Visit successfully!\n" + medicalProblem);
				} else {
					JOptionPane.showMessageDialog(this, "Failed to add Medical Problem to Visit.");
				}
			}
		}
	}

	private void addMedicalProblem() {
		String[] options = { "Fracture", "Injury", "Disease" };
		String type = (String) JOptionPane.showInputDialog(this, "Select the type of Medical Problem:",
				"Medical Problem Type", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

		if (type == null) {
			JOptionPane.showMessageDialog(this, "Operation canceled.");
			return;
		}

		MedicalProblem medicalProblem = null;

		if (type.equals("Fracture")) {
			medicalProblem = createFracture();
		} else if (type.equals("Injury")) {
			medicalProblem = createInjury();
		} else if (type.equals("Disease")) {
			medicalProblem = createDisease();
		}

		if (medicalProblem != null && hospital.addMedicalProblem(medicalProblem)) {
			JOptionPane.showMessageDialog(this, "Medical Problem added successfully!\n" + medicalProblem);
		} else {
			JOptionPane.showMessageDialog(this, "Failed to add Medical Problem.");
		}
	}

	private void addMedicationToTreatment() {
		try {
			String treatmentSerialNumberStr = JOptionPane.showInputDialog(this, "Enter Treatment Serial Number:");
			int treatmentSerialNumber = Integer.parseInt(treatmentSerialNumberStr);
			Treatment treatment = hospital.getRealTreatment(treatmentSerialNumber);

			if (treatment == null) {
				JOptionPane.showMessageDialog(this, "Treatment not found!");
				return;
			}

			String medicationCodeStr = JOptionPane.showInputDialog(this, "Enter Medication Code:");
			int medicationCode = Integer.parseInt(medicationCodeStr);
			Medication medication = hospital.getRealMedication(medicationCode);

			if (medication == null) {
				JOptionPane.showMessageDialog(this, "Medication not found!");
				return;
			}

			if (treatment.addMedication(medication)) {
				JOptionPane.showMessageDialog(this, "Medication added to Treatment successfully!");
			} else {
				JOptionPane.showMessageDialog(this, "Medication is already part of this Treatment.");
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Invalid input! Please enter numeric values.");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "An error occurred: " + e.getMessage());
		}
	}

	private void addTreatmentToVisit() {
		try {
			String visitNumberStr = JOptionPane.showInputDialog(this, "Enter Visit Number:");
			int visitNumber = Integer.parseInt(visitNumberStr);
			Visit visit = hospital.getRealVisit(visitNumber);

			if (visit == null) {
				JOptionPane.showMessageDialog(this, "Visit not found!");
				return;
			}

			String treatmentSerialNumberStr = JOptionPane.showInputDialog(this, "Enter Treatment Serial Number:");
			int treatmentSerialNumber = Integer.parseInt(treatmentSerialNumberStr);
			Treatment treatment = hospital.getRealTreatment(treatmentSerialNumber);

			if (treatment == null) {
				JOptionPane.showMessageDialog(this, "Treatment not found!");
				return;
			}

			if (visit.addTreatment(treatment)) {
				JOptionPane.showMessageDialog(this, "Treatment added to Visit successfully!");
			} else {
				JOptionPane.showMessageDialog(this, "Treatment is already part of this Visit.");
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Invalid input! Please enter numeric values.");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "An error occurred: " + e.getMessage());
		}
	}

	private double getDoubleFromUser(String message) {
		String doubleStr = JOptionPane.showInputDialog(message);
		return Double.parseDouble(doubleStr);
	}

	private int getIntFromUser(String message) {
		String input = JOptionPane.showInputDialog(this, message);
		try {
			if (input != null && !input.trim().isEmpty()) {
				return Integer.parseInt(input.trim());
			} else {
				throw new NumberFormatException("Input is empty or null");
			}
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Invalid input: Please enter a numeric value.", "Input Error",
					JOptionPane.ERROR_MESSAGE);
			return -1; // or handle it appropriately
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

}
