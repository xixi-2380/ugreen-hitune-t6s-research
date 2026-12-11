package p063e9;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.h;
import p059e4.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f30267b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f30268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f30271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f30272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f30273i;
    public final ArrayList j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f30274l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f30275m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f30276n;

    public c(String serialNo, String name, String remark, int i3, int i10, int i11, String audioFile, int i12, int i13, ArrayList arrayList, ArrayList arrayList2, String str, long j, long j2) {
        h.g(serialNo, "serialNo");
        h.g(name, "name");
        h.g(remark, "remark");
        h.g(audioFile, "audioFile");
        this.f30266a = serialNo;
        this.f30267b = name;
        this.c = remark;
        this.f30268d = i3;
        this.f30269e = i10;
        this.f30270f = i11;
        this.f30271g = audioFile;
        this.f30272h = i12;
        this.f30273i = i13;
        this.j = arrayList;
        this.k = arrayList2;
        this.f30274l = str;
        this.f30275m = j;
        this.f30276n = j2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return h.b(this.f30266a, cVar.f30266a) && h.b(this.f30267b, cVar.f30267b) && h.b(this.c, cVar.c) && this.f30268d == cVar.f30268d && this.f30269e == cVar.f30269e && this.f30270f == cVar.f30270f && h.b(this.f30271g, cVar.f30271g) && this.f30272h == cVar.f30272h && this.f30273i == cVar.f30273i && this.j.equals(cVar.j) && this.k.equals(cVar.k) && h.b(this.f30274l, cVar.f30274l) && this.f30275m == cVar.f30275m && this.f30276n == cVar.f30276n;
    }

    public final int hashCode() {
        int iHashCode = (this.k.hashCode() + ((this.j.hashCode() + o.c(this.f30273i, o.c(this.f30272h, o.d(o.c(this.f30270f, o.c(this.f30269e, o.c(this.f30268d, o.d(o.d(this.f30266a.hashCode() * 31, 31, this.f30267b), 31, this.c), 31), 31), 31), 31, this.f30271g), 31), 31)) * 31)) * 31;
        String str = this.f30274l;
        return Long.hashCode(this.f30276n) + d1.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f30275m);
    }

    public final String toString() {
        StringBuilder sbO = d.o("WhiteNoiseItem(serialNo=", this.f30266a, ", name=", this.f30267b, ", remark=");
        D0.c.v(this.f30268d, this.c, ", status=", ", sort=", sbO);
        d.B(sbO, this.f30269e, ", type=", this.f30270f, ", audioFile=");
        D0.c.v(this.f30272h, this.f30271g, ", isRecommend=", ", recommendSort=", sbO);
        sbO.append(this.f30273i);
        sbO.append(", languages=");
        sbO.append(this.j);
        sbO.append(", images=");
        sbO.append(this.k);
        sbO.append(", audioPath=");
        sbO.append(this.f30274l);
        sbO.append(", createTime=");
        sbO.append(this.f30275m);
        sbO.append(", updateTime=");
        sbO.append(this.f30276n);
        sbO.append(")");
        return sbO.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        h.g(dest, "dest");
        dest.writeString(this.f30266a);
        dest.writeString(this.f30267b);
        dest.writeString(this.c);
        dest.writeInt(this.f30268d);
        dest.writeInt(this.f30269e);
        dest.writeInt(this.f30270f);
        dest.writeString(this.f30271g);
        dest.writeInt(this.f30272h);
        dest.writeInt(this.f30273i);
        ArrayList arrayList = this.j;
        dest.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).writeToParcel(dest, i3);
        }
        ArrayList arrayList2 = this.k;
        dest.writeInt(arrayList2.size());
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((b) it2.next()).writeToParcel(dest, i3);
        }
        dest.writeString(this.f30274l);
        dest.writeLong(this.f30275m);
        dest.writeLong(this.f30276n);
    }
}
