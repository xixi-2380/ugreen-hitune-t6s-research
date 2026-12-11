package p008a9;

import D0.c;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import java.util.Arrays;
import kotlin.jvm.internal.h;
import p022b9.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {
    public static final Parcelable.Creator<a> CREATOR = new B8.a(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7367b;
    public final g c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f7369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f7370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f7371g;

    public a(String name, String bleMac, g gVar, String str, byte[] scanRecord, boolean z10, Integer num) {
        h.g(name, "name");
        h.g(bleMac, "bleMac");
        h.g(scanRecord, "scanRecord");
        this.f7366a = name;
        this.f7367b = bleMac;
        this.c = gVar;
        this.f7368d = str;
        this.f7369e = scanRecord;
        this.f7370f = z10;
        this.f7371g = num;
    }

    @Override // p008a9.c
    public final String a() {
        return this.f7367b;
    }

    @Override // p008a9.c
    public final String b() {
        return this.f7368d;
    }

    @Override // p008a9.c
    public final String c() {
        return this.f7366a;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        h.e(obj, "null cannot be cast to non-null type com.ugreen.care.domain.device.setup.model.BleScanDevice.Default");
        a aVar = (a) obj;
        return h.b(this.f7366a, aVar.f7366a) && h.b(this.f7367b, aVar.f7367b) && h.b(this.c, aVar.c) && h.b(this.f7368d, aVar.f7368d) && Arrays.equals(this.f7369e, aVar.f7369e);
    }

    @Override // p008a9.c
    public final g f() {
        return this.c;
    }

    public final int hashCode() {
        int iD = o.d(this.f7366a.hashCode() * 31, 31, this.f7367b);
        g gVar = this.c;
        int iHashCode = (iD + (gVar != null ? gVar.hashCode() : 0)) * 31;
        String str = this.f7368d;
        return Arrays.hashCode(this.f7369e) + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String string = Arrays.toString(this.f7369e);
        StringBuilder sbO = d.o("Default(name=", this.f7366a, ", bleMac=", this.f7367b, ", productInfo=");
        sbO.append(this.c);
        sbO.append(", localIcon=");
        sbO.append(this.f7368d);
        sbO.append(", scanRecord=");
        sbO.append(string);
        sbO.append(", requiresEncryption=");
        sbO.append(this.f7370f);
        sbO.append(", deviceColor=");
        sbO.append(this.f7371g);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        h.g(dest, "dest");
        dest.writeString(this.f7366a);
        dest.writeString(this.f7367b);
        g gVar = this.c;
        if (gVar == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gVar.writeToParcel(dest, i3);
        }
        dest.writeString(this.f7368d);
        dest.writeByteArray(this.f7369e);
        dest.writeInt(this.f7370f ? 1 : 0);
        Integer num = this.f7371g;
        if (num == null) {
            dest.writeInt(0);
        } else {
            c.y(dest, 1, num);
        }
    }
}
