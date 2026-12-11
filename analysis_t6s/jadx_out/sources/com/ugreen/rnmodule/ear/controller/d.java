package com.ugreen.rnmodule.ear.controller;

import com.swmansion.rnscreens.Y;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements p051dc.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qd.m f29527a;

    public /* synthetic */ d(Qd.m mVar) {
        this.f29527a = mVar;
    }

    @Override // p051dc.p
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        j jVar;
        Qd.m mVar = this.f29527a;
        String dataMac = (String) obj;
        byte[] data = (byte[]) obj3;
        kotlin.jvm.internal.h.g(dataMac, "dataMac");
        kotlin.jvm.internal.h.g((String) obj2, "<unused var>");
        kotlin.jvm.internal.h.g(data, "data");
        Qd.m.i("onData: " + kotlin.collections.p.D0(data, "", new e(0)));
        ArrayList arrayList = new ArrayList(data.length);
        for (byte b10 : data) {
            arrayList.add(Integer.valueOf(b10 & 255));
        }
        int[] iArrD1 = kotlin.collections.s.d1(arrayList);
        Y y6 = (Y) mVar.c;
        if (y6 != null) {
            m mVar2 = (m) y6.f26121b;
            String str = "salver onData received: " + iArrD1.length + " bytes";
            mVar2.getClass();
            m.m(str);
            if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
            }
            S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
            if (aVar != null && (jVar = aVar.c) != null) {
                jVar.invoke(dataMac, iArrD1);
            }
        }
        return kotlin.m.f33901a;
    }
}
