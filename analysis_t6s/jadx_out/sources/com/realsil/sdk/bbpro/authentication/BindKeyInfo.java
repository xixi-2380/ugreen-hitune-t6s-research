package com.realsil.sdk.bbpro.authentication;

import com.th3rdwave.safeareacontext.g;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class BindKeyInfo {
    public static final byte STATUS_DEVICE_KEY_EXIST = 1;
    public static final byte STATUS_DEVICE_KEY_FORCE_EXCHANGE = 2;
    public static final byte STATUS_DEVICE_KEY_NOT_FOUND = 0;
    public byte deviceKeyStatus;
    public byte[] peerPublicKey;
    public byte[] privateKey;
    public byte[] publicKey;
    public byte[] shareKey;

    public BindKeyInfo(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.deviceKeyStatus = (byte) 0;
        this.privateKey = bArr;
        this.publicKey = bArr2;
        this.shareKey = bArr3;
        this.peerPublicKey = bArr4;
        if (bArr == null || bArr.length != 24 || bArr2 == null || bArr2.length != 48 || bArr4 == null || bArr4.length != 48) {
            this.deviceKeyStatus = (byte) 0;
        } else {
            this.deviceKeyStatus = (byte) 1;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("BindKeyInfo {");
        sb2.append(String.format("\n\tdeviceKeyStatus=0x%04X", Byte.valueOf(this.deviceKeyStatus)));
        byte[] bArr = this.privateKey;
        if (bArr != null) {
            Locale locale = Locale.US;
            sb2.append("\n\tprivateKey=(" + bArr.length + ")" + g.d(this.privateKey));
        }
        byte[] bArr2 = this.publicKey;
        if (bArr2 != null) {
            Locale locale2 = Locale.US;
            sb2.append("\n\tpublicKey=(" + bArr2.length + ")" + g.d(this.publicKey));
        }
        byte[] bArr3 = this.shareKey;
        if (bArr3 != null) {
            Locale locale3 = Locale.US;
            sb2.append("\n\tshareKey=(" + bArr3.length + ")" + g.d(this.shareKey));
        }
        byte[] bArr4 = this.peerPublicKey;
        if (bArr4 != null) {
            Locale locale4 = Locale.US;
            sb2.append("\n\tpeerPublicKey=(" + bArr4.length + ")" + g.d(this.peerPublicKey));
        }
        return sb2.toString();
    }
}
