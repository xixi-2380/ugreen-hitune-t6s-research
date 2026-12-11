package com.seilon.protocol_sdk.message;

import com.seilon.protocol_sdk.LockControlMessage;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class HandshakeMessage extends LockControlMessage {
    private byte[] aeskey;
    private String fingerprintNum;
    private String firmwareVersion;
    private String mac;
    private String product;
    private String protocalVersion;
    private String wakeSource;

    public HandshakeMessage(String str, long j) {
        setCmdCategory((byte) 2);
        setCmd((byte) 8);
        byte[] bArr = new byte[39];
        System.arraycopy(str.getBytes(), 0, bArr, 0, 32);
        System.arraycopy(encodeDateTimeWithTimezone(j), 0, bArr, 32, 7);
        setData(bArr);
    }

    public static byte[] encodeDateTimeWithTimezone(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return new byte[]{(byte) (calendar.get(1) % 100), (byte) (calendar.get(2) + 1), (byte) calendar.get(5), (byte) calendar.get(11), (byte) calendar.get(12), (byte) calendar.get(13), (byte) (TimeZone.getDefault().getRawOffset() / 3600000)};
    }

    public byte[] getAeskey() {
        return this.aeskey;
    }

    public String getFingerprintNum() {
        return this.fingerprintNum;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public String getMac() {
        return this.mac;
    }

    public String getProduct() {
        return this.product;
    }

    public String getProtocalVersion() {
        return this.protocalVersion;
    }

    public String getWakeSource() {
        return this.wakeSource;
    }

    public void setAeskey(byte[] bArr) {
        this.aeskey = bArr;
    }

    public void setFingerprintNum(String str) {
        this.fingerprintNum = str;
    }

    public void setFirmwareVersion(String str) {
        this.firmwareVersion = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setProduct(String str) {
        this.product = str;
    }

    public void setProtocalVersion(String str) {
        this.protocalVersion = str;
    }

    public void setWakeSource(String str) {
        this.wakeSource = str;
    }
}
