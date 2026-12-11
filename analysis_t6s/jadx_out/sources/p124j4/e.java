package p124j4;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.jl_rcsp.BuildConfig;
import p044d4.b;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements b {
    public static final Parcelable.Creator<e> CREATOR = new a(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f33443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33444b;

    public e(float f10, int i3) {
        this.f33443a = f10;
        this.f33444b = i3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (this.f33443a == eVar.f33443a && this.f33444b == eVar.f33444b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f33443a).hashCode() + BuildConfig.VERSION_CODE) * 31) + this.f33444b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(73);
        sb2.append("smta: captureFrameRate=");
        sb2.append(this.f33443a);
        sb2.append(", svcTemporalLayerCount=");
        sb2.append(this.f33444b);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeFloat(this.f33443a);
        parcel.writeInt(this.f33444b);
    }

    public e(Parcel parcel) {
        this.f33443a = parcel.readFloat();
        this.f33444b = parcel.readInt();
    }
}
