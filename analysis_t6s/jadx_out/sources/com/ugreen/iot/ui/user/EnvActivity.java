package com.ugreen.iot.ui.user;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.R0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1640y;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/user/EnvActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EnvActivity extends com.ugreen.iot.base.f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f28878l = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Eb.a f28879i;
    public final I2.b j;
    public com.ugreen.iot.adapter.r k;

    public EnvActivity() {
        final p051dc.a aVar = null;
        this.j = new I2.b(kotlin.jvm.internal.k.f33897a.b(C1640y.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.EnvActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new com.ugreen.iot.ui.fragment.datamanager.j(8), new p051dc.a() { // from class: com.ugreen.iot.ui.user.EnvActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar2 = aVar;
                return (aVar2 == null || (cVar = (C0.c) aVar2.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
    }

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_env, (ViewGroup) null, false);
        int i3 = R.id.ed_search;
        EditText editText = (EditText) p095h3.d.t(R.id.ed_search, viewInflate);
        if (editText != null) {
            i3 = R.id.iv_search;
            if (((ImageView) p095h3.d.t(R.id.iv_search, viewInflate)) != null) {
                LinearLayout linearLayout = (LinearLayout) viewInflate;
                i3 = R.id.rv_env;
                RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rv_env, viewInflate);
                if (recyclerView != null) {
                    i3 = R.id.tv_title_name;
                    TextView textView = (TextView) p095h3.d.t(R.id.tv_title_name, viewInflate);
                    if (textView != null) {
                        this.f28879i = new Eb.a(linearLayout, editText, recyclerView, textView, 3);
                        setContentView(linearLayout);
                        if (Build.VERSION.SDK_INT >= 35) {
                            Eb.a aVar = this.f28879i;
                            if (aVar == null) {
                                kotlin.jvm.internal.h.n("binding");
                                throw null;
                            }
                            ((EditText) aVar.c).setLocalePreferredLineHeightForMinimumUsed(false);
                        }
                        this.k = new com.ugreen.iot.adapter.r(this);
                        Eb.a aVar2 = this.f28879i;
                        if (aVar2 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((RecyclerView) aVar2.f1355d).setLayoutManager(new LinearLayoutManager());
                        Eb.a aVar3 = this.f28879i;
                        if (aVar3 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((RecyclerView) aVar3.f1355d).setAdapter(this.k);
                        com.ugreen.iot.adapter.r rVar = this.k;
                        if (rVar != null) {
                            rVar.c = new org.bouncycastle.jcajce.util.a((Object) this, 29);
                        }
                        Eb.a aVar4 = this.f28879i;
                        if (aVar4 == null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((EditText) aVar4.c).addTextChangedListener(new R0(this, 2));
                        I2.b bVar = this.j;
                        com.ugreen.iot.base.f.h(this, ((C1640y) bVar.getValue()).f29202f, new EnvActivity$initViewModel$1(this, null));
                        com.ugreen.iot.base.f.h(this, ((C1640y) bVar.getValue()).f29204h, new EnvActivity$initViewModel$2(this, null));
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
