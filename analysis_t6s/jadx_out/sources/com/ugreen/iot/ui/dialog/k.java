package com.ugreen.iot.ui.dialog;

import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.care.domain.model.SelectorItemType;
import com.ugreen.iot.adapter.T;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ugreen/iot/ui/dialog/k;", "T", "Lcom/ugreen/iot/ui/dialog/e;", "LF9/A;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k<T> extends AbstractC1579e<F9.A> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.ugreen.iot.ui.user.r f28624g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SelectorItemType f28623f = SelectorItemType.Single;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final U0 f28625h = AbstractC2086k.c(EmptyList.INSTANCE);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f28626i = kotlin.d.b(new S8.a(this, 10));

    @Override // com.ugreen.iot.ui.dialog.AbstractC1579e, com.ugreen.iot.ui.dialog.AbstractC1577c
    public final void m() {
        super.m();
        AbstractC1577c.k(this, this.f28625h, new CheckBoxDialog$initObserver$1(this, null));
    }

    @Override // com.ugreen.iot.ui.dialog.AbstractC1577c
    public final void n() {
        p015b1.a aVar = this.f28601d;
        kotlin.jvm.internal.h.d(aVar);
        RecyclerView recyclerView = ((F9.A) aVar).f1776b;
        requireActivity();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        p015b1.a aVar2 = this.f28601d;
        kotlin.jvm.internal.h.d(aVar2);
        Integer num = 16;
        com.ugreen.common.utils.g.j(((F9.A) aVar2).f1776b, (int) TypedValue.applyDimension(1, num.floatValue(), getResources().getDisplayMetrics()), 6);
        p015b1.a aVar3 = this.f28601d;
        kotlin.jvm.internal.h.d(aVar3);
        ((F9.A) aVar3).f1776b.setAdapter((T) this.f28626i.getValue());
        p015b1.a aVar4 = this.f28601d;
        kotlin.jvm.internal.h.d(aVar4);
        final int i3 = 0;
        ((F9.A) aVar4).c.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f28622b;

            {
                this.f28622b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.f28622b.dismiss();
                        break;
                    default:
                        k kVar = this.f28622b;
                        com.ugreen.iot.ui.user.r rVar = kVar.f28624g;
                        if (rVar != null) {
                            Iterable iterable = (Iterable) kVar.f28625h.getValue();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : iterable) {
                                if (((p022b9.i) obj).c) {
                                    arrayList.add(obj);
                                }
                            }
                            rVar.invoke(arrayList);
                        } else {
                            kVar.dismiss();
                        }
                        break;
                }
            }
        });
        p015b1.a aVar5 = this.f28601d;
        kotlin.jvm.internal.h.d(aVar5);
        final int i10 = 1;
        ((F9.A) aVar5).f1777d.setOnClickListener(new View.OnClickListener(this) { // from class: com.ugreen.iot.ui.dialog.j

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f28622b;

            {
                this.f28622b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        this.f28622b.dismiss();
                        break;
                    default:
                        k kVar = this.f28622b;
                        com.ugreen.iot.ui.user.r rVar = kVar.f28624g;
                        if (rVar != null) {
                            Iterable iterable = (Iterable) kVar.f28625h.getValue();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : iterable) {
                                if (((p022b9.i) obj).c) {
                                    arrayList.add(obj);
                                }
                            }
                            rVar.invoke(arrayList);
                        } else {
                            kVar.dismiss();
                        }
                        break;
                }
            }
        });
    }

    @Override // com.ugreen.iot.ui.dialog.AbstractC1579e
    public final F9.A o(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        return F9.A.a(layoutInflater, frameLayout);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0938w, androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        SelectorItemType selectorItemType;
        String string;
        Object objM708constructorimpl;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("type")) == null) {
            selectorItemType = SelectorItemType.Single;
        } else {
            try {
                objM708constructorimpl = Result.m708constructorimpl(SelectorItemType.valueOf(string));
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            if (Result.m714isFailureimpl(objM708constructorimpl)) {
                objM708constructorimpl = null;
            }
            selectorItemType = (SelectorItemType) objM708constructorimpl;
            if (selectorItemType == null) {
                selectorItemType = SelectorItemType.Single;
            }
        }
        this.f28623f = selectorItemType;
    }
}
