package p212qa;

import androidx.media3.common.d;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f37473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f37474b;
    public final Byte c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f37475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Byte f37476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Byte f37477f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Byte f37478g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Byte f37479h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Byte f37480i;
    public final Byte j;

    public c(byte b10, byte b11, Byte b12, Integer num, Byte b13, Byte b14, Byte b15, Byte b16, Byte b17, Byte b18, int i3) {
        b12 = (i3 & 4) != 0 ? null : b12;
        num = (i3 & 8) != 0 ? null : num;
        b13 = (i3 & 16) != 0 ? null : b13;
        b14 = (i3 & 32) != 0 ? null : b14;
        b15 = (i3 & 64) != 0 ? null : b15;
        b16 = (i3 & 128) != 0 ? null : b16;
        b17 = (i3 & 256) != 0 ? null : b17;
        b18 = (i3 & 512) != 0 ? null : b18;
        this.f37473a = b10;
        this.f37474b = b11;
        this.c = b12;
        this.f37475d = num;
        this.f37476e = b13;
        this.f37477f = b14;
        this.f37478g = b15;
        this.f37479h = b16;
        this.f37480i = b17;
        this.j = b18;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f37473a == cVar.f37473a && this.f37474b == cVar.f37474b && h.b(this.c, cVar.c) && h.b(this.f37475d, cVar.f37475d) && h.b(this.f37476e, cVar.f37476e) && h.b(this.f37477f, cVar.f37477f) && h.b(this.f37478g, cVar.f37478g) && h.b(this.f37479h, cVar.f37479h) && h.b(this.f37480i, cVar.f37480i) && h.b(this.j, cVar.j);
    }

    public final int hashCode() {
        int iHashCode = (Byte.hashCode(this.f37474b) + (Byte.hashCode(this.f37473a) * 31)) * 31;
        Byte b10 = this.c;
        int iHashCode2 = (iHashCode + (b10 == null ? 0 : b10.hashCode())) * 31;
        Integer num = this.f37475d;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Byte b11 = this.f37476e;
        int iHashCode4 = (iHashCode3 + (b11 == null ? 0 : b11.hashCode())) * 31;
        Byte b12 = this.f37477f;
        int iHashCode5 = (iHashCode4 + (b12 == null ? 0 : b12.hashCode())) * 31;
        Byte b13 = this.f37478g;
        int iHashCode6 = (iHashCode5 + (b13 == null ? 0 : b13.hashCode())) * 31;
        Byte b14 = this.f37479h;
        int iHashCode7 = (iHashCode6 + (b14 == null ? 0 : b14.hashCode())) * 31;
        Byte b15 = this.f37480i;
        int iHashCode8 = (iHashCode7 + (b15 == null ? 0 : b15.hashCode())) * 31;
        Byte b16 = this.j;
        return iHashCode8 + (b16 != null ? b16.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbL = d.l(this.f37473a, this.f37474b, "ReceiveData(command=", ", length=", ", type=");
        sbL.append(this.c);
        sbL.append(", color=");
        sbL.append(this.f37475d);
        sbL.append(", wallPaperId=");
        sbL.append(this.f37476e);
        sbL.append(", remotePageMode=");
        sbL.append(this.f37477f);
        sbL.append(", remotePagePreset=");
        sbL.append(this.f37478g);
        sbL.append(", battery=");
        sbL.append(this.f37479h);
        sbL.append(", wallPaperType=");
        sbL.append(this.f37480i);
        sbL.append(", otaType=");
        sbL.append(this.j);
        sbL.append(")");
        return sbL.toString();
    }
}
