package com.ugreen.iot.ui.fragment.datamanager;

import com.ugreen.db.room.base.model.datamanager.DMFile;
import com.ugreen.iot.adapter.C1546j;
import com.ugreen.iot.adapter.C1560y;
import com.ugreen.iot.viewModel.C1630n;
import com.ugreen.iot.viewModel.V;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.p f28691b;

    public /* synthetic */ b(com.ugreen.iot.base.p pVar, int i3) {
        this.f28690a = i3;
        this.f28691b = pVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f28690a) {
            case 0:
                DataManagerFragment dataManagerFragment = (DataManagerFragment) this.f28691b;
                ((Integer) obj).getClass();
                kotlin.jvm.internal.h.g((DMFile) obj2, "<unused var>");
                C1630n c1630nU = dataManagerFragment.u();
                C1546j c1546j = dataManagerFragment.f28686i;
                if (c1546j == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                c1630nU.f29248e.d(Integer.valueOf(c1546j.f28300h.size()), "selectCountFlow");
                dataManagerFragment.w();
                break;
                break;
            default:
                LanguagePackFragment languagePackFragment = (LanguagePackFragment) this.f28691b;
                ((Integer) obj).getClass();
                kotlin.jvm.internal.h.g((p048d9.a) obj2, "<unused var>");
                V vU = languagePackFragment.u();
                C1560y c1560y = languagePackFragment.f28687i;
                if (c1560y == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                vU.n(c1560y.f28334g.size());
                break;
                break;
        }
        return kotlin.m.f33901a;
    }
}
