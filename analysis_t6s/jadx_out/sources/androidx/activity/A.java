package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class A {
    private final CopyOnWriteArrayList<InterfaceC0300c> cancellables = new CopyOnWriteArrayList<>();
    private p051dc.a enabledChangedCallback;
    private boolean isEnabled;

    public A(boolean z10) {
        this.isEnabled = z10;
    }

    public final void addCancellable(InterfaceC0300c cancellable) {
        kotlin.jvm.internal.h.g(cancellable, "cancellable");
        this.cancellables.add(cancellable);
    }

    public final p051dc.a getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    public abstract void handleOnBackPressed();

    public void handleOnBackProgressed(C0299b backEvent) {
        kotlin.jvm.internal.h.g(backEvent, "backEvent");
    }

    public void handleOnBackStarted(C0299b backEvent) {
        kotlin.jvm.internal.h.g(backEvent, "backEvent");
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((InterfaceC0300c) it.next()).cancel();
        }
    }

    public final void removeCancellable(InterfaceC0300c cancellable) {
        kotlin.jvm.internal.h.g(cancellable, "cancellable");
        this.cancellables.remove(cancellable);
    }

    public final void setEnabled(boolean z10) {
        this.isEnabled = z10;
        p051dc.a aVar = this.enabledChangedCallback;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(p051dc.a aVar) {
        this.enabledChangedCallback = aVar;
    }

    public void handleOnBackCancelled() {
    }
}
