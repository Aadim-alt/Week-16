public class Student
{
    private String name;
    private int age;
    private String school;
    private int grade;
    private String citizenship;
    private String phone;

    // Constructor
    public Student(String name, int age, String school, int grade, String citizenship, String phone)
    {
        this.name = name;
        this.age = age;
        this.school = school;
        this.grade = grade;
        this.citizenship = citizenship;
        this.phone = phone;
    }

    // Getters
    public String getName()
    {
        return name;
    }

    public int getAge()
    {
        return age;
    }

    public String getSchool()
    {
        return school;
    }

    public int getGrade()
    {
        return grade;
    }

    public String getCitizenship()
    {
        return citizenship;
    }

    public String getPhone()
    {
        return phone;
    }

    // Method to get initials
    public String getNameInitials()
    {
        String[] parts = name.split(" ");
        String initials = "";

        for(int i = 0; i < parts.length; i++)
        {
            initials += parts[i].charAt(0) + ".";
        }

        return initials;
    }

    // toString method
    public String toString()
    {
        return String.format("%s | %d | Grade %d | %s | %s",
                name, age, grade, school, phone);
    }
}
//CensusProcessor
public class CensusProcessor
{
    public static Student[] parseCSV(String[] csvData)
    {
        // skip header so size -1
        Student[] students = new Student[csvData.length - 1];

        int index = 0;

        for(int i = 1; i < csvData.length; i++)
        {
            String line = csvData[i];

            String[] data = line.split(",");

            String name = data[0].trim();
            int age = Integer.parseInt(data[1].trim());
            String school = data[2].trim();
            int grade = Integer.parseInt(data[3].trim());
            String citizenship = data[4].trim();
            String phone = data[5].trim();

            students[index] = new Student(name, age, school, grade, citizenship, phone);
            index++;
        }

        return students;
    }
}



// testcensus
public class TestCensus
{
    public static void main(String[] args)
    {
        String[] csvData = {
            "Name,Age,School,Grade,Citizenship,Phone",
            "Ram Bahadur Thapa,18,Iathar Int. College,12,01-0012345,9841234567",
            "Sita Kumari Rai,17,Iathar Int. College,11,01-0054321,9807654321",
            "Hari Prasad Sharma,19,IKC College,12,02-0098765,9812345678",
            "Gita Devi Tamang,16,ICP College,10,03-0011111,9800000000",
            "Bikash Kumar Limbu,18,Iathar Int. College,12,01-0077777,9841111111",
            "Anita Rai,17,IKC College,11,04-0022222,9812340000",
            "Deepak Shah,20,ICP College,12,01-00ABCDE,9867890123"
        };

        Student[] students = CensusProcessor.parseCSV(csvData);

        for(int i = 0; i < students.length; i++)
        {
            System.out.println(students[i]);
        }
    }
}

//inside census processor style
public static String generateCensusReport(Student[] students)
{
    StringBuilder report = new StringBuilder();

    int total = students.length;
    int valid = 0;
    int invalid = 0;

    int totalAge = 0;
    String longestName = "";

    int school1 = 0;
    int school2 = 0;
    int school3 = 0;

    // Count data
    for(int i = 0; i < students.length; i++)
    {
        Student s = students[i];

        if(s.isValidCitizenship())
            valid++;
        else
            invalid++;

        totalAge += s.getAge();

        if(s.getName().length() > longestName.length())
            longestName = s.getName();

        // Count per school (based on given data)
        if(s.getSchool().equals("Iathar Int. College"))
            school1++;
        else if(s.getSchool().equals("IKC College"))
            school2++;
        else if(s.getSchool().equals("ICP College"))
            school3++;
    }

    double avgAge = (double) totalAge / total;

    // ===== TITLE =====
    report.append("=====================================\n");
    report.append("         CENSUS REPORT\n");
    report.append("=====================================\n");

    report.append(String.format("Total: %d | Valid: %d | Invalid: %d\n\n",
            total, valid, invalid));

    // ===== STUDENT LIST =====
    report.append(String.format("%-8s %-22s %-5s %-6s %-8s\n",
            "Init", "Name", "Age", "Grade", "Status"));
    report.append("-------------------------------------------------------------\n");

    for(int i = 0; i < students.length; i++)
    {
        Student s = students[i];

        String status = s.isValidCitizenship() ? "Valid" : "Invalid";

        report.append(String.format("%-8s %-22s %-5d %-6d %-8s\n",
                s.getNameInitials(),
                s.getName(),
                s.getAge(),
                s.getGrade(),
                status));
    }

    // ===== STATISTICS =====
    report.append("\n=========== STATISTICS ===========\n");
    report.append(String.format("Average Age: %.2f\n", avgAge));
    report.append(String.format("Longest Name: %s\n", longestName));
    report.append("\nStudents Per School:\n");
    report.append(String.format("Iathar Int. College: %d\n", school1));
    report.append(String.format("IKC College: %d\n", school2));
    report.append(String.format("ICP College: %d\n", school3));

    return report.toString();
}
