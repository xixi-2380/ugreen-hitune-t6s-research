package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.customview.widget.g;
import com.ugreen.unisdk.h6magic.utlis.f;
import com.yalantis.ucrop.view.CropImageView;
import java.util.WeakHashMap;
import o0.d;
import p026c0.b;
import p056e1.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SwipeDismissBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f21053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f21054b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21056e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f21057f = CropImageView.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f21058g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J4.b f21059h = new J4.b(this);

    @Override // p026c0.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zI = this.c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zI = coordinatorLayout.i(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.c = zI;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.c = false;
        }
        if (zI) {
            if (this.f21053a == null) {
                this.f21053a = new g(coordinatorLayout.getContext(), coordinatorLayout, this.f21059h);
            }
            if (!this.f21055d && this.f21053a.s(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // p026c0.b
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i3) {
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            AbstractC0872f0.l(1048576, view);
            AbstractC0872f0.i(0, view);
            if (w(view)) {
                AbstractC0872f0.m(view, d.f36217o, new h(this, 4));
            }
        }
        return false;
    }

    @Override // p026c0.b
    public final boolean v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (this.f21053a == null) {
            return false;
        }
        if (this.f21055d && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f21053a.l(motionEvent);
        return true;
    }

    public boolean w(View view) {
        return true;
    }
}
