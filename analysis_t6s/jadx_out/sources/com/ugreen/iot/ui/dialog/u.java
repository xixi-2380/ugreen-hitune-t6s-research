package com.ugreen.iot.ui.dialog;

import androidx.fragment.app.AbstractC0924k0;
import com.ugreen.data.EnvData;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1638w;
import com.ugreen.iot.viewModel.C1640y;
import com.ugreen.uikit.dialog.J;
import com.ugreen.uikit.dialog.UActionSheet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.iot.base.f f28648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p051dc.a f28649b;
    public final Lazy c = kotlin.d.b(new s(this, 0));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f28650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28651e;

    public u(com.ugreen.iot.base.f fVar, p051dc.a aVar) {
        this.f28648a = fVar;
        this.f28649b = aVar;
    }

    public static ArrayList c(EnvData envData, String str, List list) {
        ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EnvData envData2 = (EnvData) it.next();
            arrayList.add(new com.ugreen.uikit.dialog.A(envData2.getCountry(), 0, D0.c.l((kotlin.jvm.internal.h.b(str, "zh") || kotlin.jvm.internal.h.b(str, "zh-Hans")) ? envData2.getCountry() : envData2.getCountryEn(), "  (", envData2.getCountryId(), ")"), kotlin.jvm.internal.h.b(envData2.getCountry(), envData != null ? envData.getCountry() : null), 18));
        }
        return arrayList;
    }

    public final C1640y a() {
        return (C1640y) this.c.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlinx.coroutines.x0] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, kotlinx.coroutines.x0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.util.LinkedHashMap, java.util.Map] */
    public final void b() {
        com.ugreen.iot.base.f fVar = this.f28648a;
        if (fVar.isFinishing() || fVar.isDestroyed() || this.f28650d) {
            return;
        }
        this.f28650d = true;
        String str = fVar.f28354e;
        a().o("");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        List list = ((C1638w) a().l()).f29271a;
        int iM = kotlin.collections.E.M(kotlin.collections.u.h0(list));
        if (iM < 16) {
            iM = 16;
        }
        ?? linkedHashMap = new LinkedHashMap(iM);
        for (Object obj : list) {
            linkedHashMap.put(((EnvData) obj).getCountry(), obj);
        }
        ref$ObjectRef.element = linkedHashMap;
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        UActionSheet uActionSheetA = J.a(c(((C1638w) a().l()).f29272b, str, ((C1638w) a().l()).f29271a), null, R.string.select_country_region, null, UActionSheet.Mode.INSTANT, 2650);
        ref$ObjectRef2.element = com.ugreen.iot.base.f.h(fVar, a().f29202f, new EnvDialogController$show$1$1(ref$ObjectRef, uActionSheetA, this, str, null));
        ref$ObjectRef3.element = com.ugreen.iot.base.f.f(fVar, a().f29204h, new EnvDialogController$show$1$2(this, uActionSheetA, null));
        AbstractC0924k0 supportFragmentManager = fVar.getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        UActionSheet.J(uActionSheetA, supportFragmentManager, fVar, new com.ugreen.aiaudio.core.f(this, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3, 2), 2);
    }
}
