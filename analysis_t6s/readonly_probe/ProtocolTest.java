import org.ugreenresearch.t6sreadonly.Protocol;
import java.nio.charset.StandardCharsets;

public class ProtocolTest {
    public static void main(String[] args) {
        byte[] check = "123456789".getBytes(StandardCharsets.US_ASCII);
        if (Protocol.crc16(check, 0, check.length) != 0x4b37) throw new AssertionError("CRC reference");
        if (Protocol.responseCrc16(check, 0, check.length) != 0x29b1) throw new AssertionError("Response CRC reference");
        for (int cmd = 0; cmd < 256; cmd++) {
            boolean allowed = cmd == 1 || cmd == 4 || cmd == 13 || cmd == 32;
            try {
                byte[] packet = Protocol.readPacket(cmd);
                if (!allowed || packet.length != 8 || packet[3] != (byte)cmd
                        || packet[5] != (byte)(cmd == 32 ? 1 : 0)) throw new AssertionError("Read allowlist");
                int crc = Protocol.crc16(packet, 3, 3);
                if ((packet[6] & 255) != (crc & 255) || (packet[7] & 255) != (crc >> 8)) throw new AssertionError("Packet CRC");
            } catch (IllegalArgumentException e) { if (allowed) throw e; }
        }
        byte[] response = new byte[24];
        response[0]=(byte)0xdd; response[1]=(byte)0xee; response[2]=(byte)0xff;
        response[3]=4; response[4]=1; response[5]=16;
        int crc=Protocol.responseCrc16(response,3,19);
        response[22]=(byte)crc; response[23]=(byte)(crc>>8);
        if (!Protocol.hasValidDeviceState(response)) throw new AssertionError("Valid state response");
        response[8] ^= 1;
        if (Protocol.hasValidDeviceState(response)) throw new AssertionError("Corrupt response accepted");
        String fixture="DDEEFF0401163C32FFA00001000001050608010407080100010100009A53";
        byte[] captured=new byte[fixture.length()/2];
        for(int i=0;i<captured.length;i++) captured[i]=(byte)Integer.parseInt(fixture.substring(i*2,i*2+2),16);
        if(!Protocol.hasValidDeviceState(captured)) throw new AssertionError("Captured T6s state rejected");
        System.out.println("CRC, 256-command allowlist, and response validation passed");
    }
}
