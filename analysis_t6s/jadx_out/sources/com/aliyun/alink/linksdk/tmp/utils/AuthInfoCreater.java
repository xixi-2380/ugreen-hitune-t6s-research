package com.aliyun.alink.linksdk.tmp.utils;

import D0.c;
import android.util.Base64;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.data.auth.AccessInfo;
import com.aliyun.alink.linksdk.tmp.data.auth.AuthPairData;
import com.aliyun.alink.linksdk.tmp.data.auth.ServerEncryptInfo;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class AuthInfoCreater {
    private static final int AUTH_CODE_LENGTH = 8;
    public static final String AUTH_DEFAULT_SEQ = "001";
    public static final String AUTH_VER = "1";
    private static final String ID_POST = "AuthInfoCreater";
    private static final int SECRET_LENGTH = 16;
    private static final String TAG = "[Tmp]AuthInfoCreater";
    private static Map<String, AuthPairData> mExistAuthPairs = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class InstanceHolder {
        private static AuthInfoCreater mInstance = new AuthInfoCreater();

        private InstanceHolder() {
        }
    }

    private AuthPairData getExistedServerPair(String str) {
        AuthPairData authPairData = mExistAuthPairs.get(str);
        if (authPairData != null) {
            return authPairData;
        }
        ServerEncryptInfo serverEnptInfo = TmpStorage.getInstance().getServerEnptInfo(str + ID_POST, TmpStorage.FLAG_LOCAL);
        AccessInfo accessInfo = TmpStorage.getInstance().getAccessInfo(str + ID_POST, TmpStorage.FLAG_LOCAL);
        if (serverEnptInfo != null && accessInfo != null) {
            authPairData = new AuthPairData(accessInfo.mAccessKey, accessInfo.mAccessToken, serverEnptInfo.mPrefix, serverEnptInfo.mSecret);
        }
        mExistAuthPairs.put(str, authPairData);
        return authPairData;
    }

    public static AuthInfoCreater getInstance() {
        return InstanceHolder.mInstance;
    }

    private void saveAuthPair(String str, AuthPairData authPairData) {
        mExistAuthPairs.put(str, authPairData);
        TmpStorage.getInstance().saveAccessInfo(o.m(str, ID_POST), authPairData.accessKey, authPairData.accessToken, true, TmpStorage.FLAG_LOCAL);
        TmpStorage.getInstance().saveServerEnptInfo(o.m(str, ID_POST), authPairData.authCode, authPairData.authSecret, TmpStorage.FLAG_LOCAL);
    }

    public AccessInfo createAccessInfo(String str, String str2, String str3) {
        AccessInfo accessInfo = new AccessInfo();
        String strL = c.l(str, "1", str3, "001");
        accessInfo.mAccessKey = strL;
        accessInfo.mAccessToken = Base64.encodeToString(Secure.getHMacSha1Str(strL, str2), 2);
        return accessInfo;
    }

    public AuthPairData createAuthInfo(String str, String str2, String str3) {
        String strCombineStr = TextHelper.combineStr(str, str2, str3);
        AuthPairData existedServerPair = getExistedServerPair(strCombineStr);
        if (existedServerPair != null) {
            return existedServerPair;
        }
        String randomString = TextHelper.getRandomString(8);
        String randomString2 = TextHelper.getRandomString(16);
        AccessInfo accessInfoCreateAccessInfo = createAccessInfo(randomString, randomString2, str3);
        AuthPairData authPairData = new AuthPairData(accessInfoCreateAccessInfo.mAccessKey, accessInfoCreateAccessInfo.mAccessToken, randomString, randomString2);
        StringBuilder sbO = d.o("authCode:", randomString, " secret:", randomString2, " ak:");
        sbO.append(accessInfoCreateAccessInfo.mAccessKey);
        sbO.append(" at:");
        d.C(sbO, accessInfoCreateAccessInfo.mAccessToken, TAG);
        saveAuthPair(strCombineStr, authPairData);
        return authPairData;
    }
}
