package com.realsil.sdk.bbpro.vp;

import android.os.Parcel;
import android.os.Parcelable;
import com.realsil.sdk.bbpro.l.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class VpLanguage implements Parcelable {
    public static final byte CHINESE = 2;
    public static final Parcelable.Creator<VpLanguage> CREATOR = new a();
    public static final byte ENGLISH = 1;
    public static final byte FIT_SYSTEM = 0;
    public static final byte FRANCH = 3;
    public static final byte PORTUGUESE = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f25810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f25811b;
    public byte c;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VpLanguage createFromParcel(Parcel parcel) {
            return new VpLanguage(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VpLanguage[] newArray(int i3) {
            return new VpLanguage[i3];
        }
    }

    public VpLanguage() {
        this.f25810a = (byte) 0;
        this.f25811b = (byte) 0;
        this.c = (byte) 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte getAppCurrentLanguage() {
        return this.c;
    }

    public byte getDspCurrentLanguage() {
        return this.f25811b;
    }

    public byte getDspSupportedLanguage() {
        return this.f25810a;
    }

    public String toString() {
        return "VpLanguage {" + String.format("\n\tactive=0x%02X(=0x%02X), supported=0x%02X\n", Byte.valueOf(this.f25811b), Byte.valueOf(this.c), Byte.valueOf(this.f25810a)) + "\n}";
    }

    public void updatePromptLanguage(int i3, b bVar) {
        this.f25811b = bVar.a();
        this.f25810a = bVar.b();
        this.c = com.realsil.sdk.bbpro.l.a.b(i3, bVar.a());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.f25810a);
        parcel.writeByte(this.f25811b);
        parcel.writeByte(this.c);
    }

    public VpLanguage(Parcel parcel) {
        this.f25810a = (byte) 0;
        this.f25811b = (byte) 0;
        this.c = (byte) 0;
        this.f25810a = parcel.readByte();
        this.f25811b = parcel.readByte();
        this.c = parcel.readByte();
    }
}
