package io.mimi.sdk.ux.flow;

import android.app.Activity;
import io.mimi.sdk.ux.flow.view.FooterSection;
import io.mimi.sdk.ux.flow.view.HeaderSection;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class m extends p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f32581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final InterfaceC1944d f32582i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n data) {
        super(data.f32583a);
        kotlin.jvm.internal.h.g(data, "data");
        this.f32581h = data;
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        lVar.b(TitleHeaderSection.class);
        this.f32582i = lVar.b(ButtonFooterSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public InterfaceC1944d e() {
        return this.f32582i;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        kotlin.jvm.internal.h.g(activity, "activity");
        super.h(activity, aVar, aVar2, aVar3);
        HeaderSection headerSection = aVar instanceof HeaderSection ? (HeaderSection) aVar : null;
        n nVar = this.f32581h;
        if (headerSection != null) {
            headerSection.c(nVar.f32584b);
            headerSection.b(nVar.f32585d);
        }
        FooterSection footerSection = aVar3 instanceof FooterSection ? (FooterSection) aVar3 : null;
        if (footerSection != null) {
            footerSection.d(nVar.c);
            footerSection.c(nVar.f32586e != null);
            footerSection.b(new p051dc.a() { // from class: io.mimi.sdk.ux.flow.SimpleStep$onCreate$2$1
                {
                    super(0);
                }

                @Override // p051dc.a
                public /* bridge */ /* synthetic */ Object invoke() {
                    m701invoke();
                    return kotlin.m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m701invoke() {
                    k kVar;
                    p051dc.a aVar4 = this.this$0.f32581h.f32586e;
                    if (aVar4 == null || (kVar = (k) aVar4.invoke()) == null) {
                        return;
                    }
                    this.this$0.d().j(kVar);
                }
            });
        }
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final String toString() {
        return this.f32581h.toString();
    }
}
