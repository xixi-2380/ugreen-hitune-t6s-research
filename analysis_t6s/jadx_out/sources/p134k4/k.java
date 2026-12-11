package p134k4;

import C4.w;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends b {
    public static final Parcelable.Creator<k> CREATOR = new f(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33761b;

    public k(long j, long j2) {
        this.f33760a = j;
        this.f33761b = j2;
    }

    public static long a(long j, w wVar) {
        long jQ = wVar.q();
        if ((128 & jQ) != 0) {
            return 8589934591L & ((((jQ & 1) << 32) | wVar.r()) + j);
        }
        return -9223372036854775807L;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f33760a);
        parcel.writeLong(this.f33761b);
    }
}
