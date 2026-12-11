package p301z4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p134k4.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new f(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f39539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f39540b;
    public final int c;

    public g(Parcel parcel) {
        this.f39539a = parcel.readInt();
        int[] iArr = new int[parcel.readByte()];
        this.f39540b = iArr;
        parcel.readIntArray(iArr);
        this.c = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (this.f39539a == gVar.f39539a && Arrays.equals(this.f39540b, gVar.f39540b) && this.c == gVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f39540b) + (this.f39539a * 31)) * 31) + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f39539a);
        int[] iArr = this.f39540b;
        parcel.writeInt(iArr.length);
        parcel.writeIntArray(iArr);
        parcel.writeInt(this.c);
    }
}
