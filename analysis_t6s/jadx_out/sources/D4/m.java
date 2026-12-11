package D4;

import C4.G;
import android.hardware.display.DisplayManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements l, DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayManager f881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f882b;

    public m(DisplayManager displayManager) {
        this.f881a = displayManager;
    }

    @Override // D4.l
    public final void a(k kVar) {
        this.f882b = kVar;
        Handler handlerI = G.i(null);
        DisplayManager displayManager = this.f881a;
        displayManager.registerDisplayListener(this, handlerI);
        kVar.e(displayManager.getDisplay(0));
    }

    @Override // D4.l
    public final void b() {
        this.f881a.unregisterDisplayListener(this);
        this.f882b = null;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i3) {
        k kVar = this.f882b;
        if (kVar == null || i3 != 0) {
            return;
        }
        kVar.e(this.f881a.getDisplay(0));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i3) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i3) {
    }
}
