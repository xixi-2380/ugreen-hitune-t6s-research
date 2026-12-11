package com.ugreen.iot.ui.dev;

import F9.C0211n;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.P;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.swmansion.rnscreens.Y;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.commonui.view.ShapeTextView;
import com.ugreen.data.ProductsBean;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.N;
import com.ugreen.iot.data.ManualScanStatus;
import com.ugreen.iot.viewModel.C1623i0;
import com.ugreen.iot.viewModel.x0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/dev/ManualScanDeviceActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "com/ugreen/iot/ui/dev/f", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ManualScanDeviceActivity extends com.ugreen.iot.base.f {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f28486q = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C0211n f28487i;
    public final I2.b j;
    public final I2.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f28488l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f28489m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final N f28490n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String[] f28491o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String[] f28492p;

    public ManualScanDeviceActivity() {
        E9.a aVar = new E9.a(23);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar2 = null;
        this.j = new I2.b(lVar.b(x0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ManualScanDeviceActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, aVar, new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ManualScanDeviceActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.k = new I2.b(lVar.b(C1623i0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ManualScanDeviceActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ManualScanDeviceActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.dev.ManualScanDeviceActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        int i3 = 0;
        this.f28488l = kotlin.d.b(new C1566e(this, i3));
        this.f28489m = new ArrayList();
        this.f28490n = new N(this, i3);
        this.f28491o = new String[0];
        this.f28492p = new String[0];
    }

    public final void A(boolean z10) {
        p001a0.i iVar;
        p001a0.n nVar = new p001a0.n();
        C0211n c0211n = this.f28487i;
        if (c0211n == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        nVar.b(c0211n.f1962a);
        if (z10) {
            C0211n c0211n2 = this.f28487i;
            if (c0211n2 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n2.f1970l.setText(getString(R.string.scan_manual_not_found_device_title_default));
            C0211n c0211n3 = this.f28487i;
            if (c0211n3 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n3.k.setText(getString(R.string.scan_manual_not_found_device_desc_default));
            C0211n c0211n4 = this.f28487i;
            if (c0211n4 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.f(c0211n4.f1970l.getId()).f6999d.f7030b = -2;
            C0211n c0211n5 = this.f28487i;
            if (c0211n5 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.c(c0211n5.f1970l.getId(), 6, 6);
            C0211n c0211n6 = this.f28487i;
            if (c0211n6 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.c(c0211n6.f1970l.getId(), 7, 7);
            C0211n c0211n7 = this.f28487i;
            if (c0211n7 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n7.f1970l.setTextAlignment(4);
            C0211n c0211n8 = this.f28487i;
            if (c0211n8 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n8.f1970l.setGravity(17);
            C0211n c0211n9 = this.f28487i;
            if (c0211n9 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.f(c0211n9.k.getId()).f6999d.f7030b = 0;
            C0211n c0211n10 = this.f28487i;
            if (c0211n10 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.c(c0211n10.k.getId(), 6, 6);
            C0211n c0211n11 = this.f28487i;
            if (c0211n11 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.c(c0211n11.k.getId(), 7, 7);
            C0211n c0211n12 = this.f28487i;
            if (c0211n12 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n12.k.setTextAlignment(4);
            C0211n c0211n13 = this.f28487i;
            if (c0211n13 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n13.k.setGravity(1);
        } else {
            C0211n c0211n14 = this.f28487i;
            if (c0211n14 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.f(c0211n14.f1970l.getId()).f6999d.f7030b = -2;
            C0211n c0211n15 = this.f28487i;
            if (c0211n15 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.c(c0211n15.f1970l.getId(), 6, 6);
            C0211n c0211n16 = this.f28487i;
            if (c0211n16 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            int id2 = c0211n16.f1970l.getId();
            Integer numValueOf = Integer.valueOf(id2);
            HashMap map = nVar.c;
            if (map.containsKey(numValueOf) && (iVar = (p001a0.i) map.get(Integer.valueOf(id2))) != null) {
                p001a0.j jVar = iVar.f6999d;
                jVar.f7059u = -1;
                jVar.f7060v = -1;
                jVar.f7012J = 0;
                jVar.f7019Q = Integer.MIN_VALUE;
            }
            C0211n c0211n17 = this.f28487i;
            if (c0211n17 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n17.f1970l.setTextAlignment(5);
            C0211n c0211n18 = this.f28487i;
            if (c0211n18 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n18.f1970l.setGravity(8388611);
            C0211n c0211n19 = this.f28487i;
            if (c0211n19 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.f(c0211n19.k.getId()).f6999d.f7030b = 0;
            C0211n c0211n20 = this.f28487i;
            if (c0211n20 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.c(c0211n20.k.getId(), 6, 6);
            C0211n c0211n21 = this.f28487i;
            if (c0211n21 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            nVar.c(c0211n21.k.getId(), 7, 7);
            C0211n c0211n22 = this.f28487i;
            if (c0211n22 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n22.k.setTextAlignment(5);
            C0211n c0211n23 = this.f28487i;
            if (c0211n23 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n23.k.setGravity(8388611);
        }
        C0211n c0211n24 = this.f28487i;
        if (c0211n24 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ConstraintLayout constraintLayout = c0211n24.f1962a;
        nVar.a(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        String image;
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
        final int i3 = 0;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_manual_scan_device, (ViewGroup) null, false);
        int i10 = R.id.groupFoundDevice;
        Group group = (Group) p095h3.d.t(R.id.groupFoundDevice, viewInflate);
        if (group != null) {
            i10 = R.id.groupNotFoundDevice;
            Group group2 = (Group) p095h3.d.t(R.id.groupNotFoundDevice, viewInflate);
            if (group2 != null) {
                i10 = R.id.groupScanning;
                Group group3 = (Group) p095h3.d.t(R.id.groupScanning, viewInflate);
                if (group3 != null) {
                    i10 = R.id.ivDevice;
                    ImageView imageView = (ImageView) p095h3.d.t(R.id.ivDevice, viewInflate);
                    if (imageView != null) {
                        i10 = R.id.ivNotFoundDevice;
                        ImageView imageView2 = (ImageView) p095h3.d.t(R.id.ivNotFoundDevice, viewInflate);
                        if (imageView2 != null) {
                            i10 = R.id.ivScanningBg;
                            if (((ImageView) p095h3.d.t(R.id.ivScanningBg, viewInflate)) != null) {
                                i10 = R.id.rvManualDevice;
                                RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvManualDevice, viewInflate);
                                if (recyclerView != null) {
                                    i10 = R.id.topBar;
                                    View viewT = p095h3.d.t(R.id.topBar, viewInflate);
                                    if (viewT != null) {
                                        Eb.b bVarE = Eb.b.e(viewT);
                                        i10 = R.id.tvAddDevice;
                                        TextView textView = (TextView) p095h3.d.t(R.id.tvAddDevice, viewInflate);
                                        if (textView != null) {
                                            i10 = R.id.tvFeedback;
                                            ShapeTextView shapeTextView = (ShapeTextView) p095h3.d.t(R.id.tvFeedback, viewInflate);
                                            if (shapeTextView != null) {
                                                i10 = R.id.tvNotFoundDeviceDesc;
                                                TextView textView2 = (TextView) p095h3.d.t(R.id.tvNotFoundDeviceDesc, viewInflate);
                                                if (textView2 != null) {
                                                    i10 = R.id.tvNotFoundDeviceTitle;
                                                    TextView textView3 = (TextView) p095h3.d.t(R.id.tvNotFoundDeviceTitle, viewInflate);
                                                    if (textView3 != null) {
                                                        i10 = R.id.tvResearch;
                                                        ShapeTextView shapeTextView2 = (ShapeTextView) p095h3.d.t(R.id.tvResearch, viewInflate);
                                                        if (shapeTextView2 != null) {
                                                            i10 = R.id.tvScanningDevice;
                                                            TextView textView4 = (TextView) p095h3.d.t(R.id.tvScanningDevice, viewInflate);
                                                            if (textView4 != null) {
                                                                i10 = R.id.tvScanningDeviceDesc;
                                                                TextView textView5 = (TextView) p095h3.d.t(R.id.tvScanningDeviceDesc, viewInflate);
                                                                if (textView5 != null) {
                                                                    i10 = R.id.tvTopResearch;
                                                                    TextView textView6 = (TextView) p095h3.d.t(R.id.tvTopResearch, viewInflate);
                                                                    if (textView6 != null) {
                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                                                        this.f28487i = new C0211n(constraintLayout, group, group2, group3, imageView, imageView2, recyclerView, bVarE, textView, shapeTextView, textView2, textView3, shapeTextView2, textView4, textView5, textView6);
                                                                        kotlin.jvm.internal.h.f(constraintLayout, "getRoot(...)");
                                                                        com.ugreen.common.utils.g.a(constraintLayout, 6);
                                                                        C0211n c0211n = this.f28487i;
                                                                        if (c0211n == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        setContentView(c0211n.f1962a);
                                                                        C0211n c0211n2 = this.f28487i;
                                                                        if (c0211n2 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        ((ConstraintLayout) c0211n2.f1968h.f1358b).setBackgroundColor(getColor(R.color.bg_surface));
                                                                        C0211n c0211n3 = this.f28487i;
                                                                        if (c0211n3 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        ((ImageView) c0211n3.f1968h.c).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dev.b

                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                            public final /* synthetic */ ManualScanDeviceActivity f28533b;

                                                                            {
                                                                                this.f28533b = this;
                                                                            }

                                                                            @Override // android.view.View.OnClickListener
                                                                            public final void onClick(View view) {
                                                                                int i11 = i3;
                                                                                ManualScanDeviceActivity manualScanDeviceActivity = this.f28533b;
                                                                                switch (i11) {
                                                                                    case 0:
                                                                                        int i12 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.x().l();
                                                                                        manualScanDeviceActivity.finish();
                                                                                        break;
                                                                                    case 1:
                                                                                        int i13 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.startActivity(new Intent(manualScanDeviceActivity, (Class<?>) ConnectHelpActivity.class));
                                                                                        break;
                                                                                    case 2:
                                                                                        int i14 = ManualScanDeviceActivity.f28486q;
                                                                                        Boolean bool = (Boolean) manualScanDeviceActivity.w().f29239b.b("key_ble_enable");
                                                                                        if (!(bool != null ? bool.booleanValue() : true)) {
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        } else {
                                                                                            manualScanDeviceActivity.y();
                                                                                        }
                                                                                        break;
                                                                                    default:
                                                                                        int i15 = ManualScanDeviceActivity.f28486q;
                                                                                        Boolean bool2 = (Boolean) manualScanDeviceActivity.w().f29239b.b("key_ble_enable");
                                                                                        if (!(bool2 != null ? bool2.booleanValue() : true)) {
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        } else {
                                                                                            manualScanDeviceActivity.y();
                                                                                        }
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        C0211n c0211n4 = this.f28487i;
                                                                        if (c0211n4 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        ((ImageView) c0211n4.f1968h.f1359d).setImageResource(R.drawable.ic_feedback);
                                                                        C0211n c0211n5 = this.f28487i;
                                                                        if (c0211n5 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        ((ImageView) c0211n5.f1968h.f1359d).setVisibility(0);
                                                                        C0211n c0211n6 = this.f28487i;
                                                                        if (c0211n6 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        final int i11 = 1;
                                                                        ((ImageView) c0211n6.f1968h.f1359d).setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dev.b

                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                            public final /* synthetic */ ManualScanDeviceActivity f28533b;

                                                                            {
                                                                                this.f28533b = this;
                                                                            }

                                                                            @Override // android.view.View.OnClickListener
                                                                            public final void onClick(View view) {
                                                                                int i12 = i11;
                                                                                ManualScanDeviceActivity manualScanDeviceActivity = this.f28533b;
                                                                                switch (i12) {
                                                                                    case 0:
                                                                                        int i13 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.x().l();
                                                                                        manualScanDeviceActivity.finish();
                                                                                        break;
                                                                                    case 1:
                                                                                        int i14 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.startActivity(new Intent(manualScanDeviceActivity, (Class<?>) ConnectHelpActivity.class));
                                                                                        break;
                                                                                    case 2:
                                                                                        int i15 = ManualScanDeviceActivity.f28486q;
                                                                                        Boolean bool = (Boolean) manualScanDeviceActivity.w().f29239b.b("key_ble_enable");
                                                                                        if (!(bool != null ? bool.booleanValue() : true)) {
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        } else {
                                                                                            manualScanDeviceActivity.y();
                                                                                        }
                                                                                        break;
                                                                                    default:
                                                                                        int i16 = ManualScanDeviceActivity.f28486q;
                                                                                        Boolean bool2 = (Boolean) manualScanDeviceActivity.w().f29239b.b("key_ble_enable");
                                                                                        if (!(bool2 != null ? bool2.booleanValue() : true)) {
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        } else {
                                                                                            manualScanDeviceActivity.y();
                                                                                        }
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        C0211n c0211n7 = this.f28487i;
                                                                        if (c0211n7 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        ImageView imageView3 = c0211n7.f1965e;
                                                                        Lazy lazy = this.f28488l;
                                                                        p022b9.g gVar = (p022b9.g) lazy.getValue();
                                                                        if (gVar == null || (image = gVar.getImage()) == null) {
                                                                            image = "";
                                                                        }
                                                                        coil.g gVarA = coil.a.a(imageView3.getContext());
                                                                        coil.request.h hVar = new coil.request.h(imageView3.getContext());
                                                                        hVar.c = image;
                                                                        hVar.b(imageView3);
                                                                        ((coil.i) gVarA).b(hVar.a());
                                                                        C0211n c0211n8 = this.f28487i;
                                                                        if (c0211n8 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        c0211n8.f1967g.setLayoutManager(new LinearLayoutManager(1, false));
                                                                        C0211n c0211n9 = this.f28487i;
                                                                        if (c0211n9 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        com.ugreen.common.utils.g.j(c0211n9.f1967g, k(12), 4);
                                                                        C0211n c0211n10 = this.f28487i;
                                                                        if (c0211n10 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        RecyclerView recyclerView2 = c0211n10.f1967g;
                                                                        N n6 = this.f28490n;
                                                                        recyclerView2.setAdapter(n6);
                                                                        final int i12 = 2;
                                                                        Y y6 = new Y(this, i12);
                                                                        n6.getClass();
                                                                        n6.c = y6;
                                                                        final int i13 = 3;
                                                                        n6.f28359d = new P(this, i13);
                                                                        C0211n c0211n11 = this.f28487i;
                                                                        if (c0211n11 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        c0211n11.f1974p.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dev.b

                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                            public final /* synthetic */ ManualScanDeviceActivity f28533b;

                                                                            {
                                                                                this.f28533b = this;
                                                                            }

                                                                            @Override // android.view.View.OnClickListener
                                                                            public final void onClick(View view) {
                                                                                int i14 = i12;
                                                                                ManualScanDeviceActivity manualScanDeviceActivity = this.f28533b;
                                                                                switch (i14) {
                                                                                    case 0:
                                                                                        int i15 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.x().l();
                                                                                        manualScanDeviceActivity.finish();
                                                                                        break;
                                                                                    case 1:
                                                                                        int i16 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.startActivity(new Intent(manualScanDeviceActivity, (Class<?>) ConnectHelpActivity.class));
                                                                                        break;
                                                                                    case 2:
                                                                                        int i17 = ManualScanDeviceActivity.f28486q;
                                                                                        Boolean bool = (Boolean) manualScanDeviceActivity.w().f29239b.b("key_ble_enable");
                                                                                        if (!(bool != null ? bool.booleanValue() : true)) {
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        } else {
                                                                                            manualScanDeviceActivity.y();
                                                                                        }
                                                                                        break;
                                                                                    default:
                                                                                        int i18 = ManualScanDeviceActivity.f28486q;
                                                                                        Boolean bool2 = (Boolean) manualScanDeviceActivity.w().f29239b.b("key_ble_enable");
                                                                                        if (!(bool2 != null ? bool2.booleanValue() : true)) {
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        } else {
                                                                                            manualScanDeviceActivity.y();
                                                                                        }
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        C0211n c0211n12 = this.f28487i;
                                                                        if (c0211n12 == null) {
                                                                            kotlin.jvm.internal.h.n("binding");
                                                                            throw null;
                                                                        }
                                                                        c0211n12.f1971m.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dev.b

                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                            public final /* synthetic */ ManualScanDeviceActivity f28533b;

                                                                            {
                                                                                this.f28533b = this;
                                                                            }

                                                                            @Override // android.view.View.OnClickListener
                                                                            public final void onClick(View view) {
                                                                                int i14 = i13;
                                                                                ManualScanDeviceActivity manualScanDeviceActivity = this.f28533b;
                                                                                switch (i14) {
                                                                                    case 0:
                                                                                        int i15 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.x().l();
                                                                                        manualScanDeviceActivity.finish();
                                                                                        break;
                                                                                    case 1:
                                                                                        int i16 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.startActivity(new Intent(manualScanDeviceActivity, (Class<?>) ConnectHelpActivity.class));
                                                                                        break;
                                                                                    case 2:
                                                                                        int i17 = ManualScanDeviceActivity.f28486q;
                                                                                        Boolean bool = (Boolean) manualScanDeviceActivity.w().f29239b.b("key_ble_enable");
                                                                                        if (!(bool != null ? bool.booleanValue() : true)) {
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        } else {
                                                                                            manualScanDeviceActivity.y();
                                                                                        }
                                                                                        break;
                                                                                    default:
                                                                                        int i18 = ManualScanDeviceActivity.f28486q;
                                                                                        Boolean bool2 = (Boolean) manualScanDeviceActivity.w().f29239b.b("key_ble_enable");
                                                                                        if (!(bool2 != null ? bool2.booleanValue() : true)) {
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        } else {
                                                                                            manualScanDeviceActivity.y();
                                                                                        }
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        A(true);
                                                                        p102ha.a.c(new Function1(this) { // from class: com.ugreen.iot.ui.dev.c

                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                            public final /* synthetic */ ManualScanDeviceActivity f28535b;

                                                                            {
                                                                                this.f28535b = this;
                                                                            }

                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj) {
                                                                                int i14 = i11;
                                                                                kotlin.m mVar = kotlin.m.f33901a;
                                                                                ManualScanDeviceActivity manualScanDeviceActivity = this.f28535b;
                                                                                switch (i14) {
                                                                                    case 0:
                                                                                        manualScanDeviceActivity.f28490n.d((ArrayList) obj);
                                                                                        break;
                                                                                    case 1:
                                                                                        Boolean bool = (Boolean) obj;
                                                                                        boolean zBooleanValue = bool.booleanValue();
                                                                                        int i15 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.w().f29239b.d(bool, "key_ble_enable");
                                                                                        if (!zBooleanValue) {
                                                                                            manualScanDeviceActivity.x().l();
                                                                                            manualScanDeviceActivity.w().i(false);
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        }
                                                                                        break;
                                                                                    case 2:
                                                                                        ManualScanStatus manualScanStatus = (ManualScanStatus) obj;
                                                                                        int i16 = ManualScanDeviceActivity.f28486q;
                                                                                        kotlin.jvm.internal.h.d(manualScanStatus);
                                                                                        manualScanDeviceActivity.z(manualScanStatus);
                                                                                        break;
                                                                                    default:
                                                                                        int i17 = ManualScanDeviceActivity.f28486q;
                                                                                        if (((Boolean) obj).booleanValue()) {
                                                                                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                                                            intent.setData(Uri.fromParts("package", manualScanDeviceActivity.getPackageName(), null));
                                                                                            manualScanDeviceActivity.startActivity(intent);
                                                                                        }
                                                                                        break;
                                                                                }
                                                                                return mVar;
                                                                            }
                                                                        });
                                                                        x().f29282f.e(this, new C1571j(new Function1(this) { // from class: com.ugreen.iot.ui.dev.c

                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                            public final /* synthetic */ ManualScanDeviceActivity f28535b;

                                                                            {
                                                                                this.f28535b = this;
                                                                            }

                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj) {
                                                                                int i14 = i12;
                                                                                kotlin.m mVar = kotlin.m.f33901a;
                                                                                ManualScanDeviceActivity manualScanDeviceActivity = this.f28535b;
                                                                                switch (i14) {
                                                                                    case 0:
                                                                                        manualScanDeviceActivity.f28490n.d((ArrayList) obj);
                                                                                        break;
                                                                                    case 1:
                                                                                        Boolean bool = (Boolean) obj;
                                                                                        boolean zBooleanValue = bool.booleanValue();
                                                                                        int i15 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.w().f29239b.d(bool, "key_ble_enable");
                                                                                        if (!zBooleanValue) {
                                                                                            manualScanDeviceActivity.x().l();
                                                                                            manualScanDeviceActivity.w().i(false);
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        }
                                                                                        break;
                                                                                    case 2:
                                                                                        ManualScanStatus manualScanStatus = (ManualScanStatus) obj;
                                                                                        int i16 = ManualScanDeviceActivity.f28486q;
                                                                                        kotlin.jvm.internal.h.d(manualScanStatus);
                                                                                        manualScanDeviceActivity.z(manualScanStatus);
                                                                                        break;
                                                                                    default:
                                                                                        int i17 = ManualScanDeviceActivity.f28486q;
                                                                                        if (((Boolean) obj).booleanValue()) {
                                                                                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                                                            intent.setData(Uri.fromParts("package", manualScanDeviceActivity.getPackageName(), null));
                                                                                            manualScanDeviceActivity.startActivity(intent);
                                                                                        }
                                                                                        break;
                                                                                }
                                                                                return mVar;
                                                                            }
                                                                        }, 0));
                                                                        x().f29283g.e(this, new C1571j(new Function1(this) { // from class: com.ugreen.iot.ui.dev.c

                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                            public final /* synthetic */ ManualScanDeviceActivity f28535b;

                                                                            {
                                                                                this.f28535b = this;
                                                                            }

                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj) {
                                                                                int i14 = i13;
                                                                                kotlin.m mVar = kotlin.m.f33901a;
                                                                                ManualScanDeviceActivity manualScanDeviceActivity = this.f28535b;
                                                                                switch (i14) {
                                                                                    case 0:
                                                                                        manualScanDeviceActivity.f28490n.d((ArrayList) obj);
                                                                                        break;
                                                                                    case 1:
                                                                                        Boolean bool = (Boolean) obj;
                                                                                        boolean zBooleanValue = bool.booleanValue();
                                                                                        int i15 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.w().f29239b.d(bool, "key_ble_enable");
                                                                                        if (!zBooleanValue) {
                                                                                            manualScanDeviceActivity.x().l();
                                                                                            manualScanDeviceActivity.w().i(false);
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        }
                                                                                        break;
                                                                                    case 2:
                                                                                        ManualScanStatus manualScanStatus = (ManualScanStatus) obj;
                                                                                        int i16 = ManualScanDeviceActivity.f28486q;
                                                                                        kotlin.jvm.internal.h.d(manualScanStatus);
                                                                                        manualScanDeviceActivity.z(manualScanStatus);
                                                                                        break;
                                                                                    default:
                                                                                        int i17 = ManualScanDeviceActivity.f28486q;
                                                                                        if (((Boolean) obj).booleanValue()) {
                                                                                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                                                            intent.setData(Uri.fromParts("package", manualScanDeviceActivity.getPackageName(), null));
                                                                                            manualScanDeviceActivity.startActivity(intent);
                                                                                        }
                                                                                        break;
                                                                                }
                                                                                return mVar;
                                                                            }
                                                                        }, 0));
                                                                        x().f29285i.e(this, new C1571j(new Function1(this) { // from class: com.ugreen.iot.ui.dev.c

                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                            public final /* synthetic */ ManualScanDeviceActivity f28535b;

                                                                            {
                                                                                this.f28535b = this;
                                                                            }

                                                                            @Override // kotlin.jvm.functions.Function1
                                                                            public final Object invoke(Object obj) {
                                                                                int i14 = i3;
                                                                                kotlin.m mVar = kotlin.m.f33901a;
                                                                                ManualScanDeviceActivity manualScanDeviceActivity = this.f28535b;
                                                                                switch (i14) {
                                                                                    case 0:
                                                                                        manualScanDeviceActivity.f28490n.d((ArrayList) obj);
                                                                                        break;
                                                                                    case 1:
                                                                                        Boolean bool = (Boolean) obj;
                                                                                        boolean zBooleanValue = bool.booleanValue();
                                                                                        int i15 = ManualScanDeviceActivity.f28486q;
                                                                                        manualScanDeviceActivity.w().f29239b.d(bool, "key_ble_enable");
                                                                                        if (!zBooleanValue) {
                                                                                            manualScanDeviceActivity.x().l();
                                                                                            manualScanDeviceActivity.w().i(false);
                                                                                            manualScanDeviceActivity.z(ManualScanStatus.BT_DISABLED);
                                                                                        }
                                                                                        break;
                                                                                    case 2:
                                                                                        ManualScanStatus manualScanStatus = (ManualScanStatus) obj;
                                                                                        int i16 = ManualScanDeviceActivity.f28486q;
                                                                                        kotlin.jvm.internal.h.d(manualScanStatus);
                                                                                        manualScanDeviceActivity.z(manualScanStatus);
                                                                                        break;
                                                                                    default:
                                                                                        int i17 = ManualScanDeviceActivity.f28486q;
                                                                                        if (((Boolean) obj).booleanValue()) {
                                                                                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                                                                                            intent.setData(Uri.fromParts("package", manualScanDeviceActivity.getPackageName(), null));
                                                                                            manualScanDeviceActivity.startActivity(intent);
                                                                                        }
                                                                                        break;
                                                                                }
                                                                                return mVar;
                                                                            }
                                                                        }, 0));
                                                                        p022b9.g gVar2 = (p022b9.g) lazy.getValue();
                                                                        if (gVar2 != null) {
                                                                            x().j(false, gVar2, new C1565d(this, i3));
                                                                        }
                                                                        String strL = l();
                                                                        if (strL != null && strL.length() != 0) {
                                                                            Object objFromJson = new Gson().fromJson(new JSONObject(strL).getJSONArray("localDevice").toString(), new C1569h().getType());
                                                                            kotlin.jvm.internal.h.f(objFromJson, "fromJson(...)");
                                                                            List list = (List) objFromJson;
                                                                            this.f28489m = list;
                                                                            int size = list.size();
                                                                            String[] strArr = new String[size];
                                                                            for (int i14 = 0; i14 < size; i14++) {
                                                                                strArr[i14] = String.valueOf(((ProductsBean) this.f28489m.get(i14)).getProductName());
                                                                            }
                                                                            this.f28491o = strArr;
                                                                            int size2 = this.f28489m.size();
                                                                            String[] strArr2 = new String[size2];
                                                                            for (int i15 = 0; i15 < size2; i15++) {
                                                                                strArr2[i15] = String.valueOf(((ProductsBean) this.f28489m.get(i15)).getImage());
                                                                            }
                                                                            this.f28492p = strArr2;
                                                                            w().f29239b.d(new ArrayList(kotlin.collections.p.Q0(this.f28491o)), "key_dev_names");
                                                                            w().f29239b.d(new ArrayList(kotlin.collections.p.Q0(this.f28492p)), "key_dev_images");
                                                                        }
                                                                        if (this.f28491o.length == 0) {
                                                                            ArrayList arrayList = (ArrayList) w().f29239b.b("key_dev_names");
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                            }
                                                                            if (!arrayList.isEmpty()) {
                                                                                ArrayList arrayList2 = (ArrayList) w().f29239b.b("key_dev_names");
                                                                                if (arrayList2 == null) {
                                                                                    arrayList2 = new ArrayList();
                                                                                }
                                                                                this.f28491o = (String[]) arrayList2.toArray(new String[0]);
                                                                                ArrayList arrayList3 = (ArrayList) w().f29239b.b("key_dev_images");
                                                                                if (arrayList3 == null) {
                                                                                    arrayList3 = new ArrayList();
                                                                                }
                                                                                this.f28492p = (String[]) arrayList3.toArray(new String[0]);
                                                                            }
                                                                        }
                                                                        p102ha.a.b();
                                                                        Handler handler = I5.i.f2677a;
                                                                        BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) J5.d.f2913a.f2917d;
                                                                        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
                                                                            w().f29239b.d(Boolean.FALSE, "key_ble_enable");
                                                                            z(ManualScanStatus.BT_DISABLED);
                                                                            w().i(false);
                                                                            return;
                                                                        }
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onPause() {
        super.onPause();
        x().l();
        w().i(false);
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        p102ha.a.b();
        Handler handler = I5.i.f2677a;
        BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) J5.d.f2913a.f2917d;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            w().f29239b.d(Boolean.FALSE, "key_ble_enable");
            w().i(false);
            z(ManualScanStatus.BT_DISABLED);
        } else {
            Boolean bool = (Boolean) w().f29239b.b("key_has_started_scan");
            if (bool != null ? bool.booleanValue() : false) {
                return;
            }
            y();
        }
    }

    @Override // p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onStop() {
        super.onStop();
        w().i(false);
    }

    public final C1623i0 w() {
        return (C1623i0) this.k.getValue();
    }

    public final x0 x() {
        return (x0) this.j.getValue();
    }

    public final void y() {
        String image;
        String name;
        w().i(true);
        x0 x0VarX = x();
        x0VarX.k.clear();
        ArrayList arrayList = x0VarX.j;
        arrayList.clear();
        x0VarX.f29284h.h(arrayList);
        x0 x0VarX2 = x();
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        String strJ = mmkvB.j("userId", "");
        String strJ2 = mmkvB.j("token", "");
        String strJ3 = mmkvB.j(ak.f23976a, "");
        if (kotlin.text.x.n0(strJ, "", false) || kotlin.text.x.n0(strJ2, "", false) || kotlin.text.x.n0(strJ3, "", false)) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp false");
        } else {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp true");
        }
        String[] strArr = this.f28491o;
        String[] strArr2 = this.f28492p;
        Lazy lazy = this.f28488l;
        p022b9.g gVar = (p022b9.g) lazy.getValue();
        String str = (gVar == null || (name = gVar.getName()) == null) ? "" : name;
        p022b9.g gVar2 = (p022b9.g) lazy.getValue();
        x0VarX2.k(this, strArr, strArr2, str, (gVar2 == null || (image = gVar2.getImage()) == null) ? "" : image, null, true, true);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cb  */
    public final void z(ManualScanStatus manualScanStatus) {
        C0211n c0211n;
        C0211n c0211n2;
        C0211n c0211n3;
        C0211n c0211n4;
        w().f29239b.d(manualScanStatus.name(), "key_scan_phase");
        int i3 = AbstractC1568g.f28542a[manualScanStatus.ordinal()];
        if (i3 == 1) {
            C0211n c0211n5 = this.f28487i;
            if (c0211n5 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n5.f1969i.setVisibility(0);
            C0211n c0211n6 = this.f28487i;
            if (c0211n6 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n6.f1964d.setVisibility(0);
            C0211n c0211n7 = this.f28487i;
            if (c0211n7 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n7.c.setVisibility(8);
            C0211n c0211n8 = this.f28487i;
            if (c0211n8 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n8.f1963b.setVisibility(8);
        } else if (i3 == 2) {
            C0211n c0211n9 = this.f28487i;
            if (c0211n9 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n9.f1969i.setVisibility(0);
            C0211n c0211n10 = this.f28487i;
            if (c0211n10 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n10.f1964d.setVisibility(8);
            C0211n c0211n11 = this.f28487i;
            if (c0211n11 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n11.f1963b.setVisibility(0);
            C0211n c0211n12 = this.f28487i;
            if (c0211n12 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n12.c.setVisibility(8);
            C0211n c0211n13 = this.f28487i;
            if (c0211n13 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n13.f1974p.setVisibility(8);
        } else if (i3 != 3) {
            C0211n c0211n14 = this.f28487i;
            if (c0211n14 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n14.f1969i.setVisibility(8);
            C0211n c0211n15 = this.f28487i;
            if (c0211n15 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n15.f1964d.setVisibility(8);
            C0211n c0211n16 = this.f28487i;
            if (c0211n16 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n16.f1963b.setVisibility(8);
            C0211n c0211n17 = this.f28487i;
            if (c0211n17 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n17.c.setVisibility(0);
        } else if (this.f28490n.f28358b.isEmpty()) {
            c0211n = this.f28487i;
            if (c0211n != null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n.f1969i.setVisibility(8);
            c0211n2 = this.f28487i;
            if (c0211n2 != null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n2.f1964d.setVisibility(8);
            c0211n3 = this.f28487i;
            if (c0211n3 != null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n3.f1963b.setVisibility(8);
            c0211n4 = this.f28487i;
            if (c0211n4 != null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            c0211n4.c.setVisibility(0);
        } else {
            Boolean bool = (Boolean) w().f29239b.b("key_ble_enable");
            if (bool != null ? bool.booleanValue() : true) {
                C0211n c0211n18 = this.f28487i;
                if (c0211n18 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                c0211n18.f1969i.setVisibility(0);
                C0211n c0211n19 = this.f28487i;
                if (c0211n19 == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                c0211n19.f1963b.setVisibility(0);
            } else {
                c0211n = this.f28487i;
                if (c0211n != null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                c0211n.f1969i.setVisibility(8);
                c0211n2 = this.f28487i;
                if (c0211n2 != null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                c0211n2.f1964d.setVisibility(8);
                c0211n3 = this.f28487i;
                if (c0211n3 != null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                c0211n3.f1963b.setVisibility(8);
                c0211n4 = this.f28487i;
                if (c0211n4 != null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                c0211n4.c.setVisibility(0);
            }
        }
        C0211n c0211n20 = this.f28487i;
        if (c0211n20 != null) {
            c0211n20.j.setVisibility(8);
        } else {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
    }
}
