package io.mimi.sdk.testflow.steps.setup.testtype;

import Db.C0193v;
import Db.h0;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import io.mimi.sdk.testflow.activity.TestType;
import io.mimi.sdk.ux.flow.i;
import io.mimi.sdk.ux.flow.n;
import io.mimi.sdk.ux.flow.q;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.E;
import kotlin.collections.p;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.InterfaceC1944d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends Hb.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f32466l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function1 f32467m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC1944d f32468n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h0 f32469o;

    /* JADX WARN: Illegal instructions before constructor call */
    public h(Context ctx, ArrayList arrayList, Function1 function1) {
        kotlin.jvm.internal.h.g(ctx, "ctx");
        String string = ctx.getString(R.string.mimi_flow_setup_title);
        kotlin.jvm.internal.h.f(string, "ctx.getString(R.string.mimi_flow_setup_title)");
        super(new Hb.b(new n(new q(string, 4), null, null, 30)));
        this.f32466l = arrayList;
        this.f32467m = function1;
        this.f32468n = k.f33897a.b(TestTypeListContentSection.class);
        this.f32469o = new h0(1);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d b() {
        return this.f32468n;
    }

    @Override // io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d e() {
        return null;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.p
    public final InterfaceC1944d f() {
        return null;
    }

    @Override // Hb.a, io.mimi.sdk.ux.flow.m, io.mimi.sdk.ux.flow.p
    public final void h(Activity activity, io.mimi.sdk.ux.flow.view.a aVar, io.mimi.sdk.ux.flow.view.a aVar2, io.mimi.sdk.ux.flow.view.a aVar3) {
        List listQ0;
        super.h(activity, aVar, aVar2, aVar3);
        kotlin.jvm.internal.h.e(aVar2, "null cannot be cast to non-null type io.mimi.sdk.testflow.steps.setup.testtype.TestTypeListContentSection");
        Function1 function1 = new Function1() { // from class: io.mimi.sdk.testflow.steps.setup.testtype.TestTypeListStep$onCreate$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((TestType) obj);
                return m.f33901a;
            }

            public final void invoke(TestType it) {
                kotlin.jvm.internal.h.g(it, "it");
                this.this$0.f32467m.invoke(it);
                this.this$0.d().j(i.f32578a);
            }
        };
        ArrayList testTypeList = this.f32466l;
        kotlin.jvm.internal.h.g(testTypeList, "testTypeList");
        View viewB = ((TestTypeListContentSection) aVar2).b();
        RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.testTypeRv, viewB);
        if (recyclerView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewB.getResources().getResourceName(R.id.testTypeRv)));
        }
        boolean zIsEmpty = testTypeList.isEmpty();
        if (zIsEmpty) {
            listQ0 = testTypeList;
            listQ0 = p.Q0(TestType.values());
        }
        if (zIsEmpty) {
            function1 = null;
        }
        recyclerView.setAdapter(new f(function1, listQ0));
        io.mimi.sdk.ux.widget.adapter.b.b(recyclerView);
    }

    @Override // io.mimi.sdk.ux.flow.p
    public final void o() {
        h0 h0Var = this.f32469o;
        h0Var.getClass();
        ((io.mimi.sdk.core.internal.analytics.d) h0Var.f1012a).a(new C0193v(com.facebook.imagepipeline.nativecode.b.q0("io.mimi.sdk.testflow", E.J())), null);
    }
}
