package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1957g extends com.bumptech.glide.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Constructor f33984d;

    public C1957g(Constructor constructor) {
        super(20);
        this.f33984d = constructor;
    }

    @Override // com.bumptech.glide.e
    public final String c() {
        Class<?>[] parameterTypes = this.f33984d.getParameterTypes();
        kotlin.jvm.internal.h.f(parameterTypes, "getParameterTypes(...)");
        return kotlin.collections.p.E0(parameterTypes, "", "<init>(", ")V", C1951b.f33967e, 24);
    }
}
