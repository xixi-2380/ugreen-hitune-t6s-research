package com.quick.qt.analytics.exposure;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QTExposureConfig f23866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h f23867b;
    private boolean c = false;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f23868a = new c();

        private a() {
        }
    }

    public static c a() {
        return a.f23868a;
    }

    public boolean b() {
        return this.c;
    }

    public void a(QTExposureConfig qTExposureConfig) {
        if (this.f23866a != null) {
            return;
        }
        if (qTExposureConfig == null) {
            this.f23866a = new QTExposureConfig.Builder().setMinVisibleRatio(0.5f).setDelayTime(500L).setRepeated(true).setMinDuration(300L).build();
        } else {
            this.f23866a = qTExposureConfig;
            this.f23867b = new h(qTExposureConfig);
        }
    }

    public void a(boolean z10) {
        this.c = z10;
    }

    public void a(View view, QTExposureData qTExposureData) {
        h hVar = this.f23867b;
        if (hVar != null) {
            hVar.a(view, qTExposureData);
        }
    }

    public void a(View view, String str) {
        h hVar = this.f23867b;
        if (hVar != null) {
            hVar.a(view, str);
        }
    }
}
