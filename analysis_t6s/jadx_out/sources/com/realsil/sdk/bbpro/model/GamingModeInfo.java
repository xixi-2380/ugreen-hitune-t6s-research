package com.realsil.sdk.bbpro.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.realsil.sdk.bbpro.e.a;
import com.realsil.sdk.bbpro.e.b;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class GamingModeInfo implements Parcelable {
    public static final Parcelable.Creator<GamingModeInfo> CREATOR = new Parcelable.Creator<GamingModeInfo>() { // from class: com.realsil.sdk.bbpro.model.GamingModeInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GamingModeInfo createFromParcel(Parcel parcel) {
            return new GamingModeInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GamingModeInfo[] newArray(int i3) {
            return new GamingModeInfo[i3];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25762b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25763d;

    public GamingModeInfo() {
        this.f25761a = false;
        this.f25762b = 0;
        this.c = -1;
        this.f25763d = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCurrentLatencyLevel() {
        return this.f25763d;
    }

    public int getLatencyValue() {
        return this.f25762b;
    }

    public int getMaxLatencyLevel() {
        return this.c;
    }

    public boolean isGamingModeEnabled() {
        return this.f25761a;
    }

    public void setGamingModeEnabled(boolean z10) {
        this.f25761a = z10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GamingModeInfo {");
        sb2.append("\n\tenabled=" + this.f25761a);
        if (this.f25761a) {
            Locale locale = Locale.US;
            sb2.append("\n\tlatencyValue=" + this.f25762b);
            sb2.append("\n\tlatencyLevel=" + this.f25763d + "/" + this.c);
        }
        sb2.append("\n}");
        return sb2.toString();
    }

    public void updateLowLatencyInfo(a aVar) {
        this.f25761a = aVar.f25420a;
        this.f25762b = aVar.f25421b;
        this.c = aVar.c;
        this.f25763d = aVar.f25422d;
    }

    public void updateLowLatencyLevelReport(b bVar) {
        this.f25762b = bVar.f25424b;
        this.f25763d = bVar.f25423a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f25761a ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f25762b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f25763d);
    }

    public GamingModeInfo(Parcel parcel) {
        this.f25761a = false;
        this.f25762b = 0;
        this.c = -1;
        this.f25763d = -1;
        this.f25761a = parcel.readByte() != 0;
        this.f25762b = parcel.readInt();
        this.c = parcel.readInt();
        this.f25763d = parcel.readInt();
    }
}
