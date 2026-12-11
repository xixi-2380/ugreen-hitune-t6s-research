package p174n9;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.ak;
import com.tencent.mmkv.MMKV;
import com.ugreen.common.h;
import com.ugreen.common.utils.g;
import com.ugreen.data.UserInfo;
import kotlin.text.q;
import kotlin.text.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MMKV f36122a = h.b(h.f27662b.q(), "cur_info");

    public static String a() {
        return f36122a.i("countryId");
    }

    public static String b() {
        return f36122a.i(ak.f23976a);
    }

    public static UserInfo c() {
        MMKV mmkv = f36122a;
        String strI = mmkv.i("userId");
        String strI2 = mmkv.i("account");
        String str = strI2 == null ? "" : strI2;
        String strI3 = mmkv.i("nickName");
        String str2 = strI3 == null ? "" : strI3;
        String strI4 = mmkv.i("realName");
        String str3 = strI4 == null ? "" : strI4;
        String strI5 = mmkv.i("countryCode");
        String str4 = strI5 == null ? "" : strI5;
        String strI6 = mmkv.i(TmpConstant.KEY_SIGN_VALUE);
        String str5 = strI6 == null ? "" : strI6;
        String strI7 = mmkv.i("sex");
        String str6 = strI7 == null ? "" : strI7;
        String strI8 = mmkv.i("birthDate");
        String str7 = strI8 == null ? "" : strI8;
        String strI9 = mmkv.i("pic");
        String str8 = strI9 == null ? "" : strI9;
        String strI10 = mmkv.i("remark");
        if (strI == null || q.N0(strI)) {
            return null;
        }
        return new UserInfo(strI, str2, str3, str6, str7, str4, str8, str5, strI10, 0, str);
    }

    public static boolean d() {
        MMKV mmkv = f36122a;
        return x.n0(mmkv.i("countryEn"), "CN_DEV", true) || x.n0(mmkv.i("countryEn"), "CN_TEST", true) || x.n0(mmkv.i("countryEn"), "overseas_TEST", true);
    }

    public static void e(UserInfo userInfo) {
        String userId = userInfo != null ? userInfo.getUserId() : null;
        MMKV mmkv = f36122a;
        mmkv.m("userId", userId);
        mmkv.m("account", userInfo != null ? userInfo.getAccount() : null);
        mmkv.m("nickName", userInfo != null ? userInfo.getNickName() : null);
        mmkv.m("realName", userInfo != null ? userInfo.getNickName() : null);
        mmkv.m("countryCode", userInfo != null ? userInfo.getCountryCode() : null);
        mmkv.m(TmpConstant.KEY_SIGN_VALUE, userInfo != null ? userInfo.getSign() : null);
        mmkv.m("sex", userInfo != null ? userInfo.getSex() : null);
        mmkv.m("birthDate", userInfo != null ? userInfo.getBirthDate() : null);
        mmkv.m("pic", userInfo != null ? userInfo.getPic() : null);
        mmkv.m("remark", userInfo != null ? userInfo.getRemark() : null);
        mmkv.m("userInfo", userInfo != null ? g.m(userInfo, true) : "");
    }
}
