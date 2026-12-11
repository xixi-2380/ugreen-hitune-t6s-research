package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.fragment.app.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0927m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13042a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13043b;
    public final /* synthetic */ Object c;

    public /* synthetic */ RunnableC0927m(C0931o c0931o, ViewGroup viewGroup) {
        this.f13043b = c0931o;
        this.c = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13042a) {
            case 0:
                DefaultSpecialEffectsController$TransitionEffect$onStart$4.AnonymousClass1.invoke$lambda$2((C0931o) this.f13043b, (ViewGroup) this.c);
                break;
            default:
                E0.j((View) this.f13043b, (Rect) this.c);
                break;
        }
    }

    public /* synthetic */ RunnableC0927m(E0 e10, View view, Rect rect) {
        this.f13043b = view;
        this.c = rect;
    }
}
