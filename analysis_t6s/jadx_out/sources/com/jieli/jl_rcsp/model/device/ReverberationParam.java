package com.jieli.jl_rcsp.model.device;

import D0.c;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ReverberationParam {
    public static final int MASK = 1;
    private int depthValue;
    private boolean isOn;
    private int strengthValue;

    public ReverberationParam() {
    }

    public static ReverberationParam parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 5) {
            return null;
        }
        return new ReverberationParam(bArr[0] == 1, CHexConver.bytesToInt(bArr, 1, 2), CHexConver.bytesToInt(bArr, 3, 2));
    }

    public int getDepthValue() {
        return this.depthValue;
    }

    public int getStrengthValue() {
        return this.strengthValue;
    }

    public boolean isOn() {
        return this.isOn;
    }

    public void setDepthValue(int i3) {
        this.depthValue = i3;
    }

    public void setOn(boolean z10) {
        this.isOn = z10;
    }

    public void setStrengthValue(int i3) {
        this.strengthValue = i3;
    }

    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(CHexConver.intToByte(this.isOn ? 1 : 0));
        try {
            byteArrayOutputStream.write(CHexConver.int2byte2(this.depthValue));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.strengthValue));
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReverberationParam{isOn=");
        sb2.append(this.isOn);
        sb2.append(", depthValue=");
        sb2.append(this.depthValue);
        sb2.append(", strengthValue=");
        return c.m(sb2, this.strengthValue, '}');
    }

    public ReverberationParam(boolean z10, int i3, int i10) {
        setOn(z10);
        setDepthValue(i3);
        setStrengthValue(i10);
    }
}
