package Hc;

import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.descriptors.Q;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.P;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import p177nc.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2538b;
    public final P c;

    public /* synthetic */ e(P p3, int i3) {
        this.f2538b = i3;
        this.c = p3;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public boolean a() {
        switch (this.f2538b) {
            case 0:
                return this.c.a();
            default:
                return super.a();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public boolean b() {
        switch (this.f2538b) {
            case 0:
                return true;
            default:
                return super.b();
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final g c(g annotations) {
        switch (this.f2538b) {
            case 0:
                h.g(annotations, "annotations");
                break;
            default:
                h.g(annotations, "annotations");
                break;
        }
        return this.c.c(annotations);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final N d(AbstractC2037w abstractC2037w) {
        switch (this.f2538b) {
            case 0:
                N nD = this.c.d(abstractC2037w);
                if (nD == null) {
                    return null;
                }
                InterfaceC1966g interfaceC1966gA = abstractC2037w.s().a();
                return com.facebook.imagepipeline.nativecode.b.o(nD, interfaceC1966gA instanceof Q ? (Q) interfaceC1966gA : null);
            default:
                return this.c.d(abstractC2037w);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final boolean e() {
        switch (this.f2538b) {
            case 0:
                break;
        }
        return this.c.e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.P
    public final AbstractC2037w f(AbstractC2037w topLevelType, Variance position) {
        switch (this.f2538b) {
            case 0:
                h.g(topLevelType, "topLevelType");
                h.g(position, "position");
                break;
            default:
                h.g(topLevelType, "topLevelType");
                h.g(position, "position");
                break;
        }
        return this.c.f(topLevelType, position);
    }
}
