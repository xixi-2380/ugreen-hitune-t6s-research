package com.realsil.sdk.bbpro.anc;

import android.os.Parcel;
import android.os.Parcelable;
import com.th3rdwave.safeareacontext.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AncScenarioGroupInfo implements Parcelable {
    public static final Parcelable.Creator<AncScenarioGroupInfo> CREATOR = new a();
    public static final byte INVALID_SCENARIO = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f25222b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AncScenarioGroupInfo createFromParcel(Parcel parcel) {
            return new AncScenarioGroupInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AncScenarioGroupInfo[] newArray(int i3) {
            return new AncScenarioGroupInfo[i3];
        }
    }

    public AncScenarioGroupInfo(int i3, byte[] bArr) {
        this.f25221a = i3;
        this.f25222b = bArr;
    }

    public static AncScenarioGroupInfo builder(byte[] bArr) {
        byte[] bArr2 = null;
        if (bArr.length < 1) {
            return null;
        }
        int i3 = bArr[0] & 255;
        int length = bArr.length - 1;
        if (length > 0) {
            bArr2 = new byte[length];
            System.arraycopy(bArr, 1, bArr2, 0, length);
        }
        return new AncScenarioGroupInfo(i3, bArr2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getGroupNum() {
        return this.f25221a;
    }

    public byte[] getGroupScenario() {
        return this.f25222b;
    }

    public byte getSenario(int i3) {
        byte[] bArr = this.f25222b;
        if (bArr != null && i3 >= 0 && i3 <= bArr.length) {
            return bArr[i3];
        }
        return (byte) 0;
    }

    public boolean isSenarioSupported() {
        byte[] bArr = this.f25222b;
        return bArr != null && bArr.length > 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LlAptScenarioGroupInfo{");
        sb2.append("\n\tgroupNum=" + this.f25221a);
        sb2.append("\n\tgroupScenario=" + g.d(this.f25222b));
        sb2.append("\n}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f25221a);
        parcel.writeByteArray(this.f25222b);
    }

    public AncScenarioGroupInfo(Parcel parcel) {
        this.f25221a = parcel.readInt();
        this.f25222b = parcel.createByteArray();
    }
}
