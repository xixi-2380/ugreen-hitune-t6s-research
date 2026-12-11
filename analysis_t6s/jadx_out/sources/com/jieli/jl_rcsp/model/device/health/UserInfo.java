package com.jieli.jl_rcsp.model.device.health;

import D0.c;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.util.CHexConver;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class UserInfo implements IHealthSettingToAttr {
    public static final int SEX_MAN = 1;
    public static final int SEX_WOMAN = 0;
    private byte birthDay;
    private byte birthMonth;
    private int birthYear;
    private short height;
    private byte sex;
    private short weight;

    public UserInfo(byte[] bArr) {
        parseData(bArr);
    }

    private void parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        int i3 = 2;
        if (bArr.length >= 2) {
            this.height = CHexConver.bytesToShort(bArr[0], bArr[1]);
        } else {
            i3 = 0;
        }
        int i10 = i3 + 2;
        if (bArr.length >= i10) {
            this.weight = CHexConver.bytesToShort(bArr[i3], bArr[i3 + 1]);
            i3 = i10;
        }
        int i11 = i3 + 2;
        if (bArr.length >= i11) {
            this.birthYear = CHexConver.bytesToInt(bArr[i3], bArr[i3 + 1]);
            i3 = i11;
        }
        int i12 = i3 + 1;
        if (bArr.length >= i12) {
            this.birthMonth = bArr[i3];
            i3 = i12;
        }
        int i13 = i3 + 1;
        if (bArr.length >= i13) {
            this.birthDay = bArr[i3];
            i3 = i13;
        }
        if (bArr.length >= i3 + 1) {
            this.sex = bArr[i3];
        }
    }

    private byte[] toData() {
        return ByteBuffer.allocate(9).putShort(this.height).putShort(this.weight).putShort((short) this.birthYear).put(this.birthMonth).put(this.birthDay).put(this.sex).array();
    }

    public byte getBirthDay() {
        return this.birthDay;
    }

    public byte getBirthMonth() {
        return this.birthMonth;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public short getHeight() {
        return this.height;
    }

    public byte getSex() {
        return this.sex;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public int getType() {
        return 9;
    }

    public short getWeight() {
        return this.weight;
    }

    public UserInfo setBirthDay(byte b10) {
        this.birthDay = b10;
        return this;
    }

    public UserInfo setBirthMonth(byte b10) {
        this.birthMonth = b10;
        return this;
    }

    public UserInfo setBirthYear(int i3) {
        this.birthYear = i3;
        return this;
    }

    public UserInfo setHeight(short s10) {
        this.height = s10;
        return this;
    }

    public UserInfo setSex(byte b10) {
        this.sex = b10;
        return this;
    }

    public UserInfo setWeight(short s10) {
        this.weight = s10;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.device.health.IHealthSettingToAttr
    public AttrBean toAttr() {
        return new AttrBean().setType((byte) getType()).setAttrData(toData());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("UserInfo{height=");
        sb2.append((int) this.height);
        sb2.append(", weight=");
        sb2.append((int) this.weight);
        sb2.append(", year=");
        sb2.append(this.birthYear);
        sb2.append(", month=");
        sb2.append((int) this.birthMonth);
        sb2.append(", day=");
        sb2.append((int) this.birthDay);
        sb2.append(", sex=");
        return c.m(sb2, this.sex, '}');
    }
}
