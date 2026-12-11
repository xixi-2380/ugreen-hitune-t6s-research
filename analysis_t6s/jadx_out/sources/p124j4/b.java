package p124j4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import com.google.common.primitives.h;
import com.jieli.jl_rcsp.BuildConfig;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements p044d4.b {
    public static final Parcelable.Creator<b> CREATOR = new a(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f33437b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f33438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f33439e;

    public b(long j, long j2, long j3, long j9, long j10) {
        this.f33436a = j;
        this.f33437b = j2;
        this.c = j3;
        this.f33438d = j9;
        this.f33439e = j10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f33436a == bVar.f33436a && this.f33437b == bVar.f33437b && this.c == bVar.c && this.f33438d == bVar.f33438d && this.f33439e == bVar.f33439e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return h.f(this.f33439e) + ((h.f(this.f33438d) + ((h.f(this.c) + ((h.f(this.f33437b) + ((h.f(this.f33436a) + BuildConfig.VERSION_CODE) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(218);
        sb2.append("Motion photo metadata: photoStartPosition=");
        sb2.append(this.f33436a);
        sb2.append(", photoSize=");
        sb2.append(this.f33437b);
        d1.C(sb2, ", photoPresentationTimestampUs=", this.c, ", videoStartPosition=");
        sb2.append(this.f33438d);
        sb2.append(", videoSize=");
        sb2.append(this.f33439e);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeLong(this.f33436a);
        parcel.writeLong(this.f33437b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.f33438d);
        parcel.writeLong(this.f33439e);
    }

    public b(Parcel parcel) {
        this.f33436a = parcel.readLong();
        this.f33437b = parcel.readLong();
        this.c = parcel.readLong();
        this.f33438d = parcel.readLong();
        this.f33439e = parcel.readLong();
    }
}
