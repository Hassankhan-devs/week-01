import java.net.*;

public class UdpServer {
    public static void main(String args[]) throws Exception {
        // open datagram socket on port 9876
        DatagramSocket sock = new DatagramSocket(9876);
        System.out.println("UDP Echo Server is running on port 9876...");

        byte[] receiveData = new byte[1000];
        byte[] sendData;

        while (true) {
            // receive packet from client
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            sock.receive(receivePacket);

            // extract message from client
            String clientMsg = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Received: " + clientMsg);

            // echo message back
            sendData = clientMsg.getBytes();
            InetAddress clientAddress = receivePacket.getAddress();
            int clientPort = receivePacket.getPort();

            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, clientAddress, clientPort);
            sock.send(sendPacket);

            System.out.println("Echoed back to client.\n");
        }
    }
}
