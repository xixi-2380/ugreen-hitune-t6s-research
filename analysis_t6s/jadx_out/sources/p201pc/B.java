package p201pc;

import com.swmansion.rnscreens.Y;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.descriptors.C;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1982x;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.renderer.i;
import p177nc.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class B extends AbstractC2181n implements C {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f37178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f37179g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(InterfaceC1982x module, c fqName) {
        super(module, f.f36174a, fqName.g(), M.f34062q1);
        h.g(module, "module");
        h.g(fqName, "fqName");
        this.f37178f = fqName;
        this.f37179g = "package " + fqName + " of " + module;
    }

    @Override // p201pc.AbstractC2181n, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    /* JADX INFO: renamed from: G1, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1982x g() {
        InterfaceC1969j interfaceC1969jG = super.g();
        h.e(interfaceC1969jG, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (InterfaceC1982x) interfaceC1969jG;
    }

    @Override // p201pc.AbstractC2181n, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1970k
    public M b() {
        return M.f34062q1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        switch (y6.f26120a) {
            case 19:
                return null;
            default:
                StringBuilder sb2 = (StringBuilder) obj;
                i iVar = (i) y6.f26121b;
                iVar.getClass();
                iVar.S(this.f37178f, "package-fragment", sb2);
                if (iVar.f34575a.n()) {
                    sb2.append(" in ");
                    iVar.O(g(), sb2, false);
                }
                return m.f33901a;
        }
    }

    @Override // p201pc.AbstractC2180m, Ac.c
    public String toString() {
        return this.f37179g;
    }
}
