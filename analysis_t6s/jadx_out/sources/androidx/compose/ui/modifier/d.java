package androidx.compose.ui.modifier;

import androidx.compose.ui.node.AbstractC0779k;
import androidx.compose.ui.node.B;
import androidx.compose.ui.node.C0771c;
import androidx.compose.ui.node.E;
import androidx.compose.ui.o;
import androidx.compose.ui.platform.r;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f11535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11536b = new androidx.compose.runtime.collection.d(new C0771c[16]);
    public final androidx.compose.runtime.collection.d c = new androidx.compose.runtime.collection.d(new h[16]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11537d = new androidx.compose.runtime.collection.d(new B[16]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.collection.d f11538e = new androidx.compose.runtime.collection.d(new h[16]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11539f;

    public d(r rVar) {
        this.f11535a = rVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static void b(o oVar, h hVar, HashSet hashSet) {
        o oVar2 = oVar.f11757a;
        if (!oVar2.f11766m) {
            throw new IllegalStateException("visitSubtreeIf called on an unattached node");
        }
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new o[16]);
        o oVar3 = oVar2.f11761f;
        if (oVar3 == null) {
            E.b(dVar, oVar2);
        } else {
            dVar.b(oVar3);
        }
        while (dVar.k()) {
            o oVar4 = (o) dVar.m(dVar.c - 1);
            if ((oVar4.f11759d & 32) != 0) {
                o oVar5 = oVar4;
                while (true) {
                    if (oVar5 != null) {
                        if ((oVar5.c & 32) != 0) {
                            ?? E6 = oVar5;
                            ?? dVar2 = 0;
                            while (E6 != 0) {
                                if (E6 instanceof e) {
                                    e eVar = (e) E6;
                                    if (eVar instanceof C0771c) {
                                        C0771c c0771c = (C0771c) eVar;
                                        if ((c0771c.f11708n instanceof c) && c0771c.f11710p.contains(hVar)) {
                                            hashSet.add(eVar);
                                        }
                                    }
                                    if (eVar.C().k(hVar)) {
                                        break;
                                    }
                                } else if ((E6.c & 32) != 0 && (E6 instanceof AbstractC0779k)) {
                                    o oVar6 = ((AbstractC0779k) E6).f11733o;
                                    int i3 = 0;
                                    while (oVar6 != null) {
                                        if ((oVar6.c & 32) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                E6 = E6;
                                                dVar2 = dVar2;
                                                dVar2 = dVar2;
                                                E6 = oVar6;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new androidx.compose.runtime.collection.d(new o[16]);
                                                }
                                                if (E6 != 0) {
                                                    dVar2.b(E6);
                                                    E6 = 0;
                                                }
                                                dVar2.b(oVar6);
                                            }
                                        } else {
                                            E6 = E6;
                                            dVar2 = dVar2;
                                        }
                                        oVar6 = oVar6.f11761f;
                                        E6 = E6;
                                        dVar2 = dVar2;
                                    }
                                    if (i3 == 1) {
                                        E6 = E6;
                                        dVar2 = dVar2;
                                    } else {
                                        E6 = E6;
                                        dVar2 = dVar2;
                                    }
                                }
                                E6 = E.e(dVar2);
                            }
                        }
                        oVar5 = oVar5.f11761f;
                    }
                }
            }
            E.b(dVar, oVar4);
        }
    }

    public final void a() {
        if (this.f11539f) {
            return;
        }
        this.f11539f = true;
        p051dc.a aVar = new p051dc.a() { // from class: androidx.compose.ui.modifier.ModifierLocalManager$invalidate$1
            {
                super(0);
            }

            @Override // p051dc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m309invoke();
                return m.f33901a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m309invoke() {
                d dVar = this.this$0;
                androidx.compose.runtime.collection.d dVar2 = dVar.c;
                androidx.compose.runtime.collection.d dVar3 = dVar.f11536b;
                androidx.compose.runtime.collection.d dVar4 = dVar.f11538e;
                int i3 = 0;
                dVar.f11539f = false;
                HashSet hashSet = new HashSet();
                androidx.compose.runtime.collection.d dVar5 = dVar.f11537d;
                int i10 = dVar5.c;
                if (i10 > 0) {
                    Object[] objArr = dVar5.f10719a;
                    int i11 = 0;
                    do {
                        B b10 = (B) objArr[i11];
                        h hVar = (h) dVar4.f10719a[i11];
                        o oVar = (o) b10.f11577z.f11669f;
                        if (oVar.f11766m) {
                            d.b(oVar, hVar, hashSet);
                        }
                        i11++;
                    } while (i11 < i10);
                }
                dVar5.f();
                dVar4.f();
                int i12 = dVar3.c;
                if (i12 > 0) {
                    Object[] objArr2 = dVar3.f10719a;
                    do {
                        C0771c c0771c = (C0771c) objArr2[i3];
                        h hVar2 = (h) dVar2.f10719a[i3];
                        if (c0771c.f11766m) {
                            d.b(c0771c, hVar2, hashSet);
                        }
                        i3++;
                    } while (i3 < i12);
                }
                dVar3.f();
                dVar2.f();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((C0771c) it.next()).P0();
                }
            }
        };
        androidx.compose.runtime.collection.d dVar = this.f11535a.f12032n0;
        if (dVar.g(aVar)) {
            return;
        }
        dVar.b(aVar);
    }
}
