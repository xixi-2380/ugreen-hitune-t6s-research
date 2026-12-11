package androidx.activity;

/* JADX INFO: renamed from: androidx.activity.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0310m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7475b;

    public /* synthetic */ RunnableC0310m(Object obj, int i3) {
        this.f7474a = i3;
        this.f7475b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7474a) {
            case 0:
                ComponentActivity$onBackPressedDispatcher$2.invoke$lambda$0((o) this.f7475b);
                return;
            case 1:
                ((androidx.fragment.app.M) this.f7475b).invalidateMenu();
                return;
            case 2:
                ViewTreeObserverOnDrawListenerC0308k viewTreeObserverOnDrawListenerC0308k = (ViewTreeObserverOnDrawListenerC0308k) this.f7475b;
                Runnable runnable = viewTreeObserverOnDrawListenerC0308k.f7471b;
                if (runnable != null) {
                    runnable.run();
                    viewTreeObserverOnDrawListenerC0308k.f7471b = null;
                    return;
                }
                return;
            case 3:
                p.a((p) this.f7475b);
                return;
            default:
                w wVar = (w) this.f7475b;
                synchronized (wVar.c) {
                    wVar.f7507e = false;
                    if (wVar.f7506d == 0 && !wVar.f7508f) {
                        wVar.f7505b.invoke();
                        wVar.a();
                    }
                    break;
                }
                return;
        }
    }
}
