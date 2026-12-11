package com.ugreen.iot.ui.fragment.datamanager;

import F9.E;
import F9.H;
import android.view.View;
import android.widget.ImageView;
import com.ugreen.iot.adapter.C1546j;
import com.ugreen.iot.viewModel.C1630n;
import com.ugreen.uikit.widget.UCheckBox;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.ugreen.iot.base.p f28710b;
    public final /* synthetic */ p015b1.a c;

    public /* synthetic */ l(com.ugreen.iot.base.p pVar, p015b1.a aVar, int i3) {
        this.f28709a = i3;
        this.f28710b = pVar;
        this.c = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f28709a) {
            case 0:
                ((LanguagePackFragment) this.f28710b).w(!((UCheckBox) ((H) this.c).c.f1382f).isChecked());
                return;
            case 1:
                ((LanguagePackFragment) this.f28710b).w(((UCheckBox) ((H) this.c).c.f1382f).isChecked());
                return;
            default:
                DataManagerFragment dataManagerFragment = (DataManagerFragment) this.f28710b;
                E e10 = (E) this.c;
                C1546j c1546j = dataManagerFragment.f28686i;
                if (c1546j == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                boolean zIsSelected = ((ImageView) e10.f1793f.f1380d).isSelected();
                TreeSet treeSet = c1546j.f28300h;
                if (zIsSelected) {
                    treeSet.clear();
                } else {
                    CopyOnWriteArrayList copyOnWriteArrayList = c1546j.f27552a;
                    if (copyOnWriteArrayList != null) {
                        y.l0(p000a.a.D0(0, copyOnWriteArrayList.size()), treeSet);
                    }
                }
                c1546j.notifyDataSetChanged();
                C1630n c1630nU = dataManagerFragment.u();
                C1546j c1546j2 = dataManagerFragment.f28686i;
                if (c1546j2 == null) {
                    kotlin.jvm.internal.h.n("adapter");
                    throw null;
                }
                c1630nU.f29248e.d(Integer.valueOf(c1546j2.f28300h.size()), "selectCountFlow");
                return;
        }
    }
}
