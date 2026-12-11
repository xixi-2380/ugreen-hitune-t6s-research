package Hb;

import android.app.Activity;
import io.mimi.sdk.testflow.steps.TitleSubtitleHeaderSection;
import io.mimi.sdk.ux.flow.m;
import io.mimi.sdk.ux.flow.q;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends m {
    public final b j;
    public final InterfaceC1944d k;

    public a(b bVar) {
        super(bVar.f2529a);
        this.j = bVar;
        this.k = k.f33897a.b(TitleSubtitleHeaderSection.class);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final boolean a() {
        q qVar = this.f32591a;
        if (qVar != null) {
            return qVar.f32597b;
        }
        return true;
    }

    @Override // io.mimi.sdk.ux.flow.p
    public InterfaceC1944d f() {
        return this.k;
    }

    @Override // io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        h.g(activity, "activity");
        super.h(activity, aVar, aVar2, aVar3);
        TitleSubtitleHeaderSection titleSubtitleHeaderSection = aVar instanceof TitleSubtitleHeaderSection ? (TitleSubtitleHeaderSection) aVar : null;
        if (titleSubtitleHeaderSection != null) {
            titleSubtitleHeaderSection.d(this.j.f2530b);
        }
    }
}
