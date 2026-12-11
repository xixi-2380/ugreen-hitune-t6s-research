package com.baidu.mshield;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MyProvider extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f18364a = false;

    public static boolean a() {
        return f18364a;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        try {
            String callingPackage = getCallingPackage();
            if ((callingPackage != null && !callingPackage.equals(getContext().getPackageName())) || TextUtils.isEmpty(str)) {
                return null;
            }
            Bundle bundle2 = new Bundle();
            if ("init".equals(str)) {
                bundle2.putString("result", MH.init(getContext(), a(bundle)));
                bundle2.putBoolean("handle_flag", true);
            } else if ("gzfi".equals(str)) {
                bundle2.putString("result", MH.gzfi(getContext(), bundle.getString("accountId", ""), bundle.getInt("scene", 0), bundle.getString("para", ""), a(bundle.getBundle("property"))));
                bundle2.putBoolean("handle_flag", true);
            } else if ("getRemoteZid".equals(str)) {
                String strA = com.baidu.mshield.utility.c.a(getContext());
                if (!TextUtils.isEmpty(strA)) {
                    bundle2.putString("_zid", strA);
                    bundle2.putBoolean("handle_flag", true);
                }
            } else if ("ud".equals(str)) {
                MH.ud(getContext(), a(bundle));
            } else if ("CallPreferences".equals(str)) {
                Bundle bundleA = com.baidu.mshield.sharedpreferences.a.a(getContext()).a(bundle);
                if (bundleA == null) {
                    bundleA = new Bundle();
                }
                bundle2 = bundleA;
                bundle2.putBoolean("handle_flag", true);
            }
            bundle2.putString("server_version", "4.1.4");
            return bundle2;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        f18364a = true;
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public final HashMap<String, String> a(Bundle bundle) {
        HashMap<String, String> map = new HashMap<>();
        try {
            if (bundle.size() > 0) {
                for (String str : bundle.keySet()) {
                    map.put(str, bundle.getString(str));
                }
            }
            return map;
        } catch (Throwable th) {
            com.baidu.mshield.utility.a.a(th);
            return map;
        }
    }
}
