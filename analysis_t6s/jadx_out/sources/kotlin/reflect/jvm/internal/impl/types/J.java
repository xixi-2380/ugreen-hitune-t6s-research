package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34831b;
    public final kotlin.reflect.jvm.internal.impl.types.checker.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2018c f34832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.types.checker.g f34833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayDeque f34835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Vc.h f34836h;

    public J(boolean z10, boolean z11, kotlin.reflect.jvm.internal.impl.types.checker.b typeSystemContext, kotlin.reflect.jvm.internal.impl.types.checker.e kotlinTypePreparator, kotlin.reflect.jvm.internal.impl.types.checker.g kotlinTypeRefiner) {
        kotlin.jvm.internal.h.g(typeSystemContext, "typeSystemContext");
        kotlin.jvm.internal.h.g(kotlinTypePreparator, "kotlinTypePreparator");
        kotlin.jvm.internal.h.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f34830a = z10;
        this.f34831b = z11;
        this.c = typeSystemContext;
        this.f34832d = kotlinTypePreparator;
        this.f34833e = kotlinTypeRefiner;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.f34835g;
        kotlin.jvm.internal.h.d(arrayDeque);
        arrayDeque.clear();
        Vc.h hVar = this.f34836h;
        kotlin.jvm.internal.h.d(hVar);
        hVar.clear();
    }

    public final void b() {
        if (this.f34835g == null) {
            this.f34835g = new ArrayDeque(4);
        }
        if (this.f34836h == null) {
            int i3 = Vc.h.c;
            this.f34836h = Vc.k.f();
        }
    }

    public final W c(Pc.b type) {
        kotlin.jvm.internal.h.g(type, "type");
        return ((kotlin.reflect.jvm.internal.impl.types.checker.e) this.f34832d).G(type);
    }

    public final AbstractC2037w d(Pc.b type) {
        kotlin.jvm.internal.h.g(type, "type");
        ((kotlin.reflect.jvm.internal.impl.types.checker.f) this.f34833e).getClass();
        return (AbstractC2037w) type;
    }
}
