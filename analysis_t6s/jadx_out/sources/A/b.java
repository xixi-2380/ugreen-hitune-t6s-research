package A;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a implements p065ec.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f7d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8e;

    public b(h hVar, Object obj, Object obj2) {
        super(0, obj, obj2);
        this.f7d = hVar;
        this.f8e = obj2;
    }

    @Override // A.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f8e;
    }

    @Override // A.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f8e;
        this.f8e = obj;
        f fVar = (f) this.f7d.f25b;
        e eVar = fVar.f18d;
        Object obj3 = this.f6b;
        if (!eVar.containsKey(obj3)) {
            return obj2;
        }
        boolean z10 = fVar.c;
        if (!z10) {
            eVar.put(obj3, obj);
        } else {
            if (!z10) {
                throw new NoSuchElementException();
            }
            p pVar = fVar.f11a[fVar.f12b];
            Object obj4 = pVar.f37a[pVar.c];
            eVar.put(obj3, obj);
            fVar.d(obj4 != null ? obj4.hashCode() : 0, eVar.c, obj4, 0);
        }
        fVar.f21g = eVar.f16e;
        return obj2;
    }
}
