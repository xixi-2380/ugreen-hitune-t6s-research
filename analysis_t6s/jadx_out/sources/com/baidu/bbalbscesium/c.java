package com.baidu.bbalbscesium;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.foundation.text.o;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.baidu.bbalbscesium.c.d.d f15810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f15811b;

    public c() {
        a();
    }

    private static String a(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
        }
        String strO = "";
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            strO = hexString.length() == 1 ? o.o(strO, "0", hexString) : o.m(strO, hexString);
        }
        return strO.toLowerCase();
    }

    public List<b> b(Context context) {
        List<b> list = this.f15811b;
        if (list != null) {
            return list;
        }
        a(context);
        List<b> listA = a(context, new Intent("com.baidu.intent.action.GALAXY"), true);
        this.f15811b = listA;
        return listA;
    }

    public List<b> a(Context context, Intent intent, boolean z10) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.applicationInfo != null) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString("galaxy_data");
                            if (!TextUtils.isEmpty(string)) {
                                byte[] bArrA = com.baidu.bbalbscesium.e.a.a(string.getBytes("utf-8"));
                                JSONObject jSONObject = new JSONObject(new String(bArrA));
                                b bVar = new b();
                                bVar.f15761b = jSONObject.getInt("priority");
                                bVar.f15760a = resolveInfo.activityInfo.applicationInfo;
                                if (context.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    bVar.f15762d = true;
                                }
                                if (z10) {
                                    String string2 = bundle.getString("galaxy_sf");
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i3 = 0; i3 < length; i3++) {
                                            strArr[i3] = jSONArray.getString(i3);
                                        }
                                        if (a(strArr, a(packageInfo.signatures))) {
                                            byte[] bArrA2 = a(com.baidu.bbalbscesium.e.a.a(string2.getBytes()), this.f15810a);
                                            byte[] bArrA3 = com.baidu.bbalbscesium.e.c.a(bArrA);
                                            if (bArrA2 != null && Arrays.equals(bArrA2, bArrA3)) {
                                                bVar.c = true;
                                            }
                                        }
                                    }
                                }
                                arrayList.add(bVar);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        Collections.sort(arrayList, new d(this));
        return arrayList;
    }

    private void a() {
        this.f15810a = new com.baidu.bbalbscesium.c.d.e(e.a(), e.b());
    }

    public boolean a(Context context) {
        List<b> listA = a(context, new Intent("com.baidu.intent.action.GALAXY").setPackage(context.getPackageName()), true);
        if (listA == null || listA.size() == 0) {
            for (int i3 = 0; i3 < 3; i3++) {
                Log.w("CuidBuddyInfoManager", "galaxy lib host missing meta-data,make sure you know the right way to integrate galaxy");
            }
            return false;
        }
        boolean z10 = listA.get(0).c;
        if (!z10) {
            for (int i10 = 0; i10 < 3; i10++) {
                Log.w("CuidBuddyInfoManager", "galaxy config err, In the release version of the signature should be matched");
            }
        }
        return z10;
    }

    private boolean a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    private static byte[] a(byte[] bArr, com.baidu.bbalbscesium.c.d.d dVar) throws NoSuchPaddingException, InvalidKeyException {
        com.baidu.bbalbscesium.c.d.a aVarA = com.baidu.bbalbscesium.c.d.a.a();
        aVarA.a(2, dVar);
        return aVarA.a(bArr);
    }

    private String[] a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i3 = 0; i3 < length; i3++) {
            strArr[i3] = a(com.baidu.bbalbscesium.e.c.a(signatureArr[i3].toByteArray()));
        }
        return strArr;
    }
}
