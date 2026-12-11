package androidx.compose.ui.semantics;

import com.facebook.react.uimanager.ViewProps;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ y[] f12164a;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(t.class, "stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        f12164a = new y[]{lVar.e(mutablePropertyReference1Impl), androidx.compose.foundation.text.o.y(t.class, "progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;", 1, lVar), androidx.compose.foundation.text.o.y(t.class, ViewProps.ROLE, "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;", 1, lVar), androidx.compose.foundation.text.o.y(t.class, "customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;", 1, lVar)};
        u uVar = r.f12142a;
        u uVar2 = j.f12106a;
    }

    public static final u a(String str) {
        u uVar = new u(str);
        uVar.c = true;
        return uVar;
    }

    public static final u b(String str, Function2 function2) {
        return new u(function2, true, str);
    }

    public static void c(v vVar, p051dc.a aVar) {
        ((k) vVar).d(j.f12116n, new a(null, aVar));
    }

    public static void d(v vVar, p051dc.a aVar) {
        ((k) vVar).d(j.f12117o, new a(null, aVar));
    }

    public static final void e(v vVar) {
        u uVar = r.f12142a;
        ((k) vVar).d(r.f12149i, kotlin.m.f33901a);
    }

    public static void f(v vVar, Function1 function1) {
        ((k) vVar).d(j.f12106a, new a(null, function1));
    }

    public static void g(v vVar, p051dc.a aVar) {
        ((k) vVar).d(j.f12107b, new a(null, aVar));
    }

    public static void h(v vVar, int i3, p051dc.a aVar) {
        k kVar = (k) vVar;
        kVar.d(r.f12162z, new androidx.compose.ui.text.input.k(i3));
        kVar.d(j.f12115m, new a(null, aVar));
    }

    public static final void i(v vVar, String str, p051dc.a aVar) {
        ((k) vVar).d(j.c, new a(str, aVar));
    }

    public static final void j(v vVar) {
        u uVar = r.f12150l;
        y yVar = f12164a[5];
        uVar.a(vVar, Boolean.TRUE);
    }

    public static final void k(v vVar, String str) {
        u uVar = r.f12142a;
        ((k) vVar).d(r.f12142a, kotlin.reflect.full.a.H(str));
    }

    public static final void l(v vVar, int i3) {
        u uVar = r.j;
        y yVar = f12164a[3];
        uVar.a(vVar, new f(i3));
    }

    public static final void m(v vVar, String str) {
        u uVar = r.f12144d;
        y yVar = f12164a[2];
        uVar.a(vVar, str);
    }

    public static void n(v vVar, Function1 function1) {
        ((k) vVar).d(j.f12110f, new a(null, function1));
    }

    public static final void o(v vVar, g gVar) {
        u uVar = r.c;
        y yVar = f12164a[1];
        uVar.a(vVar, gVar);
    }

    public static final void p(v vVar, int i3) {
        u uVar = r.f12157s;
        y yVar = f12164a[10];
        uVar.a(vVar, new h(i3));
    }

    public static final void q(v vVar, boolean z10) {
        u uVar = r.f12137A;
        y yVar = f12164a[17];
        uVar.a(vVar, Boolean.valueOf(z10));
    }

    public static final void r(v vVar, androidx.compose.ui.text.f fVar) {
        u uVar = r.f12142a;
        ((k) vVar).d(r.f12159u, kotlin.reflect.full.a.H(fVar));
    }

    public static final void s(v vVar) {
        u uVar = r.f12150l;
        y yVar = f12164a[6];
        uVar.a(vVar, Boolean.TRUE);
    }

    public static final void t(v vVar, i iVar) {
        u uVar = r.f12154p;
        y yVar = f12164a[9];
        uVar.a(vVar, iVar);
    }
}
