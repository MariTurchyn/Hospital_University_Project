// HW3_345210470_213515547
package view;

import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ActionEvent;
import control.Hospital;
import model.Doctor;
import model.Nurse;
import model.StaffMember;
import uk.co.caprica.vlcj.factory.discovery.NativeDiscovery;
import uk.co.caprica.vlcj.player.base.MediaPlayerEventAdapter;
import uk.co.caprica.vlcj.player.component.EmbeddedMediaPlayerComponent;

import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;

public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField adminUsernameField;
	private JPasswordField adminPasswordField;
	private JTextField doctorUsernameField;
	private JPasswordField doctorPasswordField;
	private JTextField nurseUsernameField;
	private JPasswordField nursePasswordField;
	private Hospital hospital;
	private EmbeddedMediaPlayerComponent mediaPlayerComponent;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainFrame frame = new MainFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public MainFrame() {
		hospital = Hospital.getInstance();
		loadHospitalState(); // Load the state when the application starts
		setExtendedState(JFrame.MAXIMIZED_BOTH);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 3500, 2000);// Adjust to a more reasonable size
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
                saveHospitalState();// Save the state when the application closes
                try { mediaPlayerComponent.release(); } catch (Throwable ignored) {}

            }
		});

		// Initialize VLCJ MediaPlayerComponent
		new NativeDiscovery().discover();

		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(new Color(215, 245, 249));
		headerPanel.setBounds(440, 67, 530, 40);
		contentPane.add(headerPanel);
		headerPanel.setLayout(null);

		JLabel lblMainHeader = new JLabel("HOSPITAL MANAGEMENT SYSTEM");
		lblMainHeader.setBounds(5, 2, 520, 36);
		headerPanel.add(lblMainHeader);
		lblMainHeader.setHorizontalAlignment(SwingConstants.CENTER);
		lblMainHeader.setFont(new Font("Baskerville Old Face", Font.PLAIN, 30));

		JPanel nursePanel = new JPanel();
		nursePanel.setBounds(960, 200, 239, 201);
		nursePanel.setBackground(new Color(159, 215, 244));
		contentPane.add(nursePanel);
		nursePanel.setLayout(null);

		JLabel lblNurseUsername = new JLabel("Username:");
		lblNurseUsername.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		lblNurseUsername.setBounds(10, 82, 70, 13);
		nursePanel.add(lblNurseUsername);

		JLabel lblNursePassword = new JLabel("Password:");
		lblNursePassword.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		lblNursePassword.setBounds(10, 108, 70, 13);
		nursePanel.add(lblNursePassword);

		nurseUsernameField = new JTextField();
		nurseUsernameField.setBounds(80, 79, 96, 19);
		nursePanel.add(nurseUsernameField);
		nurseUsernameField.setColumns(10);

		nursePasswordField = new JPasswordField();
		nursePasswordField.setBounds(80, 105, 96, 19);
		nursePanel.add(nursePasswordField);

		JLabel lblNurseTitle = new JLabel("Nurse");
		lblNurseTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblNurseTitle.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		lblNurseTitle.setBounds(85, 14, 70, 25);
		nursePanel.add(lblNurseTitle);

		JButton btnNurseLogin = new JButton("Login");
		btnNurseLogin.setFont(new Font("Baskerville Old Face", Font.PLAIN, 14));
		btnNurseLogin.setBounds(80, 135, 96, 25);
		nursePanel.add(btnNurseLogin);
		btnNurseLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int username = Integer.parseInt(nurseUsernameField.getText());
					String password = new String(nursePasswordField.getPassword());
					handleNurseLogin(username, password);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Invalid nurse ID format", "Login Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		JPanel doctorPanel = new JPanel();
		doctorPanel.setBounds(580, 200, 239, 201);
		doctorPanel.setBackground(new Color(159, 215, 244));
		contentPane.add(doctorPanel);
		doctorPanel.setLayout(null);

		JLabel lblDoctorUsername = new JLabel("Username:");
		lblDoctorUsername.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		lblDoctorUsername.setBounds(10, 82, 70, 13);
		doctorPanel.add(lblDoctorUsername);

		JLabel lblDoctorPassword = new JLabel("Password:");
		lblDoctorPassword.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		lblDoctorPassword.setBounds(10, 108, 70, 13);
		doctorPanel.add(lblDoctorPassword);

		doctorUsernameField = new JTextField();
		doctorUsernameField.setBounds(80, 79, 96, 19);
		doctorPanel.add(doctorUsernameField);
		doctorUsernameField.setColumns(10);

		doctorPasswordField = new JPasswordField();
		doctorPasswordField.setBounds(80, 105, 96, 19);
		doctorPanel.add(doctorPasswordField);

		JLabel lblDoctorTitle = new JLabel("Doctor");
		lblDoctorTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblDoctorTitle.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		lblDoctorTitle.setBounds(85, 14, 70, 25);
		doctorPanel.add(lblDoctorTitle);

		JButton btnDoctorLogin = new JButton("Login");
		btnDoctorLogin.setFont(new Font("Baskerville Old Face", Font.PLAIN, 14));
		btnDoctorLogin.setBounds(80, 135, 96, 25);
		doctorPanel.add(btnDoctorLogin);
		btnDoctorLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int username = Integer.parseInt(doctorUsernameField.getText().trim());
					String password = new String(doctorPasswordField.getPassword());
					handleDoctorLogin(username, password);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Invalid doctor ID format", "Login Error",
							JOptionPane.ERROR_MESSAGE);
				}
			}
		});

		JPanel adminPanel = new JPanel();
		adminPanel.setBounds(210, 200, 240, 200);
		adminPanel.setBackground(new Color(159, 215, 244));
		contentPane.add(adminPanel);
		adminPanel.setLayout(null);

		JLabel lblAdminUsername = new JLabel("Username:");
		lblAdminUsername.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		lblAdminUsername.setBounds(10, 82, 70, 13);
		adminPanel.add(lblAdminUsername);

		JLabel lblAdminPassword = new JLabel("Password:");
		lblAdminPassword.setFont(new Font("Baskerville Old Face", Font.PLAIN, 15));
		lblAdminPassword.setBounds(10, 108, 70, 13);
		adminPanel.add(lblAdminPassword);

		adminUsernameField = new JTextField();
		adminUsernameField.setBounds(80, 79, 96, 19);
		adminPanel.add(adminUsernameField);
		adminUsernameField.setColumns(10);

		adminPasswordField = new JPasswordField();
		adminPasswordField.setBounds(80, 105, 96, 19);
		adminPanel.add(adminPasswordField);

		JLabel lblAdminTitle = new JLabel("Admin");
		lblAdminTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblAdminTitle.setFont(new Font("Baskerville Old Face", Font.PLAIN, 18));
		lblAdminTitle.setBounds(85, 14, 70, 25);
		adminPanel.add(lblAdminTitle);

		JButton btnAdminLogin = new JButton("Login");
		btnAdminLogin.setFont(new Font("Baskerville Old Face", Font.PLAIN, 14));
		btnAdminLogin.setBounds(80, 135, 96, 25);
		adminPanel.add(btnAdminLogin);
		btnAdminLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String username = adminUsernameField.getText();
				String password = new String(adminPasswordField.getPassword());
				handleAdminLogin(username, password);
			}
		});

        mediaPlayerComponent = new EmbeddedMediaPlayerComponent();

        JPanel videoPanel = new JPanel(new BorderLayout());
        videoPanel.add(mediaPlayerComponent, BorderLayout.CENTER);
        contentPane.add(videoPanel, BorderLayout.CENTER);

        // make the video panel fill the window initially
        videoPanel.setBounds(0, 0, contentPane.getWidth(), contentPane.getHeight());

