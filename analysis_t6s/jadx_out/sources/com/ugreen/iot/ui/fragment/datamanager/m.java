package com.ugreen.iot.ui.fragment.datamanager;

import F9.H;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.M;
import androidx.recyclerview.widget.RecyclerView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.ugreen.iot.adapter.C1560y;
import com.ugreen.uikit.widget.UPageTitleLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.s;
import kotlin.collections.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.ui.fragment.c f28712b;

    public /* synthetic */ m(com.ugreen.iot.ui.fragment.c cVar, int i3) {
        this.f28711a = i3;
        this.f28712b = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f28711a) {
            case 0:
                LanguagePackFragment languagePackFragment = (LanguagePackFragment) this.f28712b;
                C1560y c1560y = languagePackFragment.f28687i;
                if (c1560y == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                List listE1 = s.e1(c1560y.f28334g);
                C1560y c1560y2 = languagePackFragment.f28687i;
                if (c1560y2 == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                TreeSet treeSet = c1560y2.f28334g;
                ArrayList arrayList = new ArrayList(u.h0(treeSet));
                Iterator it = treeSet.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    C1560y c1560y3 = languagePackFragment.f28687i;
                    if (c1560y3 == null) {
                        kotlin.jvm.internal.h.n("adapter");
                        throw null;
                    }
                    CopyOnWriteArrayList copyOnWriteArrayList = c1560y3.f27552a;
                    kotlin.jvm.internal.h.d(copyOnWriteArrayList);
                    arrayList.add((p048d9.a) copyOnWriteArrayList.get(iIntValue));
                }
                languagePackFragment.v(listE1, arrayList);
                return;
            case 1:
                LanguagePackFragment languagePackFragment2 = (LanguagePackFragment) this.f28712b;
                C1560y c1560y4 = languagePackFragment2.f28687i;
                if (c1560y4 == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                CopyOnWriteArrayList copyOnWriteArrayList2 = c1560y4.f27552a;
                if (copyOnWriteArrayList2 == null || copyOnWriteArrayList2.isEmpty()) {
                    return;
                }
                ((UPageTitleLayout) languagePackFragment2.f28374g.getValue()).setRightFirstIconRes(0);
                p015b1.a aVar = languagePackFragment2.f28375h;
                kotlin.jvm.internal.h.d(aVar);
                ((ConstraintLayout) ((H) aVar).c.f1379b).setVisibility(0);
                p015b1.a aVar2 = languagePackFragment2.f28375h;
                kotlin.jvm.internal.h.d(aVar2);
                ((H) aVar2).f1818g.setVisibility(8);
                p015b1.a aVar3 = languagePackFragment2.f28375h;
                kotlin.jvm.internal.h.d(aVar3);
                RecyclerView recyclerView = ((H) aVar3).f1815d;
                recyclerView.setPadding(recyclerView.getPaddingLeft(), languagePackFragment2.k(8), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
                C1560y c1560y5 = languagePackFragment2.f28687i;
                if (c1560y5 == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                c1560y5.f28333f = true;
                c1560y5.f28334g.clear();
                c1560y5.notifyDataSetChanged();
                languagePackFragment2.u().n(0);
                languagePackFragment2.x();
                p015b1.a aVar4 = languagePackFragment2.f28375h;
                kotlin.jvm.internal.h.d(aVar4);
                SmartRefreshLayout smartRefreshLayout = ((H) aVar4).f1816e;
                smartRefreshLayout.f25884B = false;
                smartRefreshLayout.s(false);
                p015b1.a aVar5 = languagePackFragment2.f28375h;
                kotlin.jvm.internal.h.d(aVar5);
                ((H) aVar5).f1814b.setVisibility(0);
                languagePackFragment2.u().f29183e.d(2, "pageTypeFlow");
                return;
            default:
                M activity = ((p) this.f28712b).getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
        }
    }
}
