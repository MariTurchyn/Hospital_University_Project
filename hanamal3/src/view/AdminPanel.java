// HW3_345210470_213515547
package view;

import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import control.Hospital;
import enums.BiologicalSex;
import enums.HealthFund;
import enums.Specialization;
import exceptions.ObjectDoesNotExist;
import model.Department;
import model.Doctor;
import model.MedicalProblem;
import model.Disease;
import model.Fracture;
import model.Injury;
import model.IntensiveCareDoctor;
import model.IntensiveCareNurse;
import model.Medication;
import model.Nurse;
import model.Patient;
import model.StaffMember;
import model.Treatment;
import model.Visit;
import utils.UtilsMethods;
import javax.swing.Icon;

public class AdminPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private Hospital hospital;
	private JFrame mainFrame;

	public AdminPanel(JFrame mainFrame) {
		this.mainFrame = mainFrame;
		this.hospital = Hospital.getInstance();
		setLayout(null);

		JLabel lblAdminHeader = new JLabel("WELCOME, ADMIN!");
		lblAdminHeader.setHorizontalAlignment(SwingConstants.CENTER);
		lblAdminHeader.setBounds(515, 15, 350, 35);
		lblAdminHeader.setFont(new Font("Baskerville Old Face", Font.PLAIN, 30));
		add(lblAdminHeader);

		JPanel addPanel = new JPanel();
		addPanel.setBackground(new Color(255, 255, 255));
		addPanel.setBounds(120, 60, 320, 30);
		add(addPanel);
		addPanel.setLayout(null);

		JLabel lblAddOperations = new JLabel("Add operations");
		lblAddOperations.setBounds(0, 0, 320, 30);
		addPanel.add(lblAddOperations);
		lblAddOperations.setFont(new Font("Baskerville Old Face", Font.BOLD, 20));
		lblAddOperations.setHorizontalAlignment(SwingConstants.CENTER);

		JPanel removePanel = new JPanel();
		removePanel.setBackground(new Color(255, 255, 255));
		removePanel.setBounds(530, 60, 320, 30);
		add(removePanel);
		removePanel.setLayout(null);

		JLabel lblRemoveOperations = new JLabel("Remove operations");
		lblRemoveOperations.setBounds(0, 0, 320, 30);
		removePanel.add(lblRemoveOperations);
		lblRemoveOperations.setHorizontalAlignment(SwingConstants.CENTER);
		lblRemoveOperations.setFont(new Font("Baskerville Old Face", Font.BOLD, 20));

		JPanel otherPanel = new JPanel();
		otherPanel.setBackground(new Color(255, 255, 255));
		otherPanel.setBounds(940, 60, 320, 30);
		add(otherPanel);
		otherPanel.setLayout(null);

		JLabel lblOtherOperations = new JLabel("Other operations");
		lblOtherOperations.setBounds(0, 0, 320, 30);
		otherPanel.add(lblOtherOperations);
		lblOtherOperations.setHorizontalAlignment(SwingConstants.CENTER);
		lblOtherOperations.setFont(new Font("Baskerville Old Face", Font.BOLD, 20));
		
/********************************************************************************************************************************************************/

		

		

		

		

		

		

		
		
		
/**********************************************************************************************************************************************/
		// Add Doctor
		JPanel addDocPanel = new JPanel();
		addDocPanel.setBackground(new Color(217, 245, 249));
		addDocPanel.setBounds(130, 110, 95, 105);
		add(addDocPanel);
		addDocPanel.setLayout(null);

		JLabel lblAddDoctor = new JLabel("Doctor");
		lblAddDoctor.setBounds(15, 80, 65, 20);
		addDocPanel.add(lblAddDoctor);
		lblAddDoctor.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddDoctor.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));

		ImageIcon AddDocstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/doctor_static.jpg")); // Static image
		ImageIcon AddDocgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/doctor.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddDoc = new JButton(AddDocstaticIcon);
		btnAddDoc.setBounds(15, 10, 65, 65);
		addDocPanel.add(btnAddDoc);

		// Add a MouseListener to handle the hover effect
		btnAddDoc.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddDoc.setIcon(AddDocgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddDoc.setIcon(AddDocstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddDoc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Doctor doc = getNewDoctorFromUser();
					boolean success = hospital.addDoctor(doc);
					System.out.println("Doctor added successfully: " + success);
					if (success) {
						String password = JOptionPane.showInputDialog("Enter password for the doctor:");
						System.out.println("Calling addCredentials for doctor ID: " + doc.getId());
						hospital.addCredentials(doc.getId(), password); // Pass ID directly as int

						// Check if credentials are added
						boolean credentialsAdded = hospital.getCredentials().containsKey(doc.getId());
						System.out.println("Credentials added successfully: " + credentialsAdded);

						if (credentialsAdded) {
							JOptionPane.showMessageDialog(null, "Doctor added and credentials set successfully.");
						} else {
							JOptionPane.showMessageDialog(null,
									"Doctor added, but credentials were not set successfully.");
						}
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add Doctor.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/******************************************************************************************************************************************/
		// Remove Medical Problem
		/*
		 * JButton btnRemoveMedicalProblem = new JButton("Remove Medical Problem");
		 * btnRemoveMedicalProblem.addActionListener(new ActionListener() { public void
		 * actionPerformed(ActionEvent e) { try { MedicalProblem medicalProblem =
		 * getMProblemFromUser(); boolean success =
		 * hospital.removeMedicalProblem(medicalProblem); if (success) {
		 * JOptionPane.showMessageDialog(null, "Medical Problem removed successfully.");
		 * } else { JOptionPane.showMessageDialog(null,
		 * "Failed to remove Medical Problem."); } } catch (Exception ex) {
		 * JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(),
		 * "Error", JOptionPane.ERROR_MESSAGE); } } });
		 * btnRemoveMedicalProblem.setBounds(313, 90, 198, 25);
		 * add(btnRemoveMedicalProblem);
		 */

		/*
		 * // Remove Staff Member JButton btnRemoveStaffMember = new
		 * JButton("Remove Staff Member"); btnRemoveStaffMember.addActionListener(new
		 * ActionListener() { public void actionPerformed(ActionEvent e) { try {
		 * StaffMember staffMember = getStaffMemberFromUser(); boolean success =
		 * hospital.removeStaffMember(staffMember); if (success) {
		 * JOptionPane.showMessageDialog(null, "Staff Member removed successfully."); }
		 * else { JOptionPane.showMessageDialog(null, "Failed to remove Staff Member.");
		 * } } catch (Exception ex) { JOptionPane.showMessageDialog(null,
		 * "An error occurred: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		 * } } }); btnRemoveStaffMember.setBounds(313, 267, 198, 25);
		 * add(btnRemoveStaffMember);
		 */

		
/*************************************************************************************************************************************************/
		
		
/*******************************************************************************************************************************************/
		JPanel addNursePanel = new JPanel();
		addNursePanel.setLayout(null);
		addNursePanel.setBackground(new Color(217, 245, 249));
		addNursePanel.setBounds(233, 110, 95, 105);
		add(addNursePanel);

		JLabel lblAddNurse = new JLabel("Nurse");
		lblAddNurse.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddNurse.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblAddNurse.setBounds(15, 80, 65, 20);
		addNursePanel.add(lblAddNurse);
		
		// Add Nurse
		ImageIcon AddNursestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/nurse_static.jpg")); // Static image
		ImageIcon AddNursegifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/nurse.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddNurse = new JButton(AddNursestaticIcon);
		btnAddNurse.setBounds(15, 10, 65, 65);
		addNursePanel.add(btnAddNurse);
		
		// Add a MouseListener to handle the hover effect
		btnAddNurse.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddNurse.setIcon(AddNursegifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddNurse.setIcon(AddNursestaticIcon); // Change back to static image when not hovering
			}
		});
		
		// Add the action listener
		btnAddNurse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Nurse nurse = getNewNurseFromUser(); // Assuming you have this method similar to getNewDoctorFromUser
					boolean success = hospital.addNurse(nurse);
					System.out.println("Nurse added successfully: " + success);

					if (success) {
						String password = JOptionPane.showInputDialog("Enter password for the nurse:");
						System.out.println("Calling addCredentials for nurse ID: " + nurse.getId());
						hospital.addCredentials(nurse.getId(), password); // Pass ID directly as int

						// Check if credentials are added
						boolean credentialsAdded = hospital.getCredentials().containsKey(nurse.getId());
						System.out.println("Credentials added successfully: " + credentialsAdded);

						if (credentialsAdded) {
							JOptionPane.showMessageDialog(null, "Nurse added and credentials set successfully.");
						} else {
							JOptionPane.showMessageDialog(null,
									"Nurse added, but credentials were not set successfully.");
						}
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add Nurse.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});

