
public class DevTest {
    public static void main(String[] args) {
    }

        public class PrettyHeader {

        public static void main(String[] args) {
            prettyHeader("Message Centered Here");
            prettyHeader("CS Class Assignment");
            prettyHeader("Java Rocks!");
        }

        public static void prettyHeader(String msg) {
            final int TOTAL_WIDTH = 60;

            // Top border
            for (int i = 0; i < TOTAL_WIDTH; i++) {
                System.out.print("*");
            }
            System.out.println();

            // Middle row
            System.out.print("***"); // left border
            int msgLen = msg.length();
            int spaceAvail = TOTAL_WIDTH - 6; // remove 3 stars on each side
            int leftSpaces = (spaceAvail - msgLen) / 2;
            int rightSpaces = spaceAvail - msgLen - leftSpaces;

            for (int i = 0; i < leftSpaces; i++) {
                System.out.print(" ");
            }
            System.out.print(msg);
            for (int i = 0; i < rightSpaces; i++) {
                System.out.print(" ");
            }
            System.out.println("***"); // right border

            // Bottom border
            for (int i = 0; i < TOTAL_WIDTH; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
