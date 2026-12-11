package androidx.compose.ui.node;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: renamed from: androidx.compose.ui.node.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0780l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11735b;
    public Object c;

    public C0780l(androidx.compose.runtime.collection.d dVar, p051dc.a aVar) {
        this.f11734a = 3;
        this.f11735b = dVar;
        this.c = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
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
    /* JADX WARN: Type inference failed for: r7v5 */
    public static void c(B b10) {
        J j = b10.f11548A;
        int i3 = 0;
        if (j.c == LayoutNode$LayoutState.Idle && !j.f11626e && !j.f11625d && !b10.f11556I && b10.B()) {
            androidx.compose.ui.o oVar = (androidx.compose.ui.o) b10.f11577z.f11669f;
            if ((oVar.f11759d & 256) != 0) {
                while (oVar != null) {
                    if ((oVar.c & 256) != 0) {
                        ?? E6 = oVar;
                        ?? dVar = 0;
                        while (E6 != 0) {
                            if (E6 instanceof InterfaceC0782n) {
                                InterfaceC0782n interfaceC0782n = (InterfaceC0782n) E6;
                                interfaceC0782n.u(E.y(interfaceC0782n, 256));
                            } else if ((E6.c & 256) != 0 && (E6 instanceof AbstractC0779k)) {
                                androidx.compose.ui.o oVar2 = ((AbstractC0779k) E6).f11733o;
                                int i10 = 0;
                                while (oVar2 != null) {
                                    if ((oVar2.c & 256) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            E6 = E6;
                                            dVar = dVar;
                                            dVar = dVar;
                                            E6 = oVar2;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                            }
                                            if (E6 != 0) {
                                                dVar.b(E6);
                                                E6 = 0;
                                            }
                                            dVar.b(oVar2);
                                        }
                                    } else {
                                        E6 = E6;
                                        dVar = dVar;
                                    }
                                    oVar2 = oVar2.f11761f;
                                    E6 = E6;
                                    dVar = dVar;
                                }
                                if (i10 == 1) {
                                    E6 = E6;
                                    dVar = dVar;
                                } else {
                                    E6 = E6;
                                    dVar = dVar;
                                }
                            }
                            E6 = E.e(dVar);
                        }
                    }
                    if ((oVar.f11759d & 256) == 0) {
                        break;
                    } else {
                        oVar = oVar.f11761f;
                    }
                }
            }
        }
        b10.f11555H = false;
        androidx.compose.runtime.collection.d dVarS = b10.s();
        int i11 = dVarS.c;
        if (i11 > 0) {
            Object[] objArr = dVarS.f10719a;
            do {
                c((B) objArr[i3]);
                i3++;
            } while (i3 < i11);
        }
    }

    public void a(B b10) {
        if (!b10.A()) {
            throw new IllegalStateException("DepthSortedSet.add called on an unattached node");
        }
        ((TreeSet) this.c).add(b10);
    }

    public void b(B b10, boolean z10) {
        C0780l c0780l = (C0780l) this.f11735b;
        if (z10) {
            c0780l.a(b10);
        } else {
            if (((TreeSet) c0780l.c).contains(b10)) {
                return;
            }
            ((C0780l) this.c).a(b10);
        }
    }

    public boolean d() {
        return !(((TreeSet) ((C0780l) this.c).c).isEmpty() && ((TreeSet) ((C0780l) this.f11735b).c).isEmpty());
    }

    public androidx.compose.ui.layout.H e() {
        androidx.compose.ui.layout.H h10 = (androidx.compose.ui.layout.H) ((C0682i0) this.c).getValue();
        if (h10 != null) {
            return h10;
        }
        throw new IllegalStateException("Intrinsic size is queried but there is no measure policy in place.");
    }

    public boolean f(B b10) {
        if (b10.A()) {
            return ((TreeSet) this.c).remove(b10);
        }
        throw new IllegalStateException("DepthSortedSet.remove called on an unattached node");
    }

    public String toString() {
        switch (this.f11734a) {
            case 0:
                return ((TreeSet) this.c).toString();
            default:
                return super.toString();
        }
    }

    public C0780l(int i3) {
        this.f11734a = i3;
        switch (i3) {
            case 1:
                this.f11735b = new C0780l(0);
                this.c = new C0780l(0);
                break;
            case 4:
                this.f11735b = new androidx.compose.runtime.collection.d(new B[16]);
                break;
            default:
                this.f11735b = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: androidx.compose.ui.node.DepthSortedSet$mapOfOriginalDepth$2
                    @Override // p051dc.a
                    public final Map<B, Integer> invoke() {
                        return new LinkedHashMap();
                    }
                });
                this.c = new TreeSet(new c0(1));
                break;
        }
    }

    public C0780l(B b10) {
        this.f11734a = 2;
        this.f11735b = b10;
        this.c = C0663c.J(null, androidx.compose.runtime.T.f10671f);
    }
}
