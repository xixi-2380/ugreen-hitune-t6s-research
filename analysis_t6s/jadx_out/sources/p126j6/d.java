package p126j6;

import android.os.Parcel;
import android.os.Parcelable;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new a(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33461b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f33465g;

    public d(int i3, int i10, long j, int i11, int i12, boolean z10, boolean z11) {
        this.f33460a = i3;
        this.f33461b = i10;
        this.c = j;
        this.f33463e = i12;
        this.f33462d = i11;
        this.f33464f = z10;
        this.f33465g = z11;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f33460a);
        parcel.writeInt(this.f33461b);
        parcel.writeLong(this.c);
        parcel.writeInt(this.f33462d);
        parcel.writeInt(this.f33463e);
        parcel.writeInt(this.f33464f ? 1 : 0);
        parcel.writeInt(this.f33465g ? 1 : 0);
    }
}
