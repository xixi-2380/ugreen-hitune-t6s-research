package androidx.fragment.app;

import android.view.View;
import android.view.Window;
import androidx.core.view.InterfaceC0889o;
import androidx.core.view.InterfaceC0897u;
import androidx.p011lifecycle.AbstractC0960s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class L extends S implements p069f0.c, p069f0.d, p055e0.m, p055e0.n, androidx.p011lifecycle.o0, androidx.activity.H, androidx.activity.result.l, androidx.p012savedstate.h, o0, InterfaceC0889o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M f12934e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(M m2) {
        super(m2);
        this.f12934e = m2;
    }

    @Override // androidx.fragment.app.o0
    public final void a(H h10) {
        this.f12934e.onAttachFragment(h10);
    }

    @Override // androidx.core.view.InterfaceC0889o
    public final void addMenuProvider(InterfaceC0897u interfaceC0897u) {
        this.f12934e.addMenuProvider(interfaceC0897u);
    }

    @Override // p069f0.c
    public final void addOnConfigurationChangedListener(androidx.core.util.a aVar) {
        this.f12934e.addOnConfigurationChangedListener(aVar);
    }

    @Override // p055e0.m
    public final void addOnMultiWindowModeChangedListener(androidx.core.util.a aVar) {
        this.f12934e.addOnMultiWindowModeChangedListener(aVar);
    }

    @Override // p055e0.n
    public final void addOnPictureInPictureModeChangedListener(androidx.core.util.a aVar) {
        this.f12934e.addOnPictureInPictureModeChangedListener(aVar);
    }

    @Override // p069f0.d
    public final void addOnTrimMemoryListener(androidx.core.util.a aVar) {
        this.f12934e.addOnTrimMemoryListener(aVar);
    }

    @Override // androidx.fragment.app.P
    public final View b(int i3) {
        return this.f12934e.findViewById(i3);
    }

    @Override // androidx.fragment.app.P
    public final boolean c() {
        Window window = this.f12934e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // androidx.activity.result.l
    public final androidx.activity.result.k getActivityResultRegistry() {
        return this.f12934e.getActivityResultRegistry();
    }

    @Override // androidx.p011lifecycle.C
    public final AbstractC0960s getLifecycle() {
        return this.f12934e.mFragmentLifecycleRegistry;
    }

    @Override // androidx.activity.H
    public final androidx.activity.F getOnBackPressedDispatcher() {
        return this.f12934e.getOnBackPressedDispatcher();
    }

    @Override // androidx.p012savedstate.h
    public final androidx.p012savedstate.f getSavedStateRegistry() {
        return this.f12934e.getSavedStateRegistry();
    }

    @Override // androidx.p011lifecycle.o0
    public final androidx.p011lifecycle.n0 getViewModelStore() {
        return this.f12934e.getViewModelStore();
    }

    @Override // androidx.core.view.InterfaceC0889o
    public final void removeMenuProvider(InterfaceC0897u interfaceC0897u) {
        this.f12934e.removeMenuProvider(interfaceC0897u);
    }

    @Override // p069f0.c
    public final void removeOnConfigurationChangedListener(androidx.core.util.a aVar) {
        this.f12934e.removeOnConfigurationChangedListener(aVar);
    }

    @Override // p055e0.m
    public final void removeOnMultiWindowModeChangedListener(androidx.core.util.a aVar) {
        this.f12934e.removeOnMultiWindowModeChangedListener(aVar);
    }

    @Override // p055e0.n
    public final void removeOnPictureInPictureModeChangedListener(androidx.core.util.a aVar) {
        this.f12934e.removeOnPictureInPictureModeChangedListener(aVar);
    }

    @Override // p069f0.d
    public final void removeOnTrimMemoryListener(androidx.core.util.a aVar) {
        this.f12934e.removeOnTrimMemoryListener(aVar);
    }
}
