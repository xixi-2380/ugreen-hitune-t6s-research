package com.ugreen.uikit.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.ugreen.iot.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ugreen/uikit/dialog/f0;", "Lcom/ugreen/uikit/dialog/BaseDialogFragment;", "Lda/c;", "", "<init>", "()V", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f0 extends BaseDialogFragment<p049da.c, Object> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f29739l = 17;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ColorDrawable f29740m = new ColorDrawable(0);

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    public final p015b1.a k(View view) {
        int i3 = R.id.pb_loading;
        if (((ProgressBar) p095h3.d.t(R.id.pb_loading, view)) != null) {
            i3 = R.id.tv_loading_text;
            TextView textView = (TextView) p095h3.d.t(R.id.tv_loading_text, view);
            if (textView != null) {
                return new p049da.c((LinearLayout) view, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: m, reason: from getter */
    public final ColorDrawable getF29740m() {
        return this.f29740m;
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: o */
    public final boolean getF29659e() {
        return getF29658d();
    }

    @Override // androidx.fragment.app.H
    public final void onDestroy() {
        super.onDestroy();
        if (e0.f29737a == this) {
            e0.f29737a = null;
        }
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onDestroyView() {
        super.onDestroyView();
        if (e0.f29737a == this) {
            e0.f29737a = null;
        }
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-2, -2);
        window.clearFlags(2);
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: p */
    public final boolean getF29658d() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("arg_cancelable", false);
        }
        return false;
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    /* JADX INFO: renamed from: q, reason: from getter */
    public final int getF29739l() {
        return this.f29739l;
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    public final void r(View view, Bundle bundle) {
        Bundle arguments = getArguments();
        CharSequence charSequence = arguments != null ? arguments.getCharSequence("arg_loading_text") : null;
        if (charSequence == null || charSequence.length() == 0) {
            int i3 = arguments != null ? arguments.getInt("arg_loading_text_res", 0) : 0;
            if (i3 != 0) {
                charSequence = getText(i3);
                kotlin.jvm.internal.h.f(charSequence, "getText(...)");
            } else {
                charSequence = "";
            }
        }
        x(charSequence);
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment
    public final int s() {
        return R.layout.uikit_dialog_loading;
    }

    public final boolean x(CharSequence charSequence) {
        if (!isAdded() || getView() == null) {
            return false;
        }
        ((p049da.c) n()).f30127b.setVisibility(kotlin.text.q.N0(charSequence) ? 8 : 0);
        ((p049da.c) n()).f30127b.setText(charSequence);
        return true;
    }
}
