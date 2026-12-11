package com.ugreen.rnmodule.rn;

import android.content.Intent;
import android.net.Uri;
import androidx.p011lifecycle.A;
import kotlinx.coroutines.D;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ReactNativeEarActivity f29636b;

    public /* synthetic */ h(ReactNativeEarActivity reactNativeEarActivity, int i3) {
        this.f29635a = i3;
        this.f29636b = reactNativeEarActivity;
    }

    @Override // p051dc.a
    public final Object invoke() {
        int i3 = this.f29635a;
        kotlin.m mVar = kotlin.m.f33901a;
        ReactNativeEarActivity reactNativeEarActivity = this.f29636b;
        switch (i3) {
            case 0:
                int i10 = ReactNativeEarActivity.f29624e;
                D.A(A.h(reactNativeEarActivity), null, null, new ReactNativeEarActivity$onCreate$1$1(reactNativeEarActivity, null), 3);
                break;
            case 1:
                int i11 = ReactNativeEarActivity.f29624e;
                D.A(A.h(reactNativeEarActivity), null, null, new ReactNativeEarActivity$onCreate$2$1(reactNativeEarActivity, null), 3);
                break;
            default:
                int i12 = ReactNativeEarActivity.f29624e;
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", reactNativeEarActivity.getPackageName(), null));
                intent.addFlags(ClientDefaults.MAX_MSG_SIZE);
                reactNativeEarActivity.startActivity(intent);
                break;
        }
        return mVar;
    }
}
