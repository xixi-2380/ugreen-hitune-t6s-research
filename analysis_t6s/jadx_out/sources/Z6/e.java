package Z6;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new B8.a(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6677b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6678d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ConnectionParameters{\n");
        Locale locale = Locale.US;
        int i3 = this.f6676a;
        Integer numValueOf = Integer.valueOf(i3);
        Integer numValueOf2 = Integer.valueOf(i3);
        int i10 = this.f6677b;
        Integer numValueOf3 = Integer.valueOf(i10);
        Integer numValueOf4 = Integer.valueOf(i10);
        int i11 = this.c;
        Integer numValueOf5 = Integer.valueOf(i11);
        Integer numValueOf6 = Integer.valueOf(i11);
        int i12 = this.f6678d;
        return AbstractC1141j.r(locale, "\tmaxInterval=%d(0x%04X),minInterval=%d(0x%04X),latency=%d(0x%04X),timeout=%d(0x%04X),\n", new Object[]{numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, Integer.valueOf(i12), Integer.valueOf(i12)}, sb2, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6676a);
        parcel.writeInt(this.f6677b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f6678d);
    }
}
