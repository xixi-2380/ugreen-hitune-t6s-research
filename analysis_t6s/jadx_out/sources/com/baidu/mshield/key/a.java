package com.baidu.mshield.key;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.mshield.b.f.b;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.utility.d;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.security.PublicKey;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static boolean a(Context context) {
        PackageInfo packageInfo;
        Signature[] signatureArr;
        Signature signature;
        try {
            JSONObject jSONObject = new JSONObject();
            String packageName = context.getPackageName();
            jSONObject.put("pkg", packageName);
            try {
                packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
            } catch (Throwable th) {
                com.baidu.mshield.utility.a.a(th);
                packageInfo = null;
            }
            if (packageInfo != null) {
                PublicKey publicKeyA = b.a(packageInfo.applicationInfo.sourceDir);
                if (publicKeyA == null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                    try {
                        publicKeyA = b.a(signature);
                    } catch (Throwable th2) {
                        com.baidu.mshield.utility.a.a(th2);
                    }
                }
                if (publicKeyA != null) {
                    byte[] encoded = publicKeyA.getEncoded();
                    if (encoded != null) {
                        com.baidu.mshield.utility.a.a(context, encoded);
                        jSONObject.put(TmpConstant.KEY_SIGN_VALUE, e.a(Base64.encodeToString(encoded, 0).replace(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "").replace("\r", "")));
                    }
                } else {
                    jSONObject.put(TmpConstant.KEY_SIGN_VALUE, "");
                }
                jSONObject.put("app", packageName);
            } else {
                jSONObject.put(TmpConstant.KEY_SIGN_VALUE, "");
                jSONObject.put("app", "");
            }
            String strA = d.a(context, com.baidu.mshield.utility.a.a(context) + "p/1/auh", jSONObject.toString(), false, true);
            StringBuilder sb2 = new StringBuilder("auh res:");
            sb2.append(strA);
            com.baidu.mshield.b.c.a.b(sb2.toString());
            JSONObject jSONObject2 = new JSONObject(strA);
            if (jSONObject2.length() <= 0 || jSONObject2.optInt(TmpConstant.PAYLOAD_CODE) != 200) {
                return false;
            }
            String strOptString = jSONObject2.optString("ak");
            String strOptString2 = jSONObject2.optString("sk");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                return false;
            }
            com.baidu.mshield.utility.a.a(strOptString, strOptString2);
            com.baidu.mshield.sharedpreferences.a.a(context).a(strOptString, strOptString2);
            return true;
        } catch (Throwable th3) {
            com.baidu.mshield.utility.a.a(th3);
            return false;
        }
    }
}
