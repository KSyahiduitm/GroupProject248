package src;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.function.BiFunction;

public class Main {
    static File readFile;
    protected static Queue<Patient> greenZone;
    protected static LinkedList<Patient> redZone;
    protected static LinkedList<Patient> yellowZone;
    protected static LinkedList<Patient> discharged;

    final static String FILE_NAME = "bruh.csv";

    public static void main(String[] args) {

        ReadData.ReadFile(FILE_NAME);
        System.out.println(
            "Size Green : " + greenZone.size() + '\n' +
            "Size Red : " + redZone.size() + '\n' +
            "Size Yellow : " + yellowZone.size() + '\n'
        );

        Debug.printLL(redZone);

        searchPrompt();
        insertPrompt();
    }

    public static Patient searchPrompt()
    {
        boolean flag = false;
        String input = IO.readln("""
            -----------------------------------------------
            Search parameters:
            (N)ame, (I)dentification number
        """);
        String param = IO.readln("Parameter : ");
        Patient dummyPatient = new Patient(input, null, null, null, null, null, null, null, null);

        BiFunction<Patient, Patient, Boolean> conditionFunction;
        
        if (input.compareToIgnoreCase("N") == 0)
        {
            dummyPatient = new Patient(param, null, null, null, null, null, null, null, null);
            conditionFunction = Main::searchNameCondition;
        }
        else if (input.compareToIgnoreCase("I") == 0)
        {
            dummyPatient = new Patient(null, param, null, null, input, null, null, null, null);
            conditionFunction = Main::searchICCondition;
        }
        else
        {
            IO.println("Invalid input!");
            return null;
        }
        
        // Search priority : red zone -> yellow zone -> green zone
        
        Patient founded = SearchUtility.searchLinkedList(redZone, dummyPatient, conditionFunction);

        if (founded == null)
        {
            founded = SearchUtility.searchLinkedList(yellowZone, dummyPatient, conditionFunction);
        }

        if (founded == null)
        {
            founded = SearchUtility.searchQueue(greenZone, dummyPatient, conditionFunction);
        }

        if (flag)
        {
        IO.println("""
            -----------------------------------------------
            Search yields:
        """);
            System.out.println(founded.toString());
        } else {
            IO.println("Not found!");
        }

        return founded;
    }

    public static void insertPrompt()
    {

        String input = IO.readln("""
            -----------------------------------------------
            Triage:
            (R)ed, (Y)ellow High, (y)ellow Low, (G)reen  
        """);

        // validate triage
        TriageCategory triage;
        if (input.compareToIgnoreCase("R") == 0)
        {
            triage = TriageCategory.Red;
        } else if (input.compareToIgnoreCase("Y") == 0)
        {
            triage = TriageCategory.YellowHigh;
            
        } else if (input.compareToIgnoreCase("y") == 0)
        {
            triage = TriageCategory.YellowLow;
            
        } else if (input.compareToIgnoreCase("G") == 0)
        {
            triage = TriageCategory.Green;
        } else {
            IO.print("Invalid triage input!");
            return;
        }

        String name = IO.readln("Patient name : ");
        String identificationNumber = IO.readln("Identification number : ");
        String age = IO.readln("Age : ");
        String gender = IO.readln("Sex ( Male | Female ) : ");
        Gender patientSex = null;
        if (gender.compareTo("Male") == 0)
            patientSex = Gender.Male;
        else if (gender.compareTo("Female") == 0)
            patientSex = Gender.Female;
        else
            throw new Error("Gender formatting error.\nOnly accepts : 'Male' 'Female' only\n.Got " + gender);

        String primaryDiagnosis = IO.readln("Primary diagnosis: ");
        LocalDateTime today = LocalDateTime.now();
        int parsedMinute = 0;
        LocalDate parsedDob;

        // target minutes (if triage is yellow)
        String patientDateOfBirth = IO.readln("Patient date of birth (YYYY-MM-DD) : ");
        try {
            parsedDob = LocalDate.parse(patientDateOfBirth);            
        } catch (Exception e) {
            IO.println("Unable to parse date of birth!");
            return;
        }

        if (triage == TriageCategory.YellowHigh || triage == TriageCategory.YellowLow)
        {
            String minute = IO.readln("Target minutes");
            try {
                parsedMinute = Integer.parseInt(minute);
            } catch (Exception e)
            {
                IO.println("Unable to parse minutes!");
                return;
            }
        }

        Patient newPatient =
            new Patient(
                name,                   // 1
                identificationNumber,   // 2
                parsedDob,              // 3
                patientSex,             // 4
                age,                    // 5
                today,                  // 6
                triage,                 // 7
                primaryDiagnosis,       // 8    
                parsedMinute            // 9
            );

        // insertion according categories
        if (triage == TriageCategory.Red)
            redZone.insertAtBack(newPatient);
        else if (triage == TriageCategory.YellowLow || triage == TriageCategory.YellowHigh)
            yellowZone.insertAtBack(newPatient);
        else if (triage == TriageCategory.Green)
            greenZone.enqueue(newPatient);

        if (triage == TriageCategory.YellowLow || triage == TriageCategory.YellowHigh)
        {
            if (yellowZone.size() >= 2)
                yellowZone.SortInPlace(ReadData::comparator);
        }

    }
    
