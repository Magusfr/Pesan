import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Javati3asocket {
    public static void main(String[] args) {
        try {
            ServerSocket s = new ServerSocket(12345);
            System.out.println("Menunggu koneksi...");
            Socket server = s.accept();
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(server.getInputStream())
            );
            String pesan = in.readLine();
            System.out.println("pesan = " + pesan);
            server.close();
            s.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
