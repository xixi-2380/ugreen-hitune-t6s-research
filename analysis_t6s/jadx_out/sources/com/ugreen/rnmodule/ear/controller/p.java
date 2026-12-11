package com.ugreen.rnmodule.ear.controller;

import com.aliyun.alink.linksdk.tools.BuildConfig;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.quick.qt.analytics.pro.az;
import com.swmansion.rnscreens.Y;
import com.tencent.mars.xlog.Log;
import com.ugreen.rnmodule.ear.model.UserInitInfoData;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29559b;

    public /* synthetic */ p(Qd.m mVar, String str) {
        this.f29558a = 1;
        this.f29559b = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f29558a;
        kotlin.m mVar = kotlin.m.f33901a;
        Object obj2 = this.f29559b;
        switch (i3) {
            case 0:
                return UGRENEarOtaController$downloadFirmware$1.invokeSuspend$lambda$0((Function1) obj2, ((Integer) obj).intValue());
            case 1:
                Qd.m mVar2 = (Qd.m) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                mVar2.getClass();
                Qd.m.i("write result: " + zBooleanValue);
                Y y6 = (Y) mVar2.c;
                if (y6 != null) {
                    ((m) y6.f26121b).getClass();
                    m.m("salver write result: " + zBooleanValue);
                }
                return mVar;
            default:
                o oVar = (o) obj2;
                UserInitInfoData bean = (UserInitInfoData) obj;
                kotlin.jvm.internal.h.g(bean, "bean");
                oVar.getClass();
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.i("UGREENWhiteNoiseController", "sendEnterWhiteNoiseNotify");
                WritableMap writableMapB = com.ugreen.rnmodule.communication.h.b(E.O(new Pair("moduleName", "WhiteNoise"), new Pair("userInfo", E.O(new Pair(BuildConfig.BUILD_TYPE, Boolean.valueOf(bean.getDebug())), new Pair("isGuest", Boolean.valueOf(bean.isGuest())), new Pair("isOverseas", Boolean.valueOf(bean.isOverseas())), new Pair("userId", bean.getUserId()), new Pair(az.f24034N, bean.getLanguage()), new Pair("countryCode", bean.getCountryCode()), new Pair("theme", bean.getTheme()))), new Pair("timestamp", Long.valueOf(System.currentTimeMillis()))));
                DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter = oVar.f29557a;
                if (rCTDeviceEventEmitter != null) {
                    rCTDeviceEventEmitter.emit("onTabbarModuleEnter", writableMapB);
                }
                return mVar;
        }
    }

    public /* synthetic */ p(Object obj, int i3) {
        this.f29558a = i3;
        this.f29559b = obj;
    }
}
