package io.mimi.sdk.authflow.util;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31313a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31314b = -1;
    public final Rect c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f31315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f31316e;

    public a(View view, Function1 function1) {
        this.f31315d = view;
        this.f31316e = function1;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view = this.f31315d;
        Rect rect = this.c;
        view.getWindowVisibleDisplayFrame(rect);
        int i3 = rect.bottom - rect.top;
        int iMax = Math.max(i3, this.f31313a);
        this.f31313a = iMax;
        int i10 = iMax - i3;
        if (this.f31314b != i10) {
            this.f31314b = i10;
            this.f31316e.invoke(Integer.valueOf(i10));
        }
    }
}
