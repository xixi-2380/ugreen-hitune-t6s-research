package N7;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.H;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends H {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f3766b;

    public e(b tabScreen) {
        kotlin.jvm.internal.h.g(tabScreen, "tabScreen");
        this.f3766b = tabScreen;
    }

    @Override // androidx.fragment.app.H, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.h.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        b bVar = this.f3766b;
        bVar.getClass();
        c cVar = (c) bVar.f3759b.get();
        if (cVar != null) {
            ((m) cVar).onConfigurationChanged(newConfig);
        }
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        return this.f3766b;
    }

    @Override // androidx.fragment.app.H
    public final void onPause() {
        d eventEmitter$react_native_screens_release = this.f3766b.getEventEmitter$react_native_screens_release();
        int i3 = eventEmitter$react_native_screens_release.f3202a;
        J.c.e(i3, "onWillDisappear");
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).dispatchEvent(new O7.a(UIManagerHelper.getSurfaceId((ReactContext) eventEmitter$react_native_screens_release.f3203b), i3, 3));
        super.onPause();
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        d eventEmitter$react_native_screens_release = this.f3766b.getEventEmitter$react_native_screens_release();
        int i3 = eventEmitter$react_native_screens_release.f3202a;
        J.c.e(i3, "onDidAppear");
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).dispatchEvent(new O7.a(UIManagerHelper.getSurfaceId((ReactContext) eventEmitter$react_native_screens_release.f3203b), i3, 0));
        super.onResume();
    }

    @Override // androidx.fragment.app.H
    public final void onStart() {
        d eventEmitter$react_native_screens_release = this.f3766b.getEventEmitter$react_native_screens_release();
        int i3 = eventEmitter$react_native_screens_release.f3202a;
        J.c.e(i3, "onWillAppear");
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).dispatchEvent(new O7.a(UIManagerHelper.getSurfaceId((ReactContext) eventEmitter$react_native_screens_release.f3203b), i3, 2));
        super.onStart();
    }

    @Override // androidx.fragment.app.H
    public final void onStop() {
        d eventEmitter$react_native_screens_release = this.f3766b.getEventEmitter$react_native_screens_release();
        int i3 = eventEmitter$react_native_screens_release.f3202a;
        J.c.e(i3, "onDidDisappear");
        ((EventDispatcher) eventEmitter$react_native_screens_release.c).dispatchEvent(new O7.a(UIManagerHelper.getSurfaceId((ReactContext) eventEmitter$react_native_screens_release.f3203b), i3, 1));
        super.onStop();
    }
}
