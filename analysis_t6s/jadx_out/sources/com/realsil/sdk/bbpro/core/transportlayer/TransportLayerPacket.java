package com.realsil.sdk.bbpro.core.transportlayer;

import F6.b;
import com.th3rdwave.safeareacontext.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class TransportLayerPacket {
    public static final int HEADER_LENGTH = 4;
    public static final byte SYNC_WORD = -86;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25407b = 0;
    public byte c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25408d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f25409e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25410f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f25411g = null;

    public static TransportLayerPacket builderPacket(byte[] bArr) {
        TransportLayerPacket transportLayerPacket = new TransportLayerPacket();
        if (transportLayerPacket.parse(bArr)) {
            return transportLayerPacket;
        }
        return null;
    }

    public static byte[] encode(int i3, int i10, byte[] bArr) {
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = (byte) (i10 & 255);
        bArr2[1] = (byte) ((i10 >> 8) & 255);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 2, length);
        }
        return encode(i3, bArr2);
    }

    public static byte[] encodePayload(int i3, byte[] bArr) {
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 2];
        bArr2[0] = (byte) (i3 & 255);
        bArr2[1] = (byte) ((i3 >> 8) & 255);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 2, length);
        }
        return bArr2;
    }

    public int getOpcode() {
        return this.f25410f;
    }

    public int getPacketLength() {
        return this.f25408d + 4;
    }

    public byte[] getParameters() {
        return this.f25411g;
    }

    public byte[] getPayload() {
        return this.f25409e;
    }

    public byte getSeqNum() {
        return this.c;
    }

    public boolean isAckPkt() {
        return this.f25410f == 0;
    }

    public boolean isAckRequired() {
        return this.f25410f != 769;
    }

    public boolean parse(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            b.i("LT_LENGTH_ERROR");
            return false;
        }
        this.f25406a = bArr;
        byte b10 = bArr[0];
        this.f25407b = b10;
        this.c = bArr[1];
        int i3 = ((bArr[3] << 8) | (bArr[2] & 255)) & 65535;
        this.f25408d = i3;
        if (b10 != -86) {
            b.i("LT_SYNCWORD_ERROR: " + g.d(bArr));
            return false;
        }
        if (i3 < 2) {
            b.i("LT_PAYLOAD_OPCODE_LENGTH_ERROR: " + g.d(bArr));
            return false;
        }
        if (bArr.length < i3 + 4) {
            b.i("LT_PAYLOAD_LENGTH_ERROR: " + g.d(bArr));
            return false;
        }
        byte[] bArr2 = new byte[i3];
        this.f25409e = bArr2;
        System.arraycopy(bArr, 4, bArr2, 0, i3);
        byte[] bArr3 = this.f25409e;
        this.f25410f = ((bArr3[0] & 255) | (bArr3[1] << 8)) & 65535;
        int i10 = this.f25408d - 2;
        byte[] bArr4 = new byte[i10];
        this.f25411g = bArr4;
        System.arraycopy(bArr, 6, bArr4, 0, i10);
        return true;
    }

    public AckPacket toAckPacket() {
        return AckPacket.builder(this.f25411g);
    }

    public static byte[] encode(int i3, byte[] bArr) {
        int length = bArr != null ? bArr.length : 0;
        byte[] bArr2 = new byte[length + 4];
        bArr2[0] = -86;
        bArr2[1] = (byte) i3;
        bArr2[2] = (byte) (length & 255);
        bArr2[3] = (byte) ((length >> 8) & 255);
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 4, length);
        }
        return bArr2;
    }
}
