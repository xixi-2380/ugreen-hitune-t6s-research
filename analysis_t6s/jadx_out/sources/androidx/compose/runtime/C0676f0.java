package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.compose.runtime.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0676f0 extends G0 implements Parcelable {
    public static final Parcelable.Creator<C0676f0> CREATOR = new C0672d0(1);

    public C0676f0(int i3) {
        F0 f10 = new F0(i3);
        if (androidx.compose.runtime.snapshots.l.f10937b.get() != null) {
            F0 f11 = new F0(i3);
            f11.f10894a = 1;
            f10.f10895b = f11;
        }
        this.f10634b = f10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(k());
    }
}
