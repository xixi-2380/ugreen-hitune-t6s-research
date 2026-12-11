package p189p;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f36938e = new HashMap();

    @Override // p189p.f
    public final c a(Object obj) {
        return (c) this.f36938e.get(obj);
    }

    @Override // p189p.f
    public final Object b(Object obj, Object obj2) {
        c cVarA = a(obj);
        if (cVarA != null) {
            return cVarA.f36942b;
        }
        c cVar = new c(obj, obj2);
        this.f36948d++;
        c cVar2 = this.f36947b;
        if (cVar2 == null) {
            this.f36946a = cVar;
            this.f36947b = cVar;
        } else {
            cVar2.c = cVar;
            cVar.f36943d = cVar2;
            this.f36947b = cVar;
        }
        this.f36938e.put(obj, cVar);
        return null;
    }

    @Override // p189p.f
    public final Object d(Object obj) {
        Object objD = super.d(obj);
        this.f36938e.remove(obj);
        return objD;
    }
}
