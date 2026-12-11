package com.ugreen.iot.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.R0;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;
import androidx.fragment.app.M;
import com.ugreen.iot.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/dialog/i;", "Landroidx/fragment/app/w;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i extends DialogInterfaceOnCancelListenerC0938w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EditText f28614b;
    public TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f28615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f28616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f28617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f28618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28619h = 30;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28620i = 2;

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f28618g = arguments.getString("title");
            this.f28617f = arguments.getString("name");
            arguments.getString("tip");
        }
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        EditText editText;
        EditText editText2;
        kotlin.jvm.internal.h.g(inflater, "inflater");
        Dialog dialog = getDialog();
        kotlin.jvm.internal.h.d(dialog);
        dialog.requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.dialog_change_name, (ViewGroup) null, false);
        this.c = (TextView) viewInflate.findViewById(R.id.title);
        this.f28614b = (EditText) viewInflate.findViewById(R.id.et_name);
        this.f28615d = (TextView) viewInflate.findViewById(R.id.hint);
        this.f28616e = (TextView) viewInflate.findViewById(R.id.accent);
        if (Build.VERSION.SDK_INT >= 35 && (editText2 = this.f28614b) != null) {
            editText2.setLocalePreferredLineHeightForMinimumUsed(false);
        }
        TextView textView = this.f28615d;
        if (textView != null) {
            final int i3 = 0;
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.h

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f28613b;

                {
                    this.f28613b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Editable text;
                    switch (i3) {
                        case 0:
                            this.f28613b.dismiss();
                            break;
                        default:
                            i iVar = this.f28613b;
                            EditText editText3 = iVar.f28614b;
                            if (((editText3 == null || (text = editText3.getText()) == null) ? 0 : text.length()) < iVar.f28620i) {
                                M activity = iVar.getActivity();
                                if (activity != null) {
                                    Context applicationContext = activity.getApplicationContext();
                                    kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                                    String string = iVar.getString(R.string.dialog_changename_dev_tip);
                                    kotlin.jvm.internal.h.f(string, "getString(...)");
                                    com.ugreen.common.utils.s.a(applicationContext, string);
                                }
                                break;
                            } else {
                                iVar.dismiss();
                                EditText editText4 = iVar.f28614b;
                                if (!String.valueOf(editText4 != null ? editText4.getText() : null).equals(iVar.f28617f)) {
                                    EditText editText5 = iVar.f28614b;
                                    String string2 = kotlin.text.q.l1(String.valueOf(editText5 != null ? editText5.getText() : null)).toString();
                                    AbstractC0924k0 parentFragmentManager = iVar.getParentFragmentManager();
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("name", string2);
                                    parentFragmentManager.f0("change_name_result", bundle2);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        TextView textView2 = this.f28616e;
        if (textView2 != null) {
            final int i10 = 1;
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.h

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f28613b;

                {
                    this.f28613b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Editable text;
                    switch (i10) {
                        case 0:
                            this.f28613b.dismiss();
                            break;
                        default:
                            i iVar = this.f28613b;
                            EditText editText3 = iVar.f28614b;
                            if (((editText3 == null || (text = editText3.getText()) == null) ? 0 : text.length()) < iVar.f28620i) {
                                M activity = iVar.getActivity();
                                if (activity != null) {
                                    Context applicationContext = activity.getApplicationContext();
                                    kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
                                    String string = iVar.getString(R.string.dialog_changename_dev_tip);
                                    kotlin.jvm.internal.h.f(string, "getString(...)");
                                    com.ugreen.common.utils.s.a(applicationContext, string);
                                }
                                break;
                            } else {
                                iVar.dismiss();
                                EditText editText4 = iVar.f28614b;
                                if (!String.valueOf(editText4 != null ? editText4.getText() : null).equals(iVar.f28617f)) {
                                    EditText editText5 = iVar.f28614b;
                                    String string2 = kotlin.text.q.l1(String.valueOf(editText5 != null ? editText5.getText() : null)).toString();
                                    AbstractC0924k0 parentFragmentManager = iVar.getParentFragmentManager();
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("name", string2);
                                    parentFragmentManager.f0("change_name_result", bundle2);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
        EditText editText3 = this.f28614b;
        if (editText3 != null) {
            editText3.addTextChangedListener(new R0(this, 1));
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            textView3.setText(this.f28618g);
        }
        EditText editText4 = this.f28614b;
        if (editText4 != null) {
            editText4.setHint(getString(R.string.enter_name));
        }
        if (bundle == null && (str = this.f28617f) != null && (editText = this.f28614b) != null) {
            editText.setText(str);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            kotlin.jvm.internal.h.d(window);
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
            int i3 = (int) ((310.0f * contextRequireContext.getResources().getDisplayMetrics().density) + 0.5f);
            Context contextRequireContext2 = requireContext();
            kotlin.jvm.internal.h.f(contextRequireContext2, "requireContext(...)");
            window.setLayout(i3, (int) ((180.0f * contextRequireContext2.getResources().getDisplayMetrics().density) + 0.5f));
            Window window2 = dialog.getWindow();
            kotlin.jvm.internal.h.d(window2);
            window2.setBackgroundDrawable(requireContext().getDrawable(R.drawable.bg_dialog_round));
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
        }
    }
}
