package com.ugreen.iot.ui.fragment.datamanager;

import androidx.p011lifecycle.A;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements w7.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SmartRefreshLayout f28688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.p f28689b;

    public /* synthetic */ a(com.ugreen.iot.base.p pVar, SmartRefreshLayout smartRefreshLayout) {
        this.f28689b = pVar;
        this.f28688a = smartRefreshLayout;
    }

    @Override // w7.d
    public void a(p245t7.d dVar) {
        LanguagePackFragment languagePackFragment = (LanguagePackFragment) this.f28689b;
        D.A(A.h(languagePackFragment), null, null, new LanguagePackFragment$initView$1$3$1$1(languagePackFragment, this.f28688a, null), 3);
    }

    public void b(p245t7.d dVar) {
        DataManagerFragment dataManagerFragment = (DataManagerFragment) this.f28689b;
        D.A(A.h(dataManagerFragment), null, null, new DataManagerFragment$initView$1$3$1$1(dataManagerFragment, this.f28688a, null), 3);
    }
}
