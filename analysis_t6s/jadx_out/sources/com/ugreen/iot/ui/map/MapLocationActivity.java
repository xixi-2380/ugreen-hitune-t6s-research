package com.ugreen.iot.ui.map;

import F9.C0213p;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import androidx.p011lifecycle.k0;
import androidx.p011lifecycle.n0;
import com.tencent.mars.xlog.Log;
import com.th3rdwave.safeareacontext.g;
import com.ugreen.common.l;
import com.ugreen.common.map.CoordType;
import com.ugreen.iot.R;
import com.ugreen.iot.base.k;
import com.ugreen.iot.viewModel.C1625j0;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import l9.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/ugreen/iot/ui/map/MapLocationActivity;", "Lcom/ugreen/iot/base/k;", "LF9/p;", "<init>", "()V", "com/th3rdwave/safeareacontext/g", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MapLocationActivity extends k {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f28792s = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l9.a f28793n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public l9.c f28794o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final I2.b f28795p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f28796q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f28797r;

    public MapLocationActivity() {
        super(0);
        final p051dc.a aVar = null;
        this.f28795p = new I2.b(kotlin.jvm.internal.k.f33897a.b(C1625j0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.map.MapLocationActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.map.MapLocationActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.map.MapLocationActivity$special$$inlined$viewModels$default$3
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

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        CoordType value;
        setTitle(getString(R.string.map_find_earphone));
        l9.c cVarN = g.N(this);
        this.f28794o = cVarN;
        IllegalStateException illegalStateExceptionC = g.c(cVarN);
        if (illegalStateExceptionC != null) {
            Handler handler = I9.a.f2762a;
            I9.a.a(this, getString(R.string.map_network_unavailable));
            g.P(illegalStateExceptionC);
            finish();
            return;
        }
        if (bundle == null) {
            this.f28793n = new A9.d();
            AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            C0903a c0903a = new C0903a(supportFragmentManager);
            l9.a aVar = this.f28793n;
            h.d(aVar);
            c0903a.e(R.id.mapContainer, aVar, null);
            c0903a.i();
        } else {
            H hD = getSupportFragmentManager().D(R.id.mapContainer);
            this.f28793n = hD instanceof l9.a ? (l9.a) hD : null;
        }
        this.f28796q = getIntent().getStringExtra("extra_device_name");
        this.f28797r = getIntent().getStringExtra("extra_mac");
        double doubleExtra = getIntent().getDoubleExtra("extra_latitude", Double.NaN);
        double doubleExtra2 = getIntent().getDoubleExtra("extra_longitude", Double.NaN);
        String stringExtra = getIntent().getStringExtra("extra_coord_type");
        if (stringExtra != null) {
            C1625j0 c1625j0H = H();
            try {
                value = CoordType.valueOf(stringExtra);
            } catch (Exception unused) {
                value = CoordType.BD09;
            }
            h.g(value, "value");
            c1625j0H.f29241b.d(value.name(), "key_coord_type");
        }
        if (Double.isNaN(doubleExtra) || Double.isNaN(doubleExtra2)) {
            l9.c cVar = this.f28794o;
            e eVar = cVar != null ? ((A9.b) cVar).c : null;
            if (eVar == null) {
                boolean z10 = l.f27667a;
                Log.i("MapLocation", "no lastLocation to show on map");
                l9.c cVar2 = this.f28794o;
                if (cVar2 == null) {
                    Log.i("MapLocation", "locationService is null");
                } else {
                    ((A9.b) cVar2).e(new K5.d(this, 22));
                }
            } else {
                C1625j0 c1625j0H2 = H();
                CoordType value2 = eVar.c;
                h.g(value2, "value");
                c1625j0H2.f29241b.d(value2.name(), "key_coord_type");
                I(eVar.f35660a, eVar.f35661b);
            }
        } else {
            I(doubleExtra, doubleExtra2);
        }
        ((C0213p) B()).f1996b.setOnClickListener(new J7.b(this, 14));
        boolean zZ0 = false;
        try {
            String strC = com.ugreen.iot.utils.c.c();
            if (strC != null) {
                zZ0 = q.z0(strC, "isulad", true);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (zZ0) {
            ((C0213p) B()).f1996b.setVisibility(8);
        }
    }

    public final C1625j0 H() {
        return (C1625j0) this.f28795p.getValue();
    }

    public final void I(double d10, double d11) {
        C1625j0 c1625j0H = H();
        c1625j0H.f29241b.d(Double.valueOf(d10), "key_latitude");
        C1625j0 c1625j0H2 = H();
        c1625j0H2.f29241b.d(Double.valueOf(d11), "key_longitude");
        l9.d dVar = new l9.d(d10, d11);
        l9.a aVar = this.f28793n;
        if (aVar != null) {
            aVar.i(dVar);
        }
        l9.a aVar2 = this.f28793n;
        if (aVar2 != null) {
            aVar2.l(dVar);
        }
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_map_location, (ViewGroup) null, false);
        int i3 = R.id.ivPlane;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.ivPlane, viewInflate);
        if (imageView != null) {
            i3 = R.id.mapContainer;
            FrameLayout frameLayout = (FrameLayout) p095h3.d.t(R.id.mapContainer, viewInflate);
            if (frameLayout != null) {
                return new C0213p((ConstraintLayout) viewInflate, imageView, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
    }
}
