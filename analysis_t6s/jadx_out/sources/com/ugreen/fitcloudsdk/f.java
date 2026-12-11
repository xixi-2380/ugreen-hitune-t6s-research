package com.ugreen.fitcloudsdk;

import android.util.Log;
import com.topstep.fitcloud.sdk.v2.dfu.FcDfuManager$DfuState;
import io.netty.util.internal.StringUtil;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f28212b;

    public /* synthetic */ f(j jVar, int i3) {
        this.f28211a = i3;
        this.f28212b = jVar;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        Function1 function1;
        switch (this.f28211a) {
            case 0:
                A8.a aVar = (A8.a) obj;
                int i3 = aVar.f135a;
                j jVar = this.f28212b;
                if (i3 == 91) {
                    D.A(jVar.f28219b, null, null, new FitCloudModule$batteryChanged$1(jVar, null), 3);
                } else if (i3 != 93) {
                    Log.d("FitCloudModule", "耳机仓变化类型:" + aVar.f135a + StringUtil.COMMA + aVar.f136b);
                } else {
                    D.A(jVar.f28219b, null, null, new FitCloudModule$wallpaperChanged$1(jVar, null), 3);
                }
                break;
            default:
                p210q8.b bVar = (p210q8.b) obj;
                int i10 = bVar.f37431b;
                FcDfuManager$DfuState fcDfuManager$DfuState = bVar.f37430a;
                j jVar2 = this.f28212b;
                if (i10 > 0) {
                    Log.d("FitCloudModule", "设置壁纸进度" + fcDfuManager$DfuState + ' ' + i10);
                    Function1 function2 = jVar2.f28221e;
                    if (function2 != null) {
                        function2.invoke(new Integer(i10));
                    }
                }
                int i11 = g.f28213a[fcDfuManager$DfuState.ordinal()];
                if (i11 == 1) {
                    Function1 function3 = jVar2.f28222f;
                    if (function3 != null) {
                        function3.invoke(new Integer(0));
                    }
                } else if (i11 == 2 && (function1 = jVar2.f28222f) != null) {
                    function1.invoke(new Integer(1));
                }
                break;
        }
        return m.f33901a;
    }
}
