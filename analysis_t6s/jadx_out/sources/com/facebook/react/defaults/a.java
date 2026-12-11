package com.facebook.react.defaults;

import com.facebook.react.bridge.ReactApplicationContext;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f20255b;

    public /* synthetic */ a(Function1 function1, int i3) {
        this.f20254a = i3;
        this.f20255b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f20254a;
        m mVar = m.f33901a;
        Function1 function1 = this.f20255b;
        switch (i3) {
            case 0:
                return DefaultTurboModuleManagerDelegate.Builder.addCxxReactPackage$lambda$3$lambda$2(function1, (ReactApplicationContext) obj);
            case 1:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                boolean z10 = l.f27667a;
                Log.i("UgreenBle", "onBluetoothStatusOn: 蓝牙是否打开>>>>:" + zBooleanValue);
                function1.invoke(bool);
                return mVar;
            default:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                if (function1 != null) {
                    function1.invoke(bool2);
                }
                return mVar;
        }
    }
}
