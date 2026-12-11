package A;

import java.util.Collection;
import java.util.Set;
import kotlin.collections.AbstractC1938h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends AbstractC1938h implements p296z.d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f9e = new c(o.f33e, 0);
    public final o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10d;

    public c(o oVar, int i3) {
        this.c = oVar;
        this.f10d = i3;
    }

    @Override // kotlin.collections.AbstractC1938h
    public final Set a() {
        return new k(this, 0);
    }

    @Override // kotlin.collections.AbstractC1938h
    public final Set b() {
        return new k(this, 1);
    }

    @Override // kotlin.collections.AbstractC1938h, java.util.Map
    public boolean containsKey(Object obj) {
        return this.c.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // kotlin.collections.AbstractC1938h
    public final int d() {
        return this.f10d;
    }

    @Override // kotlin.collections.AbstractC1938h
    public final Collection e() {
        return new m(this, 0);
    }

    @Override // p296z.d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e builder() {
        return new e(this);
    }

    public final c g(Object obj, C.a aVar) {
        n nVarU = this.c.u(obj != null ? obj.hashCode() : 0, 0, obj, aVar);
        return nVarU == null ? this : new c((o) nVarU.c, this.f10d + nVarU.f32b);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.c.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
