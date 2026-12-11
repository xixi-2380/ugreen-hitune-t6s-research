package com.ugreen.fitcloudsdk;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "Lkotlin/m;", "invoke", "(Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class FitCloudModule$scan$2 extends Lambda implements Function1 {
    final /* synthetic */ Function2 $onFcScan;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FitCloudModule$scan$2(Function2 function2) {
        super(1);
        this.$onFcScan = function2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return m.f33901a;
    }

    public final void invoke(Throwable th) {
        Log.d("FitCloudModule", "扫描设备错误：" + th);
        th.printStackTrace();
        this.$onFcScan.invoke(null, th);
    }
}
