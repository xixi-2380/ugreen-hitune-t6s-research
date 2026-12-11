package com.realsil.sdk.bbpro.llapt;

import android.os.Parcel;
import android.os.Parcelable;
import com.th3rdwave.safeareacontext.g;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class LlAptBasicInfo implements Parcelable {
    public static final Parcelable.Creator<LlAptBasicInfo> CREATOR = new a();
    public static final byte INVALID_GROUP_INDEX = -1;
    public static final byte INVALID_SCENARIO = -1;
    public static final byte LLAPT_SCENARIO_INACTIVE = -1;
    public static final byte LLAPT_SCENARIO_UNUSED = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25588b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f25590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte[] f25591f;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LlAptBasicInfo createFromParcel(Parcel parcel) {
            return new LlAptBasicInfo(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public LlAptBasicInfo[] newArray(int i3) {
            return new LlAptBasicInfo[i3];
        }
    }

    public /* synthetic */ LlAptBasicInfo(Parcel parcel, a aVar) {
        this(parcel);
    }

    public static LlAptBasicInfo builder(byte[] bArr) {
        if (bArr.length < 4) {
            return null;
        }
        byte b10 = bArr[0];
        byte b11 = bArr[1];
        int i3 = bArr[2] & 255;
        int i10 = bArr[3] & 255;
        byte[] bArr2 = new byte[i10];
        byte[] bArr3 = new byte[i10];
        if (i10 > 0) {
            System.arraycopy(bArr, 4, bArr2, 0, i10);
            int i11 = i10 + 4;
            if (i11 + i10 <= bArr.length) {
                System.arraycopy(bArr, i11, bArr3, 0, i10);
            } else {
                Arrays.fill(bArr3, (byte) 1);
            }
        }
        return new LlAptBasicInfo(b10, b11, i3, i10, bArr2, bArr3);
    }

    public final void a() {
        byte[] bArr = this.f25590e;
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

    public byte getActiveScenario(int i3) {
        byte[] bArr = this.f25590e;
        if (bArr != null && i3 >= 0 && i3 <= bArr.length) {
            int i10 = 0;
            for (byte b10 : bArr) {
                if (b10 != -1) {
                    if (i10 == i3) {
                        return b10;
                    }
                    i10++;
                }
            }
        }
        return (byte) -1;
    }

    public int getGroupNum() {
        return this.f25589d;
    }

    public byte[] getGroupPermission() {
        return this.f25591f;
    }

    public byte[] getGroupScenario() {
        return this.f25590e;
    }

    public byte getScenario(int i3) {
        byte[] bArr = this.f25590e;
        if (bArr != null && i3 >= 0 && i3 <= bArr.length) {
            return bArr[i3];
        }
        return (byte) -1;
    }

    public byte getStatus() {
        return this.f25588b;
    }

    public boolean isScenarioSupported() {
        byte[] bArr = this.f25590e;
        return bArr != null && bArr.length > 0;
    }

    public void setActiveGroupIndex(int i3) {
        if (((byte) (i3 & 255)) != -1) {
            this.c = i3;
            a();
            return;
        }
        byte[] bArr = this.f25590e;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        a();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("type=" + ((int) this.f25587a));
        sb2.append(", status=" + ((int) this.f25588b));
        sb2.append(", activeGroupIndex=" + this.c);
        sb2.append(", groupNum=" + this.f25589d);
        sb2.append(", scenario=" + g.d(this.f25590e));
        sb2.append(", permission=" + g.d(this.f25591f));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f25587a);
        parcel.writeByte(this.f25588b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f25589d);
        parcel.writeByteArray(this.f25590e);
        parcel.writeByteArray(this.f25591f);
    }

    public LlAptBasicInfo() {
    }

    public LlAptBasicInfo(byte b10, byte b11, int i3, int i10, byte[] bArr, byte[] bArr2) {
        this.f25587a = b10;
        this.f25588b = b11;
        this.f25589d = i10;
        this.f25590e = bArr;
        this.f25591f = bArr2;
        setActiveGroupIndex(i3);
    }

    public LlAptBasicInfo(Parcel parcel) {
        this.f25587a = parcel.readByte();
        this.f25588b = parcel.readByte();
        this.c = parcel.readInt();
        this.f25589d = parcel.readInt();
        this.f25590e = parcel.createByteArray();
        this.f25591f = parcel.createByteArray();
    }
}
