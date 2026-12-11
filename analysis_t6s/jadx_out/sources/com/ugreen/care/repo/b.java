package com.ugreen.care.repo;

import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.care.domain.repo.e;
import com.ugreen.common.g;
import com.ugreen.common.l;
import com.ugreen.common.utils.i;
import com.ugreen.data.CountryInfo;
import com.ugreen.data.EnvData;
import com.ugreen.data.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.text.q;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.T0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.ugreen.care.domain.repo.b implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EmptyList f27494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U0 f27495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U0 f27496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final G0 f27497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final G0 f27498i;

    public b() {
        EmptyList emptyList = EmptyList.INSTANCE;
        this.f27494e = emptyList;
        U0 u0C = AbstractC2086k.c(emptyList);
        this.f27495f = u0C;
        U0 u0C2 = AbstractC2086k.c(null);
        this.f27496g = u0C2;
        this.f27497h = new G0(u0C);
        this.f27498i = new G0(u0C2);
        Object objA = com.ugreen.care.repo.local.c.a("country-list.json");
        if (Result.m715isSuccessimpl(objA)) {
            objA = (com.ugreen.care.repo.local.e) i.f27690a.fromJson((String) objA, new com.ugreen.care.repo.local.a().getType());
        }
        Object objM708constructorimpl = Result.m708constructorimpl(objA);
        com.ugreen.care.repo.local.e eVar = (com.ugreen.care.repo.local.e) (Result.m714isFailureimpl(objM708constructorimpl) ? null : objM708constructorimpl);
        if (eVar == null) {
            return;
        }
        List product = eVar.getProduct();
        String strJ = p101h9.e.f30821a.j(g.f27633M, "");
        strJ = (strJ == null || q.N0(strJ)) ? null : strJ;
        List list = strJ != null ? (List) i.f27690a.fromJson(strJ, new p101h9.d().getType()) : null;
        u0C.l(null, s.P0(list != null ? list : product, emptyList));
        m();
    }

    @Override // com.ugreen.care.domain.repo.e
    public final Object a(EnvData envData) {
        if (!((List) this.f27495f.getValue()).contains(envData)) {
            throw new IllegalArgumentException("env not found");
        }
        k(envData);
        return Result.m708constructorimpl(m.f33901a);
    }

    @Override // com.ugreen.care.domain.repo.e
    public final T0 d() {
        return this.f27498i;
    }

    @Override // com.ugreen.care.domain.repo.e
    public final T0 h() {
        return this.f27497h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.ugreen.care.domain.repo.b
    public final Object i(ContinuationImpl continuationImpl) {
        EnvRepositoryImpl$performRefresh$1 envRepositoryImpl$performRefresh$1;
        String str;
        Object value;
        String str2;
        if (continuationImpl instanceof EnvRepositoryImpl$performRefresh$1) {
            envRepositoryImpl$performRefresh$1 = (EnvRepositoryImpl$performRefresh$1) continuationImpl;
            int i3 = envRepositoryImpl$performRefresh$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                envRepositoryImpl$performRefresh$1.label = i3 - Integer.MIN_VALUE;
            } else {
                envRepositoryImpl$performRefresh$1 = new EnvRepositoryImpl$performRefresh$1(this, continuationImpl);
            }
        } else {
            envRepositoryImpl$performRefresh$1 = new EnvRepositoryImpl$performRefresh$1(this, continuationImpl);
        }
        Object obj = envRepositoryImpl$performRefresh$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = envRepositoryImpl$performRefresh$1.label;
        m mVar = m.f33901a;
        if (i10 == 0) {
            f.b(obj);
            String strD = G2.a.d(p174n9.a.b());
            String strD2 = G2.a.d(com.ugreen.net.a.c);
            boolean z10 = l.f27667a;
            Log.d("AccountEnvTrace", "source=EnvRepository.fetchEnvList.start, requestEnv=" + strD + ", apiUrl=" + strD2);
            if (strD.length() > 0 && strD2.length() > 0 && !strD.equals(strD2)) {
                Log.d("AccountEnvTrace", "source=EnvRepository.fetchEnvList.skip, reason=apiUrlMismatch, requestEnv=" + strD + ", apiUrl=" + strD2);
                return Result.m708constructorimpl(mVar);
            }
            envRepositoryImpl$performRefresh$1.L$0 = strD;
            envRepositoryImpl$performRefresh$1.L$1 = strD2;
            envRepositoryImpl$performRefresh$1.label = 1;
            Object objL = l(envRepositoryImpl$performRefresh$1);
            if (objL == obj2) {
                return obj2;
            }
            str = strD;
            value = objL;
            str2 = strD2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) envRepositoryImpl$performRefresh$1.L$1;
            str = (String) envRepositoryImpl$performRefresh$1.L$0;
            f.b(obj);
            value = ((Result) obj).getValue();
        }
        if (Result.m714isFailureimpl(value)) {
            if (!Result.m715isSuccessimpl(value)) {
                return Result.m708constructorimpl(value);
            }
            return Result.m708constructorimpl(mVar);
        }
        String strD3 = G2.a.d(p174n9.a.b());
        String strD4 = G2.a.d(com.ugreen.net.a.c);
        if (!h.b(str, strD3) || !h.b(str2, strD4)) {
            boolean z11 = l.f27667a;
            StringBuilder sbO = androidx.media3.common.d.o("source=EnvRepository.fetchEnvList.discard, reason=envChanged, requestEnv=", str, ", currentEnv=", strD3, ", requestApiUrl=");
            sbO.append(str2);
            sbO.append(", currentApiUrl=");
            sbO.append(strD4);
            Log.d("AccountEnvTrace", sbO.toString());
            return Result.m708constructorimpl(mVar);
        }
        if (Result.m715isSuccessimpl(value)) {
            List list = (List) value;
            p101h9.e.f30821a.m(g.f27633M, list != null ? com.ugreen.common.utils.g.m(list, true) : null);
            ArrayList arrayListP0 = s.P0(list, this.f27494e);
            U0 u3 = this.f27495f;
            u3.getClass();
            u3.l(null, arrayListP0);
            m();
        }
        if (!Result.m715isSuccessimpl(value)) {
            return Result.m708constructorimpl(value);
        }
        return Result.m708constructorimpl(mVar);
    }

    public final void k(EnvData envData) {
        String strB = p174n9.a.b();
        String strA = p174n9.a.a();
        UserInfo userInfoC = p174n9.a.c();
        String userId = userInfoC != null ? userInfoC.getUserId() : null;
        if (userId == null) {
            userId = "";
        }
        MMKV mmkv = p174n9.a.f36122a;
        String strI = mmkv.i("token");
        boolean z10 = !(strI == null || q.N0(strI));
        String strI2 = mmkv.i("refreshToken");
        boolean z11 = !(strI2 == null || q.N0(strI2));
        if (strA != null && !strA.equals(envData.getCountryId())) {
            mmkv.n("isForceUpdateAllAgreements", true);
        }
        mmkv.m(ak.f23976a, envData.getAppUrl());
        mmkv.m(az.f24035O, envData.getCountry());
        mmkv.m("countryEn", envData.getCountryEn());
        mmkv.m("countryId", envData.getCountryId());
        U0 u3 = this.f27496g;
        u3.getClass();
        u3.l(null, envData);
        boolean z12 = l.f27667a;
        String appUrl = envData.getAppUrl();
        String countryId = envData.getCountryId();
        StringBuilder sbO = androidx.media3.common.d.o("source=EnvRepository.applyEnv, oldAppUrl=", strB, ", newAppUrl=", appUrl, ", oldCountryId=");
        D0.c.C(sbO, strA, ", newCountryId=", countryId, ", userId=");
        sbO.append(userId);
        sbO.append(", hasToken=");
        sbO.append(z10);
        sbO.append(", hasRefreshToken=");
        sbO.append(z11);
        Log.d("AccountEnvTrace", sbO.toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(ContinuationImpl continuationImpl) {
        EnvRepositoryImpl$fetchRemoteEnvDataList$1 envRepositoryImpl$fetchRemoteEnvDataList$1;
        Object objU;
        if (continuationImpl instanceof EnvRepositoryImpl$fetchRemoteEnvDataList$1) {
            envRepositoryImpl$fetchRemoteEnvDataList$1 = (EnvRepositoryImpl$fetchRemoteEnvDataList$1) continuationImpl;
            int i3 = envRepositoryImpl$fetchRemoteEnvDataList$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                envRepositoryImpl$fetchRemoteEnvDataList$1.label = i3 - Integer.MIN_VALUE;
            } else {
                envRepositoryImpl$fetchRemoteEnvDataList$1 = new EnvRepositoryImpl$fetchRemoteEnvDataList$1(this, continuationImpl);
            }
        } else {
            envRepositoryImpl$fetchRemoteEnvDataList$1 = new EnvRepositoryImpl$fetchRemoteEnvDataList$1(this, continuationImpl);
        }
        Object obj = envRepositoryImpl$fetchRemoteEnvDataList$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = envRepositoryImpl$fetchRemoteEnvDataList$1.label;
        if (i10 == 0) {
            f.b(obj);
            envRepositoryImpl$fetchRemoteEnvDataList$1.label = 1;
            objU = com.ugreen.net.b.f29384a.u(envRepositoryImpl$fetchRemoteEnvDataList$1);
            if (objU == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            objU = ((Result) obj).getValue();
        }
        if (!Result.m715isSuccessimpl(objU)) {
            return Result.m708constructorimpl(objU);
        }
        List<CountryInfo> list = (List) objU;
        ArrayList arrayList = new ArrayList(u.h0(list));
        for (CountryInfo countryInfo : list) {
            h.g(countryInfo, "<this>");
            arrayList.add(new EnvData(countryInfo.getCountryEn(), countryInfo.getCountry(), countryInfo.getPhoneCode(), countryInfo.getAppUrl(), countryInfo.getCountryId(), countryInfo.getIso3(), countryInfo.getServerNodeCode()));
        }
        return Result.m708constructorimpl(arrayList);
    }

    public final void m() {
        Object obj;
        Object next;
        String strB = p174n9.a.b();
        MMKV mmkv = p174n9.a.f36122a;
        String strI = mmkv.i(az.f24035O);
        mmkv.i("countryEn");
        String strA = p174n9.a.a();
        U0 u3 = this.f27495f;
        Iterator it = ((Iterable) u3.getValue()).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EnvData envData = (EnvData) next;
            if (h.b(envData.getCountryId(), strA) && h.b(envData.getCountry(), strI) && h.b(envData.getAppUrl(), strB)) {
                break;
            }
        }
        EnvData envData2 = (EnvData) next;
        if (envData2 == null) {
            Locale locale = Locale.getDefault();
            String country = locale.getCountry();
            String displayCountry = locale.getDisplayCountry();
            for (Object obj2 : (Iterable) u3.getValue()) {
                EnvData envData3 = (EnvData) obj2;
                if (h.b(envData3.getCountry(), displayCountry) || h.b(envData3.getCountryEn(), displayCountry) || h.b(envData3.getCountryId(), country)) {
                    obj = obj2;
                    break;
                }
            }
            envData2 = (EnvData) obj;
        }
        if (envData2 != null) {
            k(envData2);
        }
    }
}
