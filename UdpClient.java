import java.net.*;

public class UdpClient {
    public static void main(String args[]) throws Exception {
        // Check if user entered both arguments (server IP and message)
        if (args.length < 2) {
            System.out.println("Usage: java UdpClient <server IP> <message>");
            return;
        }

        // get server address and open socket
        InetAddress serverAdr = InetAddress.getByName(args[0]);
        DatagramSocket sock = new DatagramSocket();

        // build packet addressed to server, then send it
        byte[] outBuf = args[1].getBytes("US-ASCII");
        DatagramPacket outPkt = new DatagramPacket(outBuf, outBuf.length, serverAdr, 9876);
        sock.send(outPkt);
        System.out.println("Message sent to server: " + args[1]);

        // create buffer and packet for reply, then receive it
        byte[] inBuf = new byte[1000];
        DatagramPacket inPkt = new DatagramPacket(inBuf, inBuf.length);
        sock.receive(inPkt);

        // print buffer contents and close socket
        String reply = new String(inPkt.getData(), 0, inPkt.getLength(), "US-ASCII");
        System.out.println("Server replied: " + reply);

        sock.close();
    }
}
sdasdhdugadjkhadqenhhvjhajjhsdbajsjdadxaaasasassassjhassauhh j