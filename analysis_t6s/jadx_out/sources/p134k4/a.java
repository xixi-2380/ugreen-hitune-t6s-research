package p134k4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends b {
    public static final Parcelable.Creator<a> CREATOR = new p059e4.a(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33733b;
    public final byte[] c;

    public a(long j, byte[] bArr, long j2) {
        this.f33732a = j2;
        this.f33733b = j;
        this.c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f33732a);
        parcel.writeLong(this.f33733b);
        parcel.writeByteArray(this.c);
    }

    public a(Parcel parcel) {
        this.f33732a = parcel.readLong();
        this.f33733b = parcel.readLong();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i3 = G.f575a;
        this.c = bArrCreateByteArray;
    }
}
