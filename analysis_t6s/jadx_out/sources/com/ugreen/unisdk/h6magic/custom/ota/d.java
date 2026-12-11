package com.ugreen.unisdk.h6magic.custom.ota;

import android.bluetooth.BluetoothDevice;
import com.bumptech.glide.load.resource.bitmap.y;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.webview.refactor.j;
import java.util.Arrays;
import kotlin.jvm.internal.h;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements p212qa.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f29883b;
    public final /* synthetic */ y c;

    public /* synthetic */ d(g gVar, y yVar, int i3) {
        this.f29882a = i3;
        this.f29883b = gVar;
        this.c = yVar;
    }

    @Override // p212qa.d
    public final void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        int i3 = this.f29882a;
        g gVar = this.f29883b;
        switch (i3) {
            case 0:
                gVar.getClass();
                g.c("发送校验命令 success......");
                y yVar = this.c;
                if (bArr != null && bArr.length != 0) {
                    if (bArr.length < 3) {
                        throw new IllegalArgumentException("无效的响应长度");
                    }
                    byte b10 = bArr[0];
                    if (b10 != -93) {
                        throw new IllegalArgumentException(String.format("非校验响应命令，实际命令码：0x%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1)).toString());
                    }
                    if (bArr[1] != 1) {
                        throw new IllegalArgumentException("长度字段异常，预期1字节");
                    }
                    byte b11 = bArr[2];
                    if (b11 == 0) {
                        g.c("校验成功");
                        boolean z10 = l.f27667a;
                        Log.e("FatFileHelper", "OTA成功");
                        ((j) yVar.c).invoke(1);
                        return;
                    }
                    if (b11 != 1) {
                        throw new IllegalArgumentException(B.b(bArr[2], "无效的状态码："));
                    }
                }
                yVar.y(1010, "校验失败");
                return;
            default:
                gVar.getClass();
                g.c("发送文件头 success......");
                return;
        }
    }

    @Override // p212qa.d
    public final void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        switch (this.f29882a) {
            case 0:
                y yVar = this.c;
                if (baseError != null) {
                    int code = baseError.getCode();
                    String message = baseError.getMessage();
                    h.f(message, "getMessage(...)");
                    yVar.y(code, message);
                } else {
                    yVar.y(1009, "OTA 发送校验命令失败。");
                }
                break;
            default:
                y yVar2 = this.c;
                if (baseError != null) {
                    int code2 = baseError.getCode();
                    String message2 = baseError.getMessage();
                    h.f(message2, "getMessage(...)");
                    yVar2.y(code2, message2);
                } else {
                    yVar2.y(1002, "OTA 文件头发送失败。");
                }
                break;
        }
    }
}
