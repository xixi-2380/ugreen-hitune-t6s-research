package com.ugreen.iot.ui.dev;

import F9.C0214q;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.p011lifecycle.n0;
import com.ugreen.commonui.view.ShapeTextView;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.x0;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/dev/ScanPairingModeActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScanPairingModeActivity extends com.ugreen.iot.base.f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f28527m = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final I2.b f28528i;
    public C0214q j;
    public View k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f28529l = kotlin.d.b(new C1566e(this, 2));

    public ScanPairingModeActivity() {
        final p051dc.a aVar = null;
        this.f28528i = new I2.b(kotlin.jvm.internal.k.f33897a.b(x0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ScanPairingModeActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, new E9.a(28), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ScanPairingModeActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar2 = aVar;
                return (aVar2 == null || (cVar = (C0.c) aVar2.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
    }

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_pairing_mode, (ViewGroup) null, false);
        int i3 = R.id.ivGuide;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.ivGuide, viewInflate);
        if (imageView != null) {
            i3 = R.id.llContent;
            if (((LinearLayout) p095h3.d.t(R.id.llContent, viewInflate)) != null) {
                i3 = R.id.nestedScrollView;
                if (((NestedScrollView) p095h3.d.t(R.id.nestedScrollView, viewInflate)) != null) {
                    i3 = R.id.topBar;
                    View viewT = p095h3.d.t(R.id.topBar, viewInflate);
                    if (viewT != null) {
                        Eb.b bVarE = Eb.b.e(viewT);
                        i3 = R.id.tvDesc;
                        TextView textView = (TextView) p095h3.d.t(R.id.tvDesc, viewInflate);
                        if (textView != null) {
                            i3 = R.id.tvNext;
                            ShapeTextView shapeTextView = (ShapeTextView) p095h3.d.t(R.id.tvNext, viewInflate);
                            if (shapeTextView != null) {
                                i3 = R.id.tvTopTitle;
                                TextView textView2 = (TextView) p095h3.d.t(R.id.tvTopTitle, viewInflate);
                                if (textView2 != null) {
                                    i3 = R.id.vsError;
                                    ViewStub viewStub = (ViewStub) p095h3.d.t(R.id.vsError, viewInflate);
                                    if (viewStub != null) {
                                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                        this.j = new C0214q(constraintLayout, imageView, bVarE, textView, shapeTextView, textView2, viewStub);
                                        kotlin.jvm.internal.h.f(constraintLayout, "getRoot(...)");
                                        com.ugreen.common.utils.g.a(constraintLayout, 6);
                                        C0214q c0214q = this.j;
                                        if (c0214q == null) {
                                            kotlin.jvm.internal.h.n("binding");
                                            throw null;
                                        }
                                        setContentView(c0214q.c);
                                        C0214q c0214q2 = this.j;
                                        if (c0214q2 == null) {
                                            kotlin.jvm.internal.h.n("binding");
                                            throw null;
                                        }
                                        ((ConstraintLayout) ((Eb.b) c0214q2.f2005f).f1358b).setBackgroundColor(getColor(R.color.bg_surface));
                                        C0214q c0214q3 = this.j;
                                        if (c0214q3 == null) {
                                            kotlin.jvm.internal.h.n("binding");
                                            throw null;
                                        }
                                        final int i10 = 0;
                                        ((ImageView) ((Eb.b) c0214q3.f2005f).c).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dev.L

                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                            public final /* synthetic */ ScanPairingModeActivity f28485b;

                                            {
                                                this.f28485b = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                int i11 = i10;
                                                ScanPairingModeActivity scanPairingModeActivity = this.f28485b;
                                                switch (i11) {
                                                    case 0:
                                                        int i12 = ScanPairingModeActivity.f28527m;
                                                        scanPairingModeActivity.finish();
                                                        break;
                                                    case 1:
                                                        int i13 = ScanPairingModeActivity.f28527m;
                                                        scanPairingModeActivity.startActivity(new Intent(scanPairingModeActivity, (Class<?>) ConnectHelpActivity.class));
                                                        break;
                                                    default:
                                                        int i14 = ScanPairingModeActivity.f28527m;
                                                        p022b9.g gVar = (p022b9.g) scanPairingModeActivity.f28529l.getValue();
                                                        if (gVar != null) {
                                                            Intent intentPutExtra = new Intent(scanPairingModeActivity, (Class<?>) ManualScanDeviceOldActivity.class).putExtra("product", gVar);
                                                            kotlin.jvm.internal.h.f(intentPutExtra, "putExtra(...)");
                                                            scanPairingModeActivity.startActivity(intentPutExtra);
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        C0214q c0214q4 = this.j;
                                        if (c0214q4 == null) {
                                            kotlin.jvm.internal.h.n("binding");
                                            throw null;
                                        }
                                        ((ImageView) ((Eb.b) c0214q4.f2005f).f1359d).setImageResource(R.drawable.ic_feedback);
                                        C0214q c0214q5 = this.j;
                                        if (c0214q5 == null) {
                                            kotlin.jvm.internal.h.n("binding");
                                            throw null;
                                        }
                                        ((ImageView) ((Eb.b) c0214q5.f2005f).f1359d).setVisibility(0);
                                        C0214q c0214q6 = this.j;
                                        if (c0214q6 == null) {
                                            kotlin.jvm.internal.h.n("binding");
                                            throw null;
                                        }
                                        final int i11 = 1;
                                        ((ImageView) ((Eb.b) c0214q6.f2005f).f1359d).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dev.L

                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                            public final /* synthetic */ ScanPairingModeActivity f28485b;

                                            {
                                                this.f28485b = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                int i12 = i11;
                                                ScanPairingModeActivity scanPairingModeActivity = this.f28485b;
                                                switch (i12) {
                                                    case 0:
                                                        int i13 = ScanPairingModeActivity.f28527m;
                                                        scanPairingModeActivity.finish();
                                                        break;
                                                    case 1:
                                                        int i14 = ScanPairingModeActivity.f28527m;
                                                        scanPairingModeActivity.startActivity(new Intent(scanPairingModeActivity, (Class<?>) ConnectHelpActivity.class));
                                                        break;
                                                    default:
                                                        int i15 = ScanPairingModeActivity.f28527m;
                                                        p022b9.g gVar = (p022b9.g) scanPairingModeActivity.f28529l.getValue();
                                                        if (gVar != null) {
                                                            Intent intentPutExtra = new Intent(scanPairingModeActivity, (Class<?>) ManualScanDeviceOldActivity.class).putExtra("product", gVar);
                                                            kotlin.jvm.internal.h.f(intentPutExtra, "putExtra(...)");
                                                            scanPairingModeActivity.startActivity(intentPutExtra);
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        C0214q c0214q7 = this.j;
                                        if (c0214q7 == null) {
                                            kotlin.jvm.internal.h.n("binding");
                                            throw null;
                                        }
                                        final int i12 = 2;
                                        ((ShapeTextView) c0214q7.f2006g).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dev.L

                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                            public final /* synthetic */ ScanPairingModeActivity f28485b;

                                            {
                                                this.f28485b = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                int i13 = i12;
                                                ScanPairingModeActivity scanPairingModeActivity = this.f28485b;
                                                switch (i13) {
                                                    case 0:
                                                        int i14 = ScanPairingModeActivity.f28527m;
                                                        scanPairingModeActivity.finish();
                                                        break;
                                                    case 1:
                                                        int i15 = ScanPairingModeActivity.f28527m;
                                                        scanPairingModeActivity.startActivity(new Intent(scanPairingModeActivity, (Class<?>) ConnectHelpActivity.class));
                                                        break;
                                                    default:
                                                        int i16 = ScanPairingModeActivity.f28527m;
                                                        p022b9.g gVar = (p022b9.g) scanPairingModeActivity.f28529l.getValue();
                                                        if (gVar != null) {
                                                            Intent intentPutExtra = new Intent(scanPairingModeActivity, (Class<?>) ManualScanDeviceOldActivity.class).putExtra("product", gVar);
                                                            kotlin.jvm.internal.h.f(intentPutExtra, "putExtra(...)");
                                                            scanPairingModeActivity.startActivity(intentPutExtra);
                                                        }
                                                        break;
                                                }
                                            }
                                        });
                                        w();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    public final void w() {
        if (!com.ugreen.common.utils.g.h(this)) {
            x();
            return;
        }
        p022b9.g gVar = (p022b9.g) this.f28529l.getValue();
        if (gVar != null) {
            ((x0) this.f28528i.getValue()).j(true, gVar, new C1565d(this, 2));
        }
    }

    public final void x() {
        View viewFindViewById;
        C0214q c0214q = this.j;
        if (c0214q == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        c0214q.f2003d.setVisibility(8);
        C0214q c0214q2 = this.j;
        if (c0214q2 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        c0214q2.f2002b.setVisibility(8);
        C0214q c0214q3 = this.j;
        if (c0214q3 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((ImageView) c0214q3.f2004e).setVisibility(8);
        C0214q c0214q4 = this.j;
        if (c0214q4 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((ShapeTextView) c0214q4.f2006g).setVisibility(8);
        if (this.k == null) {
            C0214q c0214q5 = this.j;
            if (c0214q5 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            View viewInflate = ((ViewStub) c0214q5.f2007h).inflate();
            this.k = viewInflate;
            if (viewInflate != null && (viewFindViewById = viewInflate.findViewById(R.id.tvReset)) != null) {
                F0.a.n(viewFindViewById, new C1562a(this, 1));
            }
        }
        View view = this.k;
        if (view != null) {
            view.setVisibility(0);
        }
    }
}
