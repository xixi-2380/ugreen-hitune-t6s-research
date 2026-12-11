package com.quick.qt.analytics.autotrack;

import android.view.View;
import java.io.Serializable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class s implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f23803a = -1242947408632612372L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f23804b;
    private String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f23805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f23806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f23807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WeakReference<View> f23809h;

    public s(String str, String str2) {
        this(null, null, null, null, str, str2, false);
    }

    public String a() {
        return this.f23804b;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.f23805d;
    }

    public String d() {
        return this.f23806e;
    }

    public String e() {
        return this.f23807f;
    }

    public boolean f() {
        return this.f23808g;
    }

    public WeakReference<View> g() {
        return this.f23809h;
    }

    public s(View view, String str, String str2, String str3, String str4) {
        this(view, str, str2, str3, str4, null, false);
    }

    public void a(String str) {
        this.f23804b = str;
    }

    public void b(String str) {
        this.c = str;
    }

    public void c(String str) {
        this.f23805d = str;
    }

    public void d(String str) {
        this.f23806e = str;
    }

    public void e(String str) {
        this.f23807f = str;
    }

    public s(View view, String str, String str2, String str3, String str4, String str5, boolean z10) {
        this.f23809h = new WeakReference<>(view);
        this.f23804b = str;
        this.c = str2;
        this.f23805d = str3;
        this.f23806e = str4;
        this.f23807f = str5;
        this.f23808g = z10;
    }

    public void a(boolean z10) {
        this.f23808g = z10;
    }
}
