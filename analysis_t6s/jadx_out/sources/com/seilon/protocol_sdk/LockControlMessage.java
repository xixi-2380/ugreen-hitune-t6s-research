package com.seilon.protocol_sdk;

import androidx.appcompat.widget.d1;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class LockControlMessage implements Serializable {
    private byte check;
    private byte cmd;
    private byte cmdCategory;
    private byte[] data;
    private byte dataCheck;
    private boolean isNeedUpdateDefaultKey = false;
    private String key;
    private int length;
    private int pid;
    private int protocol;

    public static LockControlMessage parse(byte[] bArr) {
        LockControlMessage lockControlMessage = new LockControlMessage();
        lockControlMessage.setData(bArr);
        lockControlMessage.setCheck(lockControlMessage.countCheck());
        return lockControlMessage;
    }

    public byte countCheck() {
        byte[] bArr = this.data;
        if (bArr != null && bArr.length > 0) {
            int i3 = 0;
            while (true) {
                byte[] bArr2 = this.data;
                if (i3 >= bArr2.length) {
                    break;
                }
                this.check = (byte) (bArr2[i3] ^ this.check);
                i3++;
            }
        }
        return this.check;
    }

    public byte getCheck() {
        return this.check;
    }

    public byte getCmd() {
        return this.cmd;
    }

    public byte getCmdCategory() {
        return this.cmdCategory;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getLength() {
        return this.length;
    }

    public int getPid() {
        return this.pid;
    }

    public int getProtocol() {
        return this.protocol;
    }

    public boolean isNeedUpdateDefaultKey() {
        return this.isNeedUpdateDefaultKey;
    }

    public boolean onSuccessData() {
        byte[] bArr = this.data;
        return bArr != null && bArr.length > 0 && bArr[0] == 0;
    }

    public void setCheck(byte b10) {
        this.check = b10;
    }

    public void setCmd(byte b10) {
        this.cmd = b10;
    }

    public void setCmdCategory(byte b10) {
        this.cmdCategory = b10;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setLength(int i3) {
        this.length = i3;
    }

    public void setNeedUpdateDefaultKey(boolean z10) {
        this.isNeedUpdateDefaultKey = z10;
    }

    public void setPid(int i3) {
        this.pid = i3;
    }

    public void setProtocol(int i3) {
        this.protocol = i3;
    }

    public byte[] toBytes() {
        byte[] bArr = this.data;
        int length = bArr == null ? 0 : bArr.length;
        this.length = length;
        byte[] bArr2 = new byte[length];
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, 0, length);
        }
        this.check = countCheck();
        return bArr2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LockControlMessage{length=");
        sb2.append(this.length);
        sb2.append(", cmdCategory=");
        sb2.append((int) this.cmdCategory);
        sb2.append(", cmd=");
        sb2.append((int) this.cmd);
        sb2.append(", data=");
        sb2.append(Arrays.toString(this.data));
        sb2.append(", pid=");
        sb2.append(this.pid);
        sb2.append(", check=");
        sb2.append((int) this.check);
        sb2.append(", isNeedUpdateDefaultKey=");
        return d1.u(sb2, this.isNeedUpdateDefaultKey, '}');
    }
}
