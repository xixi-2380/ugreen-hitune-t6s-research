package com.ugreen.iot.ui.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.user.Z;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/dialog/C;", "Lcom/ugreen/iot/ui/dialog/d;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C extends AbstractC1578d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Z f28569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f28570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f28571f;

    public C() {
        super(R.layout.dialog_tip_titil);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f28570e = arguments.getString("title");
            this.f28571f = arguments.getString("tip");
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(R.id.title);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_tip);
        textView.setText(this.f28570e);
        textView2.setText(this.f28571f);
        View viewFindViewById = view.findViewById(R.id.tv_cancel);
        if (viewFindViewById != null) {
            final int i3 = 0;
            viewFindViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.B

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C f28568b;

                {
                    this.f28568b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i3) {
                        case 0:
                            this.f28568b.dismiss();
                            break;
                        default:
                            C c = this.f28568b;
                            Z z10 = c.f28569d;
                            if (z10 != null) {
                                z10.invoke();
                            }
                            c.dismiss();
                            break;
                    }
                }
            });
        }
        View viewFindViewById2 = view.findViewById(R.id.tv_sure);
        if (viewFindViewById2 != null) {
            final int i10 = 1;
            viewFindViewById2.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.B

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C f28568b;

                {
                    this.f28568b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i10) {
                        case 0:
                            this.f28568b.dismiss();
                            break;
                        default:
                            C c = this.f28568b;
                            Z z10 = c.f28569d;
                            if (z10 != null) {
                                z10.invoke();
                            }
                            c.dismiss();
                            break;
                    }
                }
            });
        }
    }
}
