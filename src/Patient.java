package src;
import java.time.LocalDate;
import java.time.LocalDateTime;

class Patient {
    // patient personal information
    private String name;
    private String identificationNumber;
    private LocalDate dateOfBirth;
    private String age;

    private Gender gender;  // male or female only
    private LocalDateTime dateTimeOfAdmission; // date and time of patient admission
    private TriageCategory triageCategory; // 0: red, 1: yellow, 2: green
    private String primaryDiagnosis; // what the triage team diagnose when patient first arrive
    private String dischargeNote; // medically discharged or Discharge against medical advise(DAMA)?
    private Integer targetMinutes; //only to be used for yellow zone patients
    private boolean availability; // is this patient available

    Patient(
        String name,                        // 1
        String identificationNumber,        // 2
        LocalDate dob,                      // 3
        Gender gender,                      // 4
        String age,                         // 5
        LocalDateTime dateTimeOfAdmission,  // 6
        TriageCategory triageCategory,      // 7
        String primaryDiagnosis,            // 8
        Integer targetMinutes               // 9
    ) {
        this.name = name;
        this.identificationNumber = identificationNumber;
        this.dateOfBirth = dob;
        this.gender = gender;
        this.dateTimeOfAdmission = dateTimeOfAdmission;
        this.triageCategory = triageCategory;
        this.primaryDiagnosis = primaryDiagnosis;
        this.age = age;
        this.dischargeNote = "";
        this.availability = true;
        this.targetMinutes = targetMinutes; 
    }

    public void setTriageCategory(TriageCategory triageCategory) {
        this.triageCategory = triageCategory;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }


    String getPrimaryDiagnosis() { 
        return primaryDiagnosis;
    }

    Gender getGender() {
        return gender;
    }

    public int getTargetMinutes() {
        return targetMinutes;
    }

    public void setTargetMinutes(int targetMinutes) {
        this.targetMinutes = targetMinutes;
    }

    public LocalDateTime getDateTimeOfAdmission() {
        return dateTimeOfAdmission;
    }

    public String getPersonalInformation() {
        return
        "Name : " + name + '\n' +
        "Identification number : " + identificationNumber + '\n' +
        "Age : " + age + '\n' +
        "Date of Birth : " + dateOfBirth + '\n' +  
        "Gender : " + (gender == Gender.Male ? "Male" : "Female");
    }

    public String getMedicalInformation() {
        return
        "Triage Category : " + triageCategory + '\n' +
        "Primary diagnosis: " + primaryDiagnosis + '\n' +
        "Target Minutes : " + targetMinutes + '\n' +
        "Date and Time of Admission: " + dateTimeOfAdmission.toString() + '\n' +  
        "Discharge note : " + dischargeNote;
    }

    @Override 
    public String toString() {
        return getPersonalInformation() + '\n' + getMedicalInformation();
    }

    public TriageCategory getTriageCategory() {
        return triageCategory;
    }
    
    public String getDischargeNote() {
        return dischargeNote;
    }

    public boolean getAvailability() {
        return availability;
    }

    public void setDischargeNote(String dischargeNote) {
        this.dischargeNote = dischargeNote;
    }

    public String getAge() {
        return age;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getIdentificationNumber() {
        return identificationNumber;
    }

    public String getName() {
        return name;
    }
}

enum Gender {
    Male,
    Female
}

enum TriageCategory {
    Red,
    YellowHigh,
    YellowLow,
    Green
}

