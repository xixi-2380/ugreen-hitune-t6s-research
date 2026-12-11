package p111i4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends i {
    public static final Parcelable.Creator<c> CREATOR = new a(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31052b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f31054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f31055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i[] f31056g;

    public c(String str, int i3, int i10, long j, long j2, i[] iVarArr) {
        super("CHAP");
        this.f31052b = str;
        this.c = i3;
        this.f31053d = i10;
        this.f31054e = j;
        this.f31055f = j2;
        this.f31056g = iVarArr;
    }

    @Override // p111i4.i, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (this.c == cVar.c && this.f31053d == cVar.f31053d && this.f31054e == cVar.f31054e && this.f31055f == cVar.f31055f && G.a(this.f31052b, cVar.f31052b) && Arrays.equals(this.f31056g, cVar.f31056g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = (((((((BuildConfig.VERSION_CODE + this.c) * 31) + this.f31053d) * 31) + ((int) this.f31054e)) * 31) + ((int) this.f31055f)) * 31;
        String str = this.f31052b;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f31052b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f31053d);
        parcel.writeLong(this.f31054e);
        parcel.writeLong(this.f31055f);
        i[] iVarArr = this.f31056g;
        parcel.writeInt(iVarArr.length);
        for (i iVar : iVarArr) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    public c(Parcel parcel) {
        super("CHAP");
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f31052b = string;
        this.c = parcel.readInt();
        this.f31053d = parcel.readInt();
        this.f31054e = parcel.readLong();
        this.f31055f = parcel.readLong();
        int i10 = parcel.readInt();
        this.f31056g = new i[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f31056g[i11] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
