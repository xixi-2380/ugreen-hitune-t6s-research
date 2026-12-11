package com.ugreen.iot.ui.dev;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.ProductsBean;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1556u;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/dev/ManuallyAddDevActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ManuallyAddDevActivity extends com.ugreen.iot.base.f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f28505l = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f28506i = new ArrayList();
    public Eb.a j;
    public com.ugreen.iot.adapter.D k;

    /* JADX WARN: Code duplicated, block: B:53:0x016f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0185  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:67:0x0204  */
    /* JADX WARN: Code duplicated, block: B:69:0x0208  */
    /* JADX WARN: Code duplicated, block: B:71:0x020c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0210  */
    /* JADX WARN: Code duplicated, block: B:75:0x0214  */
    /* JADX WARN: Code duplicated, block: B:77:0x0218  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        Eb.a aVar;
        Eb.a aVar2;
        GridLayoutManager gridLayoutManager;
        Eb.a aVar3;
        Eb.a aVar4;
        Eb.a aVar5;
        int i3;
        Eb.a aVar6;
        com.ugreen.iot.adapter.D d10;
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_manually_device, (ViewGroup) null, false);
        int i10 = R.id.include_title;
        View viewT = p095h3.d.t(R.id.include_title, viewInflate);
        if (viewT != null) {
            Eb.b bVarD = Eb.b.d(viewT);
            i10 = R.id.rv_manually_dev;
            RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rv_manually_dev, viewInflate);
            if (recyclerView != null) {
                i10 = R.id.tv_productTypeName;
                TextView textView = (TextView) p095h3.d.t(R.id.tv_productTypeName, viewInflate);
                if (textView != null) {
                    LinearLayout linearLayout = (LinearLayout) viewInflate;
                    this.j = new Eb.a(linearLayout, bVarD, recyclerView, textView, 4);
                    setContentView(linearLayout);
                    String strI = this.f28352b.i(ak.f23976a);
                    w2.c cVar = com.ugreen.common.h.f27662b;
                    String strJ = AbstractC1141j.i(strI, "-info", cVar.q()).j(com.ugreen.common.g.f27659v, "");
                    MMKV mmkvB = com.ugreen.common.h.b(cVar.q(), "cur_info");
                    String strJ2 = mmkvB.j("userId", "");
                    String strJ3 = mmkvB.j("token", "");
                    String strJ4 = mmkvB.j(ak.f23976a, "");
                    if (!kotlin.text.x.n0(strJ2, "", false) && !kotlin.text.x.n0(strJ3, "", false) && !kotlin.text.x.n0(strJ4, "", false)) {
                        boolean z10 = com.ugreen.common.l.f27667a;
                        Log.i("isLoginApp", "isLoginApp true");
                        if (strJ != null && strJ.length() != 0) {
                            Type type = new v().getType();
                            kotlin.jvm.internal.h.f(type, "getType(...)");
                            ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            this.f28506i = arrayList;
                            if (!arrayList.isEmpty()) {
                                Eb.a aVar7 = this.j;
                                if (aVar7 == null) {
                                    kotlin.jvm.internal.h.n("binding");
                                    throw null;
                                }
                                ((TextView) aVar7.f1356e).setText(((ProductsBean) this.f28506i.get(0)).getProductTypeName());
                                for (ProductsBean productsBean : this.f28506i) {
                                    String productName = productsBean.getProductName();
                                    productsBean.setProductName(productName != null ? kotlin.text.x.s0(productName, "UGREEN", "") : null);
                                }
                            }
                        }
                        aVar = this.j;
                        if (aVar != null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((TextView) ((Eb.b) aVar.c).c).setText(getString(R.string.manual_add));
                        aVar2 = this.j;
                        if (aVar2 != null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((ImageView) ((Eb.b) aVar2.c).f1359d).setOnClickListener(new o(this, 2));
                        this.k = new com.ugreen.iot.adapter.D(this, this.f28506i);
                        gridLayoutManager = new GridLayoutManager(2);
                        gridLayoutManager.f13309g = new C1556u(this, 1);
                        aVar3 = this.j;
                        if (aVar3 != null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((RecyclerView) aVar3.f1355d).setLayoutManager(gridLayoutManager);
                        aVar4 = this.j;
                        if (aVar4 != null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((RecyclerView) aVar4.f1355d).setAdapter(this.k);
                        aVar5 = this.j;
                        if (aVar5 != null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        Context context = ((RecyclerView) aVar5.f1355d).getContext();
                        kotlin.jvm.internal.h.f(context, "getContext(...)");
                        i3 = (int) ((20.0f * context.getResources().getDisplayMetrics().density) + 0.5f);
                        aVar6 = this.j;
                        if (aVar6 != null) {
                            kotlin.jvm.internal.h.n("binding");
                            throw null;
                        }
                        ((RecyclerView) aVar6.f1355d).addItemDecoration(new com.ugreen.iot.adapter.C(i3, 0));
                        d10 = this.k;
                        if (d10 != null) {
                            d10.c = new p056e1.h(this, 24);
                            return;
                        }
                        return;
                    }
                    boolean z11 = com.ugreen.common.l.f27667a;
                    Log.i("isLoginApp", "isLoginApp false");
                    String strL = l();
                    if (strL != null && strL.length() != 0) {
                        Object objFromJson = new Gson().fromJson(new JSONObject(strL).getJSONArray("localDevice").toString(), new u().getType());
                        kotlin.jvm.internal.h.f(objFromJson, "fromJson(...)");
                        List<ProductsBean> list = (List) objFromJson;
                        this.f28506i = list;
                        for (ProductsBean productsBean2 : list) {
                            String productName2 = productsBean2.getProductName();
                            productsBean2.setProductName(productName2 != null ? kotlin.text.x.s0(productName2, "UGREEN", "") : null);
                        }
                    }
                    aVar = this.j;
                    if (aVar != null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((TextView) ((Eb.b) aVar.c).c).setText(getString(R.string.manual_add));
                    aVar2 = this.j;
                    if (aVar2 != null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((ImageView) ((Eb.b) aVar2.c).f1359d).setOnClickListener(new o(this, 2));
                    this.k = new com.ugreen.iot.adapter.D(this, this.f28506i);
                    gridLayoutManager = new GridLayoutManager(2);
                    gridLayoutManager.f13309g = new C1556u(this, 1);
                    aVar3 = this.j;
                    if (aVar3 != null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((RecyclerView) aVar3.f1355d).setLayoutManager(gridLayoutManager);
                    aVar4 = this.j;
                    if (aVar4 != null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((RecyclerView) aVar4.f1355d).setAdapter(this.k);
                    aVar5 = this.j;
                    if (aVar5 != null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    Context context2 = ((RecyclerView) aVar5.f1355d).getContext();
                    kotlin.jvm.internal.h.f(context2, "getContext(...)");
                    i3 = (int) ((20.0f * context2.getResources().getDisplayMetrics().density) + 0.5f);
                    aVar6 = this.j;
                    if (aVar6 != null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((RecyclerView) aVar6.f1355d).addItemDecoration(new com.ugreen.iot.adapter.C(i3, 0));
                    d10 = this.k;
                    if (d10 != null) {
                        d10.c = new p056e1.h(this, 24);
                        return;
                    }
                    return;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }
}
