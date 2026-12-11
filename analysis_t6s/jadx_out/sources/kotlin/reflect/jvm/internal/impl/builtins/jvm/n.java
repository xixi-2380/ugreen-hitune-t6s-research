package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import p201pc.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n extends B {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f34030h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(InterfaceC1982x module, kotlin.reflect.jvm.internal.impl.name.c fqName, int i3) {
        super(module, fqName);
        this.f34030h = i3;
        switch (i3) {
            case 1:
                kotlin.jvm.internal.h.g(module, "module");
                kotlin.jvm.internal.h.g(fqName, "fqName");
                super(module, fqName);
                break;
            default:
                break;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.C
    public final /* bridge */ /* synthetic */ Lc.n M() {
        switch (this.f34030h) {
            case 0:
                break;
        }
        return Lc.m.f3262b;
    }
}
