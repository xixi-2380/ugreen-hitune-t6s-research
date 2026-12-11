package com.ugreen.iot.ui.fragment.home;

import F9.G;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.AbstractC1141j;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.utils.t;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1539c;
import com.ugreen.iot.data.GroupData;
import com.ugreen.iot.data.ItemData;
import com.ugreen.uikit.dialog.C1708g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.u;
import kotlinx.coroutines.flow.z0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/fragment/home/r;", "Lcom/ugreen/iot/ui/fragment/c;", "LF9/G;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r extends com.ugreen.iot.ui.fragment.c<G> {
    public int j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1539c f28777f = new C1539c(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f28778g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f28779h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f28780i = "";
    public final ArrayList k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final GroupData f28781l = new GroupData(new ArrayList());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f28782m = kotlin.d.b(new q(this, 0));

    @Override // com.ugreen.iot.ui.fragment.c
    public final p015b1.a l(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_home_mine, viewGroup, false);
        int i3 = R.id.flow_all;
        if (((Flow) p095h3.d.t(R.id.flow_all, viewInflate)) != null) {
            i3 = R.id.flow_user_top;
            Flow flow = (Flow) p095h3.d.t(R.id.flow_user_top, viewInflate);
            if (flow != null) {
                i3 = R.id.iv_user_icon;
                ImageView imageView = (ImageView) p095h3.d.t(R.id.iv_user_icon, viewInflate);
                if (imageView != null) {
                    i3 = R.id.layout_top;
                    FrameLayout frameLayout = (FrameLayout) p095h3.d.t(R.id.layout_top, viewInflate);
                    if (frameLayout != null) {
                        i3 = R.id.recy;
                        RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.recy, viewInflate);
                        if (recyclerView != null) {
                            i3 = R.id.tv_user_name;
                            TextView textView = (TextView) p095h3.d.t(R.id.tv_user_name, viewInflate);
                            if (textView != null) {
                                i3 = R.id.tv_user_phone;
                                TextView textView2 = (TextView) p095h3.d.t(R.id.tv_user_phone, viewInflate);
                                if (textView2 != null) {
                                    G g3 = new G((ConstraintLayout) viewInflate, flow, imageView, frameLayout, recyclerView, textView, textView2);
                                    int i10 = this.j;
                                    if (i10 != 0) {
                                        frameLayout.setPadding(frameLayout.getPaddingLeft(), i10, frameLayout.getPaddingRight(), frameLayout.getPaddingBottom());
                                        return g3;
                                    }
                                    t tVar = new t(false, new l(this, g3, 1));
                                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                                    W.m(frameLayout, tVar);
                                    return g3;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final void m() {
        com.ugreen.iot.ui.fragment.c.i(this, new z0(new C1708g(EmptyList.INSTANCE, 10), com.ugreen.db.room.base.db.e.c(AppDatabase.Companion, null, null, 7).dmDao().getAllLocalRecordCount(), new MineFragment$initObserver$1(null)), new MineFragment$initObserver$2(this, null));
    }

    @Override // com.ugreen.iot.ui.fragment.c
    public final void n() {
        p015b1.a aVar = this.f28679b;
        kotlin.jvm.internal.h.d(aVar);
        ((G) aVar).f1808b.setOnClickListener(new a(this, 2));
        p015b1.a aVar2 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar2);
        ((G) aVar2).f1810e.setAdapter(this.f28777f);
        q();
        r();
    }

    @Override // androidx.fragment.app.H, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.h.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.e("onConfigurationChanged", "onConfigurationChanged");
        q();
        r();
    }

    @Override // com.ugreen.iot.ui.fragment.c, androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.h.g(inflater, "inflater");
        if (bundle != null && bundle.containsKey("statusBarHeight")) {
            this.j = bundle.getInt("statusBarHeight");
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004e  */
    @Override // androidx.fragment.app.H
    public final void onResume() {
        super.onResume();
        MMKV mmkv = this.c;
        String strJ = mmkv.j("pic", "");
        String strJ2 = mmkv.j("account", "");
        String strJ3 = mmkv.j("nickName", "");
        if (Q3.l.H()) {
            p015b1.a aVar = this.f28679b;
            kotlin.jvm.internal.h.d(aVar);
            ((G) aVar).f1812g.setText(strJ2);
        } else {
            p015b1.a aVar2 = this.f28679b;
            kotlin.jvm.internal.h.d(aVar2);
            ((G) aVar2).f1812g.setText("");
        }
        p015b1.a aVar3 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar3);
        TextView textView = ((G) aVar3).f1811f;
        if (strJ3 == null) {
            strJ3 = getString(R.string.nick_name_placeholder);
            kotlin.jvm.internal.h.f(strJ3, "getString(...)");
        } else {
            if (strJ3.length() <= 0) {
                strJ3 = null;
            }
            if (strJ3 == null) {
                strJ3 = getString(R.string.nick_name_placeholder);
                kotlin.jvm.internal.h.f(strJ3, "getString(...)");
            }
        }
        textView.setText(strJ3);
        int i3 = Q3.l.H() ? R.drawable.ic_avatar_login_default : R.drawable.ic_avatar_default;
        com.bumptech.glide.i iVar = (com.bumptech.glide.i) ((com.bumptech.glide.i) com.bumptech.glide.b.b(getContext()).g(this).i(strJ).j(i3)).b(com.bumptech.glide.request.f.t()).f(i3);
        p015b1.a aVar4 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar4);
        iVar.x(((G) aVar4).c);
        p015b1.a aVar5 = this.f28679b;
        kotlin.jvm.internal.h.d(aVar5);
        G g3 = (G) aVar5;
        if (Q3.l.H()) {
            return;
        }
        g3.f1811f.setText(getString(R.string.login));
        g3.f1812g.setText(getString(R.string.click_to_register_log_in));
    }

    @Override // androidx.fragment.app.H
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.h.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putInt("statusBarHeight", this.j);
    }

    public final void q() {
        ArrayList arrayList = this.k;
        arrayList.clear();
        String string = getString(R.string.fan_community);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        int i3 = 1;
        GroupData groupData = new GroupData(kotlin.collections.t.d0(new ItemData(R.drawable.ic_mine_fan_community, string, null, 0, false, false, new q(this, i3), 60, null)));
        if (!kotlin.jvm.internal.h.b(p174n9.a.a(), "CN")) {
            groupData = null;
        }
        MMKV mmkvI = AbstractC1141j.i(this.c.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q());
        List list = com.ugreen.common.g.f27641a;
        String strI = mmkvI.i("feedback_link");
        if (strI != null && strI.length() != 0) {
            i3 = 0;
        }
        String string2 = getString(R.string.system_settings_title);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        ItemData itemData = new ItemData(R.drawable.ic_mine_system_settings, string2, null, 0, false, false, new q(this, 2), 60, null);
        String string3 = getString(R.string.info_protect);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        ArrayList arrayListD0 = kotlin.collections.t.d0(itemData, new ItemData(R.drawable.ic_mine_personal_infomation_protection, string3, null, 0, false, false, new q(this, 3), 60, null));
        if (i3 == 0) {
            String string4 = getString(R.string.scan_feedback);
            kotlin.jvm.internal.h.f(string4, "getString(...)");
            arrayListD0.add(new ItemData(R.drawable.ic_suggestion, string4, null, 0, false, false, new q(this, 4), 60, null));
        }
        String string5 = getString(R.string.about);
        kotlin.jvm.internal.h.f(string5, "getString(...)");
        arrayListD0.add(new ItemData(R.drawable.ic_mine_about, string5, null, 0, false, false, new q(this, 5), 60, null));
        arrayList.addAll(kotlin.collections.p.t0(new GroupData[]{this.f28781l, groupData, new GroupData(arrayListD0)}));
    }

    public final void r() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.k.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.f28777f.a(arrayList, null);
                return;
            }
            List<ItemData> itemList = ((GroupData) it.next()).getItemList();
            List<ItemData> list = itemList.isEmpty() ? null : itemList;
            if (list != null) {
                ArrayList arrayList2 = new ArrayList(u.h0(list));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(ItemData.copy$default((ItemData) it2.next(), 0, null, null, 0, false, false, null, 127, null));
                }
                ((ItemData) kotlin.collections.s.C0(arrayList2)).setTop(true);
                ((ItemData) kotlin.collections.s.K0(arrayList2)).setBottom(true);
                arrayList.addAll(arrayList2);
            }
        }
    }
}