// keep filling the window AND stretch the video to panel aspect ratio
        contentPane.addComponentListener(new ComponentAdapter() {
            @Override public void componentResized(ComponentEvent e) {
                java.awt.Dimension d = contentPane.getSize();
                videoPanel.setBounds(0, 0, d.width, d.height);
                fitVideoByCropping(videoPanel);
            }
        });

        // (optional) set once right away too
        java.awt.Dimension d0 = contentPane.getSize();


// Discover native VLC once UI component exists
        boolean found = new NativeDiscovery().discover();
        System.out.println("VLC found = " + found);

// Start playback after the UI is ready
        SwingUtilities.invokeLater(() -> {
            String media = new java.io.File("video/MainIntroLoop.mp4").getAbsolutePath();
            System.out.println("Trying to play: " + media + "  exists=" + new java.io.File(media).exists());
            String[] opts = {
                    ":no-video-title-show",   // don’t flash the title overlay
                    ":input-repeat=65535"// loop this item many times (effectively infinite)
            };

            mediaPlayerComponent.mediaPlayer().media().play(media, opts);
            mediaPlayerComponent.mediaPlayer().video().setAdjustVideo(true);
            mediaPlayerComponent.mediaPlayer().video().setBrightness(0.50f); // 0.0–2.0, default 1.0

        });




		/*
		 * JButton btnClearData = new JButton("Clear All Data");
		 * btnClearData.setBounds(140, 134, 150, 25); contentPane.add(btnClearData);
		 * btnClearData.setFont(new Font("Baskerville Old Face", Font.PLAIN, 14));
		 *
		 * btnClearData.addActionListener(new ActionListener() { public void
		 * actionPerformed(ActionEvent e) { int confirmation =
		 * JOptionPane.showConfirmDialog( null,
		 * "Are you sure you want to clear all data? This action cannot be undone.",
		 * "Clear All Data", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE );
		 *
		 * if (confirmation == JOptionPane.YES_OPTION) { hospital.clearAllData();
		 * JOptionPane.showMessageDialog(null, "All hospital data has been cleared.");
		 * saveHospitalState(); // Optionally save the cleared state } } });
		 */

	}


	private void handleAdminLogin(String username, String password) {
		if (username.equals("ADMIN") && password.equals("ADMIN")) {
			showAdminPanel();
		} else {
			JOptionPane.showMessageDialog(this, "Invalid admin credentials", "Login Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void handleDoctorLogin(int username, String password) {
		if (hospital.validateCredentials(username, password)) {
			Doctor doctor = hospital.getRealDoctor(username);
			showDoctorPanel(doctor);

		} else {
			JOptionPane.showMessageDialog(this, "Invalid doctor credentials", "Login Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void handleNurseLogin(int username, String password) {
		if (hospital.validateCredentials(username, password)) {
			Nurse nurse = hospital.getRealNurse(username);
			if (nurse != null) {
				showNursePanel(nurse);
			} else {
				JOptionPane.showMessageDialog(this, "Invalid nurse credentials", "Login Error",
						JOptionPane.ERROR_MESSAGE);
			}
		} else {
			JOptionPane.showMessageDialog(this, "Invalid nurse credentials", "Login Error", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void showAdminPanel() {
		AdminPanel adminPanel = new AdminPanel(this);
		setContentPane(adminPanel);
		revalidate();
		repaint();
	}

	private void showDoctorPanel(Doctor doctor) {
		System.out.println("Transitioning to DoctorPanel...");
		DoctorPanel doctorPanel = new DoctorPanel(doctor);
		setContentPane(doctorPanel);
		doctorPanel.setVisible(true);
		revalidate();
		repaint();
		setVisible(true);
	}

	private void showNursePanel(Nurse nurse) {
		NursePanel nursePanel = new NursePanel(nurse);
		setContentPane(nursePanel);
		nursePanel.setVisible(true);
		revalidate();
		repaint();
		setVisible(true);
	}

	private void loadHospitalState() {
		File dataFile = new File("hospital_state.dat");
		System.out.println("Attempting to load hospital state from: " + dataFile.getAbsolutePath());
		if (dataFile.exists()) {
			try {
				Hospital.loadState(dataFile.getAbsolutePath());
				hospital = Hospital.getInstance();
				System.out.println("Hospital state loaded successfully.");
			} catch (Exception e) {
				e.printStackTrace();
				JOptionPane.showMessageDialog(null, "An error occurred while loading state: " + e.getMessage(), "Error",
						JOptionPane.ERROR_MESSAGE);
			}
		} else {
			System.out.println("No previous state found at: " + dataFile.getAbsolutePath());
		}
	}

	private void saveHospitalState() {
		File dataFile = new File("hospital_state.dat"); // Save the file in the current working directory
		hospital.saveState(dataFile.getAbsolutePath());
	}

    // Fills the panel by cropping the video to match the panel's aspect ratio
    private void fitVideoByCropping(JPanel videoPanel) {
        int w = videoPanel.getWidth();
        int h = videoPanel.getHeight();
        if (w <= 0 || h <= 0) return;

        // actual video size (available once playback starts)
        java.awt.Dimension vid = mediaPlayerComponent.mediaPlayer().video().videoDimension();
        if (vid == null || vid.width <= 0 || vid.height <= 0) return;

        double panelRatio = (double) w / h;
        double videoRatio = (double) vid.width / vid.height;

        int cropW = vid.width;
        int cropH = vid.height;

        if (panelRatio > videoRatio) {
            // panel is wider -> crop height
            cropH = (int)Math.round(vid.width / panelRatio);
        } else {
            // panel is taller -> crop width
            cropW = (int)Math.round(vid.height * panelRatio);
        }

        int x = (vid.width  - cropW) / 2;
        int y = (vid.height - cropH) / 2;

        // apply crop and let VLC auto-scale to the panel
        mediaPlayerComponent.mediaPlayer().video().setCropGeometry(cropW + "x" + cropH + "+" + x + "+" + y);
        mediaPlayerComponent.mediaPlayer().video().setAspectRatio(null);
        mediaPlayerComponent.mediaPlayer().video().setScale(0f);
    }




}
