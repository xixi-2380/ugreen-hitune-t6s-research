package com.jieli.jl_rcsp.model.device.health;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.util.CHexConver;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class EmergencyContact implements IHealthSettingToAttr {
    private String number;
    private int phoneLen;

    public EmergencyContact(byte[] bArr) {
        parseData(bArr);
    }

    private void parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        int iByteToInt = CHexConver.byteToInt(bArr[0]);
        this.phoneLen = iByteToInt;
        int iMin = Math.min(bArr.length - 1, iByteToInt);
        this.phoneLen = iMin;
        if (bArr.length >= iMin + 1) {
            try {
                this.number = new String(bArr, 1, iMin);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private byte[] toData() {
        if (TextUtils.isEmpty(this.number)) {
            return new byte[]{0};
        }
        byte[] bytes = this.number.getBytes();
        int length = bytes.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 1);
        byteBufferAllocate.put(CHexConver.intToByte(length));
        byteBufferAllocate.put(bytes);
        return byteBufferAllocate.array();
    }

    public String getNumber() {
        return this.number;
    }

    public int getPhoneLen() {
        return this.phoneLen;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public int getType() {
        return 12;
    }

    public EmergencyContact setNumber(String str) {
        this.number = str;
        return this;
    }

    public EmergencyContact setPhoneLen(int i3) {
        this.phoneLen = i3;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public AttrBean toAttr() {
        AttrBean attrBean = new AttrBean();
        attrBean.setAttrData(toData());
        attrBean.setType((byte) getType());
        return attrBean;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("EmergencyContact{phoneLen=");
        sb2.append(this.phoneLen);
        sb2.append(", number='");
        return d1.p(this.number, "'}", sb2);
    }
}
