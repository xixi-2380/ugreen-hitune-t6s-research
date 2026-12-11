package androidx.compose.ui.platform.accessibility;

import F.c;
import androidx.compose.ui.semantics.b;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.semantics.p;
import androidx.compose.ui.semantics.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.t;
import o0.e;
import we.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    public static final boolean a(ArrayList arrayList) {
        ?? arrayList2;
        long j;
        if (arrayList.size() >= 2) {
            if (arrayList.size() == 0 || arrayList.size() == 1) {
                arrayList2 = EmptyList.INSTANCE;
            } else {
                arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int iA0 = t.a0(arrayList);
                int i3 = 0;
                while (i3 < iA0) {
                    i3++;
                    Object obj2 = arrayList.get(i3);
                    p pVar = (p) obj2;
                    p pVar2 = (p) obj;
                    arrayList2.add(new c(p000a.a.b(Math.abs(c.d(pVar2.e().c()) - c.d(pVar.e().c())), Math.abs(c.e(pVar2.e().c()) - c.e(pVar.e().c())))));
                    obj = obj2;
                }
            }
            if (arrayList2.size() == 1) {
                j = ((c) s.C0(arrayList2)).f1553a;
            } else {
                if (arrayList2.isEmpty()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object objC0 = s.C0(arrayList2);
                int iA1 = t.a0(arrayList2);
                if (1 <= iA1) {
                    int i10 = 1;
                    while (true) {
                        objC0 = new c(c.g(((c) objC0).f1553a, ((c) arrayList2.get(i10)).f1553a));
                        if (i10 == iA1) {
                            break;
                        }
                        i10++;
                    }
                }
                j = ((c) objC0).f1553a;
            }
            if (c.e(j) >= c.d(j)) {
                return false;
            }
        }
        return true;
    }

    public static final void b(e eVar, p pVar) {
        if (l.c(pVar.h(), r.f12147g) != null) {
            throw new ClassCastException();
        }
        p pVarI = pVar.i();
        if (pVarI == null || l.c(pVarI.h(), r.f12145e) == null) {
            return;
        }
        b bVar = (b) l.c(pVarI.h(), r.f12146f);
        if (bVar == null || (bVar.f12092a >= 0 && bVar.f12093b >= 0)) {
            if (pVar.h().f12126a.containsKey(r.f12137A)) {
                ArrayList arrayList = new ArrayList();
                List listG = pVarI.g(false, true);
                int size = listG.size();
                int i3 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    p pVar2 = (p) listG.get(i10);
                    if (pVar2.h().f12126a.containsKey(r.f12137A)) {
                        arrayList.add(pVar2);
                        if (pVar2.c.q() < pVar.c.q()) {
                            i3++;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                boolean zA = a(arrayList);
                eVar.s(h.a(zA ? 0 : i3, 1, zA ? i3 : 0, 1, ((Boolean) pVar.h().b(r.f12137A, new p051dc.a() { // from class: androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt$setCollectionItemInfo$itemInfo$1
                    @Override // p051dc.a
                    public final Boolean invoke() {
                        return Boolean.FALSE;
                    }
                })).booleanValue()));
            }
        }
    }
}
