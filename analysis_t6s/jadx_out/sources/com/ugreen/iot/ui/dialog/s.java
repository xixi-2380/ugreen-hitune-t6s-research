package com.ugreen.iot.ui.dialog;

import androidx.p011lifecycle.n0;
import com.ugreen.iot.viewModel.C1640y;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements p051dc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f28645b;

    public /* synthetic */ s(u uVar, int i3) {
        this.f28644a = i3;
        this.f28645b = uVar;
    }

    @Override // p051dc.a
    public final Object invoke() {
        switch (this.f28644a) {
            case 0:
                com.ugreen.iot.base.f fVar = this.f28645b.f28648a;
                C0.d factory = C1640y.f29289l;
                kotlin.jvm.internal.h.g(factory, "factory");
                n0 store = fVar.getViewModelStore();
                C0.c defaultCreationExtras = fVar.getDefaultViewModelCreationExtras();
                kotlin.jvm.internal.h.g(store, "store");
                kotlin.jvm.internal.h.g(defaultCreationExtras, "defaultCreationExtras");
                com.google.common.reflect.x xVar = new com.google.common.reflect.x(store, factory, defaultCreationExtras);
                InterfaceC1944d interfaceC1944dF = ve.a.F(C1640y.class);
                String strV = interfaceC1944dF.v();
                if (strV != null) {
                    return (C1640y) xVar.t(interfaceC1944dF, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strV));
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            default:
                this.f28645b.f28651e = false;
                return kotlin.m.f33901a;
        }
    }
}
