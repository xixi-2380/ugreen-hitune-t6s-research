package com.ugreen.unisdk.h6magic.utlis;

import androidx.p011lifecycle.AbstractC0960s;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.C0963v;
import androidx.p011lifecycle.InterfaceC0949g;
import com.ugreen.aiaudio.vendor.sparkchain.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements InterfaceC0949g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0960s f29954b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(Object obj, AbstractC0960s abstractC0960s, int i3) {
        this.f29953a = i3;
        this.c = obj;
        this.f29954b = abstractC0960s;
    }

    @Override // androidx.p011lifecycle.InterfaceC0949g
    public final void onDestroy(C c) {
        switch (this.f29953a) {
            case 0:
                if (a.j == ((C0963v) this.c)) {
                    a.j = null;
                }
                this.f29954b.c(this);
                break;
            default:
                p102ha.a.f30827g.remove((B) this.c);
                this.f29954b.c(this);
                break;
        }
    }
}
