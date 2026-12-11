package com.ugreen.uikit.dialog;

import android.util.Log;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.ugreen.uikit.widget.UStateInputView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S f29656b;

    public /* synthetic */ B(S s10, int i3) {
        this.f29655a = i3;
        this.f29656b = s10;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object, java.util.List] */
    @Override // java.lang.Runnable
    public final void run() {
        UStateInputView uStateInputView;
        EditText editText;
        switch (this.f29655a) {
            case 0:
                UActionSheet uActionSheet = (UActionSheet) this.f29656b;
                if (uActionSheet.getView() == null) {
                    return;
                }
                LinearLayout linearLayout = uActionSheet.x;
                if (linearLayout == null) {
                    kotlin.jvm.internal.h.n("root");
                    throw null;
                }
                int height = linearLayout.getHeight();
                if (height <= 0) {
                    return;
                }
                int height2 = ((p049da.b) uActionSheet.n()).f30124h.getHeight();
                LinearLayout linearLayout2 = uActionSheet.x;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.h.n("root");
                    throw null;
                }
                Log.d("UActionSheet", "lockContentHeightAfterLayout: " + height2 + " " + linearLayout2.getHeight());
                int iC = uActionSheet.C();
                if (iC > 0 && ((p049da.b) uActionSheet.n()).f30124h.getHeight() == iC) {
                    uActionSheet.f29693B = uActionSheet.f29696p.size();
                    return;
                }
                if (((p049da.b) uActionSheet.n()).f30124h.getHeight() > uActionSheet.C()) {
                    LinearLayout linearLayout3 = ((p049da.b) uActionSheet.n()).f30124h;
                    androidx.core.view.D.a(linearLayout3, new Ba.m(linearLayout3, 9, uActionSheet, false));
                    return;
                }
                if (height == uActionSheet.f29692A) {
                    uActionSheet.f29693B = uActionSheet.f29696p.size();
                    return;
                }
                uActionSheet.f29692A = height;
                uActionSheet.f29693B = uActionSheet.f29696p.size();
                LinearLayout linearLayout4 = uActionSheet.x;
                if (linearLayout4 == null) {
                    kotlin.jvm.internal.h.n("root");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = linearLayout4.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = height;
                linearLayout4.setLayoutParams(layoutParams);
                return;
            default:
                Eb.c cVar = ((c0) this.f29656b).f29729n;
                if (cVar == null || (uStateInputView = (UStateInputView) cVar.c) == null || (editText = uStateInputView.getEditText()) == null) {
                    return;
                }
                editText.requestFocus();
                Object systemService = editText.getContext().getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(editText, 1);
                    return;
                }
                return;
        }
    }
}