    public static void upgradePatientTriageCategory()
    {
        Patient target = searchPrompt();
        if (target == null)
            return;
        TriageCategory originalCategory = target.getTriageCategory();

        String input = IO.readln("""
            -----------------------------------------------
            Triage:
            (R)ed, (Y)ellow High, (y)ellow Low 
        """);

        // validate triage
        TriageCategory newTriage;
        if (input.compareToIgnoreCase("R") == 0)
        {
            newTriage = TriageCategory.Red;
        } else if (input.compareToIgnoreCase("Y") == 0 && originalCategory != TriageCategory.YellowLow && originalCategory != TriageCategory.YellowHigh)
        {
            newTriage = TriageCategory.YellowHigh;
            
        } else if (input.compareToIgnoreCase("y") == 0 && originalCategory != TriageCategory.YellowLow)
        {
            newTriage = TriageCategory.YellowLow;
        } else {
            IO.print("Invalid triage input!");
            return;
        }

        target.setTriageCategory(newTriage);
    }

    public static void removeGreenZonePatient()
    {
        Patient target = searchPrompt();
        Queue<Patient> temp = new Queue<Patient>();
        Patient value;
        while(
            (value = greenZone.dequeue()) != null
        )
        {
            if (target.getIdentificationNumber() == value.getIdentificationNumber())
                value.setAvailability(false);
            
            temp.enqueue(value);
        }

        while(
            (value = greenZone.dequeue()) != null
        )
        {
            temp.enqueue(value);
        }

        while(
            (value = temp.dequeue()) != null
        )
        {
            greenZone.enqueue(value);
        }
        
    }

    public static void dischargePatient()
    {
        Patient target = searchPrompt();
        if (target == null)
            return;
        String note = IO.readln("Discharge note : ");
        target.setDischargeNote(note);
        target.setAvailability(false);
        // LinkedList<Patient> list;
        // Queue<Patient> queue;

        // switch (target.getTriageCategory())
        // {
        //     case TriageCategory.Red: {
        //         list = redZone;
        //         break;
        //     }
            
        //     case TriageCategory.YellowHigh: {
        //         list = yellowZone;
        //         break;
        //     }

        //     case TriageCategory.YellowLow: {
        //         list = yellowZone;
        //         break;
        //     }

        //     case TriageCategory.Green: {
        //         queue = greenZone;
        //         break;
        //     }
        //     default: // this should be impossible, just make the intellisense happy
        //         break;
        // }

        // Patient value;
        // if (list != null)
        // {

        // }
    }

    public static boolean searchICCondition(Patient value, Patient target)
    {
        String valueStr = value.getIdentificationNumber().trim().toLowerCase();
        String targetStr = target.getIdentificationNumber().trim().toLowerCase();
        return valueStr.contains(targetStr);
    }

    public static boolean searchNameCondition(Patient value, Patient target)
    {
        String valueStr = value.getName().trim().toLowerCase();
        String targetStr = target.getName().trim().toLowerCase();
        return valueStr.contains(targetStr);
    }
} 