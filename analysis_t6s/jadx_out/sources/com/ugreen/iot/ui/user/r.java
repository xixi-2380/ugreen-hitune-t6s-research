package com.ugreen.iot.ui.user;

import android.os.Bundle;
import com.facebook.hermes.intl.Constants;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1549m;
import com.ugreen.iot.data.EnvData;
import com.ugreen.iot.data.SingleSelectItem;
import com.ugreen.iot.viewModel.C1628l;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.f f29040b;

    public /* synthetic */ r(com.ugreen.iot.base.f fVar, int i3) {
        this.f29039a = i3;
        this.f29040b = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        EnvData envData = null;
        Object obj2 = null;
        int i3 = 0;
        switch (this.f29039a) {
            case 0:
                ConnectUsActivity connectUsActivity = (ConnectUsActivity) this.f29040b;
                ((Boolean) obj).getClass();
                int i10 = ConnectUsActivity.f28870r;
                Boolean bool = (Boolean) ((C1628l) connectUsActivity.f28872o.getValue()).f29244b.b("key_is_share_log");
                if (!(bool != null ? bool.booleanValue() : false)) {
                    String string = connectUsActivity.getString(R.string.tip);
                    kotlin.jvm.internal.h.f(string, "getString(...)");
                    String string2 = connectUsActivity.getString(R.string.tip_logs);
                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                    String string3 = connectUsActivity.getString(R.string.confirm);
                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                    String string4 = connectUsActivity.getString(R.string.cancel);
                    com.ugreen.iot.ui.dialog.F f10 = new com.ugreen.iot.ui.dialog.F();
                    Bundle bundle = new Bundle();
                    bundle.putString("title", string);
                    bundle.putString("tip", string2);
                    bundle.putString(Constants.SENSITIVITY_ACCENT, string3);
                    bundle.putString("hint", string4);
                    f10.setArguments(bundle);
                    f10.j = new C1598s(f10, connectUsActivity, i3);
                    f10.show(connectUsActivity.getSupportFragmentManager(), string);
                }
                return kotlin.m.f33901a;
            case 1:
                LanguageSetActivity languageSetActivity = (LanguageSetActivity) this.f29040b;
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                List list = languageSetActivity.f28902o;
                if (list == null) {
                    kotlin.jvm.internal.h.n("languageList");
                    throw null;
                }
                int i11 = 0;
                for (Object obj3 : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        kotlin.collections.t.g0();
                        throw null;
                    }
                    ((SingleSelectItem) obj3).setSelected(i11 == iIntValue);
                    i11 = i12;
                }
                ((com.ugreen.iot.viewModel.W) languageSetActivity.f28903p.getValue()).f29188b.d(num, "key_position");
                C1549m c1549m = languageSetActivity.f28901n;
                if (c1549m != null) {
                    c1549m.notifyDataSetChanged();
                }
                String strM = languageSetActivity.m();
                Locale locale = Locale.getDefault();
                String displayCountry = locale.getDisplayCountry();
                String country = locale.getCountry();
                MMKV mmkv = languageSetActivity.f28352b;
                if ("".equals(String.valueOf(mmkv.j(az.f24035O, ""))) && strM != null && strM.length() != 0) {
                    JSONObject jSONObject = new JSONObject(strM);
                    jSONObject.getJSONArray("dev");
                    List list2 = (List) new Gson().fromJson(jSONObject.getJSONArray("product").toString(), new F().getType());
                    if (list2 != null) {
                        for (Object obj4 : list2) {
                            EnvData envData2 = (EnvData) obj4;
                            String country2 = envData2.getCountry();
                            kotlin.jvm.internal.h.d(displayCountry);
                            if (!kotlin.text.q.z0(country2, displayCountry, false)) {
                                String countryId = envData2.getCountryId();
                                kotlin.jvm.internal.h.d(country);
                                if (kotlin.text.q.z0(countryId, country, false)) {
                                }
                            }
                            obj2 = obj4;
                            envData = (EnvData) obj2;
                        }
                        envData = (EnvData) obj2;
                    }
                    String strJ = mmkv.j(com.ugreen.common.g.f27622B, Locale.getDefault().getLanguage());
                    if (envData != null) {
                        kotlin.jvm.internal.h.d(strJ);
                        String country3 = (kotlin.text.q.z0(strJ, "zh", false) || kotlin.text.q.z0(strJ, "zh-Hans", false)) ? envData.getCountry() : envData.getCountryEn();
                        mmkv.m("countryId", envData.getCountryId());
                        mmkv.m(ak.f23976a, envData.getAppUrl());
                        mmkv.m(az.f24035O, country3);
                        mmkv.m("countryEn", envData.getCountryEn());
                    }
                }
                return kotlin.m.f33901a;
            case 2:
                PersonalCenterActivity personalCenterActivity = (PersonalCenterActivity) this.f29040b;
                List data = (List) obj;
                int i13 = PersonalCenterActivity.f28925m;
                kotlin.jvm.internal.h.g(data, "data");
                personalCenterActivity.f28352b.m(com.ugreen.common.g.f27622B, ((p022b9.i) kotlin.collections.s.C0(data)).f13914a);
                ConcurrentHashMap concurrentHashMap = com.ugreen.net.a.f29380d;
                if (concurrentHashMap != null) {
                }
                personalCenterActivity.t(true);
                we.d.b().e(new com.ugreen.common.c("Language settings", null, 6));
                return kotlin.m.f33901a;
            default:
                UserWebViewActivity userWebViewActivity = (UserWebViewActivity) this.f29040b;
                com.ugreen.iot.viewModel.Z it = (com.ugreen.iot.viewModel.Z) obj;
                kotlin.jvm.internal.h.g(it, "it");
                if (it instanceof com.ugreen.iot.viewModel.Y) {
                    UserWebViewActivity.G(userWebViewActivity, 0, ((com.ugreen.iot.viewModel.Y) it).f29190a, null, 4);
                } else {
                    if (!(it instanceof com.ugreen.iot.viewModel.X)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String str = ((com.ugreen.iot.viewModel.X) it).f29189a;
                    UserWebViewActivity.G(userWebViewActivity, 42002, null, str, 2);
                    boolean z10 = com.ugreen.common.l.f27667a;
                    Log.d("UserWebViewActivity", "logObjectKey failure: " + str);
                }
                return kotlin.m.f33901a;
        }
    }
}
