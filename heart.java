public class heart {
    
    public static void main(String[] args) {
        String message = "I LOVE YOU SHASHI";
        int n = 10;
        // Simple ASCII Heart with Message
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= 4 * n; j++) {
                double d1 = Math.sqrt(Math.pow(i - n, 2) + Math.pow(j - n, 2));
                double d2 = Math.sqrt(Math.pow(i - n, 2) + Math.pow(j - 3 * n, 2));
                if (d1 < n + 0.5 || d2 < n + 0.5) System.out.print("*");
                else System.out.print(" ");
            }
            System.out.println();
        }
        for (int i = 1; i < 2 * n; i++) {
            for (int j = 0; j < i; j++) System.out.print(" ");
            for (int j = 0; j < 4 * n + 1 - 2 * i; j++) {
                if (i >= 2 && i <= 4 && j > (4 * n - 2 * i - message.length()) / 2 && j <= (4 * n - 2 * i + message.length()) / 2 + 1) {
                    System.out.print(message.charAt(Math.min(j - (4 * n - 2 * i - message.length()) / 2 - 1, message.length()-1)));
                } else System.out.print("*");
            }
            System.out.println();
        }
    }
}

    

