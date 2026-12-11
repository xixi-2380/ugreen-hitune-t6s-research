package com.ugreen.iot.ui;

import F9.C0210m;
import android.app.Application;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.G;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import androidx.fragment.app.AbstractC0924k0;
import androidx.fragment.app.C0903a;
import androidx.fragment.app.H;
import androidx.p011lifecycle.n0;
import com.facebook.react.ReactApplication;
import com.facebook.react.modules.core.DefaultHardwareBackBtnHandler;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.aiaudio.vendor.sparkchain.B;
import com.ugreen.data.UserInfo;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.iot.R;
import com.ugreen.iot.base.MyApplication;
import com.ugreen.iot.base.t;
import com.ugreen.iot.ui.fragment.home.DevicesFragment;
import com.ugreen.iot.ui.fragment.home.r;
import com.ugreen.iot.ui.fragment.home.s;
import com.ugreen.iot.viewModel.C1619g0;
import com.ugreen.iot.viewModel.L;
import com.ugreen.iot.viewModel.MainTab;
import com.ugreen.iot.viewModel.T;
import com.ugreen.rnmodule.ear.controller.p;
import com.ugreen.rnmodule.ear.model.HomeBarRectType;
import com.ugreen.rnmodule.ear.model.UserInitInfoData;
import com.ugreen.uikit.widget.UBottomNavigationView;
import com.ugreen.webview.BuildConfig;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.u;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ugreen/iot/ui/MainActivity;", "Lcom/ugreen/iot/base/i;", "LF9/m;", "Lcom/facebook/react/modules/core/DefaultHardwareBackBtnHandler;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainActivity extends com.ugreen.iot.base.i implements DefaultHardwareBackBtnHandler {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f28444t = 0;
    public final I2.b j;
    public final I2.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f28445l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List f28446m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f28447n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f28448o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f28449p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f28450q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f28451r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public L f28452s;

    public MainActivity() {
        a aVar = new a(this, 4);
        kotlin.jvm.internal.l lVar = kotlin.jvm.internal.k.f33897a;
        final p051dc.a aVar2 = null;
        this.j = new I2.b(lVar.b(C1619g0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.MainActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, aVar, new p051dc.a() { // from class: com.ugreen.iot.ui.MainActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.k = new I2.b(lVar.b(T.class), new p051dc.a() { // from class: com.ugreen.iot.ui.MainActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, new E9.a(20), new p051dc.a() { // from class: com.ugreen.iot.ui.MainActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // p051dc.a
            public final C0.c invoke() {
                C0.c cVar;
                p051dc.a aVar3 = aVar2;
                return (aVar3 == null || (cVar = (C0.c) aVar3.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : cVar;
            }
        });
        this.f28446m = EmptyList.INSTANCE;
        this.f28447n = true;
        this.f28451r = "";
    }

    public static final void B(MainActivity mainActivity, List list) {
        mainActivity.getClass();
        ArrayList arrayList = new ArrayList(u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(O((MainTab) it.next()));
        }
        ((C0210m) mainActivity.x()).f1958b.setTabs(arrayList);
        MainTab[] mainTabArrValues = MainTab.values();
        ArrayList arrayList2 = new ArrayList();
        for (MainTab mainTab : mainTabArrValues) {
            if (!list.contains(mainTab) || (mainTab == MainTab.WhiteNoise && !mainActivity.N(list))) {
                arrayList2.add(mainTab);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            mainActivity.J((MainTab) it2.next());
        }
        if (mainActivity.N(list)) {
            mainActivity.K();
        } else {
            mainActivity.f28450q = false;
            ((C0210m) mainActivity.x()).f1959d.setVisibility(8);
        }
        mainActivity.M((MainTab) mainActivity.G().j.getValue());
    }

    public static final int C(MainActivity mainActivity, String str) {
        mainActivity.getClass();
        if (kotlin.jvm.internal.h.b(str, com.ugreen.common.g.f27646g) || kotlin.jvm.internal.h.b(str, com.ugreen.common.g.k)) {
            return 0;
        }
        if (kotlin.jvm.internal.h.b(str, com.ugreen.common.g.f27642b) || kotlin.jvm.internal.h.b(str, com.ugreen.common.g.f27645f)) {
            return 1;
        }
        if (kotlin.jvm.internal.h.b(str, com.ugreen.common.g.f27649l) || kotlin.jvm.internal.h.b(str, com.ugreen.common.g.f27653p)) {
            return 2;
        }
        return (kotlin.jvm.internal.h.b(str, com.ugreen.common.g.f27654q) || kotlin.jvm.internal.h.b(str, com.ugreen.common.g.f27658u)) ? 3 : Integer.MAX_VALUE;
    }

    public static String I(MainTab mainTab) {
        return D0.c.k("main_tab_fragment_", mainTab.name());
    }

    public static ca.a O(MainTab mainTab) {
        int i3 = d.f28465a[mainTab.ordinal()];
        if (i3 == 1) {
            return new ca.a(mainTab.getTabId(), R.string.tab_devices, R.drawable.tab_devices, Integer.valueOf(R.drawable.tab_devices_select));
        }
        if (i3 == 2) {
            return new ca.a(mainTab.getTabId(), R.string.tab_white_noise, R.drawable.tab_white_noise, Integer.valueOf(R.drawable.tab_white_noise_select));
        }
        if (i3 == 3) {
            return new ca.a(mainTab.getTabId(), R.string.tab_mine, R.drawable.tab_mine, Integer.valueOf(R.drawable.tab_mine_select));
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.ugreen.iot.base.i
    public final void A(Bundle bundle) {
        int i3 = 1;
        ((C0210m) x()).f1958b.setClipToOutline(true);
        UBottomNavigationView uBottomNavigationView = ((C0210m) x()).f1958b;
        com.facebook.react.views.safeareaview.a aVar = new com.facebook.react.views.safeareaview.a(this, i3);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(uBottomNavigationView, aVar);
        ((C0210m) x()).f1958b.setOnTabSelectedListener(new B(this, i3));
        ConstraintLayout constraintLayout = ((C0210m) x()).f1957a;
        kotlin.jvm.internal.h.f(constraintLayout, "getRoot(...)");
        constraintLayout.getViewTreeObserver().addOnPreDrawListener(new g(constraintLayout, this));
        getOnBackPressedDispatcher().a(this, new G(this, 2));
    }

    public final s D() {
        this.f28450q = false;
        ((C0210m) x()).f1959d.setVisibility(0);
        String strI = I(MainTab.WhiteNoise);
        H hE = getSupportFragmentManager().E(strI);
        if (hE instanceof s) {
            s sVar = (s) hE;
            if (sVar.getId() == R.id.whiteNoiseLayer) {
                return sVar;
            }
        }
        if (hE != null) {
            AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            C0903a c0903a = new C0903a(supportFragmentManager);
            c0903a.o(hE);
            c0903a.k();
        }
        s sVar2 = new s();
        sVar2.setArguments(com.facebook.imagepipeline.nativecode.b.u());
        AbstractC0924k0 supportFragmentManager2 = getSupportFragmentManager();
        supportFragmentManager2.getClass();
        C0903a c0903a2 = new C0903a(supportFragmentManager2);
        c0903a2.d(R.id.whiteNoiseLayer, sVar2, strI, 1);
        c0903a2.k();
        P(false);
        return sVar2;
    }

    public final HomeBarRectType E() {
        UBottomNavigationView customTabLayout = ((C0210m) x()).f1958b;
        kotlin.jvm.internal.h.f(customTabLayout, "customTabLayout");
        int[] iArr = new int[2];
        customTabLayout.getLocationOnScreen(iArr);
        return new HomeBarRectType(iArr[0], iArr[1], customTabLayout.getWidth(), customTabLayout.getHeight());
    }

    public final T F() {
        return (T) this.k.getValue();
    }

    public final C1619g0 G() {
        return (C1619g0) this.j.getValue();
    }

    public final boolean H() {
        H hE = getSupportFragmentManager().E(I(MainTab.WhiteNoise));
        return (hE instanceof s) && ((s) hE).getId() == R.id.whiteNoiseLayer;
    }

    public final void J(MainTab mainTab) {
        H hE = getSupportFragmentManager().E(I(mainTab));
        if (hE == null) {
            return;
        }
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C0903a c0903a = new C0903a(supportFragmentManager);
        c0903a.o(hE);
        c0903a.k();
    }

    public final void K() {
        if (!N(this.f28446m) || H() || this.f28450q) {
            return;
        }
        this.f28450q = true;
        if (this.f28449p) {
            ((C0210m) x()).f1957a.post(new c(this, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L() {
        Object objM708constructorimpl;
        if (this.f28450q) {
            this.f28450q = false;
            if (isFinishing() || isDestroyed() || !N(this.f28446m) || H()) {
                return;
            }
            boolean z10 = s.c;
            Application application = getApplication();
            kotlin.jvm.internal.h.f(application, "getApplication(...)");
            if (s.c) {
                return;
            }
            s.c = true;
            try {
                com.ugreen.rnmodule.rn.m mVarT = J.c.T((ReactApplication) application);
                Object obj = com.ugreen.rnmodule.rn.k.f29639a;
                List packages = ((MyApplication) mVarT).c.getPackages();
                ((MyApplication) mVarT).c.getClass();
                com.ugreen.rnmodule.rn.k.b(application, (ArrayList) packages, "", "assets://white-noise.bundle", false).start();
                boolean z11 = com.ugreen.common.l.f27667a;
                Log.i("WhiteNoiseReactFragment", "prewarm white-noise ReactHost started");
                objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
            Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
            if (thM711exceptionOrNullimpl != null) {
                boolean z12 = s.c;
                s.c = false;
                boolean z13 = com.ugreen.common.l.f27667a;
                AbstractC1141j.z("prewarm white-noise ReactHost failed: ", thM711exceptionOrNullimpl.getMessage(), "WhiteNoiseReactFragment");
            }
        }
    }

    public final void M(MainTab mainTab) {
        H hD;
        H hE;
        p pVar;
        int i3;
        MainTab mainTab2 = mainTab;
        if (!this.f28446m.contains(mainTab2)) {
            mainTab2 = null;
        }
        if (mainTab2 == null) {
            mainTab2 = MainTab.Device;
        }
        int iIndexOf = this.f28446m.indexOf(mainTab2);
        Integer numValueOf = Integer.valueOf(iIndexOf);
        if (iIndexOf < 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        UBottomNavigationView uBottomNavigationView = ((C0210m) x()).f1958b;
        int i10 = UBottomNavigationView.f29795t;
        ArrayList arrayList = uBottomNavigationView.f29796a;
        ArrayList arrayList2 = uBottomNavigationView.f29797b;
        if (iIntValue >= 0 && iIntValue < arrayList2.size() && iIntValue != (i3 = uBottomNavigationView.f29799e)) {
            uBottomNavigationView.g((View) arrayList2.get(i3), (ca.a) arrayList.get(uBottomNavigationView.f29799e));
            uBottomNavigationView.f29799e = iIntValue;
            uBottomNavigationView.f((View) arrayList2.get(iIntValue), (ca.a) arrayList.get(iIntValue));
            uBottomNavigationView.f29800f.setTranslationX(uBottomNavigationView.i(iIntValue));
            uBottomNavigationView.post(new ga.c(uBottomNavigationView, iIntValue, 0));
        }
        boolean zN = N(this.f28446m);
        if (zN) {
            if (mainTab2 == MainTab.WhiteNoise) {
                D();
            } else {
                K();
            }
        }
        if (zN && mainTab2 == MainTab.WhiteNoise) {
            F().I(E());
        } else {
            MainTab mainTab3 = MainTab.WhiteNoise;
            if (mainTab2 == mainTab3 && N(this.f28446m)) {
                hD = D();
            } else {
                String strI = I(mainTab2);
                H hE2 = getSupportFragmentManager().E(strI);
                if (hE2 == null) {
                    int i11 = d.f28465a[mainTab2.ordinal()];
                    if (i11 == 1) {
                        hE2 = new DevicesFragment();
                    } else if (i11 == 2) {
                        hE2 = new s();
                        hE2.setArguments(com.facebook.imagepipeline.nativecode.b.u());
                    } else {
                        if (i11 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        hE2 = new r();
                    }
                    AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    C0903a c0903a = new C0903a(supportFragmentManager);
                    c0903a.d(R.id.vpMain, hE2, strI, 1);
                    if (mainTab2 != mainTab3 || !this.f28447n) {
                        c0903a.n(hE2);
                    }
                    c0903a.k();
                    if (mainTab2 == mainTab3 && this.f28447n) {
                        P(false);
                    }
                }
                hD = hE2;
            }
            AbstractC0924k0 supportFragmentManager2 = getSupportFragmentManager();
            supportFragmentManager2.getClass();
            C0903a c0903a2 = new C0903a(supportFragmentManager2);
            boolean z10 = false;
            for (MainTab mainTab4 : MainTab.values()) {
                if ((mainTab4 != MainTab.WhiteNoise || !zN) && (hE = getSupportFragmentManager().E(I(mainTab4))) != null) {
                    if (hE.equals(hD)) {
                        F().I(E());
                        c0903a2.q(hE);
                    } else {
                        c0903a2.n(hE);
                    }
                    z10 = true;
                }
            }
            if (z10) {
                c0903a2.k();
            }
        }
        MainTab mainTab5 = MainTab.WhiteNoise;
        boolean z11 = mainTab2 == mainTab5;
        H hE3 = getSupportFragmentManager().E(I(mainTab5));
        if ((hE3 instanceof s ? (s) hE3 : null) != null) {
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.i("WhiteNoiseReactFragment", "WhiteNoiseReactFragment setPageVisible visible: " + z11);
            if (z11) {
                UserInitInfoData userInitInfoData = new UserInitInfoData(false, !Q3.l.H(), !q.z0(BuildConfig.FLAVOR, BuildConfig.FLAVOR, false), Q3.l.B(), Q3.l.A(), Q3.l.z(), "light");
                if (com.th3rdwave.safeareacontext.g.f26798e == null) {
                    com.th3rdwave.safeareacontext.g.f26798e = new He.d();
                }
                He.d dVar = com.th3rdwave.safeareacontext.g.f26798e;
                if (dVar != null && (pVar = (p) dVar.f2554d) != null) {
                    pVar.invoke(userInitInfoData);
                }
            }
        }
        P(mainTab2 == mainTab5);
        if (zN || mainTab2 == mainTab5) {
            return;
        }
        J(mainTab5);
    }

    public final boolean N(List list) {
        return this.f28447n && list.contains(MainTab.WhiteNoise);
    }

    public final void P(boolean z10) {
        View view;
        boolean z11 = this.f28447n;
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (!z11) {
            ((C0210m) x()).f1959d.setTranslationX(CropImageView.DEFAULT_ASPECT_RATIO);
            return;
        }
        H hE = getSupportFragmentManager().E(I(MainTab.WhiteNoise));
        s sVar = hE instanceof s ? (s) hE : null;
        if (sVar == null) {
            return;
        }
        FrameLayout frameLayout = ((C0210m) x()).f1959d;
        int width = ((C0210m) x()).f1957a.getWidth();
        Integer numValueOf = width > 0 ? Integer.valueOf(width) : null;
        float fIntValue = numValueOf != null ? numValueOf.intValue() : getResources().getDisplayMetrics().widthPixels;
        if (!z10) {
            f10 = fIntValue;
        }
        frameLayout.setTranslationX(f10);
        if (!z10 || (view = sVar.getView()) == null) {
            return;
        }
        view.bringToFront();
    }

    @Override // com.facebook.react.modules.core.DefaultHardwareBackBtnHandler
    public final void invokeDefaultOnBackPressed() {
        this.f28448o = true;
        getOnBackPressedDispatcher().c();
        this.f28448o = false;
    }

    @Override // p107i.AbstractActivityC1757j, androidx.activity.o, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) throws IllegalAccessException {
        kotlin.jvm.internal.h.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        String languageTags = newConfig.getLocales().toLanguageTags();
        kotlin.jvm.internal.h.d(languageTags);
        if (languageTags.equals(this.f28451r)) {
            return;
        }
        this.f28451r = languageTags;
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("MainActivity", "refreshMainPageAfterLanguageChanged");
        if (this.f28446m.isEmpty()) {
            return;
        }
        Object value = G().j.getValue();
        if (!this.f28446m.contains((MainTab) value)) {
            value = null;
        }
        MainTab mainTab = (MainTab) value;
        if (mainTab == null) {
            mainTab = MainTab.Device;
        }
        UBottomNavigationView uBottomNavigationView = ((C0210m) x()).f1958b;
        List list = this.f28446m;
        ArrayList arrayList = new ArrayList(u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(O((MainTab) it.next()));
        }
        uBottomNavigationView.setTabs(arrayList);
        AbstractC0924k0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C0903a c0903a = new C0903a(supportFragmentManager);
        MainTab[] mainTabArrValues = MainTab.values();
        ArrayList arrayList2 = new ArrayList();
        boolean z11 = false;
        for (MainTab mainTab2 : mainTabArrValues) {
            if (mainTab2 != MainTab.WhiteNoise) {
                arrayList2.add(mainTab2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            H hE = getSupportFragmentManager().E(I((MainTab) it2.next()));
            if (hE != null) {
                c0903a.o(hE);
                z11 = true;
            }
        }
        if (z11) {
            c0903a.k();
        }
        M(mainTab);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:15:0x0059  */
    @Override // com.ugreen.iot.base.i, com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i3;
        String userId;
        com.ugreen.iot.utils.b bVar = com.ugreen.iot.utils.b.f29075a;
        super.onCreate(bundle);
        Configuration configuration = getResources().getConfiguration();
        kotlin.jvm.internal.h.f(configuration, "getConfiguration(...)");
        String languageTags = configuration.getLocales().toLanguageTags();
        kotlin.jvm.internal.h.d(languageTags);
        this.f28451r = languageTags;
        Application application = getApplication();
        kotlin.jvm.internal.h.f(application, "getApplication(...)");
        t.c(application);
        F().x();
        MMKV mmkv = this.f28352b;
        String strJ = mmkv.j("userId", "");
        if (strJ == null) {
            strJ = "";
        }
        String strA = p174n9.a.a();
        if (strA == null) {
            strA = mmkv.j("countryId", "");
            if (strA == null) {
                strA = "";
            }
        } else {
            if (q.N0(strA)) {
                strA = null;
            }
            if (strA == null) {
                strA = mmkv.j("countryId", "");
                if (strA == null) {
                    strA = "";
                }
            }
        }
        UserInfo userInfoC = p174n9.a.c();
        if (userInfoC != null && (userId = userInfoC.getUserId()) != null) {
            String str = q.N0(userId) ? null : userId;
            if (str != null) {
                strJ = str;
            }
        }
        AppDatabase.Companion.getClass();
        com.ugreen.db.room.base.db.e.k(strA, strJ);
        if (strJ.length() == 0) {
            o();
            F().C();
        } else {
            T tF = F();
            try {
                i3 = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                i3 = -1;
            }
            String str2 = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
            if (str2 == null) {
                str2 = "";
            }
            tF.y(i3, strA, strJ, str2);
            bVar.d(this);
            String strJ2 = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info").j("userId", "");
            String strJ3 = p000a.b.J(strJ2 != null ? strJ2 : "");
            if (strJ3 != null) {
                Y9.c.a().d(strJ3);
            }
            F().q();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        bVar.d(this);
        R5.a.q(this, "app_launch", linkedHashMap);
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("tuyatest", "AppCompatDelegate.getApplicationLocales():" + p107i.o.b());
        Log.i("tuyatest", "resources.configuration.locales[0]:" + getResources().getConfiguration().getLocales().get(0));
        Log.i("tuyatest", "Locale.getDefault:" + Locale.getDefault());
    }

    @Override // androidx.activity.o, android.app.Activity
    public final void onNewIntent(Intent intent) {
        kotlin.jvm.internal.h.g(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        if (intent.getBooleanExtra("login_flow_open_mine", false)) {
            C1619g0 c1619g0G = G();
            MainTab tab = MainTab.Mine;
            kotlin.jvm.internal.h.g(tab, "tab");
            c1619g0G.f29231e.d(tab, "tab");
            intent.removeExtra("login_flow_open_mine");
        }
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f28445l || !com.ugreen.common.utils.n.d(this)) {
            return;
        }
        this.f28445l = true;
        F().u(this);
        F().m(this);
    }

    @Override // androidx.activity.o, p055e0.h, android.app.Activity
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.h.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.clear();
    }

    @Override // com.ugreen.iot.base.i
    public final p015b1.a w() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_main, (ViewGroup) null, false);
        int i3 = R.id.customTabLayout;
        UBottomNavigationView uBottomNavigationView = (UBottomNavigationView) p095h3.d.t(R.id.customTabLayout, viewInflate);
        if (uBottomNavigationView != null) {
            i3 = R.id.vpMain;
            FrameLayout frameLayout = (FrameLayout) p095h3.d.t(R.id.vpMain, viewInflate);
            if (frameLayout != null) {
                i3 = R.id.whiteNoiseLayer;
                FrameLayout frameLayout2 = (FrameLayout) p095h3.d.t(R.id.whiteNoiseLayer, viewInflate);
                if (frameLayout2 != null) {
                    return new C0210m((ConstraintLayout) viewInflate, uBottomNavigationView, frameLayout, frameLayout2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    @Override // com.ugreen.iot.base.i
    public final void y() {
        Intent intent = getIntent();
        kotlin.jvm.internal.h.f(intent, "getIntent(...)");
        if (intent.getBooleanExtra("login_flow_open_mine", false)) {
            C1619g0 c1619g0G = G();
            MainTab tab = MainTab.Mine;
            kotlin.jvm.internal.h.g(tab, "tab");
            c1619g0G.f29231e.d(tab, "tab");
            intent.removeExtra("login_flow_open_mine");
        }
    }

    @Override // com.ugreen.iot.base.i
    public final void z() {
        F().f29171o.e(this, new h(new b(this, 0)));
        com.ugreen.iot.base.f.h(this, F().f29175s, new MainActivity$initObserver$2(this, null));
        F().f29160D.e(this, new h(new b(this, 1)));
        com.ugreen.iot.base.f.h(this, F().f29158B, new MainActivity$initObserver$4(this, null));
        com.ugreen.iot.base.f.f(this, F().f29178v, new MainActivity$initObserver$5(this, null));
        com.ugreen.iot.base.f.h(this, G().f29234h, new MainActivity$observeTabChanges$1(this, null));
        com.ugreen.iot.base.f.h(this, G().f29233g, new MainActivity$observeTabChanges$2(this, null));
        com.ugreen.iot.base.f.h(this, G().j, new MainActivity$observeTabChanges$3(this, null));
    }
}
