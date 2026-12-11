package p177nc;

import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.d;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.types.AbstractC2037w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p152lc.i f36177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f36178b;
    public final Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f36179d;

    public i(p152lc.i builtIns, c fqName, Map map) {
        h.g(builtIns, "builtIns");
        h.g(fqName, "fqName");
        this.f36177a = builtIns;
        this.f36178b = fqName;
        this.c = map;
        this.f36179d = d.c(LazyThreadSafetyMode.PUBLICATION, new Hc.d(this, 21));
    }

    @Override // p177nc.b
    public final Map a() {
        return this.c;
    }

    @Override // p177nc.b
    public final M b() {
        return M.f34062q1;
    }

    @Override // p177nc.b
    public final c c() {
        return this.f36178b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p177nc.b
    public final AbstractC2037w getType() {
        Object value = this.f36179d.getValue();
        h.f(value, "getValue(...)");
        return (AbstractC2037w) value;
    }
}
