package V5;

import com.facebook.react.bridge.LifecycleEventListener;
import com.ocetnik.timer.BackgroundTimerModule;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements LifecycleEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BackgroundTimerModule f5301a;

    public a(BackgroundTimerModule backgroundTimerModule) {
        this.f5301a = backgroundTimerModule;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostDestroy() {
        BackgroundTimerModule backgroundTimerModule = this.f5301a;
        if (backgroundTimerModule.wakeLock.isHeld()) {
            backgroundTimerModule.wakeLock.release();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public final void onHostResume() {
    }
}
