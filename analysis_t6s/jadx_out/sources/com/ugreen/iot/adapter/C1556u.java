package com.ugreen.iot.adapter;

import com.ugreen.iot.ui.dev.ManuallyAddDevActivity;

/* JADX INFO: renamed from: com.ugreen.iot.adapter.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1556u extends S1.c {
    public final /* synthetic */ int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1556u(Object obj, int i3) {
        super(3, false);
        this.c = i3;
        this.f28323d = obj;
    }

    @Override // S1.c
    public final int l(int i3) {
        switch (this.c) {
            case 0:
                return ((J) this.f28323d).getItemViewType(i3) == 0 ? 2 : 1;
            default:
                return i3 == ((ManuallyAddDevActivity) this.f28323d).f28506i.size() ? 2 : 1;
        }
    }
}
