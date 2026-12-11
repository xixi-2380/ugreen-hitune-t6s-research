package com.ugreen.iot.ui;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AbstractC0880j0;
import androidx.p011lifecycle.A;
import androidx.p011lifecycle.n0;
import com.airbnb.lottie.LottieAnimationView;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.DeviceBean;
import com.ugreen.data.UserInfo;
import com.ugreen.data.WallpaperBean;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.iot.R;
import com.ugreen.iot.data.AgreedResponse;
import com.ugreen.iot.data.CountryInfo;
import com.ugreen.iot.data.CountryResponse;
import com.ugreen.iot.data.DataChange;
import com.ugreen.iot.data.DataWallpaperChange;
import com.ugreen.iot.data.DeviceInfo;
import com.ugreen.iot.data.LanguageResponse;
import com.ugreen.iot.data.UserResponse;
import com.ugreen.iot.data.VisitorResponse;
import com.ugreen.iot.ui.user.V;
import com.ugreen.iot.viewModel.C1635t;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;
import kotlin.text.q;
import kotlin.text.x;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/ugreen/iot/ui/SplashActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SplashActivity extends com.ugreen.iot.base.f {
    public static final /* synthetic */ int k = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Eb.b f28453i;
    public final I2.b j;

    /* JADX INFO: renamed from: com.ugreen.iot.ui.SplashActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.iot.ui.SplashActivity$onCreate$1", f = "SplashActivity.kt", l = {}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
            return SplashActivity.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            SplashActivity.w(SplashActivity.this);
            return kotlin.m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
        }
    }

    public SplashActivity() {
        final p051dc.a aVar = null;
        this.j = new I2.b(kotlin.jvm.internal.k.f33897a.b(C1635t.class), new p051dc.a() { // from class: com.ugreen.iot.ui.SplashActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final n0 invoke() {
                return this.getViewModelStore();
            }
        }, new E9.a(21), new p051dc.a() { // from class: com.ugreen.iot.ui.SplashActivity$special$$inlined$viewModels$default$3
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
    }

    public static DataChange A(String str) {
        try {
            return (DataChange) new Gson().fromJson(str, new j().getType());
        } catch (JsonSyntaxException | Exception unused) {
            return null;
        }
    }

    public static DataWallpaperChange B(String str) {
        try {
            return (DataWallpaperChange) new Gson().fromJson(str, new k().getType());
        } catch (JsonSyntaxException | Exception unused) {
            return null;
        }
    }

    public static CountryResponse C(String str) {
        try {
            return (CountryResponse) new Gson().fromJson(str, CountryResponse.class);
        } catch (JsonSyntaxException | Exception unused) {
            return null;
        }
    }

    public static AgreedResponse D(String str) {
        try {
            return (AgreedResponse) new Gson().fromJson(str, AgreedResponse.class);
        } catch (JsonSyntaxException e10) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e("parseIsAgreedJson000 旧数据：", "jsonString: " + str + ", error: " + e10.getMessage());
            return null;
        } catch (Exception e11) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e("parseIsAgreedJson111 旧数据：", "jsonString: " + str + ", error: " + e11.getMessage());
            return null;
        }
    }

    public static VisitorResponse E(String str) {
        try {
            return (VisitorResponse) new Gson().fromJson(str, VisitorResponse.class);
        } catch (JsonSyntaxException e10) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e("parseIsVisitorJson000 旧数据：", "jsonString: " + str + ", error: " + e10.getMessage());
            return null;
        } catch (Exception e11) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e("parseIsVisitorJson111 旧数据：", "jsonString: " + str + ", error: " + e11.getMessage());
            return null;
        }
    }

    public static LanguageResponse F(String str) {
        try {
            return (LanguageResponse) new Gson().fromJson(str, LanguageResponse.class);
        } catch (JsonSyntaxException e10) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.e("parseLanguageJson000 旧数据：", "jsonString: " + str + ", error: " + e10.getMessage());
            return null;
        } catch (Exception e11) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e("parseLanguageJson111 旧数据：", "jsonString: " + str + ", error: " + e11.getMessage());
            return null;
        }
    }

    public static String G(String str) {
        Matcher matcher = Pattern.compile("[0-9A-Fa-f]{2}:[0-9A-Fa-f]{2}:[0-9A-Fa-f]{2}:[0-9A-Fa-f]{2}:[0-9A-Fa-f]{2}:[0-9A-Fa-f]{2}").matcher(str);
        if (!matcher.find()) {
            return "";
        }
        String strGroup = matcher.group();
        kotlin.jvm.internal.h.d(strGroup);
        return strGroup;
    }

    public static UserResponse H(String str) {
        try {
            return (UserResponse) new Gson().fromJson(str, UserResponse.class);
        } catch (JsonSyntaxException | Exception unused) {
            return null;
        }
    }

    public static final void w(SplashActivity splashActivity) {
        String userId;
        MMKV mmkv = splashActivity.f28352b;
        com.ugreen.db.room.base.db.e eVar = AppDatabase.Companion;
        String strA = p174n9.a.a();
        String str = "";
        if (strA == null) {
            strA = "";
        }
        UserInfo userInfoC = p174n9.a.c();
        if (userInfoC != null && (userId = userInfoC.getUserId()) != null) {
            str = userId;
        }
        eVar.getClass();
        com.ugreen.db.room.base.db.e.k(strA, str);
        List list = com.ugreen.common.g.f27641a;
        boolean zE = mmkv.e("isAgreed", false);
        com.ugreen.iot.utils.c.a(splashActivity);
        Lazy lazy = com.ugreen.common.session.c.f27675e;
        if (p000a.a.M().b() && zE) {
            String strB = p174n9.a.b();
            String strA2 = p174n9.a.a();
            String strJ = mmkv.j(com.ugreen.common.g.f27622B, Locale.getDefault().getLanguage());
            kotlin.jvm.internal.h.d(strA2);
            if (strJ == null) {
                strJ = Locale.getDefault().getLanguage();
            }
            kotlin.jvm.internal.h.d(strJ);
            splashActivity.s(strA2, strJ, strB);
            Intent intent = new Intent(splashActivity, (Class<?>) MainActivity.class);
            intent.addFlags(603979776);
            splashActivity.startActivity(intent);
        } else {
            p000a.a.M().e();
            splashActivity.startActivity(V.e(splashActivity, false, !zE, 16));
        }
        splashActivity.finish();
    }

    public static String y(String str) {
        kotlin.text.m mVarFind$default = Regex.find$default(new Regex("([0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){5})$"), str, 0, 2, null);
        return mVarFind$default != null ? ((kotlin.text.n) mVarFind$default).c() : "";
    }

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) throws Throwable {
        (Build.VERSION.SDK_INT >= 31 ? new p155m0.b(this) : new com.ugreen.unisdk.h6magic.utlis.f(this, 16)).j();
        super.onCreate(bundle);
        AbstractC0880j0.k(getWindow(), false);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_splash, (ViewGroup) null, false);
        int i3 = R.id.lottiePre;
        ImageView imageView = (ImageView) p095h3.d.t(R.id.lottiePre, viewInflate);
        if (imageView != null) {
            i3 = R.id.lottieSplash;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) p095h3.d.t(R.id.lottieSplash, viewInflate);
            if (lottieAnimationView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                this.f28453i = new Eb.b(constraintLayout, imageView, lottieAnimationView, 3);
                setContentView(constraintLayout);
                String str = com.ugreen.common.g.f27622B;
                MMKV mmkv = this.f28352b;
                String strJ = mmkv.j(str, "");
                kotlin.jvm.internal.h.d(strJ);
                if (q.N0(strJ)) {
                    strJ = Locale.getDefault().getLanguage();
                    kotlin.jvm.internal.h.d(strJ);
                    mmkv.m(str, com.ugreen.common.utils.g.d(strJ));
                }
                boolean zE = mmkv.e("isAgreed", false);
                String strJ2 = mmkv.j(ak.f23976a, "");
                String strJ3 = mmkv.j("countryId", "");
                if (!zE && strJ2 != null && !q.N0(strJ2) && strJ3 != null && !q.N0(strJ3)) {
                    s(strJ3, strJ, strJ2);
                    ((C1635t) this.j.getValue()).l();
                }
                x();
                if (bundle != null) {
                    D.A(A.h(this), null, null, new AnonymousClass1(null), 3);
                    return;
                }
                Eb.b bVar = this.f28453i;
                if (bVar == null) {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
                ((LottieAnimationView) bVar.f1359d).f14580e.f14693b.addListener(new i(this));
                Eb.b bVar2 = this.f28453i;
                if (bVar2 != null) {
                    ((LottieAnimationView) bVar2.f1359d).g();
                    return;
                } else {
                    kotlin.jvm.internal.h.n("binding");
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }

    public final void x() throws Throwable {
        SQLiteDatabase readableDatabase;
        String string;
        SQLiteDatabase sQLiteDatabase;
        String language;
        com.ugreen.iot.data.UserInfo value;
        CountryInfo value2;
        CountryInfo value3;
        CountryInfo value4;
        CountryInfo value5;
        CountryInfo value6;
        CountryInfo value7;
        CountryInfo value8;
        CountryInfo value9;
        WallpaperBean wallpaperBean;
        List<DeviceInfo> value10;
        String str = "earphone_list";
        if (j().e("isAddOldData", false)) {
            return;
        }
        if (new File(getDatabasePath("DCStorage").getAbsolutePath()).exists()) {
            String absolutePath = getDatabasePath("DCStorage").getAbsolutePath();
            kotlin.jvm.internal.h.f(absolutePath, "getAbsolutePath(...)");
            readableDatabase = new t9.a(this, absolutePath).getReadableDatabase();
        } else {
            readableDatabase = new t9.a(this).getReadableDatabase();
        }
        SQLiteDatabase sQLiteDatabase2 = readableDatabase;
        Cursor cursorRawQuery = sQLiteDatabase2.rawQuery("SELECT name FROM sqlite_master WHERE type='table' AND name NOT LIKE 'sqlite_%'", null);
        kotlin.jvm.internal.h.f(cursorRawQuery, "rawQuery(...)");
        while (true) {
            if (!cursorRawQuery.moveToNext()) {
                string = "";
                break;
            }
            string = cursorRawQuery.getString(0);
            kotlin.jvm.internal.h.d(string);
            if (q.z0(string, "DC_", false) && q.z0(string, "_storage", false)) {
                break;
            }
        }
        if (kotlin.jvm.internal.h.b(string, "")) {
            j().n("isAddOldData", true);
            return;
        }
        cursorRawQuery.close();
        try {
            try {
                String str2 = "isAgreed";
                Cursor cursorQuery = sQLiteDatabase2.query("DC_1353691922_storage", null, null, null, null, null, null);
                kotlin.jvm.internal.h.f(cursorQuery, "query(...)");
                if (cursorQuery.getCount() == 0) {
                    j().n("isAddOldData", true);
                    sQLiteDatabase2.close();
                    return;
                }
                while (cursorQuery.moveToNext()) {
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("key"));
                    String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(TmpConstant.PROPERTY_VALUE));
                    boolean z10 = com.ugreen.common.l.f27667a;
                    Log.d("旧数据：", "key=" + string2 + ", ------value=" + string3);
                    kotlin.jvm.internal.h.d(string2);
                    boolean zZ0 = q.z0(string2, str, false);
                    w2.c cVar = com.ugreen.common.h.f27662b;
                    if (zZ0) {
                        String strS0 = x.s0(string2, str, "");
                        MMKV mmkvB = com.ugreen.common.h.b(cVar.q(), strS0 + "-info");
                        kotlin.jvm.internal.h.d(string3);
                        DataChange dataChangeA = A(string3);
                        ArrayList arrayList = new ArrayList();
                        if (dataChangeA != null && (value10 = dataChangeA.getValue()) != null) {
                            for (DeviceInfo deviceInfo : value10) {
                                DeviceBean deviceBean = new DeviceBean(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 65535, null);
                                String str3 = str;
                                try {
                                    deviceBean.setMac(deviceInfo.getDeviceId());
                                    deviceBean.setName(deviceInfo.getName());
                                    deviceBean.setTypeName(deviceInfo.getLocalName());
                                    deviceBean.setImageSrc(deviceInfo.getDevice_img());
                                    deviceBean.setSerialNo(deviceInfo.getSerialNo());
                                    deviceBean.setProductModel(deviceInfo.getProductModel());
                                    deviceBean.setType(Integer.valueOf(deviceInfo.getType()));
                                    deviceBean.setBleMac(deviceInfo.getDeviceId());
                                    sQLiteDatabase = sQLiteDatabase2;
                                    try {
                                        try {
                                            deviceBean.setDoubleModel(Boolean.valueOf(kotlin.jvm.internal.h.b(deviceInfo.getKeyMode(), "ble")));
                                            deviceBean.setCategory(Integer.valueOf(Integer.parseInt(deviceInfo.getProduct_type())));
                                            deviceBean.setBoxmac(deviceInfo.getBoxMac());
                                            arrayList.add(deviceBean);
                                        } catch (Throwable th) {
                                            th = th;
                                            sQLiteDatabase.close();
                                            throw th;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        boolean z11 = com.ugreen.common.l.f27667a;
                                        Log.d("旧数据--设备列表--迁移转换出错：", e.getMessage());
                                    }
                                } catch (Exception e11) {
                                    e = e11;
                                    sQLiteDatabase = sQLiteDatabase2;
                                }
                                try {
                                    mmkvB.m(com.ugreen.common.g.a(), new Gson().toJson(arrayList));
                                    str = str3;
                                    sQLiteDatabase2 = sQLiteDatabase;
                                } catch (Exception e12) {
                                    e = e12;
                                    boolean z12 = com.ugreen.common.l.f27667a;
                                    Log.d("迁移数据错误：", e.getMessage());
                                    e.printStackTrace();
                                    sQLiteDatabase.close();
                                }
                            }
                        }
                    }
                    String str4 = str;
                    SQLiteDatabase sQLiteDatabase3 = sQLiteDatabase2;
                    String strY = y(string2);
                    if (!kotlin.jvm.internal.h.b("", strY)) {
                        MMKV mmkvB2 = com.ugreen.common.h.b(cVar.q(), "cur_info");
                        kotlin.jvm.internal.h.d(string3);
                        DataWallpaperChange dataWallpaperChangeB = B(string3);
                        mmkvB2.m(strY + com.ugreen.common.g.b(), (dataWallpaperChangeB == null || (wallpaperBean = (WallpaperBean) dataWallpaperChangeB.getValue()) == null) ? null : wallpaperBean.getImg());
                    }
                    if (string2.equals("lastCountry")) {
                        kotlin.jvm.internal.h.d(string3);
                        CountryResponse countryResponseC = C(string3);
                        j().m(ak.f23976a, (countryResponseC == null || (value9 = countryResponseC.getValue()) == null) ? null : value9.getAppUrl());
                        j().m("countryId", (countryResponseC == null || (value8 = countryResponseC.getValue()) == null) ? null : value8.getCountryId());
                        j().m(az.f24035O, (countryResponseC == null || (value7 = countryResponseC.getValue()) == null) ? null : value7.getCountry());
                        j().m("countryEn", (countryResponseC == null || (value6 = countryResponseC.getValue()) == null) ? null : value6.getCountryEn());
                        z("Splash.addOldData.lastCountry.afterWrite", "parsedCountry=" + ((countryResponseC == null || (value5 = countryResponseC.getValue()) == null) ? null : value5.getCountry()) + ", parsedCountryEn=" + ((countryResponseC == null || (value4 = countryResponseC.getValue()) == null) ? null : value4.getCountryEn()) + ", parsedCountryId=" + ((countryResponseC == null || (value3 = countryResponseC.getValue()) == null) ? null : value3.getCountryId()) + ", parsedAppUrl=" + ((countryResponseC == null || (value2 = countryResponseC.getValue()) == null) ? null : value2.getAppUrl()));
                    }
                    if (q.z0(string2, "userInfo", false)) {
                        kotlin.jvm.internal.h.d(string3);
                        UserResponse userResponseH = H(string3);
                        if (((userResponseH == null || (value = userResponseH.getValue()) == null) ? null : value.getUserId()) != null) {
                            j().m("userId", userResponseH.getValue().getUserId());
                            j().m("pic", userResponseH.getValue().getPic());
                            j().m("nickName", userResponseH.getValue().getNickName());
                            j().m("realName", userResponseH.getValue().getRealName());
                            j().m("account", userResponseH.getValue().getAccount());
                            j().m("sex", userResponseH.getValue().getSex());
                            z("Splash.addOldData.userInfo.afterWrite", "parsedUserId=" + userResponseH.getValue().getUserId() + ", parsedNickName=" + userResponseH.getValue().getNickName() + ", parsedAccount=" + userResponseH.getValue().getAccount());
                        }
                    }
                    if (q.z0(string2, "comtoken", false)) {
                        try {
                            String string4 = new JSONObject(string3).getString(TmpConstant.PROPERTY_VALUE);
                            if (!string4.equals(TmpConstant.GROUP_ROLE_UNKNOWN)) {
                                j().m("token", string4);
                            }
                        } catch (Exception e13) {
                            boolean z13 = com.ugreen.common.l.f27667a;
                            Log.d("迁移数据错误：", e13.getMessage());
                        }
                    }
                    if (q.z0(string2, "comrefreshToken", false)) {
                        try {
                            String string5 = new JSONObject(string3).getString(TmpConstant.PROPERTY_VALUE);
                            if (!string5.equals(TmpConstant.GROUP_ROLE_UNKNOWN)) {
                                j().m("refreshToken", string5);
                            }
                        } catch (Exception e14) {
                            boolean z14 = com.ugreen.common.l.f27667a;
                            Log.d("迁移数据错误：", e14.getMessage());
                        }
                    }
                    List list = com.ugreen.common.g.f27641a;
                    String str5 = str2;
                    if (string2.equals(str5)) {
                        kotlin.jvm.internal.h.d(string3);
                        AgreedResponse agreedResponseD = D(string3);
                        j().n(str5, agreedResponseD != null ? agreedResponseD.getData() : false);
                    }
                    String str6 = com.ugreen.common.g.f27624D;
                    if (string2.equals(str6)) {
                        kotlin.jvm.internal.h.d(string3);
                        VisitorResponse visitorResponseE = E(string3);
                        j().n(str6, visitorResponseE != null ? visitorResponseE.getValue() : false);
                    }
                    String str7 = com.ugreen.common.g.f27630J;
                    if (q.z0(string2, str7, false)) {
                        String strG = G(string2);
                        kotlin.jvm.internal.h.d(string3);
                        VisitorResponse visitorResponseE2 = E(string3);
                        j().n(strG + str7, visitorResponseE2 != null ? visitorResponseE2.getValue() : false);
                    }
                    if (string2.equals(az.f24034N)) {
                        kotlin.jvm.internal.h.d(string3);
                        LanguageResponse languageResponseF = F(string3);
                        MMKV mmkvJ = j();
                        String strC = com.ugreen.common.g.c();
                        if (languageResponseF == null || (language = languageResponseF.getValue()) == null) {
                            language = Locale.getDefault().getLanguage();
                        }
                        mmkvJ.m(strC, language);
                    }
                    str2 = str5;
                    str = str4;
                    sQLiteDatabase2 = sQLiteDatabase3;
                }
                sQLiteDatabase = sQLiteDatabase2;
                j().n(com.ugreen.common.g.d(), true);
                j().n("isAddOldData", true);
                cursorQuery.close();
                sQLiteDatabase.close();
            } catch (Throwable th2) {
                th = th2;
                sQLiteDatabase = sQLiteDatabase2;
                sQLiteDatabase.close();
                throw th;
            }
        } catch (Exception e15) {
            e = e15;
            sQLiteDatabase = sQLiteDatabase2;
        }
    }

    public final void z(String str, String str2) {
        String str3 = com.ugreen.common.g.f27622B;
        String language = Locale.getDefault().getLanguage();
        MMKV mmkv = this.f28352b;
        String strJ = mmkv.j(str3, language);
        String strJ2 = mmkv.j(az.f24035O, "");
        if (strJ2 == null) {
            strJ2 = "";
        }
        String strJ3 = mmkv.j("countryEn", "");
        if (strJ3 == null) {
            strJ3 = "";
        }
        String str4 = q.z0(strJ == null ? "zh" : strJ, "zh", false) ? strJ2 : strJ3;
        boolean z10 = com.ugreen.common.l.f27667a;
        String strJ4 = mmkv.j("nickName", "");
        String strJ5 = mmkv.j("account", "");
        String strJ6 = mmkv.j("countryId", "");
        String strJ7 = mmkv.j("countryCode", "");
        String strJ8 = mmkv.j(ak.f23976a, "");
        String strJ9 = mmkv.j("userId", "");
        StringBuilder sbO = androidx.media3.common.d.o("source=", str, ", nickName=", strJ4, ", account=");
        D0.c.C(sbO, strJ5, ", countryText=", str4, ", country=");
        D0.c.C(sbO, strJ2, ", countryEn=", strJ3, ", countryId=");
        D0.c.C(sbO, strJ6, ", countryCode=", strJ7, ", appUrl=");
        D0.c.C(sbO, strJ8, ", language=", strJ, ", userId=");
        sbO.append(strJ9);
        sbO.append(", ");
        sbO.append(str2);
        Log.d("AccountEnvTrace", sbO.toString());
    }
}
