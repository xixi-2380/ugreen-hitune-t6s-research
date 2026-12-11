package com.ugreen.iot.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w;
import com.facebook.hermes.intl.Constants;
import com.ugreen.iot.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/dialog/F;", "Landroidx/fragment/app/w;", "<init>", "()V", "com/ugreen/iot/ui/dialog/E", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class F extends DialogInterfaceOnCancelListenerC0938w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TextView f28574b;
    public TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f28575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f28576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f28577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f28578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f28579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f28580i;
    public E j;

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f28578g = arguments.getString("title");
            this.f28577f = arguments.getString("tip");
            this.f28579h = arguments.getString(Constants.SENSITIVITY_ACCENT);
            this.f28580i = arguments.getString("hint");
        }
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        kotlin.jvm.internal.h.g(inflater, "inflater");
        Dialog dialog = getDialog();
        kotlin.jvm.internal.h.d(dialog);
        dialog.requestWindowFeature(1);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.dialog_tip_titil, (ViewGroup) null, false);
        this.c = (TextView) viewInflate.findViewById(R.id.title);
        this.f28574b = (TextView) viewInflate.findViewById(R.id.tv_tip);
        this.f28575d = (TextView) viewInflate.findViewById(R.id.tv_cancel);
        this.f28576e = (TextView) viewInflate.findViewById(R.id.tv_sure);
        String str = this.f28578g;
        if ((str == null || str.length() == 0) && (textView = this.c) != null) {
            textView.setVisibility(8);
        }
        TextView textView4 = this.f28576e;
        if (textView4 != null) {
            final int i3 = 0;
            textView4.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.D

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ F f28573b;

                {
                    this.f28573b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i3) {
                        case 0:
                            F f10 = this.f28573b;
                            E e10 = f10.j;
                            if (e10 == null) {
                                f10.dismiss();
                            } else {
                                e10.f();
                            }
                            break;
                        default:
                            this.f28573b.dismiss();
                            break;
                    }
                }
            });
        }
        TextView textView5 = this.f28575d;
        if (textView5 != null) {
            final int i10 = 1;
            textView5.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.D

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ F f28573b;

                {
                    this.f28573b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i10) {
                        case 0:
                            F f10 = this.f28573b;
                            E e10 = f10.j;
                            if (e10 == null) {
                                f10.dismiss();
                            } else {
                                e10.f();
                            }
                            break;
                        default:
                            this.f28573b.dismiss();
                            break;
                    }
                }
            });
        }
        TextView textView6 = this.c;
        if (textView6 != null) {
            textView6.setText(this.f28578g);
        }
        TextView textView7 = this.f28574b;
        if (textView7 != null) {
            textView7.setText(this.f28577f);
        }
        String str2 = this.f28579h;
        if (str2 != null && str2.length() != 0 && (textView3 = this.f28576e) != null) {
            textView3.setText(this.f28579h);
        }
        String str3 = this.f28580i;
        if (str3 != null && str3.length() != 0 && (textView2 = this.f28575d) != null) {
            textView2.setText(this.f28580i);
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
            window.setLayout((int) ((310.0f * contextRequireContext.getResources().getDisplayMetrics().density) + 0.5f), -2);
            Window window2 = dialog.getWindow();
            kotlin.jvm.internal.h.d(window2);
            window2.setBackgroundDrawable(requireContext().getDrawable(R.drawable.bg_dialog_round));
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
        }
    }
}
