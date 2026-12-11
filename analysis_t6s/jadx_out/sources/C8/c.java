package C8;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte f699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f700b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte f702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f703f;

    public c(byte b10, int i3, int i10, ArrayList arrayList, byte b11, int i11) {
        this.f699a = b10;
        this.f700b = i3;
        this.c = i10;
        this.f701d = arrayList;
        this.f702e = b11;
        this.f703f = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f699a == cVar.f699a && this.f700b == cVar.f700b && this.c == cVar.c && h.b(this.f701d, cVar.f701d) && this.f702e == cVar.f702e && this.f703f == cVar.f703f;
    }

    public final int hashCode() {
        int iA = G2.a.a(this.c, G2.a.a(this.f700b, Byte.hashCode(this.f699a) * 31));
        List list = this.f701d;
        return Integer.hashCode(this.f703f) + ((Byte.hashCode(this.f702e) + ((iA + (list == null ? 0 : list.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FcDialSpace(dialType=");
        sb2.append((int) this.f699a);
        sb2.append(", dialNum=");
        sb2.append(this.f700b);
        sb2.append(", binVersion=");
        sb2.append(this.c);
        sb2.append(", components=");
        sb2.append(this.f701d);
        sb2.append(", binFlag=");
        sb2.append((int) this.f702e);
        sb2.append(", spaceSize=");
        return D0.c.m(sb2, this.f703f, ')');
    }
}
