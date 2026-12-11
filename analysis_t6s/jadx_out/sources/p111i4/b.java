package p111i4;

import C4.G;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import com.jieli.jl_rcsp.BuildConfig;
import java.util.Arrays;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends i {
    public static final Parcelable.Creator<b> CREATOR = new a(11);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f31051b;

    public b(String str, byte[] bArr) {
        super(str);
        this.f31051b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f31067a.equals(bVar.f31067a) && Arrays.equals(this.f31051b, bVar.f31051b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f31051b) + o.d(BuildConfig.VERSION_CODE, 31, this.f31067a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f31067a);
        parcel.writeByteArray(this.f31051b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Parcel parcel) {
        String string = parcel.readString();
        int i3 = G.f575a;
        super(string);
        this.f31051b = parcel.createByteArray();
    }
}
