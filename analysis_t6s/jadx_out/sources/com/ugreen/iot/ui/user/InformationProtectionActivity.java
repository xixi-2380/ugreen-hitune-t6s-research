package com.ugreen.iot.ui.user;

import F9.C0207j;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1539c;
import com.ugreen.iot.adapter.C1558w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/InformationProtectionActivity;", "Lcom/ugreen/iot/base/k;", "LF9/j;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InformationProtectionActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f28892o = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C1539c f28893n;

    public InformationProtectionActivity() {
        super(1);
        this.f28893n = new C1539c(1);
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.info_protect));
        o();
        RecyclerView recyclerView = ((C0207j) B()).f1935b;
        final int i3 = 1;
        final int i10 = 0;
        recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
        C1539c c1539c = this.f28893n;
        recyclerView.setAdapter(c1539c);
        String string = getString(R.string.userAgreement);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        C1558w c1558w = new C1558w(string, false, false, new p051dc.a(this) { // from class: com.ugreen.iot.ui.user.E

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InformationProtectionActivity f28877b;

            {
                this.f28877b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                int i11 = i10;
                kotlin.m mVar = kotlin.m.f33901a;
                InformationProtectionActivity informationProtectionActivity = this.f28877b;
                switch (i11) {
                    case 0:
                        int i12 = InformationProtectionActivity.f28892o;
                        String string2 = informationProtectionActivity.getString(R.string.userAgreement);
                        kotlin.jvm.internal.h.f(string2, "getString(...)");
                        informationProtectionActivity.H(1, string2);
                        break;
                    case 1:
                        int i13 = InformationProtectionActivity.f28892o;
                        String string3 = informationProtectionActivity.getString(R.string.privacy_policy_str);
                        kotlin.jvm.internal.h.f(string3, "getString(...)");
                        informationProtectionActivity.H(2, string3);
                        break;
                    case 2:
                        int i14 = InformationProtectionActivity.f28892o;
                        String string4 = informationProtectionActivity.getString(R.string.personal_info_collection_str);
                        kotlin.jvm.internal.h.f(string4, "getString(...)");
                        informationProtectionActivity.H(3, string4);
                        break;
                    case 3:
                        int i15 = InformationProtectionActivity.f28892o;
                        String string5 = informationProtectionActivity.getString(R.string.personal_information_sharing_list);
                        kotlin.jvm.internal.h.f(string5, "getString(...)");
                        informationProtectionActivity.H(4, string5);
                        break;
                    default:
                        int i16 = InformationProtectionActivity.f28892o;
                        if (!Q3.l.H()) {
                            String string6 = informationProtectionActivity.getString(R.string.withdrawal_of_consent_successful);
                            kotlin.jvm.internal.h.f(string6, "getString(...)");
                            informationProtectionActivity.runOnUiThread(new com.ugreen.iot.base.e(informationProtectionActivity, string6, 1));
                            Q3.l.G(0);
                            informationProtectionActivity.p();
                        } else {
                            Intent intentPutExtra = new Intent(informationProtectionActivity, (Class<?>) CancelWithdrawActivity.class).putExtra("pageType", informationProtectionActivity.getString(R.string.revoke_consent));
                            kotlin.jvm.internal.h.f(intentPutExtra, "putExtra(...)");
                            informationProtectionActivity.startActivity(intentPutExtra);
                        }
                        break;
                }
                return mVar;
            }
        });
        String string2 = getString(R.string.privacy_policy_str);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        C1558w c1558w2 = new C1558w(string2, false, false, new p051dc.a(this) { // from class: com.ugreen.iot.ui.user.E

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InformationProtectionActivity f28877b;

            {
                this.f28877b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                int i11 = i3;
                kotlin.m mVar = kotlin.m.f33901a;
                InformationProtectionActivity informationProtectionActivity = this.f28877b;
                switch (i11) {
                    case 0:
                        int i12 = InformationProtectionActivity.f28892o;
                        String string3 = informationProtectionActivity.getString(R.string.userAgreement);
                        kotlin.jvm.internal.h.f(string3, "getString(...)");
                        informationProtectionActivity.H(1, string3);
                        break;
                    case 1:
                        int i13 = InformationProtectionActivity.f28892o;
                        String string4 = informationProtectionActivity.getString(R.string.privacy_policy_str);
                        kotlin.jvm.internal.h.f(string4, "getString(...)");
                        informationProtectionActivity.H(2, string4);
                        break;
                    case 2:
                        int i14 = InformationProtectionActivity.f28892o;
                        String string5 = informationProtectionActivity.getString(R.string.personal_info_collection_str);
                        kotlin.jvm.internal.h.f(string5, "getString(...)");
                        informationProtectionActivity.H(3, string5);
                        break;
                    case 3:
                        int i15 = InformationProtectionActivity.f28892o;
                        String string6 = informationProtectionActivity.getString(R.string.personal_information_sharing_list);
                        kotlin.jvm.internal.h.f(string6, "getString(...)");
                        informationProtectionActivity.H(4, string6);
                        break;
                    default:
                        int i16 = InformationProtectionActivity.f28892o;
                        if (!Q3.l.H()) {
                            String string7 = informationProtectionActivity.getString(R.string.withdrawal_of_consent_successful);
                            kotlin.jvm.internal.h.f(string7, "getString(...)");
                            informationProtectionActivity.runOnUiThread(new com.ugreen.iot.base.e(informationProtectionActivity, string7, 1));
                            Q3.l.G(0);
                            informationProtectionActivity.p();
                        } else {
                            Intent intentPutExtra = new Intent(informationProtectionActivity, (Class<?>) CancelWithdrawActivity.class).putExtra("pageType", informationProtectionActivity.getString(R.string.revoke_consent));
                            kotlin.jvm.internal.h.f(intentPutExtra, "putExtra(...)");
                            informationProtectionActivity.startActivity(intentPutExtra);
                        }
                        break;
                }
                return mVar;
            }
        });
        String string3 = getString(R.string.personal_info_collection_str);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        final int i11 = 2;
        C1558w c1558w3 = new C1558w(string3, false, false, new p051dc.a(this) { // from class: com.ugreen.iot.ui.user.E

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InformationProtectionActivity f28877b;

            {
                this.f28877b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                int i12 = i11;
                kotlin.m mVar = kotlin.m.f33901a;
                InformationProtectionActivity informationProtectionActivity = this.f28877b;
                switch (i12) {
                    case 0:
                        int i13 = InformationProtectionActivity.f28892o;
                        String string4 = informationProtectionActivity.getString(R.string.userAgreement);
                        kotlin.jvm.internal.h.f(string4, "getString(...)");
                        informationProtectionActivity.H(1, string4);
                        break;
                    case 1:
                        int i14 = InformationProtectionActivity.f28892o;
                        String string5 = informationProtectionActivity.getString(R.string.privacy_policy_str);
                        kotlin.jvm.internal.h.f(string5, "getString(...)");
                        informationProtectionActivity.H(2, string5);
                        break;
                    case 2:
                        int i15 = InformationProtectionActivity.f28892o;
                        String string6 = informationProtectionActivity.getString(R.string.personal_info_collection_str);
                        kotlin.jvm.internal.h.f(string6, "getString(...)");
                        informationProtectionActivity.H(3, string6);
                        break;
                    case 3:
                        int i16 = InformationProtectionActivity.f28892o;
                        String string7 = informationProtectionActivity.getString(R.string.personal_information_sharing_list);
                        kotlin.jvm.internal.h.f(string7, "getString(...)");
                        informationProtectionActivity.H(4, string7);
                        break;
                    default:
                        int i17 = InformationProtectionActivity.f28892o;
                        if (!Q3.l.H()) {
                            String string8 = informationProtectionActivity.getString(R.string.withdrawal_of_consent_successful);
                            kotlin.jvm.internal.h.f(string8, "getString(...)");
                            informationProtectionActivity.runOnUiThread(new com.ugreen.iot.base.e(informationProtectionActivity, string8, 1));
                            Q3.l.G(0);
                            informationProtectionActivity.p();
                        } else {
                            Intent intentPutExtra = new Intent(informationProtectionActivity, (Class<?>) CancelWithdrawActivity.class).putExtra("pageType", informationProtectionActivity.getString(R.string.revoke_consent));
                            kotlin.jvm.internal.h.f(intentPutExtra, "putExtra(...)");
                            informationProtectionActivity.startActivity(intentPutExtra);
                        }
                        break;
                }
                return mVar;
            }
        });
        String string4 = getString(R.string.personal_information_sharing_list);
        kotlin.jvm.internal.h.f(string4, "getString(...)");
        final int i12 = 3;
        List listB0 = kotlin.collections.t.b0(c1558w, c1558w2, c1558w3, new C1558w(string4, false, false, new p051dc.a(this) { // from class: com.ugreen.iot.ui.user.E

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InformationProtectionActivity f28877b;

            {
                this.f28877b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                int i13 = i12;
                kotlin.m mVar = kotlin.m.f33901a;
                InformationProtectionActivity informationProtectionActivity = this.f28877b;
                switch (i13) {
                    case 0:
                        int i14 = InformationProtectionActivity.f28892o;
                        String string5 = informationProtectionActivity.getString(R.string.userAgreement);
                        kotlin.jvm.internal.h.f(string5, "getString(...)");
                        informationProtectionActivity.H(1, string5);
                        break;
                    case 1:
                        int i15 = InformationProtectionActivity.f28892o;
                        String string6 = informationProtectionActivity.getString(R.string.privacy_policy_str);
                        kotlin.jvm.internal.h.f(string6, "getString(...)");
                        informationProtectionActivity.H(2, string6);
                        break;
                    case 2:
                        int i16 = InformationProtectionActivity.f28892o;
                        String string7 = informationProtectionActivity.getString(R.string.personal_info_collection_str);
                        kotlin.jvm.internal.h.f(string7, "getString(...)");
                        informationProtectionActivity.H(3, string7);
                        break;
                    case 3:
                        int i17 = InformationProtectionActivity.f28892o;
                        String string8 = informationProtectionActivity.getString(R.string.personal_information_sharing_list);
                        kotlin.jvm.internal.h.f(string8, "getString(...)");
                        informationProtectionActivity.H(4, string8);
                        break;
                    default:
                        int i18 = InformationProtectionActivity.f28892o;
                        if (!Q3.l.H()) {
                            String string9 = informationProtectionActivity.getString(R.string.withdrawal_of_consent_successful);
                            kotlin.jvm.internal.h.f(string9, "getString(...)");
                            informationProtectionActivity.runOnUiThread(new com.ugreen.iot.base.e(informationProtectionActivity, string9, 1));
                            Q3.l.G(0);
                            informationProtectionActivity.p();
                        } else {
                            Intent intentPutExtra = new Intent(informationProtectionActivity, (Class<?>) CancelWithdrawActivity.class).putExtra("pageType", informationProtectionActivity.getString(R.string.revoke_consent));
                            kotlin.jvm.internal.h.f(intentPutExtra, "putExtra(...)");
                            informationProtectionActivity.startActivity(intentPutExtra);
                        }
                        break;
                }
                return mVar;
            }
        }));
        String string5 = getString(R.string.revoke_consent);
        kotlin.jvm.internal.h.f(string5, "getString(...)");
        final int i13 = 4;
        List<List> listB1 = kotlin.collections.t.b0(listB0, kotlin.reflect.full.a.H(new C1558w(string5, false, false, new p051dc.a(this) { // from class: com.ugreen.iot.ui.user.E

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InformationProtectionActivity f28877b;

            {
                this.f28877b = this;
            }

            @Override // p051dc.a
            public final Object invoke() {
                int i14 = i13;
                kotlin.m mVar = kotlin.m.f33901a;
                InformationProtectionActivity informationProtectionActivity = this.f28877b;
                switch (i14) {
                    case 0:
                        int i15 = InformationProtectionActivity.f28892o;
                        String string6 = informationProtectionActivity.getString(R.string.userAgreement);
                        kotlin.jvm.internal.h.f(string6, "getString(...)");
                        informationProtectionActivity.H(1, string6);
                        break;
                    case 1:
                        int i16 = InformationProtectionActivity.f28892o;
                        String string7 = informationProtectionActivity.getString(R.string.privacy_policy_str);
                        kotlin.jvm.internal.h.f(string7, "getString(...)");
                        informationProtectionActivity.H(2, string7);
                        break;
                    case 2:
                        int i17 = InformationProtectionActivity.f28892o;
                        String string8 = informationProtectionActivity.getString(R.string.personal_info_collection_str);
                        kotlin.jvm.internal.h.f(string8, "getString(...)");
                        informationProtectionActivity.H(3, string8);
                        break;
                    case 3:
                        int i18 = InformationProtectionActivity.f28892o;
                        String string9 = informationProtectionActivity.getString(R.string.personal_information_sharing_list);
                        kotlin.jvm.internal.h.f(string9, "getString(...)");
                        informationProtectionActivity.H(4, string9);
                        break;
                    default:
                        int i19 = InformationProtectionActivity.f28892o;
                        if (!Q3.l.H()) {
                            String string10 = informationProtectionActivity.getString(R.string.withdrawal_of_consent_successful);
                            kotlin.jvm.internal.h.f(string10, "getString(...)");
                            informationProtectionActivity.runOnUiThread(new com.ugreen.iot.base.e(informationProtectionActivity, string10, 1));
                            Q3.l.G(0);
                            informationProtectionActivity.p();
                        } else {
                            Intent intentPutExtra = new Intent(informationProtectionActivity, (Class<?>) CancelWithdrawActivity.class).putExtra("pageType", informationProtectionActivity.getString(R.string.revoke_consent));
                            kotlin.jvm.internal.h.f(intentPutExtra, "putExtra(...)");
                            informationProtectionActivity.startActivity(intentPutExtra);
                        }
                        break;
                }
                return mVar;
            }
        })));
        ArrayList arrayList = new ArrayList();
        for (List list : listB1) {
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(list));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    kotlin.collections.t.g0();
                    throw null;
                }
                C1558w c1558w4 = (C1558w) obj;
                boolean z10 = i14 == 0;
                boolean z11 = i14 == kotlin.collections.t.a0(list);
                String title = c1558w4.f28325a;
                p051dc.a onClick = c1558w4.f28327d;
                kotlin.jvm.internal.h.g(title, "title");
                kotlin.jvm.internal.h.g(onClick, "onClick");
                arrayList2.add(new C1558w(title, z10, z11, onClick));
                i14 = i15;
            }
            kotlin.collections.y.l0(arrayList2, arrayList);
        }
        c1539c.a(arrayList, null);
    }

    public final void H(int i3, String str) {
        String countryCode = this.c;
        kotlin.jvm.internal.h.g(countryCode, "countryCode");
        Intent intent = new Intent(this, (Class<?>) UserWebViewActivity.class);
        intent.putExtra("type", i3);
        intent.putExtra("countryId", countryCode);
        intent.putExtra("title", str);
        startActivity(intent);
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        String strJ = this.f28352b.j("countryId", "");
        kotlin.jvm.internal.h.d(strJ);
        this.c = strJ;
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_information_protection, (ViewGroup) null, false);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) viewInflate;
        return new C0207j(recyclerView, recyclerView);
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
    }
}
