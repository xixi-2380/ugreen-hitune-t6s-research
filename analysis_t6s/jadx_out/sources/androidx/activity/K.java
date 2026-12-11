package androidx.activity;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.p f7438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f7439b;
    public final /* synthetic */ J c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I f7440d;

    public K(kotlinx.coroutines.channels.p pVar, View view, J j, I i3) {
        this.f7438a = pVar;
        this.f7439b = view;
        this.c = j;
        this.f7440d = i3;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v3) {
        kotlin.jvm.internal.h.g(v3, "v");
        Rect rect = new Rect();
        View view = this.f7439b;
        view.getGlobalVisibleRect(rect);
        this.f7438a.g(rect);
        view.getViewTreeObserver().addOnScrollChangedListener(this.c);
        view.addOnLayoutChangeListener(this.f7440d);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v3) {
        kotlin.jvm.internal.h.g(v3, "v");
        v3.getViewTreeObserver().removeOnScrollChangedListener(this.c);
        v3.removeOnLayoutChangeListener(this.f7440d);
    }
}
