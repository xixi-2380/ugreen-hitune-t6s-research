package androidx.p011lifecycle;

import C0.a;
import C0.c;
import D0.b;
import com.google.common.reflect.x;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f13216a;

    public m0(o0 o0Var) {
        n0 store = o0Var.getViewModelStore();
        boolean z10 = o0Var instanceof InterfaceC0956n;
        k0 factory = z10 ? ((InterfaceC0956n) o0Var).getDefaultViewModelProviderFactory() : b.f791a;
        c defaultCreationExtras = z10 ? ((InterfaceC0956n) o0Var).getDefaultViewModelCreationExtras() : a.f521b;
        h.g(store, "store");
        h.g(factory, "factory");
        h.g(defaultCreationExtras, "defaultCreationExtras");
        this.f13216a = new x(store, factory, defaultCreationExtras);
    }
}
