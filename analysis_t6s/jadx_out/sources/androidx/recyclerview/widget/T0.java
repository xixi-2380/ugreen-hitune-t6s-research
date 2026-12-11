package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T0 implements Parcelable {
    public static final Parcelable.Creator<T0> CREATOR = new S(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13416b;
    public int[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13417d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f13415a + ", mGapDir=" + this.f13416b + ", mHasUnwantedGapAfter=" + this.f13417d + ", mGapPerSpan=" + Arrays.toString(this.c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f13415a);
        parcel.writeInt(this.f13416b);
        parcel.writeInt(this.f13417d ? 1 : 0);
        int[] iArr = this.c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.c);
        }
    }
}
