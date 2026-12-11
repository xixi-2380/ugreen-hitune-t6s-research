package com.ugreen.uikit.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.fragment.app.AbstractC0924k0;
import com.airbnb.lottie.LottieAnimationView;
import com.ugreen.iot.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/uikit/dialog/P;", "Lcom/ugreen/uikit/dialog/S;", "<init>", "()V", "com/ugreen/uikit/dialog/e0", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P extends S {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Eb.a f29683n;

    public static void H(P p3, AbstractC0924k0 abstractC0924k0, String str, androidx.p011lifecycle.C c, Function1 function1, int i3) {
        if ((i3 & 2) != 0) {
            str = "UCommonDialog";
        }
        if ((i3 & 4) != 0) {
            c = null;
        }
        if ((i3 & 16) != 0) {
            function1 = new C1711j(3);
        }
        p3.getClass();
        C1713l c1713l = new C1713l();
        function1.invoke(c1713l);
        p3.f29687m = new C(c1713l, 3);
        p3.G(abstractC0924k0, str, c, c1713l);
    }

    @Override // com.ugreen.uikit.dialog.S
    public final int B(Bundle bundle) {
        return R.layout.uikit_dialog_common;
    }

    @Override // com.ugreen.uikit.dialog.S
    public final int C() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        return p195p6.a.m(R.dimen.dp_560, contextRequireContext);
    }

    @Override // com.ugreen.uikit.dialog.S
    public final int D() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
        return p195p6.a.m(R.dimen.dp_36, contextRequireContext);
    }

    @Override // com.ugreen.uikit.dialog.S
    public final void E(View view, Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        Eb.a aVarB = Eb.a.b(view);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aVarB.f1355d;
        ImageFilterView imageFilterView = (ImageFilterView) aVarB.c;
        TextView textView = (TextView) aVarB.f1356e;
        this.f29683n = aVarB;
        String string = arguments.getString("arg_image_source");
        if (string != null) {
            kotlin.text.q.N0(string);
        }
        int i3 = arguments.getInt("arg_image_res", 0);
        int i10 = arguments.getInt("arg_lottie_res", 0);
        boolean z10 = i10 != 0;
        CharSequence charSequenceF = F("arg_content", "arg_content_res", arguments);
        lottieAnimationView.setVisibility(z10 ? 0 : 8);
        imageFilterView.setVisibility((z10 || i3 == 0) ? 8 : 0);
        if (z10) {
            lottieAnimationView.setAnimation(i10);
            lottieAnimationView.setRepeatCount(-1);
            lottieAnimationView.g();
        } else if (i3 != 0) {
            imageFilterView.setImageResource(i3);
        }
        TextPaint paint = textView.getPaint();
        kotlin.jvm.internal.h.f(paint, "getPaint(...)");
        CharSequence charSequenceA = p064ea.a.a(charSequenceF, paint);
        textView.setVisibility((charSequenceA == null || charSequenceA.length() == 0) ? 8 : 0);
        textView.setText(charSequenceA == null ? "" : charSequenceA);
        textView.setGravity(arguments.getInt("arg_content_gravity", 17) != 17 ? 8388611 : 17);
        S.x(textView, charSequenceA);
        C c = this.f29687m;
        if (c != null) {
            c.invoke(view);
        }
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onDestroyView() {
        Eb.a aVar = this.f29683n;
        if (aVar != null) {
            ((LottieAnimationView) aVar.f1355d).c();
        }
        this.f29683n = null;
        super.onDestroyView();
    }
}
