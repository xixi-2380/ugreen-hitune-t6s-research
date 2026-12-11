package androidx.compose.animation;

import androidx.appcompat.widget.d1;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f8119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O f8120b;
    public final C0411q c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J f8121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f8123f;

    public S(E e10, O o3, C0411q c0411q, J j, boolean z10, Map map) {
        this.f8119a = e10;
        this.f8120b = o3;
        this.c = c0411q;
        this.f8121d = j;
        this.f8122e = z10;
        this.f8123f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S)) {
            return false;
        }
        S s10 = (S) obj;
        return kotlin.jvm.internal.h.b(this.f8119a, s10.f8119a) && kotlin.jvm.internal.h.b(this.f8120b, s10.f8120b) && kotlin.jvm.internal.h.b(this.c, s10.c) && kotlin.jvm.internal.h.b(this.f8121d, s10.f8121d) && this.f8122e == s10.f8122e && kotlin.jvm.internal.h.b(this.f8123f, s10.f8123f);
    }

    public final int hashCode() {
        E e10 = this.f8119a;
        int iHashCode = (e10 == null ? 0 : e10.hashCode()) * 31;
        O o3 = this.f8120b;
        int iHashCode2 = (iHashCode + (o3 == null ? 0 : o3.hashCode())) * 31;
        C0411q c0411q = this.c;
        int iHashCode3 = (iHashCode2 + (c0411q == null ? 0 : c0411q.hashCode())) * 31;
        J j = this.f8121d;
        return this.f8123f.hashCode() + d1.e((iHashCode3 + (j != null ? j.hashCode() : 0)) * 31, 31, this.f8122e);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TransitionData(fade=");
        sb2.append(this.f8119a);
        sb2.append(", slide=");
        sb2.append(this.f8120b);
        sb2.append(", changeSize=");
        sb2.append(this.c);
        sb2.append(", scale=");
        sb2.append(this.f8121d);
        sb2.append(", hold=");
        sb2.append(this.f8122e);
        sb2.append(", effectsMap=");
        return d1.t(sb2, this.f8123f, ')');
    }

    public /* synthetic */ S(E e10, O o3, C0411q c0411q, J j, LinkedHashMap linkedHashMap, int i3) {
        this((i3 & 1) != 0 ? null : e10, (i3 & 2) != 0 ? null : o3, (i3 & 4) != 0 ? null : c0411q, (i3 & 8) != 0 ? null : j, (i3 & 16) == 0, (i3 & 32) != 0 ? kotlin.collections.E.J() : linkedHashMap);
    }
}
