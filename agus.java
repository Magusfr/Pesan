import java.net.Socket;
import java.io.PrintWriter;

public class agus {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("10.8.0.32", 12345);
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            out.println("Hallo Lang");
            System.out.println("Pesan terkirim!");

            s.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
} 
