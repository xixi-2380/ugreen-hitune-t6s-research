package com.ugreen.iot.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.H;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.C;
import androidx.p011lifecycle.C0963v;
import com.bumptech.glide.load.resource.bitmap.y;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.h;
import ga.m;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.D;
import kotlinx.coroutines.InterfaceC2117g0;
import kotlinx.coroutines.L;
import kotlinx.coroutines.flow.InterfaceC2082i;
import p015b1.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/ugreen/iot/ui/fragment/c;", "Lb1/a;", "VB", "Landroidx/fragment/app/H;", "Lcom/ugreen/common/base/e;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class c<VB extends p015b1.a> extends H implements com.ugreen.common.base.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p015b1.a f28679b;
    public final MMKV c = h.b(h.f27662b.q(), "cur_info");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f28680d = new y(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f28681e = new LinkedHashMap();

    public static void i(c cVar, InterfaceC2082i interfaceC2082i, Function2 function2) {
        com.facebook.react.bridge.b bVar = new com.facebook.react.bridge.b(18);
        cVar.getClass();
        kotlin.jvm.internal.h.g(interfaceC2082i, "<this>");
        C viewLifecycleOwner = cVar.getViewLifecycleOwner();
        kotlin.jvm.internal.h.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        D.A(A.h(viewLifecycleOwner), null, null, new BaseBindingFragment$collectInStart$2(cVar, interfaceC2082i, bVar, function2, null), 3);
    }

    public final int k(Integer num) {
        return (int) TypedValue.applyDimension(1, num.floatValue(), requireContext().getResources().getDisplayMetrics());
    }

    public abstract p015b1.a l(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public final void o(String msg) {
        kotlin.jvm.internal.h.g(msg, "msg");
        if (getActivity() != null) {
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.h.f(contextRequireContext, "requireContext(...)");
            m.b(contextRequireContext, msg);
        }
    }

    @Override // androidx.fragment.app.H
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        p015b1.a aVarL = l(inflater, viewGroup);
        this.f28679b = aVarL;
        View root = aVarL.getRoot();
        kotlin.jvm.internal.h.f(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.H
    public void onDestroyView() {
        super.onDestroyView();
        LinkedHashMap linkedHashMap = this.f28681e;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC2117g0) it.next()).a(null);
        }
        linkedHashMap.clear();
        this.f28679b = null;
    }

    @Override // androidx.fragment.app.H
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.h.g(view, "view");
        super.onViewCreated(view, bundle);
        n();
        m();
    }

    public final void p() {
        C0963v c0963vH = A.h(this);
        Zc.e eVar = L.f35054a;
        D.A(c0963vH, kotlinx.coroutines.internal.m.f35302a, null, new BaseBindingFragment$tipTitleDialog$1(this, true, null), 2);
    }

    public void m() {
    }

    public void n() {
    }
}
