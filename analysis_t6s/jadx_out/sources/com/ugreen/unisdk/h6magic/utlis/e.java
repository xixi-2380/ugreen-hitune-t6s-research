package com.ugreen.unisdk.h6magic.utlis;

import android.bluetooth.BluetoothDevice;
import com.jieli.jl_rcsp.model.base.BaseError;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.text.q;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p212qa.d, Ob.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f29944a;

    public /* synthetic */ e(Function1 function1) {
        this.f29944a = function1;
    }

    @Override // Ob.g
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        kotlin.jvm.internal.h.g(it, "it");
        this.f29944a.invoke(it);
    }

    @Override // p212qa.d
    public void k(BluetoothDevice bluetoothDevice, byte[] bArr) {
        Function1 function1 = this.f29944a;
        if (bArr == null || bArr.length == 0) {
            boolean z10 = l.f27667a;
            Log.e("FatFileHelper", "获取歌词颜色:返回数据为空");
            function1.invoke("");
            return;
        }
        String log = "歌词颜色：" + J.c.e0(bArr, true);
        kotlin.jvm.internal.h.g(log, "log");
        boolean z11 = l.f27667a;
        Log.e("FatFileHelper", log);
        Integer num = p195p6.a.y(bArr).f37475d;
        kotlin.jvm.internal.h.d(num);
        String log2 = "解析歌词颜色：".concat(String.format("#%08X", Arrays.copyOf(new Object[]{num}, 1)));
        kotlin.jvm.internal.h.g(log2, "log");
        Log.e("FatFileHelper", log2);
        String strSubstring = String.format("#%08X", Arrays.copyOf(new Object[]{num}, 1));
        if (q.z0(strSubstring, MqttTopic.MULTI_LEVEL_WILDCARD, false)) {
            strSubstring = strSubstring.substring(q.P0(strSubstring, '#', 0, 6) + 1);
            kotlin.jvm.internal.h.f(strSubstring, "substring(...)");
            if (strSubstring.length() >= 6) {
                String strSubstring2 = strSubstring.substring(strSubstring.length() - 6);
                kotlin.jvm.internal.h.f(strSubstring2, "substring(...)");
                strSubstring = MqttTopic.MULTI_LEVEL_WILDCARD.concat(strSubstring2);
            }
        }
        function1.invoke(strSubstring);
    }

    @Override // p212qa.d
    public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
        String log = "获取歌词颜色失败：" + (baseError != null ? baseError.getMessage() : null);
        kotlin.jvm.internal.h.g(log, "log");
        boolean z10 = l.f27667a;
        Log.e("FatFileHelper", log);
        this.f29944a.invoke("");
    }
}
