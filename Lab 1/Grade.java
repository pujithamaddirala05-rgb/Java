public class Grade {
    public static void main(String[] args) {

        int marks = 85;
        char grade;

        if (marks >= 90)
            grade = 'A';
        else if (marks >= 80)
            grade = 'B';
        else if (marks >= 70)
            grade = 'C';
        else if (marks >= 60)
            grade = 'D';
        else
            grade = 'F';

        switch (grade) {
            case 'A':
                System.out.println("Grade A");
                break;

            case 'B':
                System.out.println("Grade B");
                break;

            case 'C':
                System.out.println("Grade C");
                break;

            case 'D':
                System.out.println("Grade D");
                break;

            default:
                System.out.println("Fail");
        }
    }
}