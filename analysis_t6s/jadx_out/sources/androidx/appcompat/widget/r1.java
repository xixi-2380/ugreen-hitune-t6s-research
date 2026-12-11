package androidx.appcompat.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r1 extends p240t0.b {
    public static final Parcelable.Creator<r1> CREATOR = new M4.b(4);
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7938d;

    public r1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = parcel.readInt();
        this.f7938d = parcel.readInt() != 0;
    }

    @Override // p240t0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f7938d ? 1 : 0);
    }
}
