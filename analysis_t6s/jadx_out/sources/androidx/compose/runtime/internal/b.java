package androidx.compose.runtime.internal;

import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0700s;
import androidx.compose.runtime.InterfaceC0683j;
import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f10759a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f10760b = new g(0, new long[0], new Object[0]);

    public static final int a(int i3, int i10) {
        return i3 << (((i10 % 10) * 3) + 1);
    }

    public static final a b(InterfaceC0683j interfaceC0683j, int i3, Lambda lambda) {
        a aVar;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.R(Integer.rotateLeft(i3, 1), f10759a);
        Object objJ = c0691n.J();
        if (objJ == C0681i.f10754a) {
            aVar = new a(i3, lambda, true);
            c0691n.d0(aVar);
        } else {
            h.e(objJ, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            aVar = (a) objJ;
            if (!h.b(aVar.c, lambda)) {
                boolean z10 = aVar.c == null;
                aVar.c = lambda;
                if (!z10 && aVar.f10756b) {
                    C0699r0 c0699r0 = aVar.f10757d;
                    if (c0699r0 != null) {
                        C0700s c0700s = c0699r0.f10838b;
                        if (c0700s != null) {
                            c0700s.p(c0699r0, null);
                        }
                        aVar.f10757d = null;
                    }
                    ArrayList arrayList = aVar.f10758e;
                    if (arrayList != null) {
                        int size = arrayList.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            C0699r0 c0699r1 = (C0699r0) arrayList.get(i10);
                            C0700s c0700s2 = c0699r1.f10838b;
                            if (c0700s2 != null) {
                                c0700s2.p(c0699r1, null);
                            }
                        }
                        arrayList.clear();
                    }
                }
            }
        }
        c0691n.q(false);
        return aVar;
    }

    public static final boolean c(C0699r0 c0699r0, C0699r0 c0699r1) {
        if (c0699r0 == null) {
            return true;
        }
        if (c0699r0 instanceof C0699r0) {
            return !c0699r0.b() || c0699r0.equals(c0699r1) || h.b(c0699r0.c, c0699r1.c);
        }
        return false;
    }
}
