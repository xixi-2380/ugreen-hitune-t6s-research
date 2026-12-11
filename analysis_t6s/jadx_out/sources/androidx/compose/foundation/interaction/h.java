package androidx.compose.foundation.interaction;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0662b0;
import androidx.compose.runtime.InterfaceC0683j;
import androidx.compose.runtime.T;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final InterfaceC0662b0 a(l lVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        Object objJ = d1.j(c0691n, -1805515472, -492369756);
        T t3 = C0681i.f10754a;
        if (objJ == t3) {
            objJ = C0663c.J(Boolean.FALSE, T.f10671f);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
        c0691n.U(2084875410);
        boolean zF = c0691n.f(lVar) | c0691n.f(interfaceC0662b0);
        Object objJ2 = c0691n.J();
        if (zF || objJ2 == t3) {
            objJ2 = new FocusInteractionKt$collectIsFocusedAsState$1$1(lVar, interfaceC0662b0, null);
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0663c.e(c0691n, lVar, (Function2) objJ2);
        c0691n.q(false);
        return interfaceC0662b0;
    }

    public static final InterfaceC0662b0 b(l lVar, C0691n c0691n) {
        Object objJ = d1.j(c0691n, 1206586544, -492369756);
        Object obj = C0681i.f10754a;
        if (objJ == obj) {
            objJ = C0663c.J(Boolean.FALSE, T.f10671f);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
        c0691n.U(1135049322);
        boolean zF = c0691n.f(lVar) | c0691n.f(interfaceC0662b0);
        Object objJ2 = c0691n.J();
        if (zF || objJ2 == obj) {
            objJ2 = new HoverInteractionKt$collectIsHoveredAsState$1$1(lVar, interfaceC0662b0, null);
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0663c.e(c0691n, lVar, (Function2) objJ2);
        c0691n.q(false);
        return interfaceC0662b0;
    }

    public static final InterfaceC0662b0 c(l lVar, InterfaceC0683j interfaceC0683j, int i3) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        Object objJ = d1.j(c0691n, -1692965168, -492369756);
        T t3 = C0681i.f10754a;
        if (objJ == t3) {
            objJ = C0663c.J(Boolean.FALSE, T.f10671f);
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        InterfaceC0662b0 interfaceC0662b0 = (InterfaceC0662b0) objJ;
        c0691n.U(727844388);
        boolean zF = c0691n.f(lVar) | c0691n.f(interfaceC0662b0);
        Object objJ2 = c0691n.J();
        if (zF || objJ2 == t3) {
            objJ2 = new PressInteractionKt$collectIsPressedAsState$1$1(lVar, interfaceC0662b0, null);
            c0691n.d0(objJ2);
        }
        c0691n.q(false);
        C0663c.e(c0691n, lVar, (Function2) objJ2);
        c0691n.q(false);
        return interfaceC0662b0;
    }
}
