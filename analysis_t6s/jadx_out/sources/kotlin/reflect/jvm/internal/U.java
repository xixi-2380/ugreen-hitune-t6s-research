package kotlin.reflect.jvm.internal;

import java.io.IOException;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KParameter$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1977s;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;
import p201pc.AbstractC2180m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class U implements kotlin.reflect.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.y[] f33951f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f33952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33953b;
    public final KParameter$Kind c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f33954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t0 f33955e;

    static {
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f33951f = new kotlin.reflect.y[]{lVar.h(new PropertyReference1Impl(lVar.b(U.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), lVar.h(new PropertyReference1Impl(lVar.b(U.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    }

    public U(r rVar, int i3, KParameter$Kind kind, p051dc.a aVar) {
        kotlin.jvm.internal.h.g(kind, "kind");
        this.f33952a = rVar;
        this.f33953b = i3;
        this.c = kind;
        this.f33954d = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, aVar);
        this.f33955e = com.ugreen.unisdk.h6magic.custom.ota.a.S(null, new S(this, 0));
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.H a() {
        kotlin.reflect.y yVar = f33951f[0];
        Object objInvoke = this.f33954d.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        return (kotlin.reflect.jvm.internal.impl.descriptors.H) objInvoke;
    }

    public final o0 b() {
        AbstractC2037w type = a().getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        return new o0(type, new S(this, 1));
    }

    public final boolean c() {
        kotlin.reflect.jvm.internal.impl.descriptors.H hA = a();
        kotlin.reflect.jvm.internal.impl.descriptors.U u3 = hA instanceof kotlin.reflect.jvm.internal.impl.descriptors.U ? (kotlin.reflect.jvm.internal.impl.descriptors.U) hA : null;
        if (u3 != null) {
            return kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.a(u3);
        }
        return false;
    }

    public final boolean d() {
        kotlin.reflect.jvm.internal.impl.descriptors.H hA = a();
        return (hA instanceof kotlin.reflect.jvm.internal.impl.descriptors.U) && ((p201pc.P) ((kotlin.reflect.jvm.internal.impl.descriptors.U) hA)).k != null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof U)) {
            return false;
        }
        U u3 = (U) obj;
        return kotlin.jvm.internal.h.b(this.f33952a, u3.f33952a) && this.f33953b == u3.f33953b;
    }

    @Override // kotlin.reflect.InterfaceC1942b
    public final List getAnnotations() {
        kotlin.reflect.y yVar = f33951f[1];
        Object objInvoke = this.f33955e.invoke();
        kotlin.jvm.internal.h.f(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.p
    public final String getName() {
        InterfaceC1969j interfaceC1969jA = a();
        InterfaceC1969j interfaceC1969j = interfaceC1969jA instanceof kotlin.reflect.jvm.internal.impl.descriptors.U ? (kotlin.reflect.jvm.internal.impl.descriptors.U) interfaceC1969jA : null;
        if (interfaceC1969j != null && !((p201pc.P) interfaceC1969j).g().o0()) {
            kotlin.reflect.jvm.internal.impl.name.h name = ((AbstractC2180m) interfaceC1969j).getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            if (!name.f34453b) {
                return name.b();
            }
        }
        return null;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33953b) + (this.f33952a.hashCode() * 31);
    }

    public final String toString() throws IOException {
        String strB;
        kotlin.reflect.jvm.internal.impl.renderer.i iVar = x0.f34970a;
        StringBuilder sb2 = new StringBuilder();
        int i3 = w0.f34959a[this.c.ordinal()];
        if (i3 == 1) {
            sb2.append("extension receiver parameter");
        } else if (i3 == 2) {
            sb2.append("instance parameter");
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            sb2.append("parameter #" + this.f33953b + ' ' + getName());
        }
        sb2.append(" of ");
        InterfaceC1962c interfaceC1962cG = this.f33952a.g();
        if (interfaceC1962cG instanceof kotlin.reflect.jvm.internal.impl.descriptors.J) {
            strB = x0.c((kotlin.reflect.jvm.internal.impl.descriptors.J) interfaceC1962cG);
        } else {
            if (!(interfaceC1962cG instanceof InterfaceC1977s)) {
                throw new IllegalStateException(("Illegal callable: " + interfaceC1962cG).toString());
            }
            strB = x0.b((InterfaceC1977s) interfaceC1962cG);
        }
        sb2.append(strB);
        String string = sb2.toString();
        kotlin.jvm.internal.h.f(string, "toString(...)");
        return string;
    }
}
