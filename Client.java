import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        try {
            // Connect ke server
            Socket socket = new Socket("10.8.0.46", 12345);
            System.out.println("Terhubung ke server");

            // Kirim pesan ke server
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println("hallo");

            // Tutup koneksi
            out.close();
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}