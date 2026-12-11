package com.quick.qt.analytics.exposure;

import android.view.View;
import androidx.appcompat.widget.d1;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class d implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QTExposureData f23869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23870b;
    private boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f23871d = System.nanoTime();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23873f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23874g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WeakReference<View> f23875h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f23876i;

    public d(QTExposureData qTExposureData, boolean z10, boolean z11, View view) {
        this.f23869a = qTExposureData;
        this.f23870b = z10;
        this.c = z11;
        this.f23875h = new WeakReference<>(view);
    }

    public String a() {
        return this.f23876i;
    }

    public QTExposureData b() {
        return this.f23869a;
    }

    public boolean c() {
        return this.f23870b;
    }

    public boolean d() {
        return this.c;
    }

    public View e() {
        WeakReference<View> weakReference = this.f23875h;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public long f() {
        return this.f23871d;
    }

    public boolean g() {
        return this.f23872e;
    }

    public boolean h() {
        return this.f23873f;
    }

    public boolean i() {
        return this.f23874g;
    }

    public String j() {
        QTExposureData qTExposureData = this.f23869a;
        if (qTExposureData != null) {
            return qTExposureData.getViewMultipleId();
        }
        return null;
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public d clone() throws CloneNotSupportedException {
        return (d) super.clone();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ExposureView{exposureData=");
        sb2.append(this.f23869a);
        sb2.append(", lastVisible=");
        sb2.append(this.f23870b);
        sb2.append(", exposed=");
        sb2.append(this.c);
        sb2.append(", viewWeakReference=");
        sb2.append(this.f23875h.get());
        sb2.append(",isAddExposureView=");
        sb2.append(this.f23872e);
        sb2.append(",isViewLayoutChange=");
        return d1.u(sb2, this.f23874g, '}');
    }

    public void a(String str) {
        this.f23876i = str;
    }

    public void b(boolean z10) {
        this.c = z10;
    }

    public void c(boolean z10) {
        this.f23872e = z10;
    }

    public void d(boolean z10) {
        this.f23873f = z10;
    }

    public void a(QTExposureData qTExposureData) {
        this.f23869a = qTExposureData;
    }

    public void e(boolean z10) {
        this.f23874g = z10;
    }

    public void a(boolean z10) {
        this.f23870b = z10;
    }

    public void a(View view) {
        this.f23875h = new WeakReference<>(view);
    }
}
