package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends n implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f34124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Annotation[] f34125b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34126d;

    public y(w wVar, Annotation[] reflectAnnotations, String str, boolean z10) {
        kotlin.jvm.internal.h.g(reflectAnnotations, "reflectAnnotations");
        this.f34124a = wVar;
        this.f34125b = reflectAnnotations;
        this.c = str;
        this.f34126d = z10;
    }

    @Override // yc.b
    public final e a(kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.jvm.internal.h.g(fqName, "fqName");
        return p195p6.a.p(this.f34125b, fqName);
    }

    @Override // yc.b
    public final Collection getAnnotations() {
        return p195p6.a.s(this.f34125b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(y.class.getName());
        sb2.append(": ");
        sb2.append(this.f34126d ? "vararg " : "");
        String str = this.c;
        sb2.append(str != null ? kotlin.reflect.jvm.internal.impl.name.h.d(str) : null);
        sb2.append(": ");
        sb2.append(this.f34124a);
        return sb2.toString();
    }
}
