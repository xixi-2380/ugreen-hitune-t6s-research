package androidx.compose.ui.platform;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.C0863b;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.platform.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0822o extends C0863b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f11979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.node.B f11980b;
    public final /* synthetic */ r c;

    public C0822o(r rVar, androidx.compose.ui.node.B b10, r rVar2) {
        this.f11979a = rVar;
        this.f11980b = b10;
        this.c = rVar2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0037  */
    @Override // androidx.core.view.C0863b
    public final void onInitializeAccessibilityNodeInfo(View view, o0.e eVar) {
        super.onInitializeAccessibilityNodeInfo(view, eVar);
        AccessibilityNodeInfo accessibilityNodeInfo = eVar.f36228a;
        r rVar = this.f11979a;
        E e10 = rVar.f12029m;
        if (e10.t()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        AndroidComposeView$addAndroidView$1$onInitializeAccessibilityNodeInfo$parentId$1 androidComposeView$addAndroidView$1$onInitializeAccessibilityNodeInfo$parentId$1 = new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$addAndroidView$1$onInitializeAccessibilityNodeInfo$parentId$1
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(androidx.compose.ui.node.B b10) {
                return Boolean.valueOf(b10.f11577z.h(8));
            }
        };
        androidx.compose.ui.node.B b10 = this.f11980b;
        androidx.compose.ui.node.B b11 = androidx.compose.ui.semantics.l.b(b10, androidComposeView$addAndroidView$1$onInitializeAccessibilityNodeInfo$parentId$1);
        Integer numValueOf = b11 != null ? Integer.valueOf(b11.f11558b) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == rVar.getSemanticsOwner().a().f12135g) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        eVar.f36229b = iIntValue;
        r rVar2 = this.c;
        accessibilityNodeInfo.setParent(rVar2, iIntValue);
        int i3 = b10.f11558b;
        Integer num = (Integer) e10.f11799C.get(Integer.valueOf(i3));
        if (num != null) {
            int iIntValue2 = num.intValue();
            androidx.compose.ui.viewinterop.c cVarL = F.l(rVar.getAndroidViewsHandler$ui_release(), num.intValue());
            if (cVarL != null) {
                accessibilityNodeInfo.setTraversalBefore(cVarL);
            } else {
                accessibilityNodeInfo.setTraversalBefore(rVar2, iIntValue2);
            }
            r.b(rVar, i3, accessibilityNodeInfo, e10.f11801E);
        }
        Integer num2 = (Integer) e10.f11800D.get(Integer.valueOf(i3));
        if (num2 != null) {
            int iIntValue3 = num2.intValue();
            androidx.compose.ui.viewinterop.c cVarL2 = F.l(rVar.getAndroidViewsHandler$ui_release(), num2.intValue());
            if (cVarL2 != null) {
                accessibilityNodeInfo.setTraversalAfter(cVarL2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(rVar2, iIntValue3);
            }
            r.b(rVar, i3, accessibilityNodeInfo, e10.f11802F);
        }
    }
}
