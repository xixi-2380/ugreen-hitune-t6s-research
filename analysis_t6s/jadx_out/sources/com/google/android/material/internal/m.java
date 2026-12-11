package com.google.android.material.internal;

import android.view.View;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.U;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21329a;

    public /* synthetic */ m(int i3) {
        this.f21329a = i3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v3) {
        switch (this.f21329a) {
            case 0:
                v3.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                U.c(v3);
                break;
            default:
                kotlin.jvm.internal.h.g(v3, "v");
                v3.requestApplyInsets();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v3) {
        switch (this.f21329a) {
            case 0:
                break;
            default:
                kotlin.jvm.internal.h.g(v3, "v");
                break;
        }
    }

    private final void a(View view) {
    }
}
