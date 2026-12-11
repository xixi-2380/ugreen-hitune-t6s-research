package A;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends kotlin.collections.m implements p296z.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f28b;

    public /* synthetic */ k(c cVar, int i3) {
        this.f27a = i3;
        this.f28b = cVar;
    }

    @Override // kotlin.collections.AbstractC1931a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f27a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                c cVar = this.f28b;
                Object obj2 = cVar.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                return entry.getValue() == null && cVar.containsKey(entry.getKey());
            default:
                return this.f28b.containsKey(obj);
        }
    }

    @Override // kotlin.collections.AbstractC1931a
    public final int getSize() {
        switch (this.f27a) {
            case 0:
                break;
        }
        return this.f28b.d();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f27a) {
            case 0:
                o oVar = this.f28b.c;
                p[] pVarArr = new p[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    pVarArr[i3] = new q(0);
                }
                return new l(oVar, pVarArr);
            default:
                o oVar2 = this.f28b.c;
                p[] pVarArr2 = new p[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    pVarArr2[i10] = new q(1);
                }
                return new l(oVar2, pVarArr2);
        }
    }
}
