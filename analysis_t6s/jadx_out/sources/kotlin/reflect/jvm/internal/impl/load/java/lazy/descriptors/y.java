package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.jvm.internal.impl.descriptors.J;

/* JADX INFO: loaded from: classes5.dex */
public final class y implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f34272b;
    public final kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ref$ObjectRef f34273d;

    public /* synthetic */ y(B b10, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p pVar, Ref$ObjectRef ref$ObjectRef, int i3) {
        this.f34271a = i3;
        this.f34272b = b10;
        this.c = pVar;
        this.f34273d = ref$ObjectRef;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f34271a) {
            case 0:
                B b10 = this.f34272b;
                kotlin.reflect.jvm.internal.impl.storage.n nVar = ((p266vc.a) b10.f34181b.f5075b).f37968a;
                y yVar = new y(b10, this.c, this.f34273d, 1);
                kotlin.reflect.jvm.internal.impl.storage.k kVar = (kotlin.reflect.jvm.internal.impl.storage.k) nVar;
                kVar.getClass();
                return new kotlin.reflect.jvm.internal.impl.storage.h(kVar, yVar);
            default:
                uc.h hVar = ((p266vc.a) this.f34272b.f34181b.f5075b).f37974h;
                J descriptor = (J) this.f34273d.element;
                hVar.getClass();
                kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.p field = this.c;
                kotlin.jvm.internal.h.g(field, "field");
                kotlin.jvm.internal.h.g(descriptor, "descriptor");
                return null;
        }
    }
}
