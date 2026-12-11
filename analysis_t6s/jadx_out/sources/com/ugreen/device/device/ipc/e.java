package com.ugreen.device.device.ipc;

import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import p022b9.j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28169a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f28170b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e(a aVar, Function1 function1) {
        this.c = aVar;
        this.f28170b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object objM708constructorimpl;
        int i3 = this.f28169a;
        Object obj2 = this.c;
        Function1 function1 = this.f28170b;
        switch (i3) {
            case 0:
                return Boolean.valueOf(ID500ProBleServerImpl$request$2$1$responseJob$1.invokeSuspend$lambda$1((a) obj2, function1, (byte[]) obj));
            default:
                ArrayList arrayList = (ArrayList) obj2;
                b packet = (b) obj;
                h.g(packet, "packet");
                byte[] bArr = packet.f28168d;
                boolean z10 = false;
                if (bArr != null) {
                    if (bArr.length < 4) {
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new IllegalArgumentException("bytes size < 5")));
                    } else {
                        byte b10 = bArr[0];
                        byte b11 = bArr[1];
                        byte b12 = bArr[2];
                        byte b13 = bArr[3];
                        if (b13 == ((byte) 0)) {
                            objM708constructorimpl = Result.m708constructorimpl(new g(b10, b11, b12, null, 0, false));
                        } else {
                            int i10 = b13 & 255;
                            if (bArr.length < i10 + 6) {
                                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(new IllegalArgumentException("bytes size < 5 + ssidLength")));
                            } else {
                                int i11 = i10 + 4;
                                objM708constructorimpl = Result.m708constructorimpl(new g(b10, b11, b12, new String(p.m0(4, i11, bArr), kotlin.text.c.f35000a), bArr[i11], bArr[i10 + 5] == 1));
                            }
                        }
                    }
                    String str = null;
                    if (Result.m714isFailureimpl(objM708constructorimpl)) {
                        objM708constructorimpl = null;
                    }
                    g gVar = (g) objM708constructorimpl;
                    if (gVar != null) {
                        boolean z11 = l.f27667a;
                        Log.i("ID500ProBleServer", "getWifiList packet: " + gVar);
                        String str2 = gVar.f28174d;
                        if (str2 != null && !q.N0(str2)) {
                            str = str2;
                        }
                        if (str != null) {
                            j jVar = new j(gVar.f28175e, str, "", gVar.f28176f);
                            function1.invoke(jVar);
                            arrayList.add(jVar);
                        }
                        if (gVar.f28172a == ((byte) 1)) {
                            z10 = true;
                        }
                    }
                }
                return Boolean.valueOf(z10);
        }
    }

    public /* synthetic */ e(ArrayList arrayList, Function1 function1) {
        this.f28170b = function1;
        this.c = arrayList;
    }
}
