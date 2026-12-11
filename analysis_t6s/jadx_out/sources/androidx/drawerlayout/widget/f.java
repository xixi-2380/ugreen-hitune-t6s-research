package androidx.drawerlayout.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p240t0.b {
    public static final Parcelable.Creator<f> CREATOR = new M4.b(5);
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12866g;

    public f(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.c = 0;
        this.c = parcel.readInt();
        this.f12863d = parcel.readInt();
        this.f12864e = parcel.readInt();
        this.f12865f = parcel.readInt();
        this.f12866g = parcel.readInt();
    }

    @Override // p240t0.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f12863d);
        parcel.writeInt(this.f12864e);
        parcel.writeInt(this.f12865f);
        parcel.writeInt(this.f12866g);
    }
}
