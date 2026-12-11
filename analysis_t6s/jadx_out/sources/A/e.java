package A;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class e extends kotlin.collections.k implements p296z.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f13a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D.b f14b = new D.b();
    public o c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f15d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17f;

    public e(c cVar) {
        this.f13a = cVar;
        this.c = cVar.c;
        this.f17f = cVar.f10d;
    }

    @Override // kotlin.collections.k
    public final Set a() {
        return new g(0, this);
    }

    @Override // kotlin.collections.k
    public final Set b() {
        return new g(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.c = o.f33e;
        g(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.c.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // kotlin.collections.k
    public final int d() {
        return this.f17f;
    }

    @Override // kotlin.collections.k
    public final Collection e() {
        return new j(this);
    }

    @Override // p296z.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c build() {
        o oVar = this.c;
        c cVar = this.f13a;
        if (oVar != cVar.c) {
            this.f14b = new D.b();
            cVar = new c(this.c, d());
        }
        this.f13a = cVar;
        return cVar;
    }

    public final void g(int i3) {
        this.f17f = i3;
        this.f16e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.c.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f15d = null;
        this.c = this.c.l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f15d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        c cVarBuild = null;
        c cVar = map instanceof c ? (c) map : null;
        if (cVar == null) {
            e eVar = map instanceof e ? (e) map : null;
            if (eVar != null) {
                cVarBuild = eVar.build();
            }
        } else {
            cVarBuild = cVar;
        }
        if (cVarBuild == null) {
            super.putAll(map);
            return;
        }
        D.a aVar = new D.a();
        aVar.f788a = 0;
        int i3 = this.f17f;
        o oVar = this.c;
        o oVar2 = cVarBuild.c;
        kotlin.jvm.internal.h.e(oVar2, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.c = oVar.m(oVar2, 0, aVar, this);
        int i10 = (cVarBuild.f10d + i3) - aVar.f788a;
        if (i3 != i10) {
            g(i10);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int iD = d();
        o oVarO = this.c.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (oVarO == null) {
            oVarO = o.f33e;
        }
        this.c = oVarO;
        return iD != d();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f15d = null;
        o oVarN = this.c.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (oVarN == null) {
            oVarN = o.f33e;
        }
        this.c = oVarN;
        return this.f15d;
    }
}
