package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.compose.runtime.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0682i0 extends K0 implements Parcelable {
    public static final Parcelable.Creator<C0682i0> CREATOR = new C0680h0();

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i10;
        parcel.writeValue(getValue());
        T t3 = T.c;
        L0 l3 = this.f10644b;
        if (kotlin.jvm.internal.h.b(l3, t3)) {
            i10 = 0;
        } else if (kotlin.jvm.internal.h.b(l3, T.f10671f)) {
            i10 = 1;
        } else {
            if (!kotlin.jvm.internal.h.b(l3, T.f10669d)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i10 = 2;
        }
        parcel.writeInt(i10);
    }
}
