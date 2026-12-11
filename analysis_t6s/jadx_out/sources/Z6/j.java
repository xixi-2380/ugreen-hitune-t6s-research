package Z6;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = new B8.a(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6739b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f6740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6741e;

    public j(int i3, int i10, int i11, long j) {
        this.f6738a = i3;
        this.c = i10;
        this.f6740d = j;
        this.f6741e = i11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        Locale locale = Locale.US;
        sb2.append(String.format(locale, "bitNumber=%d, imageId=0x%04X", Integer.valueOf(this.f6738a), Integer.valueOf(this.f6739b)));
        sb2.append(String.format(",indication=0x%02X", Integer.valueOf(this.c)));
        long j = this.f6740d;
        Long lValueOf = Long.valueOf(j);
        Long lValueOf2 = Long.valueOf(j);
        int i3 = this.f6741e;
        sb2.append(String.format(locale, ", version=0x%08X(%d), sectionSize=0x%08X(%d)", lValueOf, lValueOf2, Integer.valueOf(i3), Integer.valueOf(i3)));
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6738a);
        parcel.writeInt(this.f6739b);
        parcel.writeInt(this.c);
        parcel.writeLong(this.f6740d);
        parcel.writeInt(this.f6741e);
    }
}
