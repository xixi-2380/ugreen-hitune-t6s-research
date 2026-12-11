package X4;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements Parcelable {
    public static final Parcelable.Creator<f> CREATOR = new B8.a(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.material.internal.f f5732b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f5731a);
        parcel.writeParcelable(this.f5732b, 0);
    }
}
