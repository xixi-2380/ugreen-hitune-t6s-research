package com.ugreen.iot.repository;

import android.os.Build;
import androidx.compose.ui.text.font.y;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.aiutils.AiLicenseInfo;
import com.ugreen.data.BaseResponse;
import com.ugreen.data.HttpResult;
import com.ugreen.data.LicenseBody;
import com.ugreen.data.LicenseInfo;
import com.ugreen.data.PrivateKeySidInfo;
import com.ugreen.data.ProductsBean;
import com.ugreen.data.TuyaPlatformConfig;
import com.ugreen.db.room.base.dao.datamanager.SummaryDetailDao;
import com.ugreen.db.room.base.dao.datamanager.TranscriptionDao;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.db.DataManagerDB;
import com.ugreen.db.room.base.model.datamanager.RecordingsEntity;
import com.ugreen.db.room.base.model.datamanager.SummaryDetailEntity;
import com.ugreen.db.room.base.model.datamanager.TranscriptionEntity;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.C;
import kotlin.collections.E;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.random.Random$Default;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MMKV f28441a = com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "cur_info");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f28442b = new y();

    public static String f() {
        ArrayList arrayListP0 = s.P0(new p119ic.c('0', '9'), s.O0(new p119ic.c('A', 'Z'), new p119ic.c('a', 'z')));
        p119ic.i iVar = new p119ic.i(1, 16, 1);
        ArrayList arrayList = new ArrayList(u.h0(iVar));
        Iterator it = iVar.iterator();
        while (((p119ic.h) it).c) {
            ((C) it).nextInt();
            Random$Default random = kotlin.random.e.Default;
            kotlin.jvm.internal.h.g(random, "random");
            if (arrayListP0.isEmpty()) {
                throw new NoSuchElementException("Collection is empty.");
            }
            Character ch = (Character) arrayListP0.get(random.nextInt(arrayListP0.size()));
            ch.getClass();
            arrayList.add(ch);
        }
        return s.I0(arrayList, "", null, null, null, 62);
    }

    public static p116i9.b j(String str, HttpResult httpResult) {
        String message;
        if (httpResult instanceof HttpResult.Error) {
            HttpResult.Error error = (HttpResult.Error) httpResult;
            message = error.getException().getMessage();
            if (message == null) {
                message = error.getException().toString();
            }
        } else {
            message = "unknown";
        }
        m(str + ": " + message);
        String message2 = str + ": " + message;
        kotlin.jvm.internal.h.g(message2, "message");
        return new p116i9.b(null, new p116i9.a(false, 517, message2), 1);
    }

    public static void m(String str) {
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("AiRepository", str);
    }

    public static a n(String str, HttpResult httpResult) {
        Throwable exception;
        HttpResult.Error error = httpResult instanceof HttpResult.Error ? (HttpResult.Error) httpResult : null;
        m(str + ", errorType=" + ((error == null || (exception = error.getException()) == null) ? "unknown" : exception.getClass().getSimpleName()));
        return new a(null, new p116i9.a(false, 517, str), 1);
    }

    public static f o(String str, HttpResult httpResult) {
        Throwable exception;
        HttpResult.Error error = httpResult instanceof HttpResult.Error ? (HttpResult.Error) httpResult : null;
        m(str + ", errorType=" + ((error == null || (exception = error.getException()) == null) ? "unknown" : exception.getClass().getSimpleName()));
        return new f(null, new p116i9.a(false, 517, str), 1);
    }

    public static Object q(Long l3, String str, String str2, int i3, Continuation continuation) {
        Object objUpdateStatusBySummaryKey;
        return (l3 == null || str == null || kotlin.text.q.N0(str) || (objUpdateStatusBySummaryKey = com.ugreen.db.room.base.db.e.c(AppDatabase.Companion, null, null, 7).summaryDetailDao().updateStatusBySummaryKey(l3.longValue(), str, str2, i3, 3, System.currentTimeMillis(), continuation)) != CoroutineSingletons.COROUTINE_SUSPENDED) ? kotlin.m.f33901a : objUpdateStatusBySummaryKey;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0132  */
    /* JADX WARN: Code duplicated, block: B:49:0x0135  */
    /* JADX WARN: Code duplicated, block: B:51:0x013d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0144  */
    /* JADX WARN: Code duplicated, block: B:55:0x0156  */
    /* JADX WARN: Code duplicated, block: B:58:0x0173  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:85:0x0124
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final java.lang.Object a(android.content.Context r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.repository.m.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(String str, String str2, String str3, String str4, ContinuationImpl continuationImpl) {
        AiRepository$fetchSparkChainLicense$1 aiRepository$fetchSparkChainLicense$1;
        if (continuationImpl instanceof AiRepository$fetchSparkChainLicense$1) {
            aiRepository$fetchSparkChainLicense$1 = (AiRepository$fetchSparkChainLicense$1) continuationImpl;
            int i3 = aiRepository$fetchSparkChainLicense$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aiRepository$fetchSparkChainLicense$1.label = i3 - Integer.MIN_VALUE;
            } else {
                aiRepository$fetchSparkChainLicense$1 = new AiRepository$fetchSparkChainLicense$1(this, continuationImpl);
            }
        } else {
            aiRepository$fetchSparkChainLicense$1 = new AiRepository$fetchSparkChainLicense$1(this, continuationImpl);
        }
        AiRepository$fetchSparkChainLicense$1 aiRepository$fetchSparkChainLicense$2 = aiRepository$fetchSparkChainLicense$1;
        Object objC = aiRepository$fetchSparkChainLicense$2.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = aiRepository$fetchSparkChainLicense$2.label;
        if (i10 == 0) {
            kotlin.f.b(objC);
            if (kotlin.text.q.N0(str3)) {
                return new a(null, new p116i9.a(false, 518, "userId is empty"), 1);
            }
            if (Build.VERSION.SDK_INT < 26) {
                return new a(null, new p116i9.a(false, 518, "Android version not supported"), 1);
            }
            aiRepository$fetchSparkChainLicense$2.L$0 = str;
            aiRepository$fetchSparkChainLicense$2.L$1 = str2;
            aiRepository$fetchSparkChainLicense$2.L$2 = str3;
            aiRepository$fetchSparkChainLicense$2.L$3 = str4;
            aiRepository$fetchSparkChainLicense$2.label = 1;
            objC = com.ugreen.net.b.C(aiRepository$fetchSparkChainLicense$2);
            if (objC != obj) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objC);
            return objC;
        }
        str4 = (String) aiRepository$fetchSparkChainLicense$2.L$3;
        str3 = (String) aiRepository$fetchSparkChainLicense$2.L$2;
        str2 = (String) aiRepository$fetchSparkChainLicense$2.L$1;
        str = (String) aiRepository$fetchSparkChainLicense$2.L$0;
        kotlin.f.b(objC);
        String str5 = str4;
        HttpResult httpResult = (HttpResult) objC;
        if (!(httpResult instanceof HttpResult.Success)) {
            return n("getPrivateKeySidInfo failed", httpResult);
        }
        HttpResult.Success success = (HttpResult.Success) httpResult;
        PrivateKeySidInfo privateKeySidInfo = (PrivateKeySidInfo) ((BaseResponse) success.getData()).getData();
        String sid = privateKeySidInfo != null ? privateKeySidInfo.getSid() : null;
        if (sid == null) {
            sid = "";
        }
        PrivateKeySidInfo privateKeySidInfo2 = (PrivateKeySidInfo) ((BaseResponse) success.getData()).getData();
        String privateKey = privateKeySidInfo2 != null ? privateKeySidInfo2.getPrivateKey() : null;
        String str6 = privateKey != null ? privateKey : "";
        if (kotlin.text.q.N0(sid) || kotlin.text.q.N0(str6)) {
            return new a(null, new p116i9.a(false, 518, "sid or privateKey is empty"), 1);
        }
        m("fetchSparkChainLicense stage=private_key,success=true");
        aiRepository$fetchSparkChainLicense$2.L$0 = null;
        aiRepository$fetchSparkChainLicense$2.L$1 = null;
        aiRepository$fetchSparkChainLicense$2.L$2 = null;
        aiRepository$fetchSparkChainLicense$2.L$3 = null;
        aiRepository$fetchSparkChainLicense$2.label = 2;
        Object objC2 = c(str, str2, sid, str6, str3, str5, aiRepository$fetchSparkChainLicense$2);
        return objC2 == obj ? obj : objC2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object c(String str, String str2, String str3, String str4, String str5, String str6, ContinuationImpl continuationImpl) {
        AiRepository$fetchSparkChainLicensePayload$1 aiRepository$fetchSparkChainLicensePayload$1;
        String strP;
        String strF;
        String str7;
        Object objH;
        String str8;
        Object objM708constructorimpl;
        String str9 = str2;
        if (continuationImpl instanceof AiRepository$fetchSparkChainLicensePayload$1) {
            aiRepository$fetchSparkChainLicensePayload$1 = (AiRepository$fetchSparkChainLicensePayload$1) continuationImpl;
            int i3 = aiRepository$fetchSparkChainLicensePayload$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aiRepository$fetchSparkChainLicensePayload$1.label = i3 - Integer.MIN_VALUE;
            } else {
                aiRepository$fetchSparkChainLicensePayload$1 = new AiRepository$fetchSparkChainLicensePayload$1(this, continuationImpl);
            }
        } else {
            aiRepository$fetchSparkChainLicensePayload$1 = new AiRepository$fetchSparkChainLicensePayload$1(this, continuationImpl);
        }
        Object obj = aiRepository$fetchSparkChainLicensePayload$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = aiRepository$fetchSparkChainLicensePayload$1.label;
        String str10 = "";
        if (i10 == 0) {
            kotlin.f.b(obj);
            String strJ = AbstractC1141j.i(this.f28441a.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).j(com.ugreen.common.g.f27659v, "");
            Type type = new g().getType();
            kotlin.jvm.internal.h.f(type, "getType(...)");
            ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            strP = com.bumptech.glide.c.P(arrayList, str, str6);
            if (strP == null) {
                strP = "";
            }
            if (kotlin.text.q.N0(strP)) {
                boolean z10 = str6 == null || kotlin.text.q.N0(str6);
                boolean z11 = !kotlin.text.q.N0(str);
                int size = arrayList.size();
                StringBuilder sbQ = androidx.media3.common.d.q("fetchSparkChainLicense stage=product,success=false,persistedPresent=", ",deviceNamePresent=", ",productCount=", !z10, z11);
                sbQ.append(size);
                m(sbQ.toString());
                return new a(null, new p116i9.a(false, 518, "productModelSerialNo not found"), 1);
            }
            m("fetchSparkChainLicense stage=product,success=true,source=".concat((str6 == null || kotlin.text.q.N0(str6)) ? "legacy_name" : "stored"));
            strF = f();
            Map mapO = E.O(new Pair("deviceUniqueCode", str9), new Pair("productModelSerialNo", strP), new Pair(az.bq, str3), new Pair("deviceMac", str9), new Pair("nonceStr", strF), new Pair("platform", new Integer(1)));
            aiRepository$fetchSparkChainLicensePayload$1.L$0 = str9;
            str7 = str4;
            aiRepository$fetchSparkChainLicensePayload$1.L$1 = str7;
            aiRepository$fetchSparkChainLicensePayload$1.L$2 = str5;
            aiRepository$fetchSparkChainLicensePayload$1.L$3 = strP;
            aiRepository$fetchSparkChainLicensePayload$1.L$4 = strF;
            aiRepository$fetchSparkChainLicensePayload$1.label = 1;
            objH = com.ugreen.net.b.H(mapO, aiRepository$fetchSparkChainLicensePayload$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
            str8 = str5;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str11 = (String) aiRepository$fetchSparkChainLicensePayload$1.L$4;
            String str12 = (String) aiRepository$fetchSparkChainLicensePayload$1.L$3;
            str8 = (String) aiRepository$fetchSparkChainLicensePayload$1.L$2;
            String str13 = (String) aiRepository$fetchSparkChainLicensePayload$1.L$1;
            String str14 = (String) aiRepository$fetchSparkChainLicensePayload$1.L$0;
            kotlin.f.b(obj);
            strP = str12;
            objH = obj;
            str7 = str13;
            strF = str11;
            str9 = str14;
        }
        HttpResult httpResult = (HttpResult) objH;
        if (!(httpResult instanceof HttpResult.Success)) {
            return n("getSdkLicenseCode failed", httpResult);
        }
        if (!((BaseResponse) ((HttpResult.Success) httpResult).getData()).getSuccess()) {
            return new a(null, new p116i9.a(false, 518, "getSdkLicenseCode business failed"), 1);
        }
        m("fetchSparkChainLicense stage=license_response,success=true");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = "rsa";
        try {
            N.a aVar = new N.a();
            String str15 = (String) ((BaseResponse) ((HttpResult.Success) httpResult).getData()).getData();
            if (str15 != null) {
                str10 = str15;
            }
            String strB = aVar.b(str7, str10);
            m("fetchSparkChainLicense stage=rsa,success=true");
            ref$ObjectRef.element = "license_body";
            LicenseBody licenseBody = (LicenseBody) new Gson().fromJson(strB, LicenseBody.class);
            LinkedHashMap linkedHashMapP = E.P(new Pair("deviceUniqueCode", str9), new Pair("nonceStr", strF), new Pair("platform", "1"), new Pair("productModelSerialNo", strP), new Pair("userId", str8), new Pair("sdkLicenseCode", licenseBody.getSdkLicenseCode()));
            ref$ObjectRef.element = "platform_config";
            String strD = A6.a.d(licenseBody.getPlatformConfig(), strF, linkedHashMapP);
            m("fetchSparkChainLicense stage=platform_config,success=true");
            ref$ObjectRef.element = "credential_fields";
            LicenseInfo licenseInfo = (LicenseInfo) new Gson().fromJson(strD, LicenseInfo.class);
            com.bumptech.glide.c.G(licenseInfo, licenseBody.getSdkLicenseCode());
            m("fetchSparkChainLicense stage=credential_fields,success=true");
            objM708constructorimpl = Result.m708constructorimpl(new a(licenseInfo, null, 2));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return objM708constructorimpl;
        }
        m("fetchSparkChainLicense stage=" + ref$ObjectRef.element + ",success=false,errorType=" + thM711exceptionOrNullimpl.getClass().getSimpleName());
        return new a(null, new p116i9.a(false, 518, "SparkChain license decrypt or parse failed"), 1);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(String str, String str2, String str3, String str4, ContinuationImpl continuationImpl) {
        AiRepository$fetchTuyaPlatformConfig$1 aiRepository$fetchTuyaPlatformConfig$1;
        if (continuationImpl instanceof AiRepository$fetchTuyaPlatformConfig$1) {
            aiRepository$fetchTuyaPlatformConfig$1 = (AiRepository$fetchTuyaPlatformConfig$1) continuationImpl;
            int i3 = aiRepository$fetchTuyaPlatformConfig$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aiRepository$fetchTuyaPlatformConfig$1.label = i3 - Integer.MIN_VALUE;
            } else {
                aiRepository$fetchTuyaPlatformConfig$1 = new AiRepository$fetchTuyaPlatformConfig$1(this, continuationImpl);
            }
        } else {
            aiRepository$fetchTuyaPlatformConfig$1 = new AiRepository$fetchTuyaPlatformConfig$1(this, continuationImpl);
        }
        AiRepository$fetchTuyaPlatformConfig$1 aiRepository$fetchTuyaPlatformConfig$2 = aiRepository$fetchTuyaPlatformConfig$1;
        Object objC = aiRepository$fetchTuyaPlatformConfig$2.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = aiRepository$fetchTuyaPlatformConfig$2.label;
        if (i10 == 0) {
            kotlin.f.b(objC);
            if (kotlin.text.q.N0(str3)) {
                return new f(null, new p116i9.a(false, 518, "userId is empty"), 1);
            }
            if (Build.VERSION.SDK_INT < 26) {
                return new f(null, new p116i9.a(false, 518, "Android version not supported"), 1);
            }
            aiRepository$fetchTuyaPlatformConfig$2.L$0 = str;
            aiRepository$fetchTuyaPlatformConfig$2.L$1 = str2;
            aiRepository$fetchTuyaPlatformConfig$2.L$2 = str3;
            aiRepository$fetchTuyaPlatformConfig$2.L$3 = str4;
            aiRepository$fetchTuyaPlatformConfig$2.label = 1;
            objC = com.ugreen.net.b.C(aiRepository$fetchTuyaPlatformConfig$2);
            if (objC != obj) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objC);
            return objC;
        }
        str4 = (String) aiRepository$fetchTuyaPlatformConfig$2.L$3;
        str3 = (String) aiRepository$fetchTuyaPlatformConfig$2.L$2;
        str2 = (String) aiRepository$fetchTuyaPlatformConfig$2.L$1;
        str = (String) aiRepository$fetchTuyaPlatformConfig$2.L$0;
        kotlin.f.b(objC);
        String str5 = str4;
        HttpResult httpResult = (HttpResult) objC;
        if (!(httpResult instanceof HttpResult.Success)) {
            return o("getPrivateKeySidInfo failed", httpResult);
        }
        HttpResult.Success success = (HttpResult.Success) httpResult;
        PrivateKeySidInfo privateKeySidInfo = (PrivateKeySidInfo) ((BaseResponse) success.getData()).getData();
        String sid = privateKeySidInfo != null ? privateKeySidInfo.getSid() : null;
        if (sid == null) {
            sid = "";
        }
        PrivateKeySidInfo privateKeySidInfo2 = (PrivateKeySidInfo) ((BaseResponse) success.getData()).getData();
        String privateKey = privateKeySidInfo2 != null ? privateKeySidInfo2.getPrivateKey() : null;
        String str6 = privateKey != null ? privateKey : "";
        if (kotlin.text.q.N0(sid) || kotlin.text.q.N0(str6)) {
            return new f(null, new p116i9.a(false, 518, "sid or privateKey is empty"), 1);
        }
        m("fetchTuyaPlatformConfig stage=private_key,success=true");
        aiRepository$fetchTuyaPlatformConfig$2.L$0 = null;
        aiRepository$fetchTuyaPlatformConfig$2.L$1 = null;
        aiRepository$fetchTuyaPlatformConfig$2.L$2 = null;
        aiRepository$fetchTuyaPlatformConfig$2.L$3 = null;
        aiRepository$fetchTuyaPlatformConfig$2.label = 2;
        Object objE = e(str, str2, sid, str6, str3, str5, aiRepository$fetchTuyaPlatformConfig$2);
        return objE == obj ? obj : objE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object e(String str, String str2, String str3, String str4, String str5, String str6, ContinuationImpl continuationImpl) {
        AiRepository$fetchTuyaPlatformConfigPayload$1 aiRepository$fetchTuyaPlatformConfigPayload$1;
        String strF;
        String str7;
        String str8;
        String str9;
        Object objM708constructorimpl;
        TuyaPlatformConfig tuyaPlatformConfigJ;
        String str10 = str2;
        if (continuationImpl instanceof AiRepository$fetchTuyaPlatformConfigPayload$1) {
            aiRepository$fetchTuyaPlatformConfigPayload$1 = (AiRepository$fetchTuyaPlatformConfigPayload$1) continuationImpl;
            int i3 = aiRepository$fetchTuyaPlatformConfigPayload$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aiRepository$fetchTuyaPlatformConfigPayload$1.label = i3 - Integer.MIN_VALUE;
            } else {
                aiRepository$fetchTuyaPlatformConfigPayload$1 = new AiRepository$fetchTuyaPlatformConfigPayload$1(this, continuationImpl);
            }
        } else {
            aiRepository$fetchTuyaPlatformConfigPayload$1 = new AiRepository$fetchTuyaPlatformConfigPayload$1(this, continuationImpl);
        }
        Object obj = aiRepository$fetchTuyaPlatformConfigPayload$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = aiRepository$fetchTuyaPlatformConfigPayload$1.label;
        String str11 = "";
        if (i10 == 0) {
            kotlin.f.b(obj);
            String strJ = AbstractC1141j.i(this.f28441a.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).j(com.ugreen.common.g.f27659v, "");
            Type type = new h().getType();
            kotlin.jvm.internal.h.f(type, "getType(...)");
            ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            String strP = com.bumptech.glide.c.P(arrayList, str, str6);
            if (strP == null) {
                strP = "";
            }
            if (kotlin.text.q.N0(strP)) {
                return new f(null, new p116i9.a(false, 518, "productModelSerialNo not found"), 1);
            }
            strF = f();
            Map mapO = E.O(new Pair("deviceUniqueCode", str10), new Pair("productModelSerialNo", strP), new Pair(az.bq, str3), new Pair("deviceMac", str10), new Pair("nonceStr", strF), new Pair("platform", new Integer(5)));
            aiRepository$fetchTuyaPlatformConfigPayload$1.L$0 = str10;
            str7 = str4;
            aiRepository$fetchTuyaPlatformConfigPayload$1.L$1 = str7;
            str8 = str5;
            aiRepository$fetchTuyaPlatformConfigPayload$1.L$2 = str8;
            aiRepository$fetchTuyaPlatformConfigPayload$1.L$3 = strP;
            aiRepository$fetchTuyaPlatformConfigPayload$1.L$4 = strF;
            aiRepository$fetchTuyaPlatformConfigPayload$1.label = 1;
            Object objH = com.ugreen.net.b.H(mapO, aiRepository$fetchTuyaPlatformConfigPayload$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
            str9 = strP;
            obj = objH;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str12 = (String) aiRepository$fetchTuyaPlatformConfigPayload$1.L$4;
            str9 = (String) aiRepository$fetchTuyaPlatformConfigPayload$1.L$3;
            String str13 = (String) aiRepository$fetchTuyaPlatformConfigPayload$1.L$2;
            String str14 = (String) aiRepository$fetchTuyaPlatformConfigPayload$1.L$1;
            String str15 = (String) aiRepository$fetchTuyaPlatformConfigPayload$1.L$0;
            kotlin.f.b(obj);
            str8 = str13;
            str7 = str14;
            strF = str12;
            str10 = str15;
        }
        HttpResult httpResult = (HttpResult) obj;
        if (!(httpResult instanceof HttpResult.Success)) {
            return o("getSdkLicenseCode failed", httpResult);
        }
        if (!((BaseResponse) ((HttpResult.Success) httpResult).getData()).getSuccess()) {
            return new f(null, new p116i9.a(false, 518, "getSdkLicenseCode business failed"), 1);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = "rsa";
        try {
            N.a aVar = new N.a();
            String str16 = (String) ((BaseResponse) ((HttpResult.Success) httpResult).getData()).getData();
            if (str16 != null) {
                str11 = str16;
            }
            String strB = aVar.b(str7, str11);
            ref$ObjectRef.element = "license_body";
            JsonObject jsonObject = (JsonObject) new Gson().fromJson(strB, JsonObject.class);
            JsonElement jsonElement = jsonObject != null ? jsonObject.get("platformConfig") : null;
            if (jsonElement == null || !jsonElement.isJsonObject()) {
                LicenseBody licenseBody = (LicenseBody) new Gson().fromJson(strB, LicenseBody.class);
                LinkedHashMap linkedHashMapP = E.P(new Pair("deviceUniqueCode", str10), new Pair("nonceStr", strF), new Pair("platform", "5"), new Pair("productModelSerialNo", str9), new Pair("userId", str8), new Pair("sdkLicenseCode", licenseBody.getSdkLicenseCode()));
                ref$ObjectRef.element = "platform_config";
                tuyaPlatformConfigJ = com.bumptech.glide.c.J(A6.a.d(licenseBody.getPlatformConfig(), strF, linkedHashMapP));
            } else {
                tuyaPlatformConfigJ = com.bumptech.glide.c.J(strB);
            }
            ref$ObjectRef.element = "credential_fields";
            m("fetchTuyaPlatformConfig stage=credential_fields,success=true");
            objM708constructorimpl = Result.m708constructorimpl(new f(tuyaPlatformConfigJ, null, 2));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return objM708constructorimpl;
        }
        m("fetchTuyaPlatformConfig stage=" + ref$ObjectRef.element + ",success=false,errorType=" + thM711exceptionOrNullimpl.getClass().getSimpleName());
        return new f(null, new p116i9.a(false, 518, "Tuya platform config decrypt or parse failed"), 1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object g(String str, String str2, String str3, String str4, String str5, MMKV mmkv, String str6, ContinuationImpl continuationImpl) {
        AiRepository$getSdkLicenseCode$1 aiRepository$getSdkLicenseCode$1;
        Object next;
        String serialNo;
        String str7;
        String str8;
        MMKV mmkv2;
        String str9;
        String str10;
        String str11;
        String str12;
        if (continuationImpl instanceof AiRepository$getSdkLicenseCode$1) {
            aiRepository$getSdkLicenseCode$1 = (AiRepository$getSdkLicenseCode$1) continuationImpl;
            int i3 = aiRepository$getSdkLicenseCode$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aiRepository$getSdkLicenseCode$1.label = i3 - Integer.MIN_VALUE;
            } else {
                aiRepository$getSdkLicenseCode$1 = new AiRepository$getSdkLicenseCode$1(this, continuationImpl);
            }
        } else {
            aiRepository$getSdkLicenseCode$1 = new AiRepository$getSdkLicenseCode$1(this, continuationImpl);
        }
        Object obj = aiRepository$getSdkLicenseCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = aiRepository$getSdkLicenseCode$1.label;
        String str13 = "";
        if (i10 == 0) {
            kotlin.f.b(obj);
            String strJ = AbstractC1141j.i(this.f28441a.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).j(com.ugreen.common.g.f27659v, "");
            Type type = new j().getType();
            kotlin.jvm.internal.h.f(type, "getType(...)");
            ArrayList arrayList = (ArrayList) new Gson().fromJson(strJ, type);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            String strF = f();
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!kotlin.jvm.internal.h.b(((ProductsBean) next).getProductName(), str));
            ProductsBean productsBean = (ProductsBean) next;
            if (productsBean == null || (serialNo = productsBean.getSerialNo()) == null) {
                serialNo = "";
            }
            if (serialNo.length() == 0) {
                String message = "productModelSerialNo not found for device: " + str;
                kotlin.jvm.internal.h.g(message, "message");
                return new p116i9.b(null, new p116i9.a(false, 518, message), 1);
            }
            Map mapO = E.O(new Pair("deviceUniqueCode", str2), new Pair("productModelSerialNo", serialNo), new Pair(az.bq, str3), new Pair("deviceMac", str2), new Pair("nonceStr", strF), new Pair("platform", new Integer(2)));
            str7 = str4;
            aiRepository$getSdkLicenseCode$1.L$0 = str7;
            str8 = str5;
            aiRepository$getSdkLicenseCode$1.L$1 = str8;
            mmkv2 = mmkv;
            aiRepository$getSdkLicenseCode$1.L$2 = mmkv2;
            str9 = str6;
            aiRepository$getSdkLicenseCode$1.L$3 = str9;
            aiRepository$getSdkLicenseCode$1.L$4 = str2;
            aiRepository$getSdkLicenseCode$1.L$5 = strF;
            aiRepository$getSdkLicenseCode$1.L$6 = serialNo;
            aiRepository$getSdkLicenseCode$1.label = 1;
            Object objH = com.ugreen.net.b.H(mapO, aiRepository$getSdkLicenseCode$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
            String str14 = serialNo;
            obj = objH;
            str10 = str14;
            str11 = str2;
            str12 = strF;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str10 = (String) aiRepository$getSdkLicenseCode$1.L$6;
            str12 = (String) aiRepository$getSdkLicenseCode$1.L$5;
            str11 = (String) aiRepository$getSdkLicenseCode$1.L$4;
            String str15 = (String) aiRepository$getSdkLicenseCode$1.L$3;
            MMKV mmkv3 = (MMKV) aiRepository$getSdkLicenseCode$1.L$2;
            String str16 = (String) aiRepository$getSdkLicenseCode$1.L$1;
            String str17 = (String) aiRepository$getSdkLicenseCode$1.L$0;
            kotlin.f.b(obj);
            str7 = str17;
            mmkv2 = mmkv3;
            str8 = str16;
            str9 = str15;
        }
        HttpResult httpResult = (HttpResult) obj;
        if (!(httpResult instanceof HttpResult.Success)) {
            return j("getSdkLicenseCode failed", httpResult);
        }
        if (!((BaseResponse) ((HttpResult.Success) httpResult).getData()).getSuccess()) {
            return new p116i9.b(null, new p116i9.a(false, 518, "getSdkLicenseCode business failed"), 1);
        }
        try {
            N.a aVar = new N.a();
            String str18 = (String) ((BaseResponse) ((HttpResult.Success) httpResult).getData()).getData();
            if (str18 != null) {
                str13 = str18;
            }
            String strB = aVar.b(str7, str13);
            Gson gson = new Gson();
            LicenseBody licenseBody = (LicenseBody) gson.fromJson(strB, LicenseBody.class);
            HashMap map = new HashMap();
            map.put("deviceUniqueCode", str11);
            map.put("nonceStr", str12);
            map.put("platform", "2");
            map.put("productModelSerialNo", str10);
            map.put("userId", str8);
            map.put("sdkLicenseCode", licenseBody.getSdkLicenseCode());
            AiLicenseInfo aiLicenseInfo = (AiLicenseInfo) gson.fromJson(A6.a.d(licenseBody.getPlatformConfig(), str12, map), AiLicenseInfo.class);
            String sdkLicenseCode = aiLicenseInfo.getSdkLicenseCode();
            if (sdkLicenseCode == null || sdkLicenseCode.length() == 0) {
                aiLicenseInfo.setSdkLicenseCode(licenseBody.getSdkLicenseCode());
            }
            String json = new Gson().toJson(aiLicenseInfo);
            y yVar = this.f28442b;
            kotlin.jvm.internal.h.d(json);
            String strC = yVar.c(json);
            if (strC != null) {
                json = strC;
            }
            mmkv2.m(str9, json);
            return new p116i9.b(aiLicenseInfo, null, 2);
        } catch (Exception e10) {
            m("getSdkLicenseCode decrypt/parse error: " + e10.getMessage());
            String message2 = e10.getMessage();
            if (message2 == null) {
                message2 = "decrypt or parse failed";
            }
            return new p116i9.b(null, new p116i9.a(false, 518, message2), 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(String str, String str2, ContinuationImpl continuationImpl) {
        AiRepository$getSummaryDetailByRecordIdAndTemplateId$1 aiRepository$getSummaryDetailByRecordIdAndTemplateId$1;
        if (continuationImpl instanceof AiRepository$getSummaryDetailByRecordIdAndTemplateId$1) {
            aiRepository$getSummaryDetailByRecordIdAndTemplateId$1 = (AiRepository$getSummaryDetailByRecordIdAndTemplateId$1) continuationImpl;
            int i3 = aiRepository$getSummaryDetailByRecordIdAndTemplateId$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                aiRepository$getSummaryDetailByRecordIdAndTemplateId$1.label = i3 - Integer.MIN_VALUE;
            } else {
                aiRepository$getSummaryDetailByRecordIdAndTemplateId$1 = new AiRepository$getSummaryDetailByRecordIdAndTemplateId$1(this, continuationImpl);
            }
        } else {
            aiRepository$getSummaryDetailByRecordIdAndTemplateId$1 = new AiRepository$getSummaryDetailByRecordIdAndTemplateId$1(this, continuationImpl);
        }
        AiRepository$getSummaryDetailByRecordIdAndTemplateId$1 aiRepository$getSummaryDetailByRecordIdAndTemplateId$2 = aiRepository$getSummaryDetailByRecordIdAndTemplateId$1;
        Object objL = aiRepository$getSummaryDetailByRecordIdAndTemplateId$2.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = aiRepository$getSummaryDetailByRecordIdAndTemplateId$2.label;
        if (i10 == 0) {
            kotlin.f.b(objL);
            aiRepository$getSummaryDetailByRecordIdAndTemplateId$2.label = 1;
            objL = l(str, str2, "", -1, aiRepository$getSummaryDetailByRecordIdAndTemplateId$2);
            if (objL == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objL);
        }
        e eVar = (e) objL;
        if (eVar != null) {
            return eVar.f28438b;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0329  */
    /* JADX WARN: Code duplicated, block: B:103:0x0333  */
    /* JADX WARN: Code duplicated, block: B:104:0x033b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0240  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x024e  */
    /* JADX WARN: Code duplicated, block: B:92:0x025c  */
    /* JADX WARN: Code duplicated, block: B:94:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:96:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:99:0x0310  */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0359, code lost:
    
        if (r1 == r6) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x012a, code lost:
    
        if (r1 == r6) goto L107;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x025c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:94:0x02a3, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.String r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, int r44, kotlin.coroutines.jvm.internal.ContinuationImpl r45) {
        /*
            Method dump skipped, instruction units count: 877
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.repository.m.i(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x00af  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:42:0x0121 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0123  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127  */
    /* JADX WARN: Code duplicated, block: B:47:0x013e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0159 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00d2 -> B:22:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(java.lang.String r18, java.lang.Long r19, java.lang.String r20, java.lang.String r21, int r22, kotlin.coroutines.jvm.internal.ContinuationImpl r23) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.repository.m.k(java.lang.String, java.lang.Long, java.lang.String, java.lang.String, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object l(String str, String str2, String str3, int i3, ContinuationImpl continuationImpl) {
        AiRepository$resolveSummaryContext$1 aiRepository$resolveSummaryContext$1;
        DataManagerDB dataManagerDB;
        TranscriptionEntity transcriptionEntity;
        if (continuationImpl instanceof AiRepository$resolveSummaryContext$1) {
            aiRepository$resolveSummaryContext$1 = (AiRepository$resolveSummaryContext$1) continuationImpl;
            int i10 = aiRepository$resolveSummaryContext$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aiRepository$resolveSummaryContext$1.label = i10 - Integer.MIN_VALUE;
            } else {
                aiRepository$resolveSummaryContext$1 = new AiRepository$resolveSummaryContext$1(this, continuationImpl);
            }
        } else {
            aiRepository$resolveSummaryContext$1 = new AiRepository$resolveSummaryContext$1(this, continuationImpl);
        }
        AiRepository$resolveSummaryContext$1 aiRepository$resolveSummaryContext$2 = aiRepository$resolveSummaryContext$1;
        Object bySummaryKey = aiRepository$resolveSummaryContext$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aiRepository$resolveSummaryContext$2.label;
        if (i11 != 0) {
            if (i11 == 1) {
                i3 = aiRepository$resolveSummaryContext$2.I$0;
                dataManagerDB = (DataManagerDB) aiRepository$resolveSummaryContext$2.L$2;
                str3 = (String) aiRepository$resolveSummaryContext$2.L$1;
                str2 = (String) aiRepository$resolveSummaryContext$2.L$0;
                kotlin.f.b(bySummaryKey);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                transcriptionEntity = (TranscriptionEntity) aiRepository$resolveSummaryContext$2.L$0;
                kotlin.f.b(bySummaryKey);
            }
            return new e(transcriptionEntity.getId(), (SummaryDetailEntity) bySummaryKey);
        }
        kotlin.f.b(bySummaryKey);
        if (kotlin.text.q.N0(str) || kotlin.text.q.N0(str2)) {
            return null;
        }
        DataManagerDB dataManagerDBC = com.ugreen.db.room.base.db.e.c(AppDatabase.Companion, null, null, 7);
        RecordingsEntity byUUId = dataManagerDBC.recordingsDao().getByUUId(str);
        if (byUUId == null) {
            m("resolveSummaryContext recordingFound=false");
            return null;
        }
        TranscriptionDao transcriptionDao = dataManagerDBC.transcriptionDao();
        String fileId = byUUId.getFileId();
        aiRepository$resolveSummaryContext$2.L$0 = str2;
        aiRepository$resolveSummaryContext$2.L$1 = str3;
        aiRepository$resolveSummaryContext$2.L$2 = dataManagerDBC;
        aiRepository$resolveSummaryContext$2.I$0 = i3;
        aiRepository$resolveSummaryContext$2.label = 1;
        Object byFileId = transcriptionDao.getByFileId(fileId, aiRepository$resolveSummaryContext$2);
        if (byFileId != coroutineSingletons) {
            bySummaryKey = byFileId;
            dataManagerDB = dataManagerDBC;
        }
        return coroutineSingletons;
        String str4 = str3;
        int i12 = i3;
        TranscriptionEntity transcriptionEntity2 = (TranscriptionEntity) bySummaryKey;
        if (transcriptionEntity2 == null) {
            m("resolveSummaryContext transcriptionFound=false");
            return null;
        }
        SummaryDetailDao summaryDetailDao = dataManagerDB.summaryDetailDao();
        long id2 = transcriptionEntity2.getId();
        aiRepository$resolveSummaryContext$2.L$0 = transcriptionEntity2;
        aiRepository$resolveSummaryContext$2.L$1 = null;
        aiRepository$resolveSummaryContext$2.L$2 = null;
        aiRepository$resolveSummaryContext$2.label = 2;
        bySummaryKey = summaryDetailDao.getBySummaryKey(id2, str2, str4, i12, aiRepository$resolveSummaryContext$2);
        if (bySummaryKey != coroutineSingletons) {
            transcriptionEntity = transcriptionEntity2;
            return new e(transcriptionEntity.getId(), (SummaryDetailEntity) bySummaryKey);
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object p(Long l3, String str, String str2, int i3, String str3, String str4, ContinuationImpl continuationImpl) {
        AiRepository$updateSummaryTaskResult$1 aiRepository$updateSummaryTaskResult$1;
        boolean z10;
        String str5;
        Object obj;
        String str6;
        if (continuationImpl instanceof AiRepository$updateSummaryTaskResult$1) {
            aiRepository$updateSummaryTaskResult$1 = (AiRepository$updateSummaryTaskResult$1) continuationImpl;
            int i10 = aiRepository$updateSummaryTaskResult$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aiRepository$updateSummaryTaskResult$1.label = i10 - Integer.MIN_VALUE;
            } else {
                aiRepository$updateSummaryTaskResult$1 = new AiRepository$updateSummaryTaskResult$1(this, continuationImpl);
            }
        } else {
            aiRepository$updateSummaryTaskResult$1 = new AiRepository$updateSummaryTaskResult$1(this, continuationImpl);
        }
        AiRepository$updateSummaryTaskResult$1 aiRepository$updateSummaryTaskResult$2 = aiRepository$updateSummaryTaskResult$1;
        Object obj2 = aiRepository$updateSummaryTaskResult$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aiRepository$updateSummaryTaskResult$2.label;
        kotlin.m mVar = kotlin.m.f33901a;
        if (i11 == 0) {
            kotlin.f.b(obj2);
            if (l3 != null && str != null && !kotlin.text.q.N0(str)) {
                SummaryDetailDao summaryDetailDao = com.ugreen.db.room.base.db.e.c(AppDatabase.Companion, null, null, 7).summaryDetailDao();
                long jLongValue = l3.longValue();
                aiRepository$updateSummaryTaskResult$2.L$0 = str3;
                aiRepository$updateSummaryTaskResult$2.L$1 = str4;
                aiRepository$updateSummaryTaskResult$2.label = 1;
                z10 = true;
                Object objUpdateSummaryResultAndTitleBySummaryKey = summaryDetailDao.updateSummaryResultAndTitleBySummaryKey(jLongValue, str, str2, i3, str3, str4, 2, System.currentTimeMillis(), aiRepository$updateSummaryTaskResult$2);
                if (objUpdateSummaryResultAndTitleBySummaryKey == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str5 = str4;
                obj = objUpdateSummaryResultAndTitleBySummaryKey;
                str6 = str3;
            }
            return mVar;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str5 = (String) aiRepository$updateSummaryTaskResult$2.L$1;
        str6 = (String) aiRepository$updateSummaryTaskResult$2.L$0;
        kotlin.f.b(obj2);
        obj = obj2;
        z10 = true;
        boolean z11 = ((Number) obj).intValue() > 0 ? z10 : false;
        boolean z12 = ((str6 == null || kotlin.text.q.N0(str6)) ? z10 : false) ^ z10;
        boolean z13 = (str5 == null || kotlin.text.q.N0(str5)) ? z10 : false;
        StringBuilder sbQ = androidx.media3.common.d.q("persist summary result updated=", ",summaryPresent=", ",titlePresent=", z11, z12);
        sbQ.append(z10 ^ z13);
        m(sbQ.toString());
        return mVar;
    }
}
