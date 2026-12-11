package androidx.compose.animation;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f8099a = new D(new S((E) null, (O) null, (C0411q) null, (J) null, (LinkedHashMap) null, 63));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final D f8100b = new D(new S((E) null, (O) null, (C0411q) null, (J) null, (LinkedHashMap) null, 47));

    public final D a(C c) {
        S s10 = ((D) this).c;
        E e10 = s10.f8119a;
        if (e10 == null) {
            e10 = ((D) c).c.f8119a;
        }
        O o3 = s10.f8120b;
        if (o3 == null) {
            o3 = ((D) c).c.f8120b;
        }
        C0411q c0411q = s10.c;
        if (c0411q == null) {
            c0411q = ((D) c).c.c;
        }
        J j = s10.f8121d;
        if (j == null) {
            j = ((D) c).c.f8121d;
        }
        return new D(new S(e10, o3, c0411q, j, s10.f8122e || ((D) c).c.f8122e, kotlin.collections.E.Q(s10.f8123f, ((D) c).c.f8123f)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C) && kotlin.jvm.internal.h.b(((D) ((C) obj)).c, ((D) this).c);
    }

    public final int hashCode() {
        return ((D) this).c.hashCode();
    }

    public final String toString() {
        if (equals(f8099a)) {
            return "ExitTransition.None";
        }
        if (equals(f8100b)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb2 = new StringBuilder("ExitTransition: \nFade - ");
        S s10 = ((D) this).c;
        E e10 = s10.f8119a;
        sb2.append(e10 != null ? e10.toString() : null);
        sb2.append(",\nSlide - ");
        O o3 = s10.f8120b;
        sb2.append(o3 != null ? o3.toString() : null);
        sb2.append(",\nShrink - ");
        C0411q c0411q = s10.c;
        sb2.append(c0411q != null ? c0411q.toString() : null);
        sb2.append(",\nScale - ");
        J j = s10.f8121d;
        sb2.append(j != null ? j.toString() : null);
        sb2.append(",\nKeepUntilTransitionsFinished - ");
        sb2.append(s10.f8122e);
        return sb2.toString();
    }
}
