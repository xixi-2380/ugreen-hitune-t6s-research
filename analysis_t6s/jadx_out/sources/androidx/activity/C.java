package androidx.activity;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f7419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f7420b;
    public final /* synthetic */ p051dc.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p051dc.a f7421d;

    public C(Function1 function1, Function1 function2, p051dc.a aVar, p051dc.a aVar2) {
        this.f7419a = function1;
        this.f7420b = function2;
        this.c = aVar;
        this.f7421d = aVar2;
    }

    public final void onBackCancelled() {
        this.f7421d.invoke();
    }

    public final void onBackInvoked() {
        this.c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        kotlin.jvm.internal.h.g(backEvent, "backEvent");
        this.f7420b.invoke(new C0299b(backEvent));
    }

    public final void onBackStarted(BackEvent backEvent) {
        kotlin.jvm.internal.h.g(backEvent, "backEvent");
        this.f7419a.invoke(new C0299b(backEvent));
    }
}
