package androidx.compose.animation;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f8097a = new B(new S((E) null, (O) null, (C0411q) null, (J) null, (LinkedHashMap) null, 63));

    public final B a(A a2) {
        S s10 = ((B) this).f8098b;
        E e10 = s10.f8119a;
        if (e10 == null) {
            e10 = ((B) a2).f8098b.f8119a;
        }
        O o3 = s10.f8120b;
        if (o3 == null) {
            o3 = ((B) a2).f8098b.f8120b;
        }
        C0411q c0411q = s10.c;
        if (c0411q == null) {
            c0411q = ((B) a2).f8098b.c;
        }
        J j = s10.f8121d;
        if (j == null) {
            j = ((B) a2).f8098b.f8121d;
        }
        return new B(new S(e10, o3, c0411q, j, kotlin.collections.E.Q(s10.f8123f, ((B) a2).f8098b.f8123f), 16));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof A) && kotlin.jvm.internal.h.b(((B) ((A) obj)).f8098b, ((B) this).f8098b);
    }

    public final int hashCode() {
        return ((B) this).f8098b.hashCode();
    }

    public final String toString() {
        if (equals(f8097a)) {
            return "EnterTransition.None";
        }
        StringBuilder sb2 = new StringBuilder("EnterTransition: \nFade - ");
        S s10 = ((B) this).f8098b;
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
        return sb2.toString();
    }
}
