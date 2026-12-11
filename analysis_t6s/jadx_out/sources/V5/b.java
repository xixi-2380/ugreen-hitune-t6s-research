package V5;

import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.ocetnik.timer.BackgroundTimerModule;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BackgroundTimerModule f5303b;

    public b(BackgroundTimerModule backgroundTimerModule, int i3) {
        this.f5303b = backgroundTimerModule;
        this.f5302a = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BackgroundTimerModule backgroundTimerModule = this.f5303b;
        if (backgroundTimerModule.getReactApplicationContext().hasActiveCatalystInstance()) {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) backgroundTimerModule.getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("backgroundTimer.timeout", Integer.valueOf(this.f5302a));
        }
    }
}
