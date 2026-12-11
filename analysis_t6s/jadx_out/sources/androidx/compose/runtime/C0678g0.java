package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.compose.runtime.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0678g0 extends I0 implements Parcelable {
    public static final Parcelable.Creator<C0678g0> CREATOR = new C0672d0(2);

    public C0678g0(long j) {
        H0 h10 = new H0(j);
        if (androidx.compose.runtime.snapshots.l.f10937b.get() != null) {
            H0 h11 = new H0(j);
            h11.f10894a = 1;
            h10.f10895b = h11;
        }
        this.f10637b = h10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(((H0) androidx.compose.runtime.snapshots.l.t(this.f10637b, this)).c);
    }
}
