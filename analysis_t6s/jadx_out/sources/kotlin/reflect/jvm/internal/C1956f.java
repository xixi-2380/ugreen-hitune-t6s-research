package kotlin.reflect.jvm.internal;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1956f extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f33983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1956f(Class jClass) {
        super(20);
        kotlin.jvm.internal.h.g(jClass, "jClass");
        Object[] declaredMethods = jClass.getDeclaredMethods();
        kotlin.jvm.internal.h.f(declaredMethods, "getDeclaredMethods(...)");
        C1955e c1955e = new C1955e(0);
        if (declaredMethods.length != 0) {
            declaredMethods = Arrays.copyOf(declaredMethods, declaredMethods.length);
            kotlin.jvm.internal.h.f(declaredMethods, "copyOf(...)");
            kotlin.collections.p.M0(c1955e, declaredMethods);
        }
        this.f33983d = kotlin.collections.p.a0(declaredMethods);
    }

    @Override // com.bumptech.glide.e
    public final String c() {
        return kotlin.collections.s.I0(this.f33983d, "", "<init>(", ")V", C1951b.f33966d, 24);
    }
}
