# 🏥 Hospital Management System (Java OOP Project)

### 🎓 University Object-Oriented Programming Final Project  
Built as part of the **Object-Oriented Programming** course, this project demonstrates full OOP design in Java with a rich Swing GUI and data persistence.  

---

## 📘 Overview

The **Hospital Management System** simulates a digital platform for managing hospital operations.  
It allows administrators, doctors, and nurses to perform key tasks such as:

- 👩‍⚕️ Adding, editing, and removing **Doctors**, **Nurses**, and **Patients**
- 💊 Managing **Medications**, **Treatments**, and **Medical Problems** (Injury, Disease, Fracture)
- 🏥 Handling **Departments** and assigning staff
- 🧾 Recording and reviewing **Visits**
- 💼 Running analytical queries (Average salary, ICU staff count, etc.)
- 💾 Saving and loading data (via serialization)

The system features a clean GUI and a small intro video played via the VLCJ library.  
It follows key OOP principles: inheritance, encapsulation, polymorphism, and modular design.

---

## 🧩 Main Roles and Permissions

| Role | Permissions |
|------|--------------|
| **Admin** | Full control: add/remove/view all data, access reports and statistics |
| **Doctor** | Add treatments, medications, or problems to visits; view own data |
| **Nurse** | Add patients, schedule visits, and update visit information |

---

## 🧱 Key Entities (Classes)
- `Hospital` – central data manager (Singleton pattern)
- `Person` → `Patient`, `StaffMember` → `Doctor`, `Nurse`, `ICUDoctor`, `ICUNurse`
- `Department` – holds staff, specialization, and manager
- `Visit`, `Treatment`, `Medication`, `MedicalProblem` (and subclasses)
- `Enums`: `Specialization`, `HealthFund`, `BiologicalSex`

---

## 🧠 Technologies Used

- **Java 17+**
- **Swing (AWT)** for GUI
- **VLCJ / JNA** for video playback
- **Serialization** (`.dat` files) for saving system state
- **IntelliJ IDEA** – project build and artifact creation

---

## 🚀 How to Run (for Recruiters)

You don’t need IntelliJ or any setup — just Java installed (version 8 or newer).

1. **Download the project**
   - Click **Code → Download ZIP**
   - Extract the folder anywhere on your computer

2. **Open the folder**  
   Inside it, you’ll see:
HospitalManagementSystem.jar
hospital_state.dat
/video/MainIntroLoop.mp4

3. **Run the system**
- **Windows:** double-click `HospitalManagementSystem.jar`  
  (or right-click → *Open with → Java Platform SE Binary*)  
- **Mac / Linux:** open Terminal and run  
  ```bash
  java -jar HospitalManagementSystem.jar
  ```

4. The application window will open automatically 🎉
   
🧠 **Login Credentials**

### 👑 Admin
**Username:** `ADMIN`  
**Password:** `ADMIN`

### 🩺 Doctor
**Username:** `2001`  
**Password:** `noalevi`

### 💉 Nurse
**Username:** `3102`  
**Password:** `galcohen`


💾 All data (patients, doctors, visits, etc.) is automatically saved in  
`hospital_state.dat` when you exit the program and reloaded next time you open it.

---

## 🧾 Features Summary

✅ User-friendly Swing interface  
✅ Role-based access (Admin, Doctor, Nurse)  
✅ Dynamic management of patients, staff, and departments  
✅ Data persistence with automatic save/load  
✅ Statistical reports (ICU staff count, salary averages, etc.)  
✅ Video intro integration using VLCJ  
✅ Cross-platform runnable JAR (no setup required)

## 📂 Project Structure
```bash
HW3_345210470_213515547/
├── hanamal3/
│ ├── src/
│ │ ├── control/ → business logic & data controllers
│ │ ├── enums/ → enum definitions (Specialization, HealthFund, etc.)
│ │ ├── exceptions/ → custom exception classes
│ │ ├── model/ → all domain classes (Hospital, Person, Doctor, Nurse, etc.)
│ │ ├── profileImages/ → staff/patient profile images
│ │ ├── utils/ → helper methods (paths, file handling)
│ │ ├── video/ → intro video resources
│ │ └── view/ → GUI components (MainFrame, AdminPanel, DoctorPanel, NursePanel)
│ └── META-INF/ → manifest info for runnable JAR
│
├── buttonGIFs/ → animated icons for GUI buttons
├── buttonImages/ → static icons for GUI buttons
├── video/ → external media (MainIntroLoop.mp4)
├── profileImages/ → optional user images
├── HospitalManagementSystem.jar → runnable JAR (main application)
├── hospital_state.dat → serialized system data
├── Hospital.ser → alternate serialized version
├── INPUT.csv → sample input (if used for loading)
├── StandardOutput.txt → console log / test output
└── README.md
```

## 🖼️ Screenshots
<img width="1751" height="929" alt="image" src="https://github.com/user-attachments/assets/2b47ca83-2f77-44c5-84f7-59decb1ea3aa" />
<img width="1475" height="853" alt="image" src="https://github.com/user-attachments/assets/ea7875c5-55db-402e-b14f-692381d66fe1" />
<img width="1448" height="905" alt="image" src="https://github.com/user-attachments/assets/e86290fd-53ea-4549-a9cb-9a8c1723a9ad" />
<img width="734" height="630" alt="image" src="https://github.com/user-attachments/assets/3e24df83-9975-4c07-b979-cf1f8d85bd19" />
<img width="606" height="343" alt="image" src="https://github.com/user-attachments/assets/a6c30c59-e402-42da-bffb-50faba1627d1" />
<img width="570" height="276" alt="image" src="https://github.com/user-attachments/assets/88d85dc8-c0d2-4ef2-bd20-ee2008a120c3" />
<img width="755" height="459" alt="image" src="https://github.com/user-attachments/assets/8a47f981-7cc4-4592-b8cc-52f3e5d94d7c" />
<img width="760" height="356" alt="image" src="https://github.com/user-attachments/assets/a12d1610-9c03-4197-9268-6bf459ef8859" />

<img width="1594" height="876" alt="image" src="https://github.com/user-attachments/assets/b7902b09-95ec-40e9-a621-a1487e67104e" />
<img width="1539" height="860" alt="image" src="https://github.com/user-attachments/assets/8deb2065-2635-4584-b489-6b47f1ce2860" />
