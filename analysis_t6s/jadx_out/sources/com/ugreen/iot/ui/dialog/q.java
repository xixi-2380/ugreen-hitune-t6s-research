package com.ugreen.iot.ui.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.ugreen.iot.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/dialog/q;", "Lcom/ugreen/iot/ui/dialog/d;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q extends AbstractC1578d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.ugreen.iot.ui.fragment.home.h f28638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.ugreen.iot.ui.fragment.home.h f28639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.ugreen.iot.ui.fragment.home.h f28640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f28641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28642h;

    public q() {
        super(R.layout.dialog_bottom_dealdev);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f28641g = arguments.getString("name");
            this.f28642h = arguments.getInt("state", 0);
        }
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        View viewFindViewById;
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        if (this.f28642h != 1 && (viewFindViewById = view.findViewById(R.id.llBreak)) != null) {
            viewFindViewById.setVisibility(8);
        }
        ((TextView) view.findViewById(R.id.tvName)).setText(this.f28641g);
        View viewFindViewById2 = view.findViewById(R.id.llRename);
        if (viewFindViewById2 != null) {
            final int i3 = 0;
            viewFindViewById2.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.p

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ q f28637b;

                {
                    this.f28637b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i3) {
                        case 0:
                            q qVar = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar = qVar.f28638d;
                            if (hVar != null) {
                                hVar.invoke();
                            }
                            qVar.dismiss();
                            break;
                        case 1:
                            q qVar2 = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar2 = qVar2.f28639e;
                            if (hVar2 != null) {
                                hVar2.invoke();
                            }
                            qVar2.dismiss();
                            break;
                        case 2:
                            q qVar3 = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar3 = qVar3.f28640f;
                            if (hVar3 != null) {
                                hVar3.invoke();
                            }
                            qVar3.dismiss();
                            break;
                        default:
                            this.f28637b.dismiss();
                            break;
                    }
                }
            });
        }
        View viewFindViewById3 = view.findViewById(R.id.llBreak);
        if (viewFindViewById3 != null) {
            final int i10 = 1;
            viewFindViewById3.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.p

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ q f28637b;

                {
                    this.f28637b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i10) {
                        case 0:
                            q qVar = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar = qVar.f28638d;
                            if (hVar != null) {
                                hVar.invoke();
                            }
                            qVar.dismiss();
                            break;
                        case 1:
                            q qVar2 = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar2 = qVar2.f28639e;
                            if (hVar2 != null) {
                                hVar2.invoke();
                            }
                            qVar2.dismiss();
                            break;
                        case 2:
                            q qVar3 = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar3 = qVar3.f28640f;
                            if (hVar3 != null) {
                                hVar3.invoke();
                            }
                            qVar3.dismiss();
                            break;
                        default:
                            this.f28637b.dismiss();
                            break;
                    }
                }
            });
        }
        View viewFindViewById4 = view.findViewById(R.id.llDelete);
        if (viewFindViewById4 != null) {
            final int i11 = 2;
            viewFindViewById4.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.p

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ q f28637b;

                {
                    this.f28637b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i11) {
                        case 0:
                            q qVar = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar = qVar.f28638d;
                            if (hVar != null) {
                                hVar.invoke();
                            }
                            qVar.dismiss();
                            break;
                        case 1:
                            q qVar2 = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar2 = qVar2.f28639e;
                            if (hVar2 != null) {
                                hVar2.invoke();
                            }
                            qVar2.dismiss();
                            break;
                        case 2:
                            q qVar3 = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar3 = qVar3.f28640f;
                            if (hVar3 != null) {
                                hVar3.invoke();
                            }
                            qVar3.dismiss();
                            break;
                        default:
                            this.f28637b.dismiss();
                            break;
                    }
                }
            });
        }
        View viewFindViewById5 = view.findViewById(R.id.ivClose);
        if (viewFindViewById5 != null) {
            final int i12 = 3;
            viewFindViewById5.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.p

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ q f28637b;

                {
                    this.f28637b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    switch (i12) {
                        case 0:
                            q qVar = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar = qVar.f28638d;
                            if (hVar != null) {
                                hVar.invoke();
                            }
                            qVar.dismiss();
                            break;
                        case 1:
                            q qVar2 = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar2 = qVar2.f28639e;
                            if (hVar2 != null) {
                                hVar2.invoke();
                            }
                            qVar2.dismiss();
                            break;
                        case 2:
                            q qVar3 = this.f28637b;
                            com.ugreen.iot.ui.fragment.home.h hVar3 = qVar3.f28640f;
                            if (hVar3 != null) {
                                hVar3.invoke();
                            }
                            qVar3.dismiss();
                            break;
                        default:
                            this.f28637b.dismiss();
                            break;
                    }
                }
            });
        }
    }
}
