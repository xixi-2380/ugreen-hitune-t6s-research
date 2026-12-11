package androidx.compose.foundation.layout;

import android.view.View;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.ui.platform.AbstractC0825p0;
import androidx.core.view.AbstractC0872f0;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.foundation.layout.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0466q implements InterfaceC0465p, InterfaceC0459j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0466q f8750b = new C0466q(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8751a;

    public /* synthetic */ C0466q(int i3) {
        this.f8751a = i3;
    }

    public static final C0454e d(int i3, String str) {
        WeakHashMap weakHashMap = s0.x;
        return new C0454e(i3, str);
    }

    public static final p0 e(int i3, String str) {
        WeakHashMap weakHashMap = s0.x;
        return new p0(new J(0, 0, 0, 0), str);
    }

    public static s0 f(InterfaceC0683j interfaceC0683j) {
        final s0 s0Var;
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(-1366542614);
        final View view = (View) c0691n.k(androidx.compose.ui.platform.N.f11855f);
        WeakHashMap weakHashMap = s0.x;
        synchronized (weakHashMap) {
            try {
                Object s0Var2 = weakHashMap.get(view);
                if (s0Var2 == null) {
                    s0Var2 = new s0(view);
                    weakHashMap.put(view, s0Var2);
                }
                s0Var = (s0) s0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        C0663c.d(s0Var, new Function1() { // from class: androidx.compose.foundation.layout.WindowInsetsHolder$Companion$current$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.runtime.F invoke(androidx.compose.runtime.G g3) {
                s0 s0Var3 = s0Var;
                View view2 = view;
                G g10 = s0Var3.w;
                if (s0Var3.f8774v == 0) {
                    WeakHashMap weakHashMap2 = AbstractC0872f0.f12745a;
                    androidx.core.view.W.m(view2, g10);
                    if (view2.isAttachedToWindow()) {
                        view2.requestApplyInsets();
                    }
                    view2.addOnAttachStateChangeListener(g10);
                    AbstractC0872f0.q(view2, g10);
                }
                s0Var3.f8774v++;
                return new androidx.compose.animation.core.E(4, s0Var, view);
            }
        }, c0691n);
        c0691n.q(false);
        return s0Var;
    }

    @Override // androidx.compose.foundation.layout.InterfaceC0465p
    public androidx.compose.ui.p b(androidx.compose.ui.p pVar, androidx.compose.ui.i iVar) {
        return pVar.f0(new BoxChildDataElement(iVar, false, AbstractC0825p0.f11982a));
    }

    @Override // androidx.compose.foundation.layout.InterfaceC0459j
    public void c(T.b bVar, int i3, int[] iArr, int[] iArr2) {
        switch (this.f8751a) {
            case 2:
                AbstractC0460k.c(i3, iArr, iArr2, false);
                break;
            default:
                AbstractC0460k.b(iArr, iArr2, false);
                break;
        }
    }

    public androidx.compose.ui.p g() {
        return new BoxChildDataElement(androidx.compose.ui.b.f11019d, true, AbstractC0825p0.f11982a);
    }

    public String toString() {
        switch (this.f8751a) {
            case 2:
                return "Arrangement#Bottom";
            case 3:
                return "Arrangement#Top";
            default:
                return super.toString();
        }
    }
}
