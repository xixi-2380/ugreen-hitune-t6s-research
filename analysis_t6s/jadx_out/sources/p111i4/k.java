package p111i4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends i {
    public static final Parcelable.Creator<k> CREATOR = new a(17);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31070b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f31072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f31073f;

    public k(int i3, int i10, int[] iArr, int[] iArr2, int i11) {
        super("MLLT");
        this.f31070b = i3;
        this.c = i10;
        this.f31071d = i11;
        this.f31072e = iArr;
        this.f31073f = iArr2;
    }

    @Override // p111i4.i, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (this.f31070b == kVar.f31070b && this.c == kVar.c && this.f31071d == kVar.f31071d && Arrays.equals(this.f31072e, kVar.f31072e) && Arrays.equals(this.f31073f, kVar.f31073f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f31073f) + ((Arrays.hashCode(this.f31072e) + ((((((BuildConfig.VERSION_CODE + this.f31070b) * 31) + this.c) * 31) + this.f31071d) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f31070b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f31071d);
        parcel.writeIntArray(this.f31072e);
        parcel.writeIntArray(this.f31073f);
    }

    public k(Parcel parcel) {
        super("MLLT");
        this.f31070b = parcel.readInt();
        this.c = parcel.readInt();
        this.f31071d = parcel.readInt();
        int[] iArrCreateIntArray = parcel.createIntArray();
        int i3 = G.f575a;
        this.f31072e = iArrCreateIntArray;
        this.f31073f = parcel.createIntArray();
    }
}
