package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class T implements Parcelable {
    public static final Parcelable.Creator<T> CREATOR = new S(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13414b;
    public boolean c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f13413a);
        parcel.writeInt(this.f13414b);
        parcel.writeInt(this.c ? 1 : 0);
    }
}
