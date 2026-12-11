package p146l4;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p134k4.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class L implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K[] f35558b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final L f35556d = new L(new K[0]);
    public static final Parcelable.Creator<L> CREATOR = new f(4);

    public L(K... kArr) {
        this.f35558b = kArr;
        this.f35557a = kArr.length;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && L.class == obj.getClass()) {
            L l3 = (L) obj;
            if (this.f35557a == l3.f35557a && Arrays.equals(this.f35558b, l3.f35558b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.c == 0) {
            this.c = Arrays.hashCode(this.f35558b);
        }
        return this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i10 = this.f35557a;
        parcel.writeInt(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            parcel.writeParcelable(this.f35558b[i11], 0);
        }
    }

    public L(Parcel parcel) {
        int i3 = parcel.readInt();
        this.f35557a = i3;
        this.f35558b = new K[i3];
        for (int i10 = 0; i10 < this.f35557a; i10++) {
            this.f35558b[i10] = (K) parcel.readParcelable(K.class.getClassLoader());
        }
    }
}
