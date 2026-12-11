package androidx.activity;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.window.OnBackInvokedDispatcher;
import androidx.p011lifecycle.InterfaceC0966y;
import androidx.p011lifecycle.Lifecycle$Event;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/activity/F;", "invoke", "()Landroidx/activity/F;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComponentActivity$onBackPressedDispatcher$2 extends Lambda implements p051dc.a {
    final /* synthetic */ o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentActivity$onBackPressedDispatcher$2(o oVar) {
        super(0);
        this.this$0 = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(o oVar) {
        try {
            super/*android.app.Activity*/.onBackPressed();
        } catch (IllegalStateException e10) {
            if (!kotlin.jvm.internal.h.b(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e10;
            }
        } catch (NullPointerException e11) {
            if (!kotlin.jvm.internal.h.b(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e11;
            }
        }
    }

    @Override // p051dc.a
    public final F invoke() {
        final F f10 = new F(new RunnableC0310m(this.this$0, 0));
        final o oVar = this.this$0;
        if (Build.VERSION.SDK_INT >= 33) {
            if (!kotlin.jvm.internal.h.b(Looper.myLooper(), Looper.getMainLooper())) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        o.access$addObserverForBackInvoker(oVar, f10);
                    }
                });
                return f10;
            }
            oVar.getLifecycle().a(new InterfaceC0966y() { // from class: androidx.activity.g
                @Override // androidx.p011lifecycle.InterfaceC0966y
                public final void onStateChanged(androidx.p011lifecycle.C c, Lifecycle$Event lifecycle$Event) {
                    if (lifecycle$Event == Lifecycle$Event.ON_CREATE) {
                        OnBackInvokedDispatcher onBackInvokedDispatcherB = D6.a.b(oVar);
                        F f11 = f10;
                        f11.f7430e = onBackInvokedDispatcherB;
                        f11.d(f11.f7432g);
                    }
                }
            });
        }
        return f10;
    }
}
