package com.ugreen.iot.base;

import F9.C0205h;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import com.tencent.mars.xlog.Log;
import com.ugreen.iot.R;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/base/CommonFragmentActivity;", "Lcom/ugreen/iot/base/i;", "LF9/h;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonFragmentActivity extends i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f28337m = 0;
    public final String j = "EmptyCommonActivity";
    public final Lazy k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f28338l;

    public CommonFragmentActivity() {
        final int i3 = 0;
        this.k = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.iot.base.q

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CommonFragmentActivity f28377b;

            {
                this.f28377b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                int i10 = i3;
                CommonFragmentActivity commonFragmentActivity = this.f28377b;
                switch (i10) {
                    case 0:
                        int i11 = CommonFragmentActivity.f28337m;
                        return commonFragmentActivity.getIntent().getBundleExtra("bundle");
                    default:
                        int i12 = CommonFragmentActivity.f28337m;
                        Bundle bundle = (Bundle) commonFragmentActivity.k.getValue();
                        if (bundle != null) {
                            return bundle.getString("fragmentClazzName");
                        }
                        return null;
                }
            }
        });
        final int i10 = 1;
        this.f28338l = kotlin.d.b(new p051dc.a(this) { // from class: com.ugreen.iot.base.q

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ CommonFragmentActivity f28377b;

            {
                this.f28377b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                int i11 = i10;
                CommonFragmentActivity commonFragmentActivity = this.f28377b;
                switch (i11) {
                    case 0:
                        int i12 = CommonFragmentActivity.f28337m;
                        return commonFragmentActivity.getIntent().getBundleExtra("bundle");
                    default:
                        int i13 = CommonFragmentActivity.f28337m;
                        Bundle bundle = (Bundle) commonFragmentActivity.k.getValue();
                        if (bundle != null) {
                            return bundle.getString("fragmentClazzName");
                        }
                        return null;
                }
            }
        });
    }

    @Override // com.ugreen.iot.base.i
    public final void A(Bundle bundle) {
        if (bundle != null) {
            return;
        }
        String str = (String) this.f28338l.getValue();
        String str2 = this.j;
        if (str == null) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e(str2, "fragmentClazzName为空");
            String string = getString(R.string.error_fragment_not_found);
            kotlin.jvm.internal.h.f(string, "getString(...)");
            v(string);
            finish();
            return;
        }
        try {
            Object objNewInstance = Class.forName(str).getDeclaredConstructor(null).newInstance(null);
            kotlin.jvm.internal.h.e(objNewInstance, "null cannot be cast to non-null type com.ugreen.iot.ui.fragment.BaseBindingFragment<*>");
            com.ugreen.iot.ui.fragment.c cVar = (com.ugreen.iot.ui.fragment.c) objNewInstance;
            AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
            C0903a c0903a = new C0903a(supportFragmentManager);
            int id2 = ((C0205h) x()).f1923b.getId();
            cVar.setArguments((Bundle) this.k.getValue());
            c0903a.e(id2, cVar, null);
            c0903a.i();
        } catch (Exception e10) {
            e10.printStackTrace();
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e(str2, "反射获取Fragment失败");
        }
    }

    @Override // com.ugreen.iot.base.i
    public final p015b1.a w() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_empty_common, (ViewGroup) null, false);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        return new C0205h(frameLayout, frameLayout);
    }

    @Override // com.ugreen.iot.base.i
    public final void z() {
    }
}
