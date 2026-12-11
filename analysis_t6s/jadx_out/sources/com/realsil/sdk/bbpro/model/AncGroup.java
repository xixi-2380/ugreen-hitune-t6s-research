package com.realsil.sdk.bbpro.model;

import F6.b;
import android.os.Parcel;
import android.os.Parcelable;
import com.th3rdwave.safeareacontext.g;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AncGroup implements Parcelable {
    public static final byte ANC_SCENARIO_INACTIVE = -1;
    public static final byte ANC_SCENARIO_NA = 0;

    @Deprecated
    public static final byte ANC_SCENARIO_UNKNOWN = -1;
    public static final byte ANC_SCENARIO_UNUSED = -2;
    public static final Parcelable.Creator<AncGroup> CREATOR = new Parcelable.Creator<AncGroup>() { // from class: com.realsil.sdk.bbpro.model.AncGroup.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AncGroup createFromParcel(Parcel parcel) {
            return new AncGroup(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AncGroup[] newArray(int i3) {
            return new AncGroup[i3];
        }
    };
    public static final byte INVALID_GROUP_INDEX = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25622b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f25624e;

    public static AncGroup builder(byte[] bArr) {
        byte[] bArr2 = null;
        if (bArr.length < 4) {
            return null;
        }
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        int i3 = bArr[2] & 255;
        int i10 = bArr[3] & 255;
        int length = bArr.length - 4;
        if (length > 0) {
            bArr2 = new byte[length];
            System.arraycopy(bArr, 4, bArr2, 0, length);
        }
        return new AncGroup(b10, b11, i3, i10, bArr2);
    }

    public final void a() {
        byte[] bArr = this.f25624e;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        int i3 = 0;
        int i10 = -1;
        int i11 = -1;
        for (byte b10 : bArr) {
            if (b10 != -1) {
                if (b10 == -2) {
                    i3++;
                } else {
                    if (i10 < 0) {
                        i10 = i3;
                    }
                    i11 = i3;
                    i3++;
                }
            }
        }
        int i12 = this.c;
        if (i12 < i10 || i12 > i11) {
            this.c = i10;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getActiveGroupIndex() {
        return this.c;
    }

    public byte getActiveSenario(int i3) {
        byte[] bArr = this.f25624e;
        if (bArr != null && i3 >= 0 && i3 <= bArr.length) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                byte[] bArr2 = this.f25624e;
                if (i10 >= bArr2.length) {
                    break;
                }
                byte b10 = bArr2[i10];
                if (b10 != -1) {
                    if (i11 == i3) {
                        return b10;
                    }
                    i11++;
                }
                i10++;
            }
        }
        return (byte) -1;
    }

    public int getGroupNum() {
        return this.f25623d;
    }

    public byte[] getGroupScenario() {
        return this.f25624e;
    }

    public byte getScenario(int i3) {
        byte[] bArr = this.f25624e;
        if (bArr != null && i3 >= 0 && i3 <= bArr.length) {
            return bArr[i3];
        }
        return (byte) -1;
    }

    public byte getStatus() {
        return this.f25622b;
    }

    public boolean isAncScenarioSupported() {
        return getActiveSenario(0) != -1;
    }

    public void setActiveGroupIndex(int i3) {
        if (((byte) (i3 & 255)) != -1) {
            this.c = i3;
            a();
        } else {
            byte[] bArr = this.f25624e;
            if (bArr != null && bArr.length > 0) {
                a();
            }
        }
        b.i(String.format(Locale.US, "activeGroupIndex=%d, groupIndex=%02X", Integer.valueOf(this.c), Integer.valueOf(i3)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AncGroup {");
        sb2.append("\n\ttype=" + ((int) this.f25621a));
        sb2.append(", status=" + ((int) this.f25622b));
        sb2.append(", activeGroupIndex=" + this.c);
        sb2.append("\n\tgroupNum=" + this.f25623d);
        sb2.append(", groupScenario=" + g.d(this.f25624e));
        sb2.append("\n}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f25621a);
        parcel.writeByte(this.f25622b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f25623d);
        parcel.writeByteArray(this.f25624e);
    }

    public AncGroup(byte b10, byte b11, int i3, int i10, byte[] bArr) {
        this.f25621a = b10;
        this.f25622b = b11;
        this.f25623d = i10;
        this.f25624e = bArr;
        setActiveGroupIndex(i3);
    }

    public AncGroup(Parcel parcel) {
        this.f25621a = parcel.readByte();
        this.f25622b = parcel.readByte();
        this.c = parcel.readInt();
        this.f25623d = parcel.readInt();
        this.f25624e = parcel.createByteArray();
    }
}
