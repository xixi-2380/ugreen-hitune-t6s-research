package p201pc;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1966g;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.t;
import kotlin.reflect.jvm.internal.impl.types.K;
import p152lc.i;

/* JADX INFO: renamed from: pc.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2172e implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC2173f f37229a;

    public C2172e(AbstractC2173f abstractC2173f) {
        this.f37229a = abstractC2173f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final InterfaceC1966g a() {
        return this.f37229a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final boolean b() {
        return true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final i f() {
        return c.e(this.f37229a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final List getParameters() {
        List list = ((t) this.f37229a).f34734q;
        if (list != null) {
            return list;
        }
        h.n("typeConstructorParameters");
        throw null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.K
    public final Collection r() {
        Collection collectionR = ((t) this.f37229a).I1().s().r();
        h.f(collectionR, "getSupertypes(...)");
        return collectionR;
    }

    public final String toString() {
        return "[typealias " + this.f37229a.getName().b() + ']';
    }
}
