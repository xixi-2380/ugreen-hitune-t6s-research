package K6;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new B8.a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3077b;
    public int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return String.format("\tEndPointInAddr=0x%02X, EndPointOutAddr=0x%02X\n", Integer.valueOf(this.f3076a), Integer.valueOf(this.f3077b));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f3076a);
        parcel.writeInt(this.f3077b);
        parcel.writeInt(this.c);
    }
}
