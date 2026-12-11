package Z6;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new B8.a(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6680b;
    public long c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return AbstractC1141j.r(Locale.US, "mtuUpdateMechanism=%b, preferredMtuSize=%d, packetInterval=%d", new Object[]{Integer.valueOf(this.f6679a), Integer.valueOf(this.f6680b), Long.valueOf(this.c)}, new StringBuilder("DfuBufferCheckConfig {"), "\n}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6679a);
        parcel.writeInt(this.f6680b);
        parcel.writeLong(this.c);
    }
}
