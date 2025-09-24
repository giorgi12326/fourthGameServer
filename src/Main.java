import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    float x;
    float y;
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ServerSocket server = new ServerSocket(9999);
        System.out.println("Server waiting...");

        Socket socket = server.accept();
        System.out.println("Client connected!");

        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

        while (true) {
            Object o = in.readObject();
            System.out.println("Server got: " + o);

            out.writeObject("ACK");
            out.flush();
        }
    }
}