package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.B;
import androidx.core.view.L0;
import androidx.core.view.W;
import com.facebook.react.R;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/facebook/react/devsupport/LogBoxDialog;", "Landroid/app/Dialog;", "Landroid/app/Activity;", com.quick.qt.analytics.pro.j.al, "Landroid/view/View;", "reactRootView", "<init>", "(Landroid/app/Activity;Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/m;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LogBoxDialog extends Dialog {
    private final View reactRootView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogBoxDialog(Activity context, View view) {
        super(context, R.style.Theme_Catalyst_LogBox);
        kotlin.jvm.internal.h.g(context, "context");
        this.reactRootView = view;
        requestWindowFeature(1);
        if (view != null) {
            setContentView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L0 onCreate$lambda$3$lambda$1(int i3, View view, L0 windowInsets) {
        kotlin.jvm.internal.h.g(view, "view");
        kotlin.jvm.internal.h.g(windowInsets, "windowInsets");
        p093h0.c cVarG = windowInsets.f12715a.g(i3);
        kotlin.jvm.internal.h.f(cVarG, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.h.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).setMargins(cVarG.f30715a, cVarG.f30716b, cVarG.c, cVarG.f30717d);
        return L0.f12714b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L0 onCreate$lambda$3$lambda$2(Function2 function2, View p3, L0 p10) {
        kotlin.jvm.internal.h.g(p3, "p0");
        kotlin.jvm.internal.h.g(p10, "p1");
        return (L0) function2.invoke(p3, p10);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
        }
        View view = this.reactRootView;
        if (view != null) {
            final com.facebook.react.bridge.b bVar = new com.facebook.react.bridge.b(8);
            B b10 = new B() { // from class: com.facebook.react.devsupport.o
                @Override // androidx.core.view.B
                public final L0 onApplyWindowInsets(View view2, L0 l3) {
                    return LogBoxDialog.onCreate$lambda$3$lambda$2(bVar, view2, l3);
                }
            };
            WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
            W.m(view, b10);
        }
    }
}
