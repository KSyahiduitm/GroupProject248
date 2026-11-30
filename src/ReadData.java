package src;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class ReadData extends Main {
      // parse string input to local date time. 
    public static LocalDateTime ReadDateTime(String ldt) {
        String[] splitDateTime = ldt.split(" ");
        String date = splitDateTime[0];
        String time = splitDateTime[1].substring(1);
        return LocalDateTime.of(LocalDate.parse(date), LocalTime.parse(time));
    }
    
    public static void ReadFile(String fName) {
        greenZone = new Queue<>();
        redZone = new LinkedList<>();
        yellowZone = new LinkedList<>();
        try {
        BufferedReader br = new BufferedReader(new FileReader("./" + fName));
        String line;
        line = br.readLine(); // consume headers
        String[] data = line.split(",");
        
        while ((line = br.readLine()) != null && (line != "")) {
            // extracted data in string form. separated by new line
            data = line.split(",");

            String patientName = data[0]; // in string
            String identificationNumber = data[1]; // in string
            String patientDOB = data[2]; // in LocalDate
            String gender = data[3]; // in gender
            String age = data[4]; // in string? wtf
            String dateTimeEntry = data[5]; // in LocalDateTime
            String triageCategory = data[6]; // in string
            String primaryDiagnosis = data[7]; // in TriageCategory Enum
            String targetMinutes = data[8]; // in int
            
            TriageCategory enumCategory;
            Gender patientSex;

            // converstion of triage category from string to enum
            if (triageCategory.compareTo("Red") == 0)
                enumCategory = TriageCategory.Red;    
            else if (triageCategory.compareTo("YellowLow") == 0)
                enumCategory = TriageCategory.YellowLow;
            else if (triageCategory.compareTo("YellowHigh") == 0)
                enumCategory = TriageCategory.YellowHigh;
            else if (triageCategory.compareTo("Green") == 0)
                enumCategory = TriageCategory.Green;     
            else
                throw new Error("Triage category formatting error.\nOnly accepts : 'Red', 'YellowLow' 'YellowHigh' 'Green' only\n.Got " + triageCategory);
            
            // conversion of gender from string to enum
            if (gender.compareTo("Male") == 0)
                patientSex = Gender.Male;
            else if (gender.compareTo("Female") == 0)
                patientSex = Gender.Female;
            else
                throw new Error("Gender formatting error.\nOnly accepts : 'Male' 'Female' only\n.Got " + gender);

            LocalDate ldDOB = LocalDate.parse(patientDOB);
            LocalDateTime ldtAdmission = ReadDateTime(dateTimeEntry);
            int intTargetMinute = Integer.parseInt(targetMinutes);

            Patient newPatient =
            new Patient(
                patientName,            // 1
                identificationNumber,   // 2
                ldDOB,                  // 3
                patientSex,             // 4
                age,                    // 5
                ldtAdmission,           // 6
                enumCategory,           // 7
                primaryDiagnosis,       // 8    
                intTargetMinute         // 9
            );

            // insertion according categories
            if (enumCategory == TriageCategory.Red)
                redZone.insertAtBack(newPatient);
            else if (enumCategory == TriageCategory.YellowLow || enumCategory == TriageCategory.YellowHigh)
                yellowZone.insertAtBack(newPatient);
            else if (enumCategory == TriageCategory.Green)
                greenZone.enqueue(newPatient);
            else
                IO.println("Error");
            
        }
        SortYellowZone();

        } catch (IOException fnfe) {
            IO.println("IO Exception has occured. " + fnfe.getMessage() + "\nFile name : " + fName);
        }

    }

    public static void SortYellowZone()
    {
        if (yellowZone.size() < 2)
            return;

        yellowZone.SortInPlace(ReadData::comparator);
    };

    public  static boolean comparator(Patient a, Patient b)
    {
        if (a.getTriageCategory() != b.getTriageCategory())
        {
            int aLevel = a.getTriageCategory() == TriageCategory.YellowHigh ? 1 : 0;
            int bLevel = b.getTriageCategory() == TriageCategory.YellowHigh ? 1 : 0;

            return aLevel < bLevel;
        }

        return a.getTargetMinutes() < b.getTargetMinutes();
    }
}