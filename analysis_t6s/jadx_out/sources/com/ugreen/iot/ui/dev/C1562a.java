package com.ugreen.iot.ui.dev;

import android.content.Intent;
import android.view.View;
import com.ugreen.commonui.view.ShapeTextView;
import com.ugreen.iot.ui.user.UserWebViewActivity;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.iot.ui.dev.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1562a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.f f28531b;

    public /* synthetic */ C1562a(com.ugreen.iot.base.f fVar, int i3) {
        this.f28530a = i3;
        this.f28531b = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f28530a;
        kotlin.m mVar = kotlin.m.f33901a;
        com.ugreen.iot.base.f fVar = this.f28531b;
        switch (i3) {
            case 0:
                ConnectHelpActivity connectHelpActivity = (ConnectHelpActivity) fVar;
                ShapeTextView it = (ShapeTextView) obj;
                int i10 = ConnectHelpActivity.f28472o;
                kotlin.jvm.internal.h.g(it, "it");
                Intent intent = new Intent(connectHelpActivity, (Class<?>) UserWebViewActivity.class);
                intent.putExtra("type", 11);
                intent.putExtra("countryId", "");
                intent.putExtra("title", "");
                connectHelpActivity.startActivity(intent);
                break;
            default:
                View it2 = (View) obj;
                int i11 = ScanPairingModeActivity.f28527m;
                kotlin.jvm.internal.h.g(it2, "it");
                ((ScanPairingModeActivity) fVar).w();
                break;
        }
        return mVar;
    }
}
