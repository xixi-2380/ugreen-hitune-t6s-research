package Z6;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Parcelable {
    public static final Parcelable.Creator<m> CREATOR = new B8.a(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6795b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6797e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return String.format(Locale.US, "packetSize=%d, deltaTime=%d ms, speed=%f, realSpeed=%f", Long.valueOf(this.f6794a), Long.valueOf(this.c), Float.valueOf(this.f6796d), Float.valueOf(this.f6797e));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f6794a);
        parcel.writeLong(this.f6795b);
        parcel.writeLong(this.c);
        parcel.writeFloat(this.f6796d);
        parcel.writeFloat(this.f6797e);
    }
}
