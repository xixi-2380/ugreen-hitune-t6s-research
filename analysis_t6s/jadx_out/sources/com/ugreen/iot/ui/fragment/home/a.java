package com.ugreen.iot.ui.fragment.home;

import F9.F;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.M;
import androidx.recyclerview.widget.K;
import com.ugreen.iot.adapter.G;
import com.ugreen.iot.ui.dev.ScanDeviceOldActivity;
import com.ugreen.iot.ui.user.PersonalCenterActivityNew;
import com.ugreen.iot.ui.user.V;
import java.util.Collection;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.ui.fragment.c f28746b;

    public /* synthetic */ a(com.ugreen.iot.ui.fragment.c cVar, int i3) {
        this.f28745a = i3;
        this.f28746b = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i3 = this.f28745a;
        com.ugreen.iot.ui.fragment.c cVar = this.f28746b;
        switch (i3) {
            case 0:
                DevicesFragment devicesFragment = (DevicesFragment) cVar;
                devicesFragment.w().f29265b.d(Boolean.FALSE, "key_is_edit_mode");
                devicesFragment.w().f29265b.d(null, "key_selected_device_mac");
                G g3 = devicesFragment.k;
                if (g3 != null) {
                    g3.b(false);
                }
                p015b1.a aVar = devicesFragment.f28679b;
                kotlin.jvm.internal.h.d(aVar);
                int i10 = 8;
                ((F) aVar).k.setVisibility(8);
                p015b1.a aVar2 = devicesFragment.f28679b;
                kotlin.jvm.internal.h.d(aVar2);
                ((F) aVar2).f1802e.setVisibility(8);
                p015b1.a aVar3 = devicesFragment.f28679b;
                kotlin.jvm.internal.h.d(aVar3);
                AppCompatImageView appCompatImageView = ((F) aVar3).f1801d;
                Collection collection = (Collection) devicesFragment.x().j.d();
                if (collection != null && !collection.isEmpty()) {
                    i10 = 0;
                }
                appCompatImageView.setVisibility(i10);
                p015b1.a aVar4 = devicesFragment.f28679b;
                kotlin.jvm.internal.h.d(aVar4);
                ((F) aVar4).f1805h.setVisibility(0);
                p015b1.a aVar5 = devicesFragment.f28679b;
                kotlin.jvm.internal.h.d(aVar5);
                ((F) aVar5).f1806i.setVisibility(0);
                devicesFragment.D();
                androidx.compose.foundation.lazy.staggeredgrid.n nVar = devicesFragment.f28734l;
                if (nVar != null) {
                    nVar.f9044a = false;
                    K k = (K) nVar.f9047e;
                    if (k != null) {
                        k.a(null);
                    }
                    nVar.g();
                }
                break;
            case 1:
                DevicesFragment devicesFragment2 = (DevicesFragment) cVar;
                devicesFragment2.f28740r = false;
                int i11 = ScanDeviceOldActivity.w;
                M mRequireActivity = devicesFragment2.requireActivity();
                kotlin.jvm.internal.h.f(mRequireActivity, "requireActivity(...)");
                mRequireActivity.startActivity(new Intent(mRequireActivity, (Class<?>) ScanDeviceOldActivity.class));
                break;
            default:
                r rVar = (r) cVar;
                Lazy lazy = com.ugreen.common.session.c.f27675e;
                com.ugreen.common.session.c cVarM = p000a.a.M();
                if (cVarM.b() && !cVarM.c()) {
                    rVar.requireContext().startActivity(new Intent(rVar.requireContext(), (Class<?>) PersonalCenterActivityNew.class));
                } else {
                    Context contextRequireContext = rVar.requireContext();
                    kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
                    rVar.startActivity(V.e(contextRequireContext, true, false, 12));
                }
                break;
        }
    }
}
