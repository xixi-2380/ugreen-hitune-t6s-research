package p063e9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.d;
import kotlin.jvm.internal.h;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30265b;

    public b(int i3, String imageUrl) {
        h.g(imageUrl, "imageUrl");
        this.f30264a = i3;
        this.f30265b = imageUrl;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f30264a == bVar.f30264a && h.b(this.f30265b, bVar.f30265b);
    }

    public final int hashCode() {
        return this.f30265b.hashCode() + (Integer.hashCode(this.f30264a) * 31);
    }

    public final String toString() {
        return d.g("WhiteNoiseImage(imageType=", this.f30264a, ", imageUrl=", this.f30265b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        h.g(dest, "dest");
        dest.writeInt(this.f30264a);
        dest.writeString(this.f30265b);
    }
}
