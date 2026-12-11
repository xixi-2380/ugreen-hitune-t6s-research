package com.ugreen.iot.ui.user;

import F9.C0208k;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1549m;
import com.ugreen.iot.data.SingleSelectItem;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/ugreen/iot/ui/user/LanguageSetActivity;", "Lcom/ugreen/iot/base/k;", "LF9/k;", "<init>", "()V", "com/ugreen/iot/adapter/C", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LanguageSetActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f28900r = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C1549m f28901n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public List f28902o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final I2.b f28903p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String[] f28904q;

    public LanguageSetActivity() {
        super(1);
        final p051dc.a aVar = null;
        this.f28903p = new I2.b(kotlin.jvm.internal.k.f33897a.b(com.ugreen.iot.viewModel.W.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.LanguageSetActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.LanguageSetActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.LanguageSetActivity$special$$inlined$viewModels$default$3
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
        this.f28904q = new String[]{"zh-Hans", "en", "ja", "es", "ru", "tr", "th", "vi", "in", "id", "de", "fr", "ko", "pt-BR", "ar"};
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.language_settings));
        String string = getString(R.string.str_language_cn);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        String string2 = getString(R.string.language_chinese);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        SingleSelectItem singleSelectItem = new SingleSelectItem(string, string2, "zh-Hans", false);
        String string3 = getString(R.string.str_language_en);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        String string4 = getString(R.string.language_english);
        kotlin.jvm.internal.h.f(string4, "getString(...)");
        SingleSelectItem singleSelectItem2 = new SingleSelectItem(string3, string4, "en", false);
        String string5 = getString(R.string.str_language_korean);
        kotlin.jvm.internal.h.f(string5, "getString(...)");
        String string6 = getString(R.string.language_korea);
        kotlin.jvm.internal.h.f(string6, "getString(...)");
        SingleSelectItem singleSelectItem3 = new SingleSelectItem(string5, string6, "ko", false);
        String string7 = getString(R.string.str_language_japanese);
        kotlin.jvm.internal.h.f(string7, "getString(...)");
        String string8 = getString(R.string.language_japan);
        kotlin.jvm.internal.h.f(string8, "getString(...)");
        SingleSelectItem singleSelectItem4 = new SingleSelectItem(string7, string8, "ja", false);
        String string9 = getString(R.string.str_language_german);
        kotlin.jvm.internal.h.f(string9, "getString(...)");
        String string10 = getString(R.string.language_german);
        kotlin.jvm.internal.h.f(string10, "getString(...)");
        SingleSelectItem singleSelectItem5 = new SingleSelectItem(string9, string10, "de", false);
        String string11 = getString(R.string.str_language_french);
        kotlin.jvm.internal.h.f(string11, "getString(...)");
        String string12 = getString(R.string.language_french);
        kotlin.jvm.internal.h.f(string12, "getString(...)");
        SingleSelectItem singleSelectItem6 = new SingleSelectItem(string11, string12, "fr", false);
        String string13 = getString(R.string.str_language_spanish);
        kotlin.jvm.internal.h.f(string13, "getString(...)");
        String string14 = getString(R.string.language_spanish);
        kotlin.jvm.internal.h.f(string14, "getString(...)");
        SingleSelectItem singleSelectItem7 = new SingleSelectItem(string13, string14, "es", false);
        String string15 = getString(R.string.str_language_portuguese);
        kotlin.jvm.internal.h.f(string15, "getString(...)");
        String string16 = getString(R.string.language_portugal);
        kotlin.jvm.internal.h.f(string16, "getString(...)");
        SingleSelectItem singleSelectItem8 = new SingleSelectItem(string15, string16, "pt-BR", false);
        String string17 = getString(R.string.str_language_russian);
        kotlin.jvm.internal.h.f(string17, "getString(...)");
        String string18 = getString(R.string.language_russian);
        kotlin.jvm.internal.h.f(string18, "getString(...)");
        SingleSelectItem singleSelectItem9 = new SingleSelectItem(string17, string18, "ru", false);
        String string19 = getString(R.string.str_language_thai);
        kotlin.jvm.internal.h.f(string19, "getString(...)");
        String string20 = getString(R.string.language_thailand);
        kotlin.jvm.internal.h.f(string20, "getString(...)");
        SingleSelectItem singleSelectItem10 = new SingleSelectItem(string19, string20, "th", false);
        String string21 = getString(R.string.str_language_viet_nam);
        kotlin.jvm.internal.h.f(string21, "getString(...)");
        String string22 = getString(R.string.language_vietnam);
        kotlin.jvm.internal.h.f(string22, "getString(...)");
        SingleSelectItem singleSelectItem11 = new SingleSelectItem(string21, string22, "vi", false);
        String string23 = getString(R.string.str_language_turkey);
        kotlin.jvm.internal.h.f(string23, "getString(...)");
        String string24 = getString(R.string.language_turkey);
        kotlin.jvm.internal.h.f(string24, "getString(...)");
        SingleSelectItem singleSelectItem12 = new SingleSelectItem(string23, string24, "tr", false);
        String string25 = getString(R.string.str_language_indonesian);
        kotlin.jvm.internal.h.f(string25, "getString(...)");
        String string26 = getString(R.string.language_indonesia);
        kotlin.jvm.internal.h.f(string26, "getString(...)");
        this.f28902o = kotlin.collections.t.b0(singleSelectItem, singleSelectItem2, singleSelectItem3, singleSelectItem4, singleSelectItem5, singleSelectItem6, singleSelectItem7, singleSelectItem8, singleSelectItem9, singleSelectItem10, singleSelectItem11, singleSelectItem12, new SingleSelectItem(string25, string26, "id", false));
        Locale locale = Locale.getDefault();
        locale.getCountry();
        String language = locale.getLanguage();
        String str = this.f28354e;
        String[] strArr = this.f28904q;
        if (!kotlin.collections.p.c0(str, strArr) && !kotlin.collections.p.c0(language, strArr) && !kotlin.collections.p.c0("zh-Hans", strArr)) {
            this.f28354e = "en";
        }
        List list = this.f28902o;
        if (list == null) {
            kotlin.jvm.internal.h.n("languageList");
            throw null;
        }
        boolean z10 = false;
        int i3 = 0;
        for (Object obj : list) {
            int i10 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.t.g0();
                throw null;
            }
            SingleSelectItem singleSelectItem13 = (SingleSelectItem) obj;
            if ((kotlin.jvm.internal.h.b(singleSelectItem13.getCode(), "zh-Hans") && (kotlin.jvm.internal.h.b(this.f28354e, "zh") || kotlin.jvm.internal.h.b(this.f28354e, "zh-Hans"))) || kotlin.jvm.internal.h.b(singleSelectItem13.getCode(), this.f28354e)) {
                singleSelectItem13.setSelected(true);
                z10 = true;
            }
            i3 = i10;
        }
        if (!z10) {
            List list2 = this.f28902o;
            if (list2 == null) {
                kotlin.jvm.internal.h.n("languageList");
                throw null;
            }
            Iterator it = list2.iterator();
            int i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                } else if (kotlin.jvm.internal.h.b(((SingleSelectItem) it.next()).getCode(), "en")) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 != -1) {
                List list3 = this.f28902o;
                if (list3 == null) {
                    kotlin.jvm.internal.h.n("languageList");
                    throw null;
                }
                ((SingleSelectItem) list3.get(i11)).setSelected(true);
            }
        }
        List list4 = this.f28902o;
        if (list4 == null) {
            kotlin.jvm.internal.h.n("languageList");
            throw null;
        }
        this.f28901n = new C1549m(list4, new r(this, 1));
        RecyclerView recyclerView = ((C0208k) B()).f1939b;
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setAdapter(this.f28901n);
        recyclerView.addItemDecoration(new com.ugreen.iot.adapter.C(recyclerView.getResources().getDimensionPixelSize(R.dimen.dp_76), 1));
        I2.b bVar = this.f28903p;
        if (((com.ugreen.iot.viewModel.W) bVar.getValue()).i() != -1) {
            List list5 = this.f28902o;
            if (list5 == null) {
                kotlin.jvm.internal.h.n("languageList");
                throw null;
            }
            int i12 = 0;
            for (Object obj2 : list5) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    kotlin.collections.t.g0();
                    throw null;
                }
                ((SingleSelectItem) obj2).setSelected(i12 == ((com.ugreen.iot.viewModel.W) bVar.getValue()).i());
                i12 = i13;
            }
            C1549m c1549m = this.f28901n;
            if (c1549m != null) {
                c1549m.notifyDataSetChanged();
            }
        }
        String string27 = getString(R.string.complete);
        kotlin.jvm.internal.h.f(string27, "getString(...)");
        F(string27, new C1585e(this, 2));
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_language_setting, (ViewGroup) null, false);
        RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.rvLanguage, viewInflate);
        if (recyclerView != null) {
            return new C0208k((ConstraintLayout) viewInflate, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.rvLanguage)));
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
    }
}
