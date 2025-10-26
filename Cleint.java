
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;

public class Cleint {
    public void run() {
        int port = 8010;

        try {
            InetAddress address = InetAddress.getLocalHost();
            Socket socket = new Socket(address,port);
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

    }
}
