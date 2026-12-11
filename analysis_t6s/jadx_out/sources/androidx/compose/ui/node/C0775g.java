package androidx.compose.ui.node;

import androidx.compose.runtime.InterfaceC0712w;
import androidx.compose.ui.platform.R0;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.node.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0775g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C0775g f11718a = new C0775g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p051dc.a f11719b;
    public static final p051dc.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Function2 f11720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Function2 f11721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Function2 f11722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Function2 f11723g;

    static {
        C0792y c0792y = B.f11544J;
        f11719b = B.f11545K;
        c = new p051dc.a() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$VirtualConstructor$1
            @Override // p051dc.a
            public final B invoke() {
                return new B(2);
            }
        };
        f11720d = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC0776h) obj, (androidx.compose.ui.p) obj2);
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0776h interfaceC0776h, androidx.compose.ui.p pVar) {
                ((B) interfaceC0776h).X(pVar);
            }
        };
        ComposeUiNode$Companion$SetDensity$1 composeUiNode$Companion$SetDensity$1 = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetDensity$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC0776h) obj, (T.b) obj2);
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0776h interfaceC0776h, T.b bVar) {
                ((B) interfaceC0776h).U(bVar);
            }
        };
        f11721e = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetResolvedCompositionLocals$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC0776h) obj, (InterfaceC0712w) obj2);
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0776h interfaceC0776h, InterfaceC0712w interfaceC0712w) {
                ((B) interfaceC0776h).T(interfaceC0712w);
            }
        };
        f11722f = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetMeasurePolicy$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC0776h) obj, (androidx.compose.ui.layout.H) obj2);
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0776h interfaceC0776h, androidx.compose.ui.layout.H h10) {
                ((B) interfaceC0776h).W(h10);
            }
        };
        ComposeUiNode$Companion$SetLayoutDirection$1 composeUiNode$Companion$SetLayoutDirection$1 = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetLayoutDirection$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC0776h) obj, (LayoutDirection) obj2);
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0776h interfaceC0776h, LayoutDirection layoutDirection) {
                B b10 = (B) interfaceC0776h;
                if (b10.f11573t != layoutDirection) {
                    b10.f11573t = layoutDirection;
                    b10.x();
                    B bP = b10.p();
                    if (bP != null) {
                        bP.v();
                    }
                    b10.w();
                }
            }
        };
        ComposeUiNode$Companion$SetViewConfiguration$1 composeUiNode$Companion$SetViewConfiguration$1 = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetViewConfiguration$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC0776h) obj, (R0) obj2);
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0776h interfaceC0776h, R0 r3) {
                ((B) interfaceC0776h).Y(r3);
            }
        };
        f11723g = new Function2() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetCompositeKeyHash$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC0776h) obj, ((Number) obj2).intValue());
                return kotlin.m.f33901a;
            }

            public final void invoke(InterfaceC0776h interfaceC0776h, int i3) {
                ((B) interfaceC0776h).getClass();
            }
        };
    }
}
