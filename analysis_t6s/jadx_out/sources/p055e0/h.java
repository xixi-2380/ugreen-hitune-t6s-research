package p055e0;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.collection.D;
import androidx.core.view.AbstractC0880j0;
import androidx.core.view.InterfaceC0887n;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.E;
import androidx.p011lifecycle.Lifecycle$State;
import androidx.p011lifecycle.X;
import androidx.p011lifecycle.Z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends Activity implements C, InterfaceC0887n {
    private final D extraDataMap = new D(0);
    private final E lifecycleRegistry = new E(this);

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "window.decorView");
        if (AbstractC0880j0.a(decorView, event)) {
            return true;
        }
        return AbstractC0880j0.b(this, decorView, this, event);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.h.f(decorView, "window.decorView");
        if (AbstractC0880j0.a(decorView, event)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(event);
    }

    public <T extends g> T getExtraData(Class<T> extraDataClass) {
        kotlin.jvm.internal.h.g(extraDataClass, "extraDataClass");
        if (this.extraDataMap.get(extraDataClass) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    public AbstractC0960s getLifecycle() {
        return this.lifecycleRegistry;
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i3 = Z.f13183b;
        X.b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.h.g(outState, "outState");
        this.lifecycleRegistry.h(Lifecycle$State.CREATED);
        super.onSaveInstanceState(outState);
    }

    public void putExtraData(g extraData) {
        kotlin.jvm.internal.h.g(extraData, "extraData");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0021  */
    /* JADX WARN: Code duplicated, block: B:28:0x0045  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean shouldDumpInternalState(String[] strArr) {
        boolean z10 = false;
        if (strArr != null && strArr.length != 0) {
            String str = strArr[0];
            switch (str.hashCode()) {
                case -645125871:
                    if (str.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                        z10 = true;
                    }
                    break;
                case 100470631:
                    if (str.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            z10 = true;
                        }
                    }
                    break;
                case 472614934:
                    if (str.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            z10 = true;
                        }
                    }
                    break;
                case 1159329357:
                    if (str.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                        z10 = true;
                    }
                    break;
                case 1455016274:
                    if (str.equals("--autofill") && Build.VERSION.SDK_INT >= 26) {
                        z10 = true;
                    }
                    break;
            }
        }
        return !z10;
    }

    @Override // androidx.core.view.InterfaceC0887n
    public boolean superDispatchKeyEvent(KeyEvent event) {
        kotlin.jvm.internal.h.g(event, "event");
        return super.dispatchKeyEvent(event);
    }
}
