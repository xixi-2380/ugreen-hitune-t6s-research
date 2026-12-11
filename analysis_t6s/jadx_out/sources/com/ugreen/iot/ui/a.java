package com.ugreen.iot.ui;

import android.content.Intent;
import androidx.p011lifecycle.g0;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.ugreen.iot.ui.user.UserWebViewActivity;
import com.ugreen.iot.viewModel.C1610c;
import com.ugreen.iot.viewModel.I;
import com.ugreen.iot.viewModel.J;
import com.ugreen.iot.viewModel.T;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f28460b;

    public /* synthetic */ a(MainActivity mainActivity, int i3) {
        this.f28459a = i3;
        this.f28460b = mainActivity;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f28459a;
        kotlin.m mVar = kotlin.m.f33901a;
        MainActivity mainActivity = this.f28460b;
        switch (i3) {
            case 0:
                int i10 = MainActivity.f28444t;
                String countryCode = mainActivity.c;
                String string = mainActivity.getString(R.string.privacy_policy_str);
                kotlin.jvm.internal.h.f(string, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode, "countryCode");
                Intent intent = new Intent(mainActivity, (Class<?>) UserWebViewActivity.class);
                intent.putExtra("type", 2);
                intent.putExtra("countryId", countryCode);
                intent.putExtra("title", string);
                mainActivity.startActivity(intent);
                return mVar;
            case 1:
                int i11 = MainActivity.f28444t;
                String countryCode2 = mainActivity.c;
                String string2 = mainActivity.getString(R.string.userAgreement);
                kotlin.jvm.internal.h.f(string2, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode2, "countryCode");
                Intent intent2 = new Intent(mainActivity, (Class<?>) UserWebViewActivity.class);
                intent2.putExtra("type", 1);
                intent2.putExtra("countryId", countryCode2);
                intent2.putExtra("title", string2);
                mainActivity.startActivity(intent2);
                return mVar;
            case 2:
                int i12 = MainActivity.f28444t;
                String countryCode3 = mainActivity.c;
                String string3 = mainActivity.getString(R.string.personal_info_collection_str);
                kotlin.jvm.internal.h.f(string3, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode3, "countryCode");
                Intent intent3 = new Intent(mainActivity, (Class<?>) UserWebViewActivity.class);
                intent3.putExtra("type", 3);
                intent3.putExtra("countryId", countryCode3);
                intent3.putExtra("title", string3);
                mainActivity.startActivity(intent3);
                return mVar;
            case 3:
                int i13 = MainActivity.f28444t;
                String countryCode4 = mainActivity.c;
                String string4 = mainActivity.getString(R.string.personal_information_sharing_list);
                kotlin.jvm.internal.h.f(string4, "getString(...)");
                kotlin.jvm.internal.h.g(countryCode4, "countryCode");
                Intent intent4 = new Intent(mainActivity, (Class<?>) UserWebViewActivity.class);
                intent4.putExtra("type", 4);
                intent4.putExtra("countryId", countryCode4);
                intent4.putExtra("title", string4);
                mainActivity.startActivity(intent4);
                return mVar;
            case 4:
                int i14 = MainActivity.f28444t;
                return new g0(mainActivity.getApplication(), mainActivity, null);
            case 5:
                int i15 = MainActivity.f28444t;
                T tF = mainActivity.F();
                U0 u3 = tF.f29174r;
                if (u3.getValue() instanceof J) {
                    MMKV mmkvI = AbstractC1141j.i(tF.f29237d.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
                    mmkvI.o(mmkvI.g(com.ugreen.common.g.f27643d), com.ugreen.common.g.f27644e);
                    mmkvI.o(mmkvI.g(com.ugreen.common.g.f27648i), com.ugreen.common.g.j);
                    mmkvI.o(mmkvI.g(com.ugreen.common.g.f27651n), com.ugreen.common.g.f27652o);
                    mmkvI.o(mmkvI.g(com.ugreen.common.g.f27656s), com.ugreen.common.g.f27657t);
                    tF.f29176t = C1610c.f29197a;
                    u3.l(null, I.f29142a);
                }
                return mVar;
            case 6:
                int i16 = MainActivity.f28444t;
                mainActivity.p();
                return mVar;
            default:
                int i17 = MainActivity.f28444t;
                mainActivity.p();
                return mVar;
        }
    }
}
