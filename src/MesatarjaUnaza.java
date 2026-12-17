void main() {
    final int GRADES = 3;

    int sum = 0;

    for (int i = 1; i <= GRADES; i++) {
//        String text = IO.readln("Nota " + i + ": ");
//        int grade = Integer.parseInt(text);
        int grade = Integer.parseInt(IO.readln("Nota " + i + ": "));
//        sum = sum + grade;
        sum += grade;
        // Trace table
        // IO.println("i: " + i + " grade: " + grade + " sum: " + sum);
    }

    double average = (double) sum / GRADES;
//    IO.println("Mesatarja: " + average);
    System.out.printf("Mesatarja: %.2f", average);
}