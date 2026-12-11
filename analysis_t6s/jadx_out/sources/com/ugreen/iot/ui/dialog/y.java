package com.ugreen.iot.ui.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.user.l0;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/dialog/y;", "Lcom/ugreen/iot/ui/dialog/d;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y extends AbstractC1578d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p051dc.a f28664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p051dc.a f28665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l0 f28666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f28667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f28668h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f28669i;

    public y() {
        super(R.layout.dialog_bottom_picture);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f28667g = arguments.getString("title");
            this.f28668h = arguments.getString("one_name");
            this.f28669i = arguments.getString("two_name");
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.h.g(dialog, "dialog");
        super.onDismiss(dialog);
        l0 l0Var = this.f28666f;
        if (l0Var != null) {
            l0Var.invoke();
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        ((TextView) view.findViewById(R.id.tvTitle)).setText(this.f28667g);
        ((TextView) view.findViewById(R.id.tv_one_name)).setText(this.f28668h);
        final int i3 = 0;
        ((LinearLayout) view.findViewById(R.id.ll_one_name)).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.x

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ y f28663b;

            {
                this.f28663b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i3) {
                    case 0:
                        y yVar = this.f28663b;
                        p051dc.a aVar = yVar.f28664d;
                        if (aVar != null) {
                            aVar.invoke();
                        }
                        yVar.dismiss();
                        break;
                    case 1:
                        y yVar2 = this.f28663b;
                        p051dc.a aVar2 = yVar2.f28665e;
                        if (aVar2 != null) {
                            aVar2.invoke();
                        }
                        yVar2.dismiss();
                        break;
                    default:
                        this.f28663b.dismiss();
                        break;
                }
            }
        });
        ((TextView) view.findViewById(R.id.tv_two_name)).setText(this.f28669i);
        final int i10 = 1;
        ((LinearLayout) view.findViewById(R.id.ll_two_name)).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.x

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ y f28663b;

            {
                this.f28663b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i10) {
                    case 0:
                        y yVar = this.f28663b;
                        p051dc.a aVar = yVar.f28664d;
                        if (aVar != null) {
                            aVar.invoke();
                        }
                        yVar.dismiss();
                        break;
                    case 1:
                        y yVar2 = this.f28663b;
                        p051dc.a aVar2 = yVar2.f28665e;
                        if (aVar2 != null) {
                            aVar2.invoke();
                        }
                        yVar2.dismiss();
                        break;
                    default:
                        this.f28663b.dismiss();
                        break;
                }
            }
        });
        final int i11 = 2;
        view.findViewById(R.id.ivClose).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.x

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ y f28663b;

            {
                this.f28663b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i11) {
                    case 0:
                        y yVar = this.f28663b;
                        p051dc.a aVar = yVar.f28664d;
                        if (aVar != null) {
                            aVar.invoke();
                        }
                        yVar.dismiss();
                        break;
                    case 1:
                        y yVar2 = this.f28663b;
                        p051dc.a aVar2 = yVar2.f28665e;
                        if (aVar2 != null) {
                            aVar2.invoke();
                        }
                        yVar2.dismiss();
                        break;
                    default:
                        this.f28663b.dismiss();
                        break;
                }
            }
        });
    }
}
