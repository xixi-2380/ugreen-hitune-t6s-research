package com.ugreen.iot.ui.user;

import F9.C0216t;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.AbstractC0924k0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.config.SelectMimeType;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1539c;
import com.ugreen.iot.ui.dev.C1571j;
import com.ugreen.iot.viewModel.C1617f0;
import com.ugreen.iot.viewModel.q0;
import com.yalantis.ucrop.UCrop;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/PersonalCenterActivityNew;", "Lcom/ugreen/iot/base/k;", "LF9/t;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PersonalCenterActivityNew extends com.ugreen.iot.base.k {
    public static final /* synthetic */ int x = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C1539c f28928n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final I2.b f28929o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final I2.b f28930p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f28931q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f28932r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f28933s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.ugreen.common.utils.s f28934t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f28935u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f28936v;
    public Uri w;

    public PersonalCenterActivityNew() {
        super(1);
        this.f28928n = new C1539c(4);
        com.ugreen.iot.ui.fragment.datamanager.j jVar = new com.ugreen.iot.ui.fragment.datamanager.j(13);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar = null;
        this.f28929o = new I2.b(lVar.b(C1617f0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalCenterActivityNew$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, jVar, new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalCenterActivityNew$special$$inlined$viewModels$default$3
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
        this.f28930p = new I2.b(lVar.b(q0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalCenterActivityNew$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalCenterActivityNew$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.k0 invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new p051dc.a() { // from class: com.ugreen.iot.ui.user.PersonalCenterActivityNew$special$$inlined$viewModels$default$6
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
        this.f28931q = "";
        this.f28932r = "";
        this.f28933s = "";
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.personal_info_protection));
        o();
        RecyclerView recyclerView = ((C0216t) B()).f2020b;
        recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
        recyclerView.setAdapter(this.f28928n);
        MMKV mmkv = this.f28352b;
        this.f28931q = String.valueOf(mmkv.j("userId", ""));
        this.f28932r = String.valueOf(mmkv.j("token", ""));
        this.f28933s = String.valueOf(mmkv.j(ak.f23976a, ""));
        this.f28935u = mmkv.j("pic", "");
        if (H().i() == null) {
            q0 q0VarH = H();
            q0VarH.f29260b.d(mmkv.j("nickName", ""), "key_nick_name");
        }
        M();
        ((F9.g0) y()).f1921d.a(2, 0, 0);
        String string = getString(R.string.logout);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        int i3 = 0;
        F(string, new X(this, i3));
        I().w.e(this, new C1571j(new Y(this, i3), 7));
        I().f29229y.e(this, new C1571j(new Y(this, 8), 7));
        I().f29206A.e(this, new C1571j(new Y(this, 2), 7));
        I().k.e(this, new C1571j(new Y(this, 3), 7));
    }

    public final q0 H() {
        return (q0) this.f28930p.getValue();
    }

    public final C1617f0 I() {
        return (C1617f0) this.f28929o.getValue();
    }

    public final void J(int i3) {
        this.f28934t = new com.ugreen.common.utils.s();
        if (i3 == 0) {
            kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(this), null, null, new PersonalCenterActivityNew$openCamera$1(this, null), 3);
            return;
        }
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(SelectMimeType.SYSTEM_IMAGE);
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{SelectMimeType.SYSTEM_IMAGE});
        startActivityForResult(intent, 101);
    }

    public final boolean K() {
        return (this.f28931q.equals("") || this.f28932r.equals("") || this.f28933s.equals("")) ? false : true;
    }

    public final void L(p051dc.a aVar) {
        if (this.f28936v) {
            return;
        }
        this.f28936v = true;
        kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(this), null, null, new PersonalCenterActivityNew$profileEdit$1(this, aVar, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    public final void M() {
        int i3;
        String str;
        MMKV mmkvB = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");
        String strJ = mmkvB.j("userId", "");
        String strJ2 = mmkvB.j("token", "");
        String strJ3 = mmkvB.j(ak.f23976a, "");
        if (kotlin.text.x.n0(strJ, "", false) || kotlin.text.x.n0(strJ2, "", false) || kotlin.text.x.n0(strJ3, "", false)) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp false");
            i3 = R.drawable.ic_avatar_default;
        } else {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.i("isLoginApp", "isLoginApp true");
            i3 = R.drawable.ic_avatar_login_default;
        }
        int i10 = i3;
        MMKV mmkv = this.f28352b;
        String strJ4 = mmkv.j("account", "");
        if (strJ4 == null) {
            strJ4 = "";
        }
        String strJ5 = mmkv.j(az.f24035O, "");
        if (strJ5 == null) {
            strJ5 = "";
        }
        String strJ6 = mmkv.j("countryEn", "");
        if (strJ6 == null) {
            strJ6 = "";
        }
        String strJ7 = mmkv.j("userId", "");
        if (strJ7 == null) {
            strJ7 = "";
        }
        String strJ8 = mmkv.j("countryCode", "");
        if (strJ8 == null) {
            strJ8 = "";
        }
        String strJ9 = mmkv.j(ak.f23976a, "");
        if (strJ9 == null) {
            strJ9 = "";
        }
        String strJ10 = mmkv.j("token", "");
        boolean z12 = !(strJ10 == null || kotlin.text.q.N0(strJ10));
        String strJ11 = mmkv.j("refreshToken", "");
        boolean z13 = !(strJ11 == null || kotlin.text.q.N0(strJ11));
        String strJ12 = mmkv.j(com.ugreen.common.g.f27622B, Locale.getDefault().getLanguage());
        if (kotlin.text.q.z0(strJ12 == null ? "zh" : strJ12, "zh", false)) {
            str = strJ5;
        } else if (kotlin.text.q.z0(strJ12 != null ? strJ12 : "zh", "zh-Hans", false)) {
            str = strJ5;
        } else {
            str = strJ6;
        }
        String strI = H().i();
        String strJ13 = mmkv.j("countryId", "");
        StringBuilder sbO = androidx.media3.common.d.o("source=PersonalCenter.buildPersonalCenterItems, nickName=", strI, ", account=", strJ4, ", countryText=");
        D0.c.C(sbO, str, ", country=", strJ5, ", countryEn=");
        D0.c.C(sbO, strJ6, ", countryId=", strJ13, ", userCountryCode=");
        D0.c.C(sbO, strJ8, ", appUrl=", strJ9, ", language=");
        D0.c.C(sbO, strJ12, ", userId=", strJ7, ", hasToken=");
        sbO.append(z12);
        sbO.append(", hasRefreshToken=");
        sbO.append(z13);
        Log.d("AccountEnvTrace", sbO.toString());
        String string = getString(R.string.avatar);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        String str2 = this.f28935u;
        String str3 = str;
        com.ugreen.iot.adapter.I i11 = new com.ugreen.iot.adapter.I(string, null, str2 == null ? "" : str2, i10, new PersonalCenterActivityNew$buildPersonalCenterItems$groups$1(this), UMErrorCode.E_UM_BE_FILE_OVERSIZE);
        String string2 = getString(R.string.nickname);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        String strI2 = H().i();
        if (strI2 == null || strI2.length() == 0) {
            strI2 = getString(R.string.nick_name_placeholder);
            kotlin.jvm.internal.h.d(strI2);
        }
        List listB0 = kotlin.collections.t.b0(i11, new com.ugreen.iot.adapter.I(string2, strI2, null, 0, new PersonalCenterActivityNew$buildPersonalCenterItems$groups$2(this), 124));
        String string3 = getString(R.string.account);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        com.ugreen.iot.adapter.I i12 = new com.ugreen.iot.adapter.I(string3, strJ4, null, 0, null, 236);
        String string4 = getString(R.string.area);
        kotlin.jvm.internal.h.f(string4, "getString(...)");
        com.ugreen.iot.adapter.I i13 = new com.ugreen.iot.adapter.I(string4, str3, null, 0, null, 236);
        String string5 = getString(R.string.change_password);
        kotlin.jvm.internal.h.f(string5, "getString(...)");
        List listB1 = kotlin.collections.t.b0(i12, i13, new com.ugreen.iot.adapter.I(string5, null, null, 0, new PersonalCenterActivityNew$buildPersonalCenterItems$groups$3(this), 126));
        String string6 = getString(R.string.cancel_account);
        kotlin.jvm.internal.h.f(string6, "getString(...)");
        List<List> listB2 = kotlin.collections.t.b0(listB0, listB1, kotlin.reflect.full.a.H(new com.ugreen.iot.adapter.I(string6, null, null, 0, new PersonalCenterActivityNew$buildPersonalCenterItems$groups$4(this), 126)));
        ArrayList arrayList = new ArrayList();
        for (List list : listB2) {
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(list));
            int i14 = 0;
            for (Object obj : list) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    kotlin.collections.t.g0();
                    throw null;
                }
                com.ugreen.iot.adapter.I i16 = (com.ugreen.iot.adapter.I) obj;
                boolean z14 = i14 == 0;
                boolean z15 = i14 == kotlin.collections.t.a0(list);
                String title = i16.f28245a;
                String rightText = i16.f28246b;
                String str4 = i16.c;
                int i17 = i16.f28247d;
                boolean z16 = i16.f28248e;
                p051dc.a aVar = i16.f28251h;
                kotlin.jvm.internal.h.g(title, "title");
                kotlin.jvm.internal.h.g(rightText, "rightText");
                arrayList2.add(new com.ugreen.iot.adapter.I(title, rightText, str4, i17, z16, z14, z15, aVar));
                i14 = i15;
            }
            kotlin.collections.y.l0(arrayList2, arrayList);
        }
        this.f28928n.a(arrayList, null);
    }

    public final void N(Intent intent) {
        UCrop.Options options = new UCrop.Options();
        options.setToolbarColor(0);
        options.setStatusBarColor(0);
        if ((intent != null ? intent.getData() : null) != null) {
            Uri uriFromFile = Uri.fromFile(new File(getCacheDir(), "cropped_image.jpg"));
            Uri data = intent.getData();
            if (data != null) {
                UCrop.of(data, uriFromFile).withAspectRatio(1.0f, 1.0f).withMaxResultSize(172, 172).withOptions(options).start(this);
                return;
            }
            return;
        }
        String str = (String) H().f29260b.b("key_camera_file_path");
        File file = str != null ? new File(str) : null;
        if (file == null) {
            return;
        }
        UCrop.of(Uri.fromFile(file), Uri.fromFile(new File(getCacheDir(), "cropped_image.jpg"))).withAspectRatio(1.0f, 1.0f).withMaxResultSize(172, 172).withOptions(options).start(this);
    }

    public final void O() {
        com.ugreen.uikit.dialog.P pA = com.ugreen.uikit.dialog.e0.a(getString(R.string.tip), 0, false, 0, 0, getString(R.string.register_experience), 0, getString(R.string.login_now), 0, null, null, 4193722);
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.h.f(supportFragmentManager, "getSupportFragmentManager(...)");
        com.ugreen.uikit.dialog.P.H(pA, supportFragmentManager, null, null, new Y(this, 6), 14);
    }

    @Override // androidx.fragment.app.M, androidx.activity.o, android.app.Activity
    public final void onActivityResult(int i3, int i10, Intent intent) {
        super.onActivityResult(i3, i10, intent);
        if (i3 == 101 && i10 == -1) {
            N(intent);
            return;
        }
        if (i3 == 2002 && i10 == -1) {
            N(intent);
            return;
        }
        if (i3 == 69 && i10 == -1) {
            kotlin.jvm.internal.h.d(intent);
            Uri output = UCrop.getOutput(intent);
            if (output != null) {
                I().f29212G = String.valueOf(output.getPath());
                I().q();
                return;
            }
            return;
        }
        if (i10 == 96) {
            kotlin.jvm.internal.h.d(intent);
            Throwable error = UCrop.getError(intent);
            if (error != null) {
                Toast.makeText(this, error.getMessage(), 0).show();
            }
        }
    }

    @Override // com.ugreen.iot.base.k, com.ugreen.iot.base.o, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_personal_center_new, (ViewGroup) null, false);
        RecyclerView recyclerView = (RecyclerView) p095h3.d.t(R.id.recyclerView, viewInflate);
        if (recyclerView != null) {
            return new C0216t((ConstraintLayout) viewInflate, recyclerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.recyclerView)));
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
    }
}
