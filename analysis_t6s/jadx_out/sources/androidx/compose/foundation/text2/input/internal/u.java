package androidx.compose.foundation.text2.input.internal;

import androidx.compose.runtime.L0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class u implements L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9688a;

    @Override // androidx.compose.runtime.L0
    public final boolean a(Object obj, Object obj2) {
        switch (this.f9688a) {
            case 0:
                v vVar = (v) obj;
                v vVar2 = (v) obj2;
                if (vVar == null || vVar2 == null) {
                    if ((vVar == null) ^ (vVar2 == null)) {
                        return false;
                    }
                } else if (vVar.f9693e != vVar2.f9693e || vVar.f9694f != vVar2.f9694f || vVar.f9691b != vVar2.f9691b || !kotlin.jvm.internal.h.b(vVar.c, vVar2.c) || !T.a.c(vVar.f9692d, vVar2.f9692d)) {
                    return false;
                }
                return true;
            default:
                w wVar = (w) obj;
                w wVar2 = (w) obj2;
                if (wVar == null || wVar2 == null) {
                    if ((wVar == null) ^ (wVar2 == null)) {
                        return false;
                    }
                } else if (wVar.f9696a != wVar2.f9696a || !kotlin.jvm.internal.h.b(wVar.f9697b, wVar2.f9697b) || wVar.c != wVar2.c || wVar.f9698d != wVar2.f9698d) {
                    return false;
                }
                return true;
        }
    }
}
