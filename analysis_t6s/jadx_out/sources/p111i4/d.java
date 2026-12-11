package p111i4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends i {
    public static final Parcelable.Creator<d> CREATOR = new a(13);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31057b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f31059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i[] f31060f;

    public d(String str, boolean z10, boolean z11, String[] strArr, i[] iVarArr) {
        super("CTOC");
        this.f31057b = str;
        this.c = z10;
        this.f31058d = z11;
        this.f31059e = strArr;
        this.f31060f = iVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.c == dVar.c && this.f31058d == dVar.f31058d && G.a(this.f31057b, dVar.f31057b) && Arrays.equals(this.f31059e, dVar.f31059e) && Arrays.equals(this.f31060f, dVar.f31060f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i3 = (((BuildConfig.VERSION_CODE + (this.c ? 1 : 0)) * 31) + (this.f31058d ? 1 : 0)) * 31;
        String str = this.f31057b;
        return i3 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f31057b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f31058d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f31059e);
        i[] iVarArr = this.f31060f;
        parcel.writeInt(iVarArr.length);
        for (i iVar : iVarArr) {
            parcel.writeParcelable(iVar, 0);
        }
    }

    public d(Parcel parcel) {
        super("CTOC");
        String string = parcel.readString();
        int i3 = G.f575a;
        this.f31057b = string;
        this.c = parcel.readByte() != 0;
        this.f31058d = parcel.readByte() != 0;
        this.f31059e = parcel.createStringArray();
        int i10 = parcel.readInt();
        this.f31060f = new i[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            this.f31060f[i11] = (i) parcel.readParcelable(i.class.getClassLoader());
        }
    }
}
