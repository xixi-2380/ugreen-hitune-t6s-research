package com.ugreen.iot.viewModel;

import com.ugreen.data.DeviceBean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class Q implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T f29152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f29153b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DeviceBean f29154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f29155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f29156f;

    public /* synthetic */ Q(T t3, boolean z10, String str, DeviceBean deviceBean, Ref$BooleanRef ref$BooleanRef, String str2) {
        this.f29152a = t3;
        this.f29153b = z10;
        this.c = str;
        this.f29154d = deviceBean;
        this.f29155e = ref$BooleanRef;
        this.f29156f = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return HomeViewModel$refreshDeviceStates$1.invokeSuspend$lambda$1$lambda$0(this.f29152a, this.f29153b, this.c, this.f29154d, this.f29155e, this.f29156f, ((Boolean) obj).booleanValue());
    }
}
