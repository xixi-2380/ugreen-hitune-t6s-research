package androidx.compose.ui.text.input;

import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.graphics.I;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f12291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f12292b;

    public D(x xVar, r rVar) {
        this.f12291a = xVar;
        this.f12292b = rVar;
    }

    /* JADX WARN: Type inference failed for: r15v13, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r15v21, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, kotlin.Lazy] */
    public final void a(w wVar, w wVar2) {
        if (kotlin.jvm.internal.h.b((D) this.f12291a.f12347b.get(), this)) {
            A a2 = (A) this.f12292b;
            boolean z10 = (androidx.compose.ui.text.A.b(a2.f12283g.f12345b, wVar2.f12345b) && kotlin.jvm.internal.h.b(a2.f12283g.c, wVar2.c)) ? false : true;
            a2.f12283g = wVar2;
            int size = a2.f12285i.size();
            for (int i3 = 0; i3 < size; i3++) {
                s sVar = (s) ((WeakReference) a2.f12285i.get(i3)).get();
                if (sVar != null) {
                    sVar.f12332d = wVar2;
                }
            }
            C0857d c0857d = a2.f12286l;
            synchronized (c0857d.c) {
                c0857d.j = null;
                c0857d.f12306l = null;
                c0857d.k = null;
                c0857d.f12307m = new Function1() { // from class: androidx.compose.ui.text.input.CursorAnchorInfoController$invalidate$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* synthetic */ Object invoke(Object obj) {
                        m356invoke58bKbWc(((I) obj).f11124a);
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke-58bKbWc, reason: not valid java name */
                    public final void m356invoke58bKbWc(float[] fArr) {
                    }
                };
                c0857d.f12308n = null;
                c0857d.f12309o = null;
            }
            if (kotlin.jvm.internal.h.b(wVar, wVar2)) {
                if (z10) {
                    m mVar = a2.f12279b;
                    int iF = androidx.compose.ui.text.A.f(wVar2.f12345b);
                    int iE = androidx.compose.ui.text.A.e(wVar2.f12345b);
                    androidx.compose.ui.text.A a10 = a2.f12283g.c;
                    int iF2 = a10 != null ? androidx.compose.ui.text.A.f(a10.f12168a) : -1;
                    androidx.compose.ui.text.A a11 = a2.f12283g.c;
                    ((InputMethodManager) mVar.f12326b.getValue()).updateSelection(mVar.f12325a, iF, iE, iF2, a11 != null ? androidx.compose.ui.text.A.e(a11.f12168a) : -1);
                    return;
                }
                return;
            }
            if (wVar != null && (!kotlin.jvm.internal.h.b(wVar.f12344a.f12237a, wVar2.f12344a.f12237a) || (androidx.compose.ui.text.A.b(wVar.f12345b, wVar2.f12345b) && !kotlin.jvm.internal.h.b(wVar.c, wVar2.c)))) {
                m mVar2 = a2.f12279b;
                ((InputMethodManager) mVar2.f12326b.getValue()).restartInput(mVar2.f12325a);
                return;
            }
            int size2 = a2.f12285i.size();
            for (int i10 = 0; i10 < size2; i10++) {
                s sVar2 = (s) ((WeakReference) a2.f12285i.get(i10)).get();
                if (sVar2 != null) {
                    w wVar3 = a2.f12283g;
                    m mVar3 = a2.f12279b;
                    if (sVar2.f12336h) {
                        sVar2.f12332d = wVar3;
                        if (sVar2.f12334f) {
                            ((InputMethodManager) mVar3.f12326b.getValue()).updateExtractedText(mVar3.f12325a, sVar2.f12333e, J.c.d0(wVar3));
                        }
                        androidx.compose.ui.text.A a12 = wVar3.c;
                        long j = wVar3.f12345b;
                        int iF3 = a12 != null ? androidx.compose.ui.text.A.f(a12.f12168a) : -1;
                        androidx.compose.ui.text.A a13 = wVar3.c;
                        ((InputMethodManager) mVar3.f12326b.getValue()).updateSelection(mVar3.f12325a, androidx.compose.ui.text.A.f(j), androidx.compose.ui.text.A.e(j), iF3, a13 != null ? androidx.compose.ui.text.A.e(a13.f12168a) : -1);
                    }
                }
            }
        }
    }
}
