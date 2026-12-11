package com.ugreen.common.session;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.l;
import com.ugreen.data.EnvData;
import com.ugreen.data.UserInfo;
import com.ugreen.db.room.base.db.AppDatabase;
import com.ugreen.db.room.base.db.e;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.d;
import kotlin.jvm.internal.h;
import kotlin.text.q;
import kotlinx.coroutines.D;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f27675e = d.b(new E9.a(15));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f27676a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U0 f27677b;
    public final G0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f27678d;

    public c() {
        U0 u0C = AbstractC2086k.c(null);
        this.f27677b = u0C;
        this.c = new G0(u0C);
        this.f27678d = new LinkedHashSet();
    }

    public static final String f(String str) {
        if (str == null) {
            return TmpConstant.GROUP_ROLE_UNKNOWN;
        }
        return q.N0(str) ? "blank" : d1.m(str.length(), "present(length=", ")");
    }

    public static void g(UserInfo userInfo, String str) {
        e eVar = AppDatabase.Companion;
        if (str == null) {
            str = "";
        }
        String userId = userInfo != null ? userInfo.getUserId() : null;
        String str2 = userId != null ? userId : "";
        eVar.getClass();
        e.k(str, str2);
    }

    public final String a() {
        UserInfo userInfo;
        b bVar = (b) this.c.f35163a.getValue();
        if (bVar == null || (userInfo = bVar.c) == null) {
            return null;
        }
        return userInfo.getUserId();
    }

    public final boolean b() {
        return this.c.f35163a.getValue() != null;
    }

    public final boolean c() {
        G0 g3 = this.c;
        b bVar = (b) g3.f35163a.getValue();
        String str = bVar != null ? bVar.f27673a : null;
        if (str == null || q.N0(str)) {
            return true;
        }
        b bVar2 = (b) g3.f35163a.getValue();
        String str2 = bVar2 != null ? bVar2.f27674b : null;
        if (str2 == null || q.N0(str2)) {
            return true;
        }
        b bVar3 = (b) g3.f35163a.getValue();
        return (bVar3 != null ? bVar3.c : null) == null;
    }

    public final void d(EnvData env, String token, String refreshToken, UserInfo userInfo) {
        h.g(env, "env");
        h.g(token, "token");
        h.g(refreshToken, "refreshToken");
        MMKV mmkv = p174n9.a.f36122a;
        mmkv.m("token", token);
        mmkv.m("refreshToken", refreshToken);
        p174n9.a.e(userInfo);
        g(userInfo, env.getCountryId());
        b bVar = new b(token, refreshToken, userInfo);
        U0 u3 = this.f27677b;
        u3.getClass();
        u3.l(null, bVar);
        for (a aVar : this.f27676a) {
            String appUrl = env.getAppUrl();
            Object value = this.c.f35163a.getValue();
            h.d(value);
            aVar.c(appUrl, (b) value);
        }
        boolean z10 = l.f27667a;
        String appUrl2 = env.getAppUrl();
        String countryId = env.getCountryId();
        String userId = userInfo != null ? userInfo.getUserId() : null;
        if (userId == null) {
            userId = "";
        }
        String account = userInfo != null ? userInfo.getAccount() : null;
        String str = account != null ? account : "";
        boolean z11 = !q.N0(token);
        boolean z12 = !q.N0(refreshToken);
        StringBuilder sbO = androidx.media3.common.d.o("source=UserSession.loginInternal, appUrl=", appUrl2, ", countryId=", countryId, ", userId=");
        D0.c.C(sbO, userId, ", account=", str, ", hasToken=");
        sbO.append(z11);
        sbO.append(", hasRefreshToken=");
        sbO.append(z12);
        Log.d("AccountEnvTrace", sbO.toString());
    }

    public final void e() {
        String strA = p174n9.a.a();
        MMKV mmkv = p174n9.a.f36122a;
        mmkv.m("token", null);
        mmkv.m("refreshToken", null);
        p174n9.a.e(null);
        g(null, strA);
        this.f27677b.k(null);
        Iterator it = this.f27676a.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a();
        }
        D.F(EmptyCoroutineContext.INSTANCE, new UserSessionManager$logout$2(this, null));
    }

    public final void h(String token, String refreshToken) {
        U0 u3;
        Object value;
        b bVar;
        h.g(token, "token");
        h.g(refreshToken, "refreshToken");
        MMKV mmkv = p174n9.a.f36122a;
        mmkv.m("token", token);
        mmkv.m("refreshToken", refreshToken);
        do {
            u3 = this.f27677b;
            value = u3.getValue();
            bVar = (b) value;
        } while (!u3.j(value, bVar != null ? new b(token, refreshToken, bVar.c) : null));
    }
}