/**************************************************************************************************************************************************/
		JPanel addDeptPanel = new JPanel();
		addDeptPanel.setLayout(null);
		addDeptPanel.setBackground(new Color(217, 245, 249));
		addDeptPanel.setBounds(233, 455, 95, 105);
		add(addDeptPanel);

		JLabel lblAddDept = new JLabel("Department");
		lblAddDept.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddDept.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblAddDept.setBounds(5, 80, 85, 20);
		addDeptPanel.add(lblAddDept);
		
		// Add Department
		ImageIcon AddDepartmentstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/dept_static.jpg")); // Static image
		ImageIcon AddDepartmentgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/dept.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddDepartment = new JButton(AddDepartmentstaticIcon);
		btnAddDepartment.setBounds(15, 10, 65, 65);
		addDeptPanel.add(btnAddDepartment);
		
		// Add a MouseListener to handle the hover effect
		btnAddDepartment.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddDepartment.setIcon(AddDepartmentgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddDepartment.setIcon(AddDepartmentstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddDepartment.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Department dept = getNewDepartmentFromUser();
					boolean success = hospital.addDepartment(dept);
					if (success) {
						JOptionPane.showMessageDialog(null, "Department added successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add Department.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/*************************************************************************************************************************************************/
		JPanel addPatientPanel = new JPanel();
		addPatientPanel.setLayout(null);
		addPatientPanel.setBackground(new Color(217, 245, 249));
		addPatientPanel.setBounds(338, 110, 95, 105);
		add(addPatientPanel);

		JLabel lblAddPatient = new JLabel("Patient");
		lblAddPatient.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddPatient.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblAddPatient.setBounds(15, 80, 65, 20);
		addPatientPanel.add(lblAddPatient);
		
		// Add Patient
		ImageIcon AddPatientstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/patient_static.jpg")); // Static image
		ImageIcon AddPatientgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/patient.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddPatient = new JButton(AddPatientstaticIcon);
		btnAddPatient.setBounds(15, 10, 65, 65);
		addPatientPanel.add(btnAddPatient);
		
		// Add a MouseListener to handle the hover effect
		btnAddPatient.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddPatient.setIcon(AddPatientgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddPatient.setIcon(AddPatientstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddPatient.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Patient patient = getPatientFromUser();
					boolean success = hospital.addPatient(patient);
					if (success) {
						JOptionPane.showMessageDialog(null, "Patient added successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add Patient.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/*************************************************************************************************************************************************/
		JPanel addInjuryPanel = new JPanel();
		addInjuryPanel.setLayout(null);
		addInjuryPanel.setBackground(new Color(217, 245, 249));
		addInjuryPanel.setBounds(130, 225, 95, 105);
		add(addInjuryPanel);

		JLabel lblAddInjury = new JLabel("Injury");
		lblAddInjury.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddInjury.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblAddInjury.setBounds(15, 80, 65, 20);
		addInjuryPanel.add(lblAddInjury);
		
		// Add Injury
		ImageIcon AddInjurystaticIcon = new ImageIcon(getClass().getResource("/buttonImages/injury_static.jpg")); // Static image
		ImageIcon AddInjurygifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/injury.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddInjury = new JButton(AddInjurystaticIcon);
		btnAddInjury.setBounds(15, 10, 65, 65);
		addInjuryPanel.add(btnAddInjury);

		// Add a MouseListener to handle the hover effect
		btnAddInjury.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddInjury.setIcon(AddInjurygifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddInjury.setIcon(AddInjurystaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddInjury.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Injury injury = getNewInjuryFromUser();
					boolean success = hospital.addInjury(injury);
					if (success) {
						JOptionPane.showMessageDialog(null, "Injury added successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add Injury.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/************************************************************************************************************************************************/
		JPanel addFracturePanel = new JPanel();
		addFracturePanel.setLayout(null);
		addFracturePanel.setBackground(new Color(217, 245, 249));
		addFracturePanel.setBounds(233, 225, 95, 105);
		add(addFracturePanel);

		JLabel lblAddFracture = new JLabel("Fracture");
		lblAddFracture.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddFracture.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblAddFracture.setBounds(15, 80, 65, 20);
		addFracturePanel.add(lblAddFracture);
		
		// Add Fracture
		ImageIcon AddFracturestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/fracture_static.jpg")); // Static image
		ImageIcon AddFracturegifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/fracture.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddFracture = new JButton(AddFracturestaticIcon);
		btnAddFracture.setBounds(15, 10, 65, 65);
		addFracturePanel.add(btnAddFracture);

		// Add a MouseListener to handle the hover effect
		btnAddFracture.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddFracture.setIcon(AddFracturegifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddFracture.setIcon(AddFracturestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddFracture.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Fracture fracture = getNewFractureFromUser();
					boolean success = hospital.addFracture(fracture);
					if (success) {
						JOptionPane.showMessageDialog(null, "Fracture added successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add Fracture.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/***********************************************************************************************************************************************/
		JPanel addDiseasePanel = new JPanel();
		addDiseasePanel.setLayout(null);
		addDiseasePanel.setBackground(new Color(217, 245, 249));
		addDiseasePanel.setBounds(338, 225, 95, 105);
		add(addDiseasePanel);

		JLabel lblAddDisease = new JLabel("Disease");
		lblAddDisease.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddDisease.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblAddDisease.setBounds(15, 80, 65, 20);
		addDiseasePanel.add(lblAddDisease);
		
		// Add Disease
		ImageIcon AddDiseasestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/disease_static.jpg")); // Static image
		ImageIcon AddDiseasegifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/disease.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddDisease = new JButton(AddDiseasestaticIcon);
		btnAddDisease.setBounds(15, 10, 65, 65);
		addDiseasePanel.add(btnAddDisease);

		// Add a MouseListener to handle the hover effect
		btnAddDisease.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddDisease.setIcon(AddDiseasegifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddDisease.setIcon(AddDiseasestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddDisease.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Disease disease = getNewDiseaseFromUser();
					boolean success = hospital.addDisease(disease);
					if (success) {
						JOptionPane.showMessageDialog(null, "Disease added successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add Disease.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/***************************************************************************************************************************************************/
		JPanel addVisitPanel = new JPanel();
		addVisitPanel.setLayout(null);
		addVisitPanel.setBackground(new Color(217, 245, 249));
		addVisitPanel.setBounds(130, 340, 95, 105);
		add(addVisitPanel);

		JLabel lblAddVisit = new JLabel("Visit");
		lblAddVisit.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddVisit.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblAddVisit.setBounds(15, 80, 65, 20);
		addVisitPanel.add(lblAddVisit);
		
		// Add Visit
		ImageIcon AddVisitstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/visit_static.jpg")); // Static image
		ImageIcon AddVisitgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/visit.gif")); // Animated GIF
		
		// Create the button with the static icon
		JButton btnAddVisit = new JButton(AddVisitstaticIcon);
		btnAddVisit.setBounds(15, 10, 65, 65);
		addVisitPanel.add(btnAddVisit);

		// Add a MouseListener to handle the hover effect
		btnAddVisit.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddVisit.setIcon(AddVisitgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddVisit.setIcon(AddVisitstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddVisit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int visitNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter Visit Number:"));
					Patient patient = getExistingPatientFromUser();
					Date startDate = UtilsMethods
							.parseDate(JOptionPane.showInputDialog("Enter Visit Start Date (dd/MM/yyyy):"));
					Date endDate = UtilsMethods
							.parseDate(JOptionPane.showInputDialog("Enter Visit End Date (dd/MM/yyyy):"));
					HashSet<MedicalProblem> medicalProblemsList = new HashSet<>(); // Optionally, add medical problems
																					// here
					HashSet<Treatment> treatmentsList = new HashSet<>(); // Optionally, add treatments here

					Visit visit = new Visit(visitNumber, patient, startDate, endDate, medicalProblemsList,
							treatmentsList);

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
		});
		
/*************************************************************************************************************************************************/
		JPanel addTreatmentPanel = new JPanel();
		addTreatmentPanel.setLayout(null);
		addTreatmentPanel.setBackground(new Color(217, 245, 249));
		addTreatmentPanel.setBounds(233, 340, 95, 105);
		add(addTreatmentPanel);

		JLabel lblAddTreatment = new JLabel("Treatment");
		lblAddTreatment.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddTreatment.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblAddTreatment.setBounds(5, 80, 85, 20);
		addTreatmentPanel.add(lblAddTreatment);
		
		// Add Treatment
		ImageIcon AddTreatmentstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/treatment_static.jpg")); // Static image
		ImageIcon AddTreatmentgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/treatment.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddTreatment = new JButton(AddTreatmentstaticIcon);
		btnAddTreatment.setBounds(15, 10, 65, 65);
		addTreatmentPanel.add(btnAddTreatment);

		// Add a MouseListener to handle the hover effect
		btnAddTreatment.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddTreatment.setIcon(AddTreatmentgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddTreatment.setIcon(AddTreatmentstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddTreatment.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Treatment treatment = getTreatmentFromUser();
					boolean success = hospital.addTreatment(treatment);
					if (success) {
						JOptionPane.showMessageDialog(null, "Treatment added successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add Treatment.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/**********************************************************************************************************************************************/
		JPanel addMedsPanel = new JPanel();
		addMedsPanel.setLayout(null);
		addMedsPanel.setBackground(new Color(217, 245, 249));
		addMedsPanel.setBounds(338, 340, 95, 105);
		add(addMedsPanel);

		JLabel lblAddMedication = new JLabel("Medication");
		lblAddMedication.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddMedication.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblAddMedication.setBounds(5, 80, 85, 20);
		addMedsPanel.add(lblAddMedication);
		
		// Add Medication
		ImageIcon AddMedicationstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/medicine_static.jpg")); // Static image
		ImageIcon AddMedicationgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/medicine.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddMedication = new JButton(AddMedicationstaticIcon);
		btnAddMedication.setBounds(15, 10, 65, 65);
		addMedsPanel.add(btnAddMedication);

		// Add a MouseListener to handle the hover effect
		btnAddMedication.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddMedication.setIcon(AddMedicationgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddMedication.setIcon(AddMedicationstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddMedication.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Medication meds = getMedicationFromUser();
					boolean success = hospital.addMedication(meds);
					if (success) {
						JOptionPane.showMessageDialog(null, "Medication added successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add medication.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/**********************************************************************************************************************************************************/
		JPanel addNurseToDeptPanel = new JPanel();
		addNurseToDeptPanel.setLayout(null);
		addNurseToDeptPanel.setBackground(new Color(217, 245, 249));
		addNurseToDeptPanel.setBounds(336, 455, 95, 105);
		add(addNurseToDeptPanel);

		JLabel lblNurseTo = new JLabel("Nurse to");
		lblNurseTo.setHorizontalAlignment(SwingConstants.CENTER);
		lblNurseTo.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblNurseTo.setBounds(5, 80, 85, 15);
		addNurseToDeptPanel.add(lblNurseTo);

		JLabel lblDepartment_2 = new JLabel("Department");
		lblDepartment_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblDepartment_2.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblDepartment_2.setBounds(5, 90, 85, 15);
		addNurseToDeptPanel.add(lblDepartment_2);
		
		// Add Nurse to Department
		ImageIcon AddNurseToDeptstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/docornursetodep_static.jpg")); // Static image
		ImageIcon AddNurseToDeptgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/docornursetodep.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddNurseToDept = new JButton(AddNurseToDeptstaticIcon);
		btnAddNurseToDept.setBounds(15, 10, 65, 65);
		addNurseToDeptPanel.add(btnAddNurseToDept);

		// Add a MouseListener to handle the hover effect
		btnAddNurseToDept.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddNurseToDept.setIcon(AddNurseToDeptgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddNurseToDept.setIcon(AddNurseToDeptstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddNurseToDept.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Department dept = getExistingDepartmentFromUser();
					Nurse nurse = getExistingNurseFromUser();
					boolean success = hospital.addNurseToDepartment(dept, nurse);
					if (success) {
						JOptionPane.showMessageDialog(null, "Nurse added successfully to the department.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add nurse to the department.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/********************************************************************************************************************************************************/
		JPanel addDocToDeptPanel = new JPanel();
		addDocToDeptPanel.setLayout(null);
		addDocToDeptPanel.setBackground(new Color(217, 245, 249));
		addDocToDeptPanel.setBounds(130, 455, 95, 105);
		add(addDocToDeptPanel);

		JLabel lblDoctorTo = new JLabel("Doctor to");
		lblDoctorTo.setHorizontalAlignment(SwingConstants.CENTER);
		lblDoctorTo.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblDoctorTo.setBounds(5, 80, 85, 15);
		addDocToDeptPanel.add(lblDoctorTo);

		JLabel lblDepartment_2_1 = new JLabel("Department");
		lblDepartment_2_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblDepartment_2_1.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblDepartment_2_1.setBounds(5, 90, 85, 15);
		addDocToDeptPanel.add(lblDepartment_2_1);
		
		// Add Doctor to Department
		ImageIcon AddDocToDeptstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/docornursetodep_static.jpg")); // Static image
		ImageIcon AddDocToDeptgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/docornursetodep.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddDocToDept = new JButton(AddDocToDeptstaticIcon);
		btnAddDocToDept.setBounds(15, 10, 65, 65);
		addDocToDeptPanel.add(btnAddDocToDept);

		// Add a MouseListener to handle the hover effect
		btnAddDocToDept.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddDocToDept.setIcon(AddDocToDeptgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddDocToDept.setIcon(AddDocToDeptstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddDocToDept.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Department dept = getExistingDepartmentFromUser();
					if (dept == null) {
						JOptionPane.showMessageDialog(null, "Department cannot be null.", "Error",
								JOptionPane.ERROR_MESSAGE);
						return;
					}

					Doctor doc = getExistingDoctorFromUser();
					if (doc == null) {
						JOptionPane.showMessageDialog(null, "Doctor cannot be null.", "Error",
								JOptionPane.ERROR_MESSAGE);
						return;
					}

					boolean success = hospital.addDoctorToDepartment(dept, doc);
					if (success) {
						JOptionPane.showMessageDialog(null, "Doctor added successfully to the department.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add doctor to the department.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/****************************************************************************************************************************************************/
		JPanel addICUDocPanel = new JPanel();
		addICUDocPanel.setLayout(null);
		addICUDocPanel.setBackground(new Color(217, 245, 249));
		addICUDocPanel.setBounds(179, 570, 95, 105);
		add(addICUDocPanel);

		JLabel lblAddICUDoctor = new JLabel("ICU Doctor");
		lblAddICUDoctor.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddICUDoctor.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblAddICUDoctor.setBounds(10, 80, 75, 20);
		addICUDocPanel.add(lblAddICUDoctor);
		
		// Add Intensive Care Doctor
		ImageIcon AddIntensiveCareDocstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/ICUdoctor_static.jpg")); // Static image
		ImageIcon AddIntensiveCareDocgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/ICUdoctor.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddIntensiveCareDoc = new JButton(AddIntensiveCareDocstaticIcon);
		btnAddIntensiveCareDoc.setBounds(15, 10, 65, 65);
		addICUDocPanel.add(btnAddIntensiveCareDoc);

		// Add a MouseListener to handle the hover effect
		btnAddIntensiveCareDoc.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddIntensiveCareDoc.setIcon(AddIntensiveCareDocgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddIntensiveCareDoc.setIcon(AddIntensiveCareDocstaticIcon); // Change back to static image when not
																				// hovering
			}
		});

		// Add the action listener
		btnAddIntensiveCareDoc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					IntensiveCareDoctor doc = getIntensiveCareDoctorFromUser();

					boolean success = hospital.addIntensiveCareDoctor(doc);
					System.out.println("Doctor added successfully: " + success);
					if (success) {
						String password = JOptionPane.showInputDialog("Enter password for the doctor:");
						System.out.println("Calling addCredentials for doctor ID: " + doc.getId());
						hospital.addCredentials(doc.getId(), password); // Pass ID directly as int

						// Check if credentials are added
						boolean credentialsAdded = hospital.getCredentials().containsKey(doc.getId());
						System.out.println("Credentials added successfully: " + credentialsAdded);

						if (credentialsAdded) {
							JOptionPane.showMessageDialog(null, "Doctor added and credentials set successfully.");
						} else {
							JOptionPane.showMessageDialog(null,
									"Doctor added, but credentials were not set successfully.");
						}
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add Doctor.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/*****************************************************************************************************************************************/
		JPanel addICUNursePanel = new JPanel();
		addICUNursePanel.setLayout(null);
		addICUNursePanel.setBackground(new Color(217, 245, 249));
		addICUNursePanel.setBounds(284, 570, 95, 105);
		add(addICUNursePanel);

		JLabel lblAddICUNurse = new JLabel("ICU Nurse");
		lblAddICUNurse.setHorizontalAlignment(SwingConstants.CENTER);
		lblAddICUNurse.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblAddICUNurse.setBounds(10, 80, 75, 20);
		addICUNursePanel.add(lblAddICUNurse);
		
		// Add Intensive Care Nurse
		ImageIcon AddIntensiveCareNursestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/ICUnurse_static.jpg")); // Static image
		ImageIcon AddIntensiveCareNursegifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/ICUnurse.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAddIntensiveCareNurse = new JButton(AddIntensiveCareNursestaticIcon);
		btnAddIntensiveCareNurse.setBounds(10, 11, 65, 65);
		addICUNursePanel.add(btnAddIntensiveCareNurse);
		
		// Add a MouseListener to handle the hover effect
		btnAddIntensiveCareNurse.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAddIntensiveCareNurse.setIcon(AddIntensiveCareNursegifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAddIntensiveCareNurse.setIcon(AddIntensiveCareNursestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAddIntensiveCareNurse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					IntensiveCareNurse nurse = getIntensiveCareNurseFromUser();

					boolean success = hospital.addIntensiveCareNurse(nurse);
					System.out.println("Nurse added successfully: " + success);
					if (success) {
						String password = JOptionPane.showInputDialog("Enter password for the nurse:");
						System.out.println("Calling addCredentials for nurse ID: " + nurse.getId());
						hospital.addCredentials(nurse.getId(), password); // Pass ID directly as int

						// Check if credentials are added
						boolean credentialsAdded = hospital.getCredentials().containsKey(nurse.getId());
						System.out.println("Credentials added successfully: " + credentialsAdded);

						if (credentialsAdded) {
							JOptionPane.showMessageDialog(null, "Nurse added and credentials set successfully.");
						} else {
							JOptionPane.showMessageDialog(null,
									"Nurse added, but credentials were not set successfully.");
						}
					} else {
						JOptionPane.showMessageDialog(null, "Failed to add Nurse.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/***********************************************************************************************************************************************/
		JPanel rmvDocPanel = new JPanel();
		rmvDocPanel.setBackground(new Color(217, 245, 249));
		rmvDocPanel.setBounds(540, 110, 95, 105);
		add(rmvDocPanel);
		rmvDocPanel.setLayout(null);

		JLabel lblRmvDoctor = new JLabel("Doctor");
		lblRmvDoctor.setHorizontalAlignment(SwingConstants.CENTER);
		lblRmvDoctor.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblRmvDoctor.setBounds(15, 80, 65, 20);
		rmvDocPanel.add(lblRmvDoctor);
		
		ImageIcon RemoveDocstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/doctor_static.jpg")); // Static image
		ImageIcon RemoveDocgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/doctor.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnRemoveDoc = new JButton(RemoveDocstaticIcon);
		btnRemoveDoc.setBounds(15, 10, 65, 65);
		rmvDocPanel.add(btnRemoveDoc);

		// Add a MouseListener to handle the hover effect
		btnRemoveDoc.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRemoveDoc.setIcon(RemoveDocgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRemoveDoc.setIcon(RemoveDocstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnRemoveDoc.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Doctor doc = getExistingDoctorFromUser();
					boolean success = hospital.removeDoctor(doc);
					if (success) {
						JOptionPane.showMessageDialog(null, "Doctor removed successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to remove Doctor.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/******************************************************************************************************************************************/
		JPanel rmvNursePanel = new JPanel();
		rmvNursePanel.setBackground(new Color(217, 245, 249));
		rmvNursePanel.setLayout(null);
		rmvNursePanel.setBounds(643, 110, 95, 105);
		add(rmvNursePanel);

		JLabel lblRmvNurse = new JLabel("Nurse");
		lblRmvNurse.setHorizontalAlignment(SwingConstants.CENTER);
		lblRmvNurse.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblRmvNurse.setBounds(15, 80, 65, 20);
		rmvNursePanel.add(lblRmvNurse);
		
		// Remove Nurse
		ImageIcon RemoveNursestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/nurse_static.jpg")); // Static image
		ImageIcon RemoveNursegifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/nurse.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnRemoveNurse = new JButton(RemoveNursestaticIcon);
		btnRemoveNurse.setBounds(15, 10, 65, 65);
		rmvNursePanel.add(btnRemoveNurse);

		// Add a MouseListener to handle the hover effect
		btnRemoveNurse.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRemoveNurse.setIcon(RemoveNursegifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRemoveNurse.setIcon(RemoveNursestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnRemoveNurse.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Nurse nurse = getExistingNurseFromUser();
					boolean success = hospital.removeNurse(nurse);
					if (success) {
						JOptionPane.showMessageDialog(null, "Nurse removed successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to remove Nurse.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		remove(btnRemoveNurse);
		
/*******************************************************************************************************************************/
		JPanel rmvInjuryPanel = new JPanel();
		rmvInjuryPanel.setBackground(new Color(217, 245, 249));
		rmvInjuryPanel.setLayout(null);
		rmvInjuryPanel.setBounds(540, 225, 95, 105);
		add(rmvInjuryPanel);

		JLabel lblRmvInjury = new JLabel("Injury");
		lblRmvInjury.setHorizontalAlignment(SwingConstants.CENTER);
		lblRmvInjury.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblRmvInjury.setBounds(15, 80, 65, 20);
		rmvInjuryPanel.add(lblRmvInjury);
		
		// Remove Injury
		ImageIcon RemoveInjurystaticIcon = new ImageIcon(getClass().getResource("/buttonImages/injury_static.jpg")); // Static image
		ImageIcon RemoveInjurygifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/injury.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnRemoveInjury = new JButton(RemoveInjurystaticIcon);
		btnRemoveInjury.setBounds(15, 10, 65, 65);
		rmvInjuryPanel.add(btnRemoveInjury);

		// Add a MouseListener to handle the hover effect
		btnRemoveInjury.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRemoveInjury.setIcon(RemoveInjurygifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRemoveInjury.setIcon(RemoveInjurystaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnRemoveInjury.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Injury injury = getExistingInjuryFromUser();
					boolean success = hospital.removeInjury(injury);
					if (success) {
						JOptionPane.showMessageDialog(null, "Injury removed successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to remove Injury.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/****************************************************************************************************************************************/
		JPanel rmvFracturePanel = new JPanel();
		rmvFracturePanel.setBackground(new Color(217, 245, 249));
		rmvFracturePanel.setLayout(null);
		rmvFracturePanel.setBounds(643, 225, 95, 105);
		add(rmvFracturePanel);

		JLabel lblRmvFracture = new JLabel("Fracture");
		lblRmvFracture.setHorizontalAlignment(SwingConstants.CENTER);
		lblRmvFracture.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblRmvFracture.setBounds(15, 80, 65, 20);
		rmvFracturePanel.add(lblRmvFracture);
		
		// Remove Fracture
		ImageIcon RemoveFracturestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/fracture_static.jpg")); // Static image
		ImageIcon RemoveFracturegifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/fracture.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnRemoveFracture = new JButton(RemoveFracturestaticIcon);
		btnRemoveFracture.setBounds(15, 10, 65, 65);
		rmvFracturePanel.add(btnRemoveFracture);

		// Add a MouseListener to handle the hover effect
		btnRemoveFracture.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRemoveFracture.setIcon(RemoveFracturegifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRemoveFracture.setIcon(RemoveFracturestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnRemoveFracture.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Fracture fracture = getExistingFractureFromUser();
					boolean success = hospital.removeFracture(fracture);
					if (success) {
						JOptionPane.showMessageDialog(null, "Fracture removed successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to remove Fracture.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/************************************************************************************************************************************/
		JPanel rmvDiseasePanel = new JPanel();
		rmvDiseasePanel.setBackground(new Color(217, 245, 249));
		rmvDiseasePanel.setLayout(null);
		rmvDiseasePanel.setBounds(745, 225, 95, 105);
		add(rmvDiseasePanel);

		JLabel lblRmvDisease = new JLabel("Disease");
		lblRmvDisease.setHorizontalAlignment(SwingConstants.CENTER);
		lblRmvDisease.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblRmvDisease.setBounds(15, 80, 65, 20);
		rmvDiseasePanel.add(lblRmvDisease);
		
		// Remove Disease
		ImageIcon RemoveDiseasestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/disease_static.jpg")); // Static image
		ImageIcon RemoveDiseasegifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/disease.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnRemoveDisease = new JButton(RemoveDiseasestaticIcon);
		btnRemoveDisease.setBounds(15, 10, 65, 65);
		rmvDiseasePanel.add(btnRemoveDisease);

		// Add a MouseListener to handle the hover effect
		btnRemoveDisease.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRemoveDisease.setIcon(RemoveDiseasegifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRemoveDisease.setIcon(RemoveDiseasestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnRemoveDisease.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Disease disease = getExistingDiseaseFromUser();
					boolean success = hospital.removeDisease(disease);
					if (success) {
						JOptionPane.showMessageDialog(null, "Disease removed successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to remove Disease.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/********************************************************************************************************************************************/
		JPanel rmvMedsPanel = new JPanel();
		rmvMedsPanel.setBackground(new Color(217, 245, 249));
		rmvMedsPanel.setLayout(null);
		rmvMedsPanel.setBounds(745, 340, 95, 105);
		add(rmvMedsPanel);

		JLabel lblRmvMedication = new JLabel("Medication");
		lblRmvMedication.setHorizontalAlignment(SwingConstants.CENTER);
		lblRmvMedication.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblRmvMedication.setBounds(5, 80, 85, 20);
		rmvMedsPanel.add(lblRmvMedication);
		
		// Remove Medication
		ImageIcon RemoveMedsstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/medicine_static.jpg")); // Static image
		ImageIcon RemoveMedsgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/medicine.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnRemoveMeds = new JButton(RemoveMedsstaticIcon);
		btnRemoveMeds.setBounds(15, 10, 65, 65);
		rmvMedsPanel.add(btnRemoveMeds);

		// Add a MouseListener to handle the hover effect
		btnRemoveMeds.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRemoveMeds.setIcon(RemoveMedsgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRemoveMeds.setIcon(RemoveMedsstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnRemoveMeds.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Medication meds = getMedicationFromUser();
					boolean success = hospital.removeMedication(meds);
					if (success) {
						JOptionPane.showMessageDialog(null, "Medication removed successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to remove Medication.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/****************************************************************************************************************************************/
		JPanel rmvDeptPanel = new JPanel();
		rmvDeptPanel.setBackground(new Color(217, 245, 249));
		rmvDeptPanel.setLayout(null);
		rmvDeptPanel.setBounds(643, 455, 95, 105);
		add(rmvDeptPanel);

		JLabel lblRmvDept = new JLabel("Department");
		lblRmvDept.setHorizontalAlignment(SwingConstants.CENTER);
		lblRmvDept.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblRmvDept.setBounds(5, 80, 85, 20);
		rmvDeptPanel.add(lblRmvDept);
		
		// Remove Department
		ImageIcon RemoveDeptstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/dept_static.jpg")); // Static image
		ImageIcon RemoveDeptgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/dept.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnRemoveDept = new JButton(RemoveDeptstaticIcon);
		btnRemoveDept.setBounds(15, 10, 65, 65);
		rmvDeptPanel.add(btnRemoveDept);

		// Add a MouseListener to handle the hover effect
		btnRemoveDept.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRemoveDept.setIcon(RemoveDeptgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRemoveDept.setIcon(RemoveDeptstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnRemoveDept.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Department dept = getDepartmentFromUser();
					boolean success = hospital.removeDepartment(dept);
					if (success) {
						JOptionPane.showMessageDialog(null, "Department removed successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to remove department.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/*****************************************************************************************************************************************/
		JPanel rmvPatientPanel = new JPanel();
		rmvPatientPanel.setBackground(new Color(217, 245, 249));
		rmvPatientPanel.setLayout(null);
		rmvPatientPanel.setBounds(745, 110, 95, 105);
		add(rmvPatientPanel);

		JLabel lblRmvPatient = new JLabel("Patient");
		lblRmvPatient.setHorizontalAlignment(SwingConstants.CENTER);
		lblRmvPatient.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblRmvPatient.setBounds(15, 80, 65, 20);
		rmvPatientPanel.add(lblRmvPatient);
		
		// Remove Patient
		ImageIcon RemovePatientstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/patient_static.jpg")); // Static image
		ImageIcon RemovePatientgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/patient.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnRemovePatient = new JButton(RemovePatientstaticIcon);
		btnRemovePatient.setBounds(15, 10, 65, 65);
		rmvPatientPanel.add(btnRemovePatient);

		// Add a MouseListener to handle the hover effect
		btnRemovePatient.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRemovePatient.setIcon(RemovePatientgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRemovePatient.setIcon(RemovePatientstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnRemovePatient.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Patient patient = getExistingPatientFromUser();
					boolean success = hospital.removePatient(patient);
					if (success) {
						JOptionPane.showMessageDialog(null, "Patient removed successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to remove Patient.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/**********************************************************************************************************************************************/
		JPanel rmvTreatmentPanel = new JPanel();
		rmvTreatmentPanel.setBackground(new Color(217, 245, 249));
		rmvTreatmentPanel.setLayout(null);
		rmvTreatmentPanel.setBounds(643, 340, 95, 105);
		add(rmvTreatmentPanel);

		JLabel lblRmvTreatment = new JLabel("Treatment");
		lblRmvTreatment.setHorizontalAlignment(SwingConstants.CENTER);
		lblRmvTreatment.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblRmvTreatment.setBounds(5, 80, 85, 20);
		rmvTreatmentPanel.add(lblRmvTreatment);
		
		// Remove Treatment
		ImageIcon RemoveTreatmentstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/treatment_static.jpg")); // Static image
		ImageIcon RemoveTreatmentgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/treatment.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnRemoveTreatment = new JButton(RemoveTreatmentstaticIcon);
		btnRemoveTreatment.setBounds(15, 10, 65, 65);
		rmvTreatmentPanel.add(btnRemoveTreatment);

		// Add a MouseListener to handle the hover effect
		btnRemoveTreatment.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRemoveTreatment.setIcon(RemoveTreatmentgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRemoveTreatment.setIcon(RemoveTreatmentstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnRemoveTreatment.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Treatment treatment = getExistingTreatmentFromUser();
					boolean success = hospital.removeTreatment(treatment);
					if (success) {
						JOptionPane.showMessageDialog(null, "Treatment removed successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to remove Treatment.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/******************************************************************************************************************************************/
		JPanel rmvVisitPanel = new JPanel();
		rmvVisitPanel.setBackground(new Color(217, 245, 249));
		rmvVisitPanel.setLayout(null);
		rmvVisitPanel.setBounds(540, 340, 95, 105);
		add(rmvVisitPanel);

		JLabel lblRmvVisit = new JLabel("Visit");
		lblRmvVisit.setHorizontalAlignment(SwingConstants.CENTER);
		lblRmvVisit.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblRmvVisit.setBounds(15, 80, 65, 20);
		rmvVisitPanel.add(lblRmvVisit);
		
		// Remove Visit
		ImageIcon RemoveVisitstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/visit_static.jpg")); // Static image
		ImageIcon RemoveVisitgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/visit.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnRemoveVisit = new JButton(RemoveVisitstaticIcon);
		btnRemoveVisit.setBounds(15, 10, 65, 65);
		rmvVisitPanel.add(btnRemoveVisit);

		// Add a MouseListener to handle the hover effect
		btnRemoveVisit.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnRemoveVisit.setIcon(RemoveVisitgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnRemoveVisit.setIcon(RemoveVisitstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnRemoveVisit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Visit visit = getExistingVisitFromUser();
					boolean success = hospital.removeVisit(visit);
					if (success) {
						JOptionPane.showMessageDialog(null, "Visit removed successfully.");
					} else {
						JOptionPane.showMessageDialog(null, "Failed to remove Visit.");
					}
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/**********************************************************************************************************************************************/
		JPanel othrVstBfrD8Panel = new JPanel();
		othrVstBfrD8Panel.setBackground(new Color(217, 245, 249));
		othrVstBfrD8Panel.setLayout(null);
		othrVstBfrD8Panel.setBounds(950, 225, 95, 105);
		add(othrVstBfrD8Panel);

		JLabel lblVisitBfrDate_2 = new JLabel("Before Date");
		lblVisitBfrDate_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblVisitBfrDate_2.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblVisitBfrDate_2.setBounds(5, 90, 85, 15);
		othrVstBfrD8Panel.add(lblVisitBfrDate_2);

		JLabel lblVisitBfrDate_1 = new JLabel("Visits");
		lblVisitBfrDate_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblVisitBfrDate_1.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblVisitBfrDate_1.setBounds(5, 80, 85, 15);
		othrVstBfrD8Panel.add(lblVisitBfrDate_1);
		
		// Check Visits before Date
		ImageIcon CheckVisitsBeforeDatestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/visitbfrdate_static.jpg")); // Static image
		ImageIcon CheckVisitsBeforeDategifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/visitbfrdate.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnCheckVisitsBeforeDate = new JButton(CheckVisitsBeforeDatestaticIcon);
		btnCheckVisitsBeforeDate.setBounds(15, 10, 65, 65);
		othrVstBfrD8Panel.add(btnCheckVisitsBeforeDate);

		// Add a MouseListener to handle the hover effect
		btnCheckVisitsBeforeDate.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnCheckVisitsBeforeDate.setIcon(CheckVisitsBeforeDategifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnCheckVisitsBeforeDate.setIcon(CheckVisitsBeforeDatestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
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
		
/***********************************************************************************************************************************************/
		JPanel othrMedsByDosagePanel = new JPanel();
		othrMedsByDosagePanel.setLayout(null);
		othrMedsByDosagePanel.setBackground(new Color(217, 245, 249));
		othrMedsByDosagePanel.setBounds(950, 110, 95, 105);
		add(othrMedsByDosagePanel);

		JLabel lblMedsByDosage_2 = new JLabel("By Dosage");
		lblMedsByDosage_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblMedsByDosage_2.setFont(new Font("Baskerville Old Face", Font.BOLD, 13));
		lblMedsByDosage_2.setBounds(5, 90, 85, 15);
		othrMedsByDosagePanel.add(lblMedsByDosage_2);

		JLabel lblMedication = new JLabel("Medication");
		lblMedication.setHorizontalAlignment(SwingConstants.CENTER);
		lblMedication.setFont(new Font("Baskerville Old Face", Font.BOLD, 13));
		lblMedication.setBounds(5, 80, 85, 15);
		othrMedsByDosagePanel.add(lblMedication);
		
		// Count Medications by Dosage
		ImageIcon CountMedicationsByDosagestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/dosage_static.jpg")); // Static image
		ImageIcon CountMedicationsByDosagegifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/dosage.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnCountMedicationsByDosage = new JButton(CountMedicationsByDosagestaticIcon);
		btnCountMedicationsByDosage.setBounds(15, 10, 65, 65);
		othrMedsByDosagePanel.add(btnCountMedicationsByDosage);

		// Add a MouseListener to handle the hover effect
		btnCountMedicationsByDosage.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnCountMedicationsByDosage.setIcon(CountMedicationsByDosagegifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnCountMedicationsByDosage.setIcon(CountMedicationsByDosagestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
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
		
/***************************************************************************************************************************************/
		JPanel othrDocSpecializationPanel = new JPanel();
		othrDocSpecializationPanel.setLayout(null);
		othrDocSpecializationPanel.setBackground(new Color(217, 245, 249));
		othrDocSpecializationPanel.setBounds(1155, 110, 95, 105);
		add(othrDocSpecializationPanel);

		JLabel lblDocsBySpecialization = new JLabel("Doctors By ");
		lblDocsBySpecialization.setHorizontalAlignment(SwingConstants.CENTER);
		lblDocsBySpecialization.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblDocsBySpecialization.setBounds(5, 80, 85, 15);
		othrDocSpecializationPanel.add(lblDocsBySpecialization);

		JLabel lblSpecialization = new JLabel("Specialization");
		lblSpecialization.setHorizontalAlignment(SwingConstants.CENTER);
		lblSpecialization.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblSpecialization.setBounds(5, 90, 85, 15);
		othrDocSpecializationPanel.add(lblSpecialization);

		// Doctors by Specialization
		ImageIcon DoctorsBySpecializationstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/id_static.jpg")); // Static image
		ImageIcon DoctorsBySpecializationgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/id.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnDoctorsBySpecialization = new JButton(DoctorsBySpecializationstaticIcon);
		btnDoctorsBySpecialization.setBounds(15, 10, 65, 65);
		othrDocSpecializationPanel.add(btnDoctorsBySpecialization);

		// Add a MouseListener to handle the hover effect
		btnDoctorsBySpecialization.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnDoctorsBySpecialization.setIcon(DoctorsBySpecializationgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnDoctorsBySpecialization.setIcon(DoctorsBySpecializationstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnDoctorsBySpecialization.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Specialization specialization = getSpecializationFromUser();
					int count = hospital.getNumberOfDoctorsBySpecialization().get(specialization);
					JOptionPane.showMessageDialog(null,
							"Number of doctors with specialization " + specialization + ": " + count);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/*********************************************************************************************************************************************/
		JPanel othrICUStaffCountPanel = new JPanel();
		othrICUStaffCountPanel.setLayout(null);
		othrICUStaffCountPanel.setBackground(new Color(217, 245, 249));
		othrICUStaffCountPanel.setBounds(1053, 110, 95, 105);
		add(othrICUStaffCountPanel);

		JLabel lblIcuStaffCount_2 = new JLabel("Count");
		lblIcuStaffCount_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblIcuStaffCount_2.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblIcuStaffCount_2.setBounds(5, 90, 85, 15);
		othrICUStaffCountPanel.add(lblIcuStaffCount_2);

		JLabel lblIcuStaffCount_1 = new JLabel("ICU Staff");
		lblIcuStaffCount_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblIcuStaffCount_1.setFont(new Font("Baskerville Old Face", Font.BOLD, 14));
		lblIcuStaffCount_1.setBounds(5, 80, 85, 15);
		othrICUStaffCountPanel.add(lblIcuStaffCount_1);
		
		// Intensive Care Staff Count
		ImageIcon IntensiveCareStaffCountstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/docornursetodep_static.jpg")); // Static image
		ImageIcon IntensiveCareStaffCountgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/docornursetodep.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnIntensiveCareStaffCount = new JButton(IntensiveCareStaffCountstaticIcon);
		btnIntensiveCareStaffCount.setBounds(15, 10, 65, 65);
		othrICUStaffCountPanel.add(btnIntensiveCareStaffCount);

		// Add a MouseListener to handle the hover effect
		btnIntensiveCareStaffCount.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnIntensiveCareStaffCount.setIcon(IntensiveCareStaffCountgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnIntensiveCareStaffCount.setIcon(IntensiveCareStaffCountstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnIntensiveCareStaffCount.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int count = hospital.howManyIntensiveCareStaffMembers();
					JOptionPane.showMessageDialog(null, "Number of Intensive Care Staff Members: " + count);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/************************************************************************************************************************************/
		JPanel othrAverageSalaryPanel = new JPanel();
		othrAverageSalaryPanel.setLayout(null);
		othrAverageSalaryPanel.setBackground(new Color(217, 245, 249));
		othrAverageSalaryPanel.setBounds(1053, 225, 95, 105);
		add(othrAverageSalaryPanel);

		JLabel lblAverageStaffSalary = new JLabel("Average Salary");
		lblAverageStaffSalary.setHorizontalAlignment(SwingConstants.CENTER);
		lblAverageStaffSalary.setFont(new Font("Baskerville Old Face", Font.BOLD, 13));
		lblAverageStaffSalary.setBounds(5, 80, 85, 20);
		othrAverageSalaryPanel.add(lblAverageStaffSalary);

		// Average Staff Salary
		ImageIcon AverageStaffSalarystaticIcon = new ImageIcon(getClass().getResource("/buttonImages/money_static.jpg")); // Static image
		ImageIcon AverageStaffSalarygifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/money.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAverageStaffSalary = new JButton(AverageStaffSalarystaticIcon);
		btnAverageStaffSalary.setBounds(15, 10, 65, 65);
		othrAverageSalaryPanel.add(btnAverageStaffSalary);

		// Add a MouseListener to handle the hover effect
		btnAverageStaffSalary.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAverageStaffSalary.setIcon(AverageStaffSalarygifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAverageStaffSalary.setIcon(AverageStaffSalarystaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAverageStaffSalary.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					double avgSalary = hospital.avgSalary();
					JOptionPane.showMessageDialog(null, "Average Staff Salary: " + avgSalary);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/**********************************************************************************************************************************************/
		JPanel othrHealthStandardPanel = new JPanel();
		othrHealthStandardPanel.setLayout(null);
		othrHealthStandardPanel.setBackground(new Color(217, 245, 249));
		othrHealthStandardPanel.setBounds(1053, 340, 95, 105);
		add(othrHealthStandardPanel);

		JLabel lblHealthStandard = new JLabel("Health Standard");
		lblHealthStandard.setHorizontalAlignment(SwingConstants.CENTER);
		lblHealthStandard.setFont(new Font("Baskerville Old Face", Font.BOLD, 13));
		lblHealthStandard.setBounds(0, 80, 95, 20);
		othrHealthStandardPanel.add(lblHealthStandard);

		// Health Standard Compliance
		ImageIcon HealthStandardCompliancestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/healthstandard_static.jpg")); // Static image
		ImageIcon HealthStandardCompliancegifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/healthstandard.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnHealthStandardCompliance = new JButton(HealthStandardCompliancestaticIcon);
		btnHealthStandardCompliance.setBounds(15, 10, 65, 65);
		othrHealthStandardPanel.add(btnHealthStandardCompliance);

		// Add a MouseListener to handle the hover effect
		btnHealthStandardCompliance.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnHealthStandardCompliance.setIcon(HealthStandardCompliancegifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnHealthStandardCompliance.setIcon(HealthStandardCompliancestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnHealthStandardCompliance.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					boolean complies = hospital.isCompliesWithTheMinistryOfHealthStandard();
					String message = complies ? "Hospital complies with the Ministry of Health standards."
							: "Hospital does not comply with the Ministry of Health standards.";
					JOptionPane.showMessageDialog(null, message);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/******************************************************************************************************************************************/
		JPanel othrNweDeptManagerPanel = new JPanel();
		othrNweDeptManagerPanel.setLayout(null);
		othrNweDeptManagerPanel.setBackground(new Color(217, 245, 249));
		othrNweDeptManagerPanel.setBounds(1155, 224, 95, 105);
		add(othrNweDeptManagerPanel);

		JLabel lblNewDeptManager_2 = new JLabel("Manager");
		lblNewDeptManager_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewDeptManager_2.setFont(new Font("Baskerville Old Face", Font.BOLD, 13));
		lblNewDeptManager_2.setBounds(5, 90, 85, 15);
		othrNweDeptManagerPanel.add(lblNewDeptManager_2);

		JLabel lblNewDept = new JLabel("New Department");
		lblNewDept.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewDept.setFont(new Font("Baskerville Old Face", Font.BOLD, 12));
		lblNewDept.setBounds(1, 80, 95, 15);
		othrNweDeptManagerPanel.add(lblNewDept);
		
		// Appoint New Department Manager
		ImageIcon AppointNewDeptManagerstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/manager_static.jpg")); // Static image
		ImageIcon AppointNewDeptManagergifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/manager.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnAppointNewDeptManager = new JButton(AppointNewDeptManagerstaticIcon);
		btnAppointNewDeptManager.setBounds(15, 10, 65, 65);
		othrNweDeptManagerPanel.add(btnAppointNewDeptManager);

		// Add a MouseListener to handle the hover effect
		btnAppointNewDeptManager.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnAppointNewDeptManager.setIcon(AppointNewDeptManagergifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnAppointNewDeptManager.setIcon(AppointNewDeptManagerstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnAppointNewDeptManager.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Department department = getDepartmentFromUser();
					if (department == null) {
						JOptionPane.showMessageDialog(null, "Department cannot be null.", "Error",
								JOptionPane.ERROR_MESSAGE);
						return;
					}

					System.out.println("Appointing new manager for Department ID: " + department.getNumber());
					Doctor newManager = hospital.AppointANewManager(department);
					if (newManager != null) {
						System.out.println("New Manager appointed: " + newManager.getId());
						JOptionPane.showMessageDialog(null, "New department manager appointed: "
								+ newManager.getFirstName() + " " + newManager.getLastName());
					} else {
						System.out.println(
								"Failed to appoint a new manager for Department ID: " + department.getNumber());
						JOptionPane.showMessageDialog(null, "Failed to appoint a new department manager.");
					}
				} catch (Exception ex) {
					System.out.println("Error during manager appointment: " + ex.getMessage());
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/**************************************************************************************************************************************************/
		JPanel allSysyemDataPanel = new JPanel();
		allSysyemDataPanel.setLayout(null);
		allSysyemDataPanel.setBackground(new Color(217, 245, 249));
		allSysyemDataPanel.setBounds(950, 455, 95, 105);
		add(allSysyemDataPanel);

		JLabel lblSystemData = new JLabel("System Data");
		lblSystemData.setHorizontalAlignment(SwingConstants.CENTER);
		lblSystemData.setFont(new Font("Baskerville Old Face", Font.BOLD, 15));
		lblSystemData.setBounds(5, 80, 85, 20);
		allSysyemDataPanel.add(lblSystemData);

		// View all System Data
		ImageIcon ViewAllSystemDatastaticIcon = new ImageIcon(getClass().getResource("/buttonImages/systemdata_static.jpg")); // Static image
		ImageIcon ViewAllSystemDatagifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/systemdata.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnViewAllSystemData = new JButton(ViewAllSystemDatastaticIcon);
		btnViewAllSystemData.setBounds(15, 10, 65, 65);
		allSysyemDataPanel.add(btnViewAllSystemData);

		// Add a MouseListener to handle the hover effect
		btnViewAllSystemData.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnViewAllSystemData.setIcon(ViewAllSystemDatagifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnViewAllSystemData.setIcon(ViewAllSystemDatastaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnViewAllSystemData.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String allData = hospital.getAllSystemData();

					JTextArea textArea = new JTextArea(allData);
					textArea.setEditable(false); // Make sure the text area is read-only
					JScrollPane scrollPane = new JScrollPane(textArea);
					scrollPane.setPreferredSize(new java.awt.Dimension(800, 600)); // Set preferred size for the scroll
																					// pane

					JOptionPane.showMessageDialog(null, scrollPane, "All System Data", JOptionPane.INFORMATION_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred: " + ex.getMessage(), "Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/************************************************************************************************************************************************/
		JPanel savePanel = new JPanel();
		savePanel.setLayout(null);
		savePanel.setBackground(new Color(217, 245, 249));
		savePanel.setBounds(1053, 455, 95, 105);
		add(savePanel);

		JLabel lblSave = new JLabel("Save State");
		lblSave.setHorizontalAlignment(SwingConstants.CENTER);
		lblSave.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblSave.setBounds(5, 80, 85, 20);
		savePanel.add(lblSave);

		// Save state
		ImageIcon SaveStatestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/save_static.jpg")); // Static image
		ImageIcon SaveStategifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/save.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnSaveState = new JButton(SaveStatestaticIcon);
		btnSaveState.setBounds(15, 10, 65, 65);
		savePanel.add(btnSaveState);

		// Add a MouseListener to handle the hover effect
		btnSaveState.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnSaveState.setIcon(SaveStategifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnSaveState.setIcon(SaveStatestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnSaveState.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					hospital.saveState("hospital_state.dat");
					JOptionPane.showMessageDialog(null, "State saved successfully.");
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred while saving state: " + ex.getMessage(),
							"Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/***********************************************************************************************************************************************/
		JPanel loadPanel = new JPanel();
		loadPanel.setLayout(null);
		loadPanel.setBackground(new Color(217, 245, 249));
		loadPanel.setBounds(1155, 455, 95, 105);
		add(loadPanel);

		JLabel lblLoad = new JLabel("Load State");
		lblLoad.setHorizontalAlignment(SwingConstants.CENTER);
		lblLoad.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblLoad.setBounds(5, 80, 85, 20);
		loadPanel.add(lblLoad);

		// Load state
		ImageIcon LoadStatestaticIcon = new ImageIcon(getClass().getResource("/buttonImages/loading_static.jpg")); // Static image
		ImageIcon LoadStategifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/loading.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnLoadState = new JButton(LoadStatestaticIcon);
		btnLoadState.setBounds(15, 10, 65, 65);
		loadPanel.add(btnLoadState);

		// Add a MouseListener to handle the hover effect
		btnLoadState.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnLoadState.setIcon(LoadStategifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnLoadState.setIcon(LoadStatestaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnLoadState.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Hospital.loadState("hospital_state.dat");
					hospital = Hospital.getInstance();
					JOptionPane.showMessageDialog(null, "State loaded successfully.");
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(null, "An error occurred while loading state: " + ex.getMessage(),
							"Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
/**************************************************************************************************************************************/
		JPanel logOutPanel = new JPanel();
		logOutPanel.setLayout(null);
		logOutPanel.setBackground(new Color(217, 245, 249));
		logOutPanel.setBounds(1053, 570, 95, 105);
		add(logOutPanel);

		JLabel lblLogOut = new JLabel("Log Out");
		lblLogOut.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogOut.setFont(new Font("Baskerville Old Face", Font.BOLD, 16));
		lblLogOut.setBounds(5, 80, 85, 20);
		logOutPanel.add(lblLogOut);

		// Log Out Button
		ImageIcon LogOutstaticIcon = new ImageIcon(getClass().getResource("/buttonImages/logout_static.jpg")); // Static image
		ImageIcon LogOutgifIcon = new ImageIcon(getClass().getResource("/buttonGIFs/logout.gif")); // Animated GIF

		// Create the button with the static icon
		JButton btnLogOut = new JButton(LogOutstaticIcon);
		btnLogOut.setBounds(15, 10, 65, 65);
		logOutPanel.add(btnLogOut);

		// Add a MouseListener to handle the hover effect
		btnLogOut.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnLogOut.setIcon(LogOutgifIcon); // Change to GIF when hovering
			}

			@Override
			public void mouseExited(MouseEvent e) {
				btnLogOut.setIcon(LogOutstaticIcon); // Change back to static image when not hovering
			}
		});

		// Add the action listener
		btnLogOut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				logOut();
			}
		});
		
/*******************************************************************************************************************************************/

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

	private Department getDepartmentFromUser() {
		String deptNumberStr = JOptionPane.showInputDialog("Enter Department Number:");
		int deptNumber = Integer.parseInt(deptNumberStr);
		return hospital.getRealDepartment(deptNumber);
	}

	private Doctor getNewDoctorFromUser() {
		int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Doctor ID:"));
		String firstName = JOptionPane.showInputDialog("Enter Doctor First Name:");
		String lastName = JOptionPane.showInputDialog("Enter Doctor Last Name:");
		Date birthDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Doctor Birth Date (dd/MM/yyyy):"));
		String address = JOptionPane.showInputDialog("Enter Doctor Address:");
		String phoneNumber = JOptionPane.showInputDialog("Enter Doctor Phone Number:");
		String email = JOptionPane.showInputDialog("Enter Doctor Email:");

		// Select the doctor's biological sex
		BiologicalSex[] biologicalSexes = BiologicalSex.values();
		BiologicalSex biologicalSex = (BiologicalSex) JOptionPane.showInputDialog(null, "Select Biological Sex:",
				"Biological Sex", JOptionPane.QUESTION_MESSAGE, null, biologicalSexes, biologicalSexes[0]);

		// Derive gender from biological sex
		String gender = biologicalSex.toString();

		Date workStartDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Work Start Date (dd/MM/yyyy):"));
		double salary = Double.parseDouble(JOptionPane.showInputDialog("Enter Doctor Salary:"));
		int licenseNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter License Number:"));
		boolean isFinishInternship = Boolean
				.parseBoolean(JOptionPane.showInputDialog("Has Finished Internship (true/false):"));
		Specialization specialization = Specialization.valueOf(JOptionPane.showInputDialog("Enter Specialization:"));
		HashSet<Department> departments = new HashSet<>();

		return new Doctor(id, firstName, lastName, birthDate, address, phoneNumber, email, gender, workStartDate,
				departments, salary, licenseNumber, isFinishInternship, specialization);
	}

	private Doctor getExistingDoctorFromUser() {
		int doctorId = Integer.parseInt(JOptionPane.showInputDialog("Enter Doctor ID:"));
		return hospital.getRealDoctor(doctorId);
	}

	private Nurse getNewNurseFromUser() {
		int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Nurse ID:"));
		String firstName = JOptionPane.showInputDialog("Enter Nurse First Name:");
		String lastName = JOptionPane.showInputDialog("Enter Nurse Last Name:");
		Date birthDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Nurse Birth Date (dd/MM/yyyy):"));
		String address = JOptionPane.showInputDialog("Enter Nurse Address:");
		String phoneNumber = JOptionPane.showInputDialog("Enter Nurse Phone Number:");
		String email = JOptionPane.showInputDialog("Enter Nurse Email:");

		// Select the nurse's biological sex
		BiologicalSex[] biologicalSexes = BiologicalSex.values();
		BiologicalSex biologicalSex = (BiologicalSex) JOptionPane.showInputDialog(null, "Select Biological Sex:",
				"Biological Sex", JOptionPane.QUESTION_MESSAGE, null, biologicalSexes, biologicalSexes[0]);

		// Derive gender from biological sex
		String gender = biologicalSex.toString();

		Date workStartDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Work Start Date (dd/MM/yyyy):"));
		double salary = Double.parseDouble(JOptionPane.showInputDialog("Enter Nurse Salary:"));
		int licenseNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter License Number:"));
		HashSet<Department> departments = new HashSet<>();

		return new Nurse(id, firstName, lastName, birthDate, address, phoneNumber, email, gender, workStartDate,
				departments, salary, licenseNumber);
	}

	private Nurse getExistingNurseFromUser() {
		int nurseId = Integer.parseInt(JOptionPane.showInputDialog("Enter Nurse ID:"));
		return hospital.getRealNurse(nurseId);
	}

	private Department getNewDepartmentFromUser() {
		int number = Integer.parseInt(JOptionPane.showInputDialog("Enter Department Number:"));
		String name = JOptionPane.showInputDialog("Enter Department Name:");
		Doctor manager = getExistingDoctorFromUser();
		String location = JOptionPane.showInputDialog("Enter Department Location:");
		Specialization specialization = Specialization.valueOf(JOptionPane.showInputDialog("Enter Specialization:"));
		HashSet<StaffMember> staffMembersList = new HashSet<>();

		return new Department(number, name, manager, location, specialization, staffMembersList);
	}

	private Department getExistingDepartmentFromUser() {
		String deptNumberStr = JOptionPane.showInputDialog("Enter Department number:");
		int deptNumber = Integer.parseInt(deptNumberStr);
		Department department = hospital.getRealDepartment(deptNumber);

		if (department == null) {
			JOptionPane.showMessageDialog(null, "Department not found.", "Error", JOptionPane.ERROR_MESSAGE);
		}
		return department;
	}

	private Disease getNewDiseaseFromUser() {
		String name = JOptionPane.showInputDialog("Enter Disease Name:");
		Department department = getExistingDepartmentFromUser();
		HashSet<Treatment> treatmentsList = new HashSet<>(); // Empty set for now; you can add logic to include
																// treatments if needed
		String description = JOptionPane.showInputDialog("Enter Disease Description:");

		return new Disease(name, department, treatmentsList, description);
	}

	private Disease getExistingDiseaseFromUser() {
		String code = JOptionPane.showInputDialog("Enter Disease Code:");
		return hospital.getRealDisease(code);
	}

	private Fracture getNewFractureFromUser() {
		String name = JOptionPane.showInputDialog("Enter Fracture Name:");
		Department department = getExistingDepartmentFromUser();
		HashSet<Treatment> treatmentsList = new HashSet<>();

		String location = JOptionPane.showInputDialog("Enter Fracture Location:");
		boolean requiresCast = Boolean.parseBoolean(JOptionPane.showInputDialog("Requires Cast (true/false):"));

		return new Fracture(name, department, treatmentsList, location, requiresCast);
	}

	private Fracture getExistingFractureFromUser() {
		String code = JOptionPane.showInputDialog("Enter Fracture Code:");
		return hospital.getRealFracture(code);
	}

	private Injury getNewInjuryFromUser() {
		String name = JOptionPane.showInputDialog("Enter Injury Name:");
		Department department = getExistingDepartmentFromUser();
		HashSet<Treatment> treatmentsList = new HashSet<>();

		double commonRecoveryTime = Double.parseDouble(JOptionPane.showInputDialog("Enter Common Recovery Time:"));
		String location = JOptionPane.showInputDialog("Enter Injury Location:");

		return new Injury(name, department, treatmentsList, commonRecoveryTime, location);
	}

	private Injury getExistingInjuryFromUser() {
		String code = JOptionPane.showInputDialog("Enter Injury Code:");
		return hospital.getRealInjury(code);
	}

	private Medication getMedicationFromUser() {
		int code = Integer.parseInt(JOptionPane.showInputDialog("Enter Medication Code:"));
		String name = JOptionPane.showInputDialog("Enter Medication Name:");
		double dosage = Double.parseDouble(JOptionPane.showInputDialog("Enter Medication Dosage:"));
		int numberOfDose = Integer.parseInt(JOptionPane.showInputDialog("Enter Number of Doses:"));

		return new Medication(code, name, dosage, numberOfDose);
	}

	private Patient getPatientFromUser() {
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

			// Create and return a new patient instance
			return new Patient(id, firstName, lastName, birthDate, address, phoneNumber, email, gender, healthFund,
					biologicalSex);

		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Invalid input! Please enter numeric values where required.");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, "An error occurred: " + ex.getMessage());
		}

		// Return null if there was an error during patient creation
		return null;
	}

	private Patient getExistingPatientFromUser() {
		int patientId = Integer.parseInt(JOptionPane.showInputDialog("Enter Patient ID:"));
		return hospital.getRealPatient(patientId);
	}

	private Treatment getTreatmentFromUser() {
		int serialNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter Treatment Serial Number:"));
		String description = JOptionPane.showInputDialog("Enter Treatment Description:");
		HashSet<Medication> medicationsList = new HashSet<>();

		HashSet<Doctor> doctorsList = new HashSet<>();
		HashSet<MedicalProblem> medicalProblemsList = new HashSet<>();

		return new Treatment(serialNumber, description, medicationsList, doctorsList, medicalProblemsList);
	}

	private Treatment getExistingTreatmentFromUser() {
		int serialNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter Treatment Serial Number:"));
		return hospital.getRealTreatment(serialNumber);
	}

	private Visit getVisitFromUser() {
		int number = Integer.parseInt(JOptionPane.showInputDialog("Enter Visit Number:"));
		Patient patient = getPatientFromUser();
		Date startDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Visit Start Date (dd/MM/yyyy):"));
		Date endDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Visit End Date (dd/MM/yyyy):"));
		HashSet<MedicalProblem> medicalProblemsList = new HashSet<>();
		HashSet<Treatment> treatmentsList = new HashSet<>();

		return new Visit(number, patient, startDate, endDate, medicalProblemsList, treatmentsList);
	}

	private Visit getExistingVisitFromUser() {
		int visitNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter Visit Number:"));
		return hospital.getRealVisit(visitNumber);
	}

	private Date getDateFromUser() {
		String dateStr = JOptionPane.showInputDialog("Enter Date (dd/MM/yyyy):");
		return UtilsMethods.parseDate(dateStr);
	}

	private double getDoubleFromUser(String message) {
		String doubleStr = JOptionPane.showInputDialog(message);
		return Double.parseDouble(doubleStr);
	}

	private Specialization getSpecializationFromUser() {
		String specializationStr = JOptionPane.showInputDialog("Enter Specialization:");
		return Specialization.valueOf(specializationStr);
	}

	private IntensiveCareDoctor getIntensiveCareDoctorFromUser() {
		int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Doctor ID:"));
		String firstName = JOptionPane.showInputDialog("Enter Doctor First Name:");
		String lastName = JOptionPane.showInputDialog("Enter Doctor Last Name:");
		Date birthDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Doctor Birth Date (dd/MM/yyyy):"));
		String address = JOptionPane.showInputDialog("Enter Doctor Address:");
		String phoneNumber = JOptionPane.showInputDialog("Enter Doctor Phone Number:");
		String email = JOptionPane.showInputDialog("Enter Doctor Email:");

		// Select the doctor's biological sex
		BiologicalSex[] biologicalSexes = BiologicalSex.values();
		BiologicalSex biologicalSex = (BiologicalSex) JOptionPane.showInputDialog(null, "Select Biological Sex:",
				"Biological Sex", JOptionPane.QUESTION_MESSAGE, null, biologicalSexes, biologicalSexes[0]);

		// Derive gender from biological sex
		String gender = biologicalSex.toString();

		Date workStartDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Work Start Date (dd/MM/yyyy):"));
		double salary = Double.parseDouble(JOptionPane.showInputDialog("Enter Doctor Salary:"));
		int licenseNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter License Number:"));
		boolean isFinishInternship = Boolean
				.parseBoolean(JOptionPane.showInputDialog("Has Finished Internship (true/false):"));

		IntensiveCareDoctor doc = new IntensiveCareDoctor(id, firstName, lastName, birthDate, address, phoneNumber,
				email, gender, workStartDate, salary, licenseNumber, isFinishInternship);

		Department intensiveCareDepartment = hospital.searchDepartmentBySpecialization(Specialization.IntensiveCare);

		if (intensiveCareDepartment == null) {
			JOptionPane.showMessageDialog(null, "Intensive Care Department not found.");
		} else {
			boolean added = intensiveCareDepartment.addDoctor(doc);
			if (added) {
				JOptionPane.showMessageDialog(null, "Doctor added successfully.");
			} else {
				JOptionPane.showMessageDialog(null, "Doctor is already in the Intensive Care Department.");
			}
		}

		return doc;
	}

	private IntensiveCareNurse getIntensiveCareNurseFromUser() {
		int id = Integer.parseInt(JOptionPane.showInputDialog("Enter Nurse ID:"));
		String firstName = JOptionPane.showInputDialog("Enter Nurse First Name:");
		String lastName = JOptionPane.showInputDialog("Enter Nurse Last Name:");
		Date birthDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Nurse Birth Date (dd/MM/yyyy):"));
		String address = JOptionPane.showInputDialog("Enter Nurse Address:");
		String phoneNumber = JOptionPane.showInputDialog("Enter Nurse Phone Number:");
		String email = JOptionPane.showInputDialog("Enter Nurse Email:");

		// Select the nurse's biological sex
		BiologicalSex[] biologicalSexes = BiologicalSex.values();
		BiologicalSex biologicalSex = (BiologicalSex) JOptionPane.showInputDialog(null, "Select Biological Sex:",
				"Biological Sex", JOptionPane.QUESTION_MESSAGE, null, biologicalSexes, biologicalSexes[0]);

		// Derive gender from biological sex
		String gender = biologicalSex.toString();

		Date workStartDate = UtilsMethods.parseDate(JOptionPane.showInputDialog("Enter Work Start Date (dd/MM/yyyy):"));
		double salary = Double.parseDouble(JOptionPane.showInputDialog("Enter Nurse Salary:"));
		int licenseNumber = Integer.parseInt(JOptionPane.showInputDialog("Enter License Number:"));
		HashSet<Department> departments = new HashSet<>();

		return new IntensiveCareNurse(id, firstName, lastName, birthDate, address, phoneNumber, email, gender,
				workStartDate, salary, licenseNumber);
	}
}
