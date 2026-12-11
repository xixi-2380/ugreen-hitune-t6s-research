package com.ugreen.iot.ui.permission;

import kotlin.jvm.functions.Function1;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f28818b;

    public /* synthetic */ a(f fVar, int i3) {
        this.f28817a = i3;
        this.f28818b = fVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i3 = this.f28817a;
        ((Boolean) obj).booleanValue();
        switch (i3) {
            case 0:
                this.f28818b.i();
                break;
            default:
                this.f28818b.i();
                break;
        }
        return m.f33901a;
    }
}
