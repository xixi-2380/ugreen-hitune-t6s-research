package com.ugreen.iot.ui.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.ugreen.iot.R;
import com.ugreen.uikit.dialog.S;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dialog.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/dialog/a;", "Lcom/ugreen/uikit/dialog/S;", "<init>", "()V", "com/bumptech/glide/e", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1575a extends S {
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
        CharSequence charSequence;
        Bundle arguments = getArguments();
        if (arguments == null || (charSequence = arguments.getCharSequence("content")) == null) {
            charSequence = "";
        }
        TextView textView = (TextView) Eb.a.b(view).f1356e;
        textView.setText(charSequence);
        textView.setVisibility(charSequence.length() == 0 ? 8 : 0);
        textView.setGravity(8388611);
        textView.setTextAlignment(5);
        com.ugreen.uikit.dialog.C c = this.f29687m;
        if (c != null) {
            c.invoke(view);
        }
    }

    @Override // com.ugreen.uikit.dialog.S
    public final void z(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        super.z(charSequence, charSequence2, z10);
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        ((p049da.b) n()).c.setOnClickListener(new J7.b(this, 12));
    }
}
