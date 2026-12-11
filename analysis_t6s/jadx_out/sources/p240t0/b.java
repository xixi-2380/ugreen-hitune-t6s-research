package p240t0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Parcelable f37714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f37713b = new a();
    public static final Parcelable.Creator<b> CREATOR = new M4.b(12);

    public b() {
        this.f37714a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f37714a, i3);
    }

    public b(Parcelable parcelable) {
        if (parcelable != null) {
            this.f37714a = parcelable == f37713b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public b(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.f37714a = parcelable == null ? f37713b : parcelable;
    }
}
