package androidx.compose.ui.node;

/* JADX INFO: renamed from: androidx.compose.ui.node.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0772d implements androidx.compose.ui.modifier.g, X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11713a;

    public /* synthetic */ C0772d(int i3) {
        this.f11713a = i3;
    }

    @Override // androidx.compose.ui.modifier.g
    public Object a(androidx.compose.ui.modifier.h hVar) {
        return hVar.f11540a.invoke();
    }

    @Override // androidx.compose.ui.node.X
    public int b() {
        switch (this.f11713a) {
            case 1:
                return 16;
            default:
                return 8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r8v0, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [androidx.compose.ui.o] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // androidx.compose.ui.node.X
    public boolean c(androidx.compose.ui.o oVar) {
        switch (this.f11713a) {
            case 1:
                ?? dVar = 0;
                while (true) {
                    int i3 = 0;
                    if (oVar != 0) {
                        if (oVar instanceof j0) {
                            ((j0) oVar).B();
                        } else if ((oVar.c & 16) != 0 && (oVar instanceof AbstractC0779k)) {
                            androidx.compose.ui.o oVar2 = ((AbstractC0779k) oVar).f11733o;
                            dVar = dVar;
                            oVar = oVar;
                            while (oVar2 != null) {
                                if ((oVar2.c & 16) != 0) {
                                    i3++;
                                    if (i3 == 1) {
                                        dVar = dVar;
                                        oVar = oVar2;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.o[16]);
                                        }
                                        if (oVar != 0) {
                                            dVar.b(oVar);
                                            oVar = 0;
                                        }
                                        dVar.b(oVar2);
                                    }
                                }
                                oVar2 = oVar2.f11761f;
                                dVar = dVar;
                                oVar = oVar;
                            }
                            if (i3 == 1) {
                            }
                        }
                        oVar = E.e(dVar);
                    }
                    break;
                }
                break;
        }
        return false;
    }

    @Override // androidx.compose.ui.node.X
    public void d(B b10, long j, C0784p c0784p, boolean z10, boolean z11) {
        switch (this.f11713a) {
            case 1:
                b10.t(j, c0784p, z10, z11);
                break;
            default:
                U u3 = b10.f11577z;
                ((Y) u3.f11667d).R0(Y.f11680H, ((Y) u3.f11667d).L0(j), c0784p, true, z11);
                break;
        }
    }

    @Override // androidx.compose.ui.node.X
    public boolean e(B b10) {
        switch (this.f11713a) {
            case 1:
                return true;
            default:
                androidx.compose.ui.semantics.k kVarM = b10.m();
                boolean z10 = false;
                if (kVarM != null && kVarM.c) {
                    z10 = true;
                }
                return !z10;
        }
    }
}
