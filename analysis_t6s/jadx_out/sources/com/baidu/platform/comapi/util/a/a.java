package com.baidu.platform.comapi.util.a;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.vi.VIContext;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19044a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19045b = -1;
    private float c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19046d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19047e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f19048f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f19049g = -1.0d;

    public void a(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i3 = displayMetrics.widthPixels;
        this.f19044a = i3;
        int i10 = displayMetrics.heightPixels;
        this.f19045b = i10;
        if (i3 <= 0 || i10 <= 0) {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            this.f19044a = displayMetrics.widthPixels;
            this.f19045b = displayMetrics.heightPixels;
        }
        this.c = displayMetrics.density;
        this.f19046d = (int) displayMetrics.xdpi;
        this.f19047e = (int) displayMetrics.ydpi;
        int i11 = displayMetrics.densityDpi;
        this.f19048f = i11;
        if (i11 < 240) {
            this.f19048f = i11;
        }
        if (this.f19048f == 0) {
            this.f19048f = 160;
        }
        this.f19049g = ((double) this.f19048f) / 240.0d;
    }

    public int b() {
        if (this.f19045b == -1) {
            a(VIContext.getContext());
        }
        return this.f19045b;
    }

    public float c() {
        if (this.c == -1.0f) {
            a(VIContext.getContext());
        }
        return this.c;
    }

    public int d() {
        if (this.f19048f == -1) {
            a(VIContext.getContext());
        }
        return this.f19048f;
    }

    public int a() {
        if (this.f19044a == -1) {
            a(VIContext.getContext());
        }
        return this.f19044a;
    }
}
