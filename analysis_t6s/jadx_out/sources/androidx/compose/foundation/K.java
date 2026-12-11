package androidx.compose.foundation;

import androidx.compose.ui.layout.InterfaceC0759p;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K extends androidx.compose.ui.o implements androidx.compose.ui.modifier.e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Function1 f8356n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Function1 f8357o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final androidx.compose.ui.modifier.i f8358p;

    public K(Function1 function1) {
        this.f8356n = function1;
        Function1 function2 = new Function1() { // from class: androidx.compose.foundation.FocusedBoundsObserverNode$focusBoundsObserver$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((InterfaceC0759p) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0759p interfaceC0759p) {
                K k = this.this$0;
                if (k.f11766m) {
                    k.f8356n.invoke(interfaceC0759p);
                    K k2 = this.this$0;
                    Function1 function3 = k2.f11766m ? (Function1) k2.a(I.f8353a) : null;
                    if (function3 != null) {
                        function3.invoke(interfaceC0759p);
                    }
                }
            }
        };
        this.f8357o = function2;
        this.f8358p = ve.a.M(new Pair(I.f8353a, function2));
    }

    @Override // androidx.compose.ui.modifier.e
    public final p195p6.a C() {
        return this.f8358p;
    }
}
