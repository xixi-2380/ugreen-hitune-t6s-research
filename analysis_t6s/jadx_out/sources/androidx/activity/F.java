package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.Lifecycle$State;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f7427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.collections.o f7428b = new kotlin.collections.o();
    public A c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f7429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f7430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7432g;

    public F(Runnable runnable) {
        OnBackInvokedCallback c;
        this.f7427a = runnable;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            if (i3 >= 34) {
                c = new C(new Function1() { // from class: androidx.activity.OnBackPressedDispatcher$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((C0299b) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(C0299b backEvent) {
                        Object objPrevious;
                        kotlin.jvm.internal.h.g(backEvent, "backEvent");
                        F f10 = this.this$0;
                        kotlin.collections.o oVar = f10.f7428b;
                        ListIterator listIterator = oVar.listIterator(oVar.size());
                        do {
                            if (!listIterator.hasPrevious()) {
                                objPrevious = null;
                                break;
                            }
                            objPrevious = listIterator.previous();
                        } while (!((A) objPrevious).isEnabled());
                        A a2 = (A) objPrevious;
                        if (f10.c != null) {
                            f10.b();
                        }
                        f10.c = a2;
                        if (a2 != null) {
                            a2.handleOnBackStarted(backEvent);
                        }
                    }
                }, new Function1() { // from class: androidx.activity.OnBackPressedDispatcher$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((C0299b) obj);
                        return kotlin.m.f33901a;
                    }

                    public final void invoke(C0299b backEvent) {
                        Object objPrevious;
                        kotlin.jvm.internal.h.g(backEvent, "backEvent");
                        F f10 = this.this$0;
                        A a2 = f10.c;
                        if (a2 == null) {
                            kotlin.collections.o oVar = f10.f7428b;
                            ListIterator listIterator = oVar.listIterator(oVar.size());
                            do {
                                if (!listIterator.hasPrevious()) {
                                    objPrevious = null;
                                    break;
                                }
                                objPrevious = listIterator.previous();
                            } while (!((A) objPrevious).isEnabled());
                            a2 = (A) objPrevious;
                        }
                        if (a2 != null) {
                            a2.handleOnBackProgressed(backEvent);
                        }
                    }
                }, new p051dc.a() { // from class: androidx.activity.OnBackPressedDispatcher$3
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2invoke() {
                        this.this$0.c();
                    }
                }, new p051dc.a() { // from class: androidx.activity.OnBackPressedDispatcher$4
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m3invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m3invoke() {
                        this.this$0.b();
                    }
                });
            } else {
                final p051dc.a aVar = new p051dc.a() { // from class: androidx.activity.OnBackPressedDispatcher$5
                    {
                        super(0);
                    }

                    @Override // p051dc.a
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m4invoke();
                        return kotlin.m.f33901a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m4invoke() {
                        this.this$0.c();
                    }
                };
                c = new OnBackInvokedCallback() { // from class: androidx.activity.B
                    public final void onBackInvoked() {
                        aVar.invoke();
                    }
                };
            }
            this.f7429d = c;
        }
    }

    public final void a(androidx.p011lifecycle.C owner, A onBackPressedCallback) {
        kotlin.jvm.internal.h.g(owner, "owner");
        kotlin.jvm.internal.h.g(onBackPressedCallback, "onBackPressedCallback");
        AbstractC0960s lifecycle = owner.getLifecycle();
        if (lifecycle.b() == Lifecycle$State.DESTROYED) {
            return;
        }
        onBackPressedCallback.addCancellable(new D(this, lifecycle, onBackPressedCallback));
        e();
        onBackPressedCallback.setEnabledChangedCallback$activity_release(new OnBackPressedDispatcher$addCallback$1(this));
    }

    public final void b() {
        Object objPrevious;
        A a2 = this.c;
        if (a2 == null) {
            kotlin.collections.o oVar = this.f7428b;
            ListIterator<E> listIterator = oVar.listIterator(oVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((A) objPrevious).isEnabled());
            a2 = (A) objPrevious;
        }
        this.c = null;
        if (a2 != null) {
            a2.handleOnBackCancelled();
        }
    }

    public final void c() {
        Object objPrevious;
        A a2 = this.c;
        if (a2 == null) {
            kotlin.collections.o oVar = this.f7428b;
            ListIterator listIterator = oVar.listIterator(oVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((A) objPrevious).isEnabled());
            a2 = (A) objPrevious;
        }
        this.c = null;
        if (a2 != null) {
            a2.handleOnBackPressed();
        } else {
            this.f7427a.run();
        }
    }

    public final void d(boolean z10) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f7430e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.f7429d) == null) {
            return;
        }
        if (z10 && !this.f7431f) {
            D6.a.g(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f7431f = true;
        } else {
            if (z10 || !this.f7431f) {
                return;
            }
            D6.a.h(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f7431f = false;
        }
    }

    public final void e() {
        boolean z10 = this.f7432g;
        boolean z11 = false;
        kotlin.collections.o oVar = this.f7428b;
        if (oVar == null || !oVar.isEmpty()) {
            Iterator<E> it = oVar.iterator();
            while (it.hasNext()) {
                if (((A) it.next()).isEnabled()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f7432g = z11;
        if (z11 == z10 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        d(z11);
    }
}
