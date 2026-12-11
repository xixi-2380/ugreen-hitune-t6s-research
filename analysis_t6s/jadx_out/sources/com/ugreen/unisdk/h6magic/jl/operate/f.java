package com.ugreen.unisdk.h6magic.jl.operate;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import com.jieli.jl_rcsp.model.base.BaseError;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements p212qa.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte f29925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f29926b;
    public final /* synthetic */ p185oa.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f29927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f29929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p257ua.a f29930g;

    public f(byte b10, int i3, int i10, Context context, c cVar, String str, p185oa.b bVar, p257ua.a aVar) {
        this.f29925a = b10;
        this.f29926b = cVar;
        this.c = bVar;
        this.f29927d = str;
        this.f29928e = i3;
        this.f29929f = i10;
        this.f29930g = aVar;
    }

    @Override // p212qa.d
    public final void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        p212qa.c cVarY = bArr != null ? p195p6.a.y(bArr) : null;
        Handler handler = g.f29931a;
        g.c("设置壁纸序号：成功 mode: " + ((int) this.f29925a) + ", receiveData type: " + (cVarY != null ? cVarY.c : null) + ", data: " + cVarY);
        byte b10 = this.f29925a;
        if (b10 == 1) {
            g.b(this.f29926b, this.c, b10, this.f29927d, this.f29928e, this.f29929f, this.f29930g);
        }
    }

    @Override // p212qa.d
    public final void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        Handler handler = g.f29931a;
        g.c("设置壁纸序号失败：" + (baseError != null ? baseError.getMessage() : null));
        Integer numValueOf = baseError != null ? Integer.valueOf(baseError.getCode()) : null;
        h.d(numValueOf);
        this.f29930g.onError(numValueOf.intValue());
    }
}
