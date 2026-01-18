 public class StudentMarks {
        public static void main(String[] args) {
            int[][][] marks = {
                { {85, 90}, {78, 82}, {80, 85} }, // Semester 1: [Math, Science], [English, History], [Physics, Chemistry]
                { {88, 92}, {75, 80}, {85, 87} }  // Semester 2
            };
    
            for (int sem = 0; sem < marks.length; sem++) {
                System.out.println("Semester " + (sem + 1) + ":");
                for (int subject = 0; subject < marks[sem].length; subject++) {
                    System.out.println("  Subject " + (subject + 1) + " Marks: " + marks[sem][subject][0] + ", " + marks[sem][subject][1]);
                }
            }
        }
    }
