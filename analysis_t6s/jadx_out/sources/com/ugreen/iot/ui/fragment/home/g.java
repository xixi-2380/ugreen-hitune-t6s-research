package com.ugreen.iot.ui.fragment.home;

import android.view.View;
import com.tencent.mars.xlog.Log;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28757b;

    public /* synthetic */ g(Object obj, int i3) {
        this.f28756a = i3;
        this.f28757b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f28756a;
        Object obj = this.f28757b;
        switch (i3) {
            case 0:
                View view = (View) obj;
                int height = view.getHeight();
                view.setAlpha(CropImageView.DEFAULT_ASPECT_RATIO);
                view.setTranslationY(height);
                view.animate().alpha(1.0f).translationY(CropImageView.DEFAULT_ASPECT_RATIO).setDuration(300L).start();
                break;
            default:
                Map map = ((com.ugreen.common.c) obj).f27560b;
                kotlin.jvm.internal.h.d(map);
                Object obj2 = map.get("mac");
                kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.String");
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.i("AiIsolateChannelInit", "legacy JoyGem auth trigger ignored: owner=rn_explicit_auth");
                break;
        }
    }
}
