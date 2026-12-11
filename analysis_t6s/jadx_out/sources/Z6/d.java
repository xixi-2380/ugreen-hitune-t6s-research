package Z6;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new B8.a(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f6675b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6674a);
        parcel.writeByteArray(this.f6675b);
    }
}
