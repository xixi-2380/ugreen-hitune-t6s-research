package com.ugreen.iot.viewModel;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1607a0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29193b;
    public final /* synthetic */ Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f29194d;

    public /* synthetic */ C1607a0(Object obj, Object obj2, Serializable serializable, int i3) {
        this.f29192a = i3;
        this.f29193b = obj;
        this.c = obj2;
        this.f29194d = serializable;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zEquals;
        switch (this.f29192a) {
            case 0:
                return LogViewModel$uploadLog$1.invokeSuspend$lambda$0((Function1) this.f29193b, (C1611c0) this.c, (ArrayList) this.f29194d, (File) obj);
            default:
                x0 x0Var = (x0) this.f29193b;
                String str = (String) this.c;
                String str2 = (String) this.f29194d;
                p008a9.a it = (p008a9.a) obj;
                kotlin.jvm.internal.h.g(it, "it");
                x0Var.getClass();
                if (str2 != null && str2.length() != 0) {
                    p022b9.g gVar = it.c;
                    String serialNo = gVar != null ? gVar.getSerialNo() : null;
                    if (serialNo == null) {
                        serialNo = "";
                    }
                    if (serialNo.length() > 0) {
                        zEquals = serialNo.equals(str2);
                    } else if (str != null) {
                        zEquals = true;
                    } else {
                        zEquals = true;
                    }
                } else if (str != null || str.length() == 0 || kotlin.jvm.internal.h.b(it.f7366a, str)) {
                    zEquals = true;
                } else {
                    zEquals = false;
                }
                return Boolean.valueOf(zEquals);
        }
    }
}
