package androidx.compose.ui.platform;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.compose.ui.platform.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTranslationCallbackC0818m implements ViewTranslationCallback {
    public final boolean onClearTranslation(View view) {
        androidx.compose.ui.semantics.a aVar;
        p051dc.a aVar2;
        kotlin.jvm.internal.h.e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        E e10 = ((r) view).f12029m;
        e10.getClass();
        e10.f11816h = AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus.SHOW_ORIGINAL;
        Iterator it = e10.n().values().iterator();
        while (it.hasNext()) {
            androidx.compose.ui.semantics.k kVar = ((H0) it.next()).f11842a.f12132d;
            if (androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.w) != null && (aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.k)) != null && (aVar2 = (p051dc.a) aVar.f12091b) != null) {
            }
        }
        return true;
    }

    public final boolean onHideTranslation(View view) {
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        kotlin.jvm.internal.h.e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        E e10 = ((r) view).f12029m;
        e10.getClass();
        e10.f11816h = AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus.SHOW_ORIGINAL;
        Iterator it = e10.n().values().iterator();
        while (it.hasNext()) {
            androidx.compose.ui.semantics.k kVar = ((H0) it.next()).f11842a.f12132d;
            if (kotlin.jvm.internal.h.b(androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.w), Boolean.TRUE) && (aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.j)) != null && (function1 = (Function1) aVar.f12091b) != null) {
            }
        }
        return true;
    }

    public final boolean onShowTranslation(View view) {
        androidx.compose.ui.semantics.a aVar;
        Function1 function1;
        kotlin.jvm.internal.h.e(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        E e10 = ((r) view).f12029m;
        e10.getClass();
        e10.f11816h = AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus.SHOW_TRANSLATED;
        Iterator it = e10.n().values().iterator();
        while (it.hasNext()) {
            androidx.compose.ui.semantics.k kVar = ((H0) it.next()).f11842a.f12132d;
            if (kotlin.jvm.internal.h.b(androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.r.w), Boolean.FALSE) && (aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.l.c(kVar, androidx.compose.ui.semantics.j.j)) != null && (function1 = (Function1) aVar.f12091b) != null) {
            }
        }
        return true;
    }
}
