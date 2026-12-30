public class studentmarks
{
public static void main(String[] args)
  {

    // Taking marks of three subjects
    int sub1 = 70;
    int sub2 = 65;
    int sub3 = 75;

    // Calculating average
    int total = sub1 + sub2 + sub3;
    float average = total / 3.0f;

    // Display average
    System.out.println("Average Marks: " + average);

    // using if, else if and else
    if (average >= 60) {
        System.out.println("First Class");
    }
    else if (average >= 40) {
        System.out.println("Second Class");
    }
    else if (average >= 35) {
        System.out.println("Third Class");
    }
    else {
        System.out.println("Fail");
    }
}
}

