package com.jieli.jl_rcsp.model.device.health;

import D0.c;
import android.text.TextUtils;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.util.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class FallDetection implements IHealthSettingToAttr {
    public static final byte MODE_BRIGHT = 0;
    public static final byte MODE_CALL = 2;
    public static final byte MODE_SHAKE = 1;
    private String contact;
    private boolean enable;
    private byte mode;

    public FallDetection(byte[] bArr) {
        parseData(bArr);
    }

    private void parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        int iMin = 0;
        int i3 = 1;
        this.enable = CHexConver.byteToInt(bArr[0]) == 1;
        if (bArr.length >= 2) {
            this.mode = bArr[1];
            i3 = 2;
        }
        this.contact = "";
        int i10 = i3 + 1;
        if (bArr.length >= i10) {
            iMin = Math.min(CHexConver.byteToInt(bArr[i3]), bArr.length - i10);
            i3 = i10;
        }
        if (iMin <= 0 || bArr.length < i3 + iMin) {
            return;
        }
        this.contact = new String(bArr, i3, iMin).trim();
    }

    private byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(new byte[]{this.enable ? (byte) 1 : (byte) 0, this.mode});
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        if (this.mode == 2 && !TextUtils.isEmpty(this.contact)) {
            try {
                byteArrayOutputStream.write(this.contact.getBytes().length);
                byteArrayOutputStream.write(this.contact.getBytes());
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String getContact() {
        return this.contact;
    }

    public byte getMode() {
        return this.mode;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public int getType() {
        return 7;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public FallDetection setContact(String str) {
        this.contact = str;
        return this;
    }

    public FallDetection setEnable(boolean z10) {
        this.enable = z10;
        return this;
    }

    public FallDetection setMode(byte b10) {
        this.mode = b10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public AttrBean toAttr() {
        return new AttrBean().setAttrData(toData()).setType((byte) getType());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FallDetection{contact='");
        sb2.append(this.contact);
        sb2.append("', enable=");
        sb2.append(this.enable);
        sb2.append(", mode=");
        return c.m(sb2, this.mode, '}');
    }
}
