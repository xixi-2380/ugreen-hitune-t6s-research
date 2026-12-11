package androidx.compose.foundation.lazy.layout;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0480c implements Parcelable {
    public static final Parcelable.Creator<C0480c> CREATOR = new C0479b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8938a;

    public C0480c(int i3) {
        this.f8938a = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0480c) && this.f8938a == ((C0480c) obj).f8938a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8938a);
    }

    public final String toString() {
        return D0.c.m(new StringBuilder("DefaultLazyKey(index="), this.f8938a, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f8938a);
    }
}
