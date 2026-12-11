package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.compose.runtime.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0674e0 extends E0 implements Parcelable {
    public static final Parcelable.Creator<C0674e0> CREATOR = new C0672d0(0);

    public C0674e0(float f10) {
        D0 d10 = new D0(f10);
        if (androidx.compose.runtime.snapshots.l.f10937b.get() != null) {
            D0 d11 = new D0(f10);
            d11.f10894a = 1;
            d10.f10895b = d11;
        }
        this.f10633b = d10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeFloat(k());
    }
}
