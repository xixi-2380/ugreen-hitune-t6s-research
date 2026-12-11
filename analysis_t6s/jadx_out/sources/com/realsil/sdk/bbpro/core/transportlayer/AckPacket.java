package com.realsil.sdk.bbpro.core.transportlayer;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AckPacket {
    public static final byte ACK_STATUS_BUSY = 4;
    public static final byte ACK_STATUS_COMPLETE = 0;
    public static final byte ACK_STATUS_DISALLOW = 1;
    public static final byte ACK_STATUS_PARAMETERS_ERROR = 3;
    public static final byte ACK_STATUS_PROCESS_FAIL = 5;
    public static final byte ACK_STATUS_UNKNOWN_COMMAND = 2;
    public static final byte CMD_SET_STATUS_GATT = 17;
    public static final byte CMD_SET_STATUS_GATT_ERROR = 18;
    public static final byte CMD_SET_STATUS_MUSIC_REQ = 8;
    public static final byte CMD_SET_STATUS_ONE_WRITE_EXTEND = 6;
    public static final byte CMD_SET_STATUS_SCENARIO_ERROR = 10;
    public static final byte CMD_SET_STATUS_TTS_REQ = 7;
    public static final byte CMD_SET_STATUS_VERSION_INCOMPATIBLE = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25363a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25364b = 0;

    public static AckPacket builder(byte[] bArr) {
        AckPacket ackPacket = new AckPacket();
        if (ackPacket.parse(bArr)) {
            return ackPacket;
        }
        return null;
    }

    public static byte[] encode(int i3, byte b10) {
        return new byte[]{0, 0, (byte) (i3 & 255), (byte) ((i3 >> 8) & 255), b10};
    }

    public byte getStatus() {
        return this.f25364b;
    }

    public int getToAckId() {
        return this.f25363a;
    }

    public boolean parse(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return false;
        }
        this.f25363a = ((bArr[0] & 255) | (bArr[1] << 8)) & 65535;
        this.f25364b = (byte) (bArr[2] & 255);
        return true;
    }

    public String toString() {
        return AbstractC1141j.r(Locale.US, "\n\topcode=0x%04X, status=0x%02X", new Object[]{Integer.valueOf(this.f25363a), Byte.valueOf(this.f25364b)}, new StringBuilder("ACK {"), "\n}");
    }
}
