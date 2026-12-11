package com.ugreen.uikit.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.ugreen.iot.R;
import com.ugreen.uikit.widget.UStateInputView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/uikit/dialog/c0;", "Lcom/ugreen/uikit/dialog/S;", "<init>", "()V", "com/ugreen/uikit/dialog/e0", "uikit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c0 extends S {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Eb.c f29729n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p119ic.i f29730o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public x0 f29731p;

    @Override // com.ugreen.uikit.dialog.S
    public final void E(View view, Bundle bundle) {
        EditText editText;
        Window window;
        final UStateInputView uStateInputView = (UStateInputView) p095h3.d.t(R.id.state_input, view);
        if (uStateInputView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.state_input)));
        }
        Eb.c cVar = new Eb.c((LinearLayout) view, uStateInputView, 8);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.f29729n = cVar;
        p119ic.i iVar = null;
        if (arguments.containsKey("arg_input_length_range_start") && arguments.containsKey("arg_input_length_range_end")) {
            int i3 = arguments.getInt("arg_input_length_range_start", 0);
            if (i3 < 0) {
                i3 = 0;
            }
            int i10 = arguments.getInt("arg_input_length_range_end", -1);
            if (i10 >= i3) {
                iVar = new p119ic.i(i3, i10, 1);
            }
        }
        this.f29730o = iVar;
        uStateInputView.setText(F("arg_input_text", "arg_input_text_res", arguments));
        CharSequence charSequenceF = F("arg_hint", "arg_hint_res", arguments);
        if (charSequenceF == null) {
            charSequenceF = "";
        }
        uStateInputView.setHint(charSequenceF);
        uStateInputView.setInputTipText(F("arg_input_tip", "arg_input_tip_res", arguments));
        uStateInputView.setErrorText(F("arg_error_text", "arg_error_text_res", arguments));
        uStateInputView.setInputType(arguments.getInt("arg_input_type", 1));
        uStateInputView.setInputState(0);
        uStateInputView.setRequiredShow(false);
        uStateInputView.setClearIconShow(arguments.getBoolean("arg_clear_icon_show", true));
        uStateInputView.setGravity(48);
        p119ic.i iVar2 = this.f29730o;
        uStateInputView.setInputMaxLength(iVar2 != null ? iVar2.f31154b : -1);
        uStateInputView.setErrorTextHighlight(false);
        uStateInputView.setOnTextChangedListener(new Function1() { // from class: com.ugreen.uikit.dialog.b0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String string;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence == null || (string = charSequence.toString()) == null || !kotlin.text.q.b1(string, ' ')) {
                    c0 c0Var = this.f29725a;
                    x0 x0Var = c0Var.f29731p;
                    if (x0Var != null) {
                        x0Var.a(null);
                    }
                    androidx.p011lifecycle.C viewLifecycleOwner = c0Var.getViewLifecycleOwner();
                    kotlin.jvm.internal.h.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    c0Var.f29731p = kotlin.reflect.full.a.U(androidx.p011lifecycle.A.h(viewLifecycleOwner), new UInputDialog$configureInput$1$1(c0Var, null));
                } else {
                    int length = string.length() - kotlin.text.q.n1(string, ' ').length();
                    String strN1 = kotlin.text.q.n1(string, ' ');
                    UStateInputView uStateInputView2 = uStateInputView;
                    int iP = p000a.a.p(uStateInputView2.getEditText().getSelectionStart() - length, 0, strN1.length());
                    uStateInputView2.setText(strN1);
                    uStateInputView2.getEditText().setSelection(iP);
                }
                return kotlin.m.f33901a;
            }
        });
        C c = this.f29687m;
        if (c != null) {
            c.invoke(view);
        }
        J();
        if (arguments.getBoolean("arg_show_keyboard", false)) {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.setSoftInputMode(5);
            }
            Eb.c cVar2 = this.f29729n;
            if (cVar2 == null || (editText = ((UStateInputView) cVar2.c).getEditText()) == null) {
                return;
            }
            editText.post(new B(this, 1));
        }
    }

    public final String H() {
        UStateInputView uStateInputView;
        CharSequence text;
        Eb.c cVar = this.f29729n;
        String string = (cVar == null || (uStateInputView = (UStateInputView) cVar.c) == null || (text = uStateInputView.getText()) == null) ? null : text.toString();
        if (string == null) {
            string = "";
        }
        return kotlin.text.q.l1(string).toString();
    }

    public final boolean I(String str) {
        String string;
        String string2;
        p119ic.i iVar = this.f29730o;
        if (iVar == null) {
            return true;
        }
        int length = (str == null || (string = str.toString()) == null || (string2 = kotlin.text.q.l1(string).toString()) == null) ? 0 : string2.length();
        return length <= iVar.f31154b && iVar.f31153a <= length;
    }

    public final void J() {
        boolean zI = I(H());
        Eb.c cVar = this.f29729n;
        if (cVar != null) {
            ((UStateInputView) cVar.c).setInputState((H().length() <= 0 || zI) ? 0 : 1);
        }
        ((p049da.b) n()).c.setEnabled(H().length() > 0);
    }

    @Override // com.ugreen.uikit.dialog.BaseDialogFragment, androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onDestroyView() {
        this.f29729n = null;
        this.f29730o = null;
        x0 x0Var = this.f29731p;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f29731p = null;
        super.onDestroyView();
    }

    @Override // com.ugreen.uikit.dialog.S
    public final void z(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        super.z(charSequence, charSequence2, z10);
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        ((p049da.b) n()).c.setOnClickListener(new Q(this, 3));
    }
}
