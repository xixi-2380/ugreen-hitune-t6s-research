package p201pc;

import Lc.j;
import com.swmansion.rnscreens.Y;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.storage.i;
import kotlin.reflect.y;
import p177nc.f;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends AbstractC2180m implements G {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ y[] f37303i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f37304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f37305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f37306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f37307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f37308h;

    static {
        l lVar = k.f33897a;
        f37303i = new y[]{lVar.h(new PropertyReference1Impl(lVar.b(w.class), "fragments", "getFragments()Ljava/util/List;")), lVar.h(new PropertyReference1Impl(lVar.b(w.class), "empty", "getEmpty()Z"))};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(z zVar, c fqName, kotlin.reflect.jvm.internal.impl.storage.k storageManager) {
        super(f.f36174a, fqName.g());
        h.g(fqName, "fqName");
        h.g(storageManager, "storageManager");
        this.f37304d = zVar;
        this.f37305e = fqName;
        this.f37306f = new i(storageManager, new v(this, 0));
        this.f37307g = new i(storageManager, new v(this, 1));
        this.f37308h = new j(storageManager, new v(this, 2));
    }

    @Override // Ac.c
    public final boolean equals(Object obj) {
        G g3 = obj instanceof G ? (G) obj : null;
        if (g3 == null) {
            return false;
        }
        w wVar = (w) g3;
        return h.b(this.f37305e, wVar.f37305e) && h.b(this.f37304d, wVar.f37304d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final InterfaceC1969j g() {
        c cVar = this.f37305e;
        if (cVar.d()) {
            return null;
        }
        return this.f37304d.s0(cVar.e());
    }

    public final int hashCode() {
        return this.f37305e.hashCode() + (this.f37304d.hashCode() * 31);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1969j
    public final Object q0(Y y6, Object obj) {
        switch (y6.f26120a) {
            case 19:
                return null;
            default:
                StringBuilder sb2 = (StringBuilder) obj;
                kotlin.reflect.jvm.internal.impl.renderer.i iVar = (kotlin.reflect.jvm.internal.impl.renderer.i) y6.f26121b;
                iVar.getClass();
                iVar.S(this.f37305e, "package", sb2);
                if (iVar.f34575a.n()) {
                    sb2.append(" in context of ");
                    iVar.O(this.f37304d, sb2, false);
                }
                return m.f33901a;
        }
    }
}
