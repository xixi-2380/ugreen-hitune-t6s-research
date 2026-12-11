package androidx.compose.animation.core;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.animation.core.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0378f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f8233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8234b;
    public final long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lambda f8235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f8236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AbstractC0385m f8237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f8238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f8239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0682i0 f8240i;

    /* JADX WARN: Multi-variable type inference failed */
    public C0378f(Object obj, Z z10, AbstractC0385m abstractC0385m, long j, Object obj2, long j2, p051dc.a aVar) {
        this.f8233a = z10;
        this.f8234b = obj2;
        this.c = j2;
        this.f8235d = (Lambda) aVar;
        androidx.compose.runtime.T t3 = androidx.compose.runtime.T.f10671f;
        this.f8236e = C0663c.J(obj, t3);
        this.f8237f = AbstractC0374b.m(abstractC0385m);
        this.f8238g = j;
        this.f8239h = Long.MIN_VALUE;
        this.f8240i = C0663c.J(Boolean.TRUE, t3);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [dc.a, kotlin.jvm.internal.Lambda] */
    public final void a() {
        this.f8240i.setValue(Boolean.FALSE);
        this.f8235d.invoke();
    }
}
