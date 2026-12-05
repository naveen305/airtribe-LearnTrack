public class IdGenerator {
    private static int currentId = 100;

    public static int getNextStudentId() {
         currentId++;
        return currentId;
    }
}