package org.ugreenresearch.t6sreadonly;

public final class Protocol {
    private Protocol() {}

    public static byte[] readPacket(int cmd) {
        // Only queries observed in this APK are expressible through this entry point.
        if (cmd != 1 && cmd != 4 && cmd != 13 && cmd != 32)
            throw new IllegalArgumentException("Not an allowed read command");
        byte[] packet = {(byte)0xaa, (byte)0xbb, (byte)0xcc,
                (byte)cmd, 1, (byte)(cmd == 32 ? 1 : 0), 0, 0};
        int crc = crc16(packet, 3, 3);
        packet[6] = (byte)crc;
        packet[7] = (byte)(crc >> 8);
        return packet;
    }

    public static int crc16(byte[] bytes, int offset, int length) {
        int crc = 0xffff;
        for (int i = offset; i < offset + length; i++) {
            crc ^= bytes[i] & 255;
            for (int bit = 0; bit < 8; bit++)
                crc = (crc & 1) != 0 ? (crc >>> 1) ^ 0xa001 : crc >>> 1;
        }
        return crc & 0xffff;
    }

    public static boolean hasValidDeviceState(byte[] data) {
        for (int i = 0; i + 8 <= data.length; i++) {
            if ((data[i] & 255) != 0xdd || (data[i+1] & 255) != 0xee
                    || (data[i+2] & 255) != 0xff || data[i+3] != 4) continue;
            int length = data[i+5] & 255;
            int end = i + 8 + length;
            if (length < 16 || end > data.length || data[i+4] == 0) continue;
            int crc = responseCrc16(data, i+3, length+3);
            if ((data[end-2] & 255) == (crc & 255)
                    && (data[end-1] & 255) == (crc >> 8)) return true;
        }
        return false;
    }

    public static int responseCrc16(byte[] bytes, int offset, int length) {
        // T6s 0.3.0 responses use CRC-16/CCITT-FALSE; requests use Modbus CRC.
        int crc = 0xffff;
        for (int i = offset; i < offset + length; i++) {
            crc ^= (bytes[i] & 255) << 8;
            for (int bit = 0; bit < 8; bit++)
                crc = (crc & 0x8000) != 0 ? (crc << 1) ^ 0x1021 : crc << 1;
            crc &= 0xffff;
        }
        return crc;
    }

    public static String hex(byte[] data) {
        StringBuilder result = new StringBuilder();
        for (byte b : data) result.append(String.format(java.util.Locale.ROOT, "%02X", b & 255));
        return result.toString();
    }
}
