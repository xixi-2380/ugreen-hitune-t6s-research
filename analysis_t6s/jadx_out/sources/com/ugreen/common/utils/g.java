package com.ugreen.common.utils;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.W;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.jieli.jl_rcsp.util.JL_Log;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f27686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f27687b = new Object();

    public static void a(ViewGroup viewGroup, int i3) {
        boolean z10 = (i3 & 2) == 0;
        kotlin.jvm.internal.h.g(viewGroup, "<this>");
        t tVar = new t(z10, null);
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(viewGroup, tVar);
    }

    public static final float b(Number number, Context context) {
        kotlin.jvm.internal.h.g(context, "context");
        return TypedValue.applyDimension(1, number.floatValue(), context.getResources().getDisplayMetrics());
    }

    public static void c(Context context, String text, String fileName, String audioFile, String outFolder, String zipOutFileName, Function1 function1) {
        kotlin.jvm.internal.h.g(context, "context");
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(fileName, "fileName");
        kotlin.jvm.internal.h.g(audioFile, "audioFile");
        kotlin.jvm.internal.h.g(outFolder, "outFolder");
        kotlin.jvm.internal.h.g(zipOutFileName, "zipOutFileName");
        String strF = f.f(context, text, "startburstsdk_log", fileName);
        Log.i("ZipUtil", "saveTextFile: " + strF + ", audioFile: " + audioFile);
        ArrayList<String> arrayListD0 = kotlin.collections.t.d0(audioFile);
        ArrayList arrayList = new ArrayList();
        if (strF != null) {
            arrayListD0.add(strF);
        }
        File file = new File(outFolder, zipOutFileName);
        if (!file.exists()) {
            file.mkdirs();
        }
        for (String str : arrayListD0) {
            String path = file.getPath();
            kotlin.jvm.internal.h.f(path, "getPath(...)");
            String strB = f.b(str, path, null, false);
            if (strB != null) {
                arrayList.add(strB);
            }
        }
        String path2 = file.getPath();
        kotlin.jvm.internal.h.f(path2, "getPath(...)");
        String strO = o(path2, zipOutFileName);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            File file2 = new File((String) it.next());
            if (file2.exists()) {
                boolean zDelete = file2.delete();
                Log.i("ZipUtil", "cleanTemp: " + file2.getPath() + " = " + zDelete);
            }
        }
        if (file.exists()) {
            file.delete();
        }
        function1.invoke(strO);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8 A[RETURN] */
    public static String d(String str) {
        switch (str.hashCode()) {
            case -372468771:
                if (str.equals("zh-Hans")) {
                    return "zh-Hans";
                }
                return "en";
            case 3121:
                if (str.equals("ar")) {
                    return "ar";
                }
                return "en";
            case 3201:
                if (str.equals("de")) {
                    return "de";
                }
                return "en";
            case 3241:
                str.equals("en");
                return "en";
            case 3246:
                if (str.equals("es")) {
                    return "es";
                }
                return "en";
            case 3276:
                if (str.equals("fr")) {
                    return "fr";
                }
                return "en";
            case 3365:
                if (str.equals("in")) {
                    return "in";
                }
                return "en";
            case 3383:
                if (str.equals("ja")) {
                    return "ja";
                }
                return "en";
            case 3428:
                if (str.equals("ko")) {
                    return "ko";
                }
                return "en";
            case 3588:
                if (str.equals("pt")) {
                    return "pt";
                }
                return "en";
            case 3651:
                if (str.equals("ru")) {
                    return "ru";
                }
                return "en";
            case 3700:
                if (str.equals("th")) {
                    return "th";
                }
                return "en";
            case 3710:
                if (str.equals("tr")) {
                    return "tr";
                }
                return "en";
            case 3763:
                if (str.equals("vi")) {
                    return "vi";
                }
                return "en";
            case 3886:
                if (str.equals("zh")) {
                    return "zh";
                }
                return "en";
            case 106935481:
                if (str.equals("pt-BR")) {
                    return "pt-BR";
                }
                return "en";
            default:
                return "en";
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String e(com.ugreen.iot.base.f fVar, String languageCode) {
        kotlin.jvm.internal.h.g(languageCode, "languageCode");
        switch (languageCode.hashCode()) {
            case -372468771:
                if (languageCode.equals("zh-Hans")) {
                    String string = fVar.getString(R.string.str_language_cn);
                    kotlin.jvm.internal.h.f(string, "getString(...)");
                    return string;
                }
                break;
            case 3121:
                if (languageCode.equals("ar")) {
                    String string2 = fVar.getString(R.string.str_language_arabic);
                    kotlin.jvm.internal.h.f(string2, "getString(...)");
                    return string2;
                }
                break;
            case 3201:
                if (languageCode.equals("de")) {
                    String string3 = fVar.getString(R.string.str_language_german);
                    kotlin.jvm.internal.h.f(string3, "getString(...)");
                    return string3;
                }
                break;
            case 3241:
                if (languageCode.equals("en")) {
                    String string4 = fVar.getString(R.string.str_language_en);
                    kotlin.jvm.internal.h.f(string4, "getString(...)");
                    return string4;
                }
                break;
            case 3246:
                if (languageCode.equals("es")) {
                    String string5 = fVar.getString(R.string.str_language_spanish);
                    kotlin.jvm.internal.h.f(string5, "getString(...)");
                    return string5;
                }
                break;
            case 3276:
                if (languageCode.equals("fr")) {
                    String string6 = fVar.getString(R.string.str_language_french);
                    kotlin.jvm.internal.h.f(string6, "getString(...)");
                    return string6;
                }
                break;
            case 3355:
                if (languageCode.equals("id")) {
                    String string7 = fVar.getString(R.string.str_language_indonesian);
                    kotlin.jvm.internal.h.f(string7, "getString(...)");
                    return string7;
                }
                break;
            case 3365:
                if (languageCode.equals("in")) {
                    String string8 = fVar.getString(R.string.str_language_indonesian);
                    kotlin.jvm.internal.h.f(string8, "getString(...)");
                    return string8;
                }
                break;
            case 3383:
                if (languageCode.equals("ja")) {
                    String string9 = fVar.getString(R.string.str_language_japanese);
                    kotlin.jvm.internal.h.f(string9, "getString(...)");
                    return string9;
                }
                break;
            case 3428:
                if (languageCode.equals("ko")) {
                    String string10 = fVar.getString(R.string.str_language_korean);
                    kotlin.jvm.internal.h.f(string10, "getString(...)");
                    return string10;
                }
                break;
            case 3588:
                if (languageCode.equals("pt")) {
                    String string11 = fVar.getString(R.string.str_language_portuguese);
                    kotlin.jvm.internal.h.f(string11, "getString(...)");
                    return string11;
                }
                break;
            case 3651:
                if (languageCode.equals("ru")) {
                    String string12 = fVar.getString(R.string.str_language_russian);
                    kotlin.jvm.internal.h.f(string12, "getString(...)");
                    return string12;
                }
                break;
            case 3700:
                if (languageCode.equals("th")) {
                    String string13 = fVar.getString(R.string.str_language_thai);
                    kotlin.jvm.internal.h.f(string13, "getString(...)");
                    return string13;
                }
                break;
            case 3710:
                if (languageCode.equals("tr")) {
                    String string14 = fVar.getString(R.string.str_language_turkey);
                    kotlin.jvm.internal.h.f(string14, "getString(...)");
                    return string14;
                }
                break;
            case 3763:
                if (languageCode.equals("vi")) {
                    String string15 = fVar.getString(R.string.str_language_viet_nam);
                    kotlin.jvm.internal.h.f(string15, "getString(...)");
                    return string15;
                }
                break;
            case 3886:
                if (languageCode.equals("zh")) {
                    String string16 = fVar.getString(R.string.str_language_cn);
                    kotlin.jvm.internal.h.f(string16, "getString(...)");
                    return string16;
                }
                break;
            case 106935481:
                if (languageCode.equals("pt-BR")) {
                    String string17 = fVar.getString(R.string.str_language_portuguese);
                    kotlin.jvm.internal.h.f(string17, "getString(...)");
                    return string17;
                }
                break;
        }
        String string18 = fVar.getString(R.string.str_language_en);
        kotlin.jvm.internal.h.f(string18, "getString(...)");
        return string18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.ArrayList] */
    public static void f(Context context, String outFolder, String zipOutFileName, Function1 function1) {
        ?? arrayList;
        ?? arrayList2;
        kotlin.jvm.internal.h.g(outFolder, "outFolder");
        kotlin.jvm.internal.h.g(zipOutFileName, "zipOutFileName");
        boolean z10 = com.ugreen.common.l.f27667a;
        File fileA = com.ugreen.common.k.a(context);
        File file = new File(context.getExternalFilesDir(null), JL_Log.f23465b);
        File[] fileArrListFiles = fileA.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList3 = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    arrayList3.add(file2);
                }
            }
            arrayList = new ArrayList(kotlin.collections.u.h0(arrayList3));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList.add(((File) it.next()).getAbsolutePath());
            }
        } else {
            arrayList = EmptyList.INSTANCE;
        }
        File[] fileArrListFiles2 = file.listFiles();
        if (fileArrListFiles2 != null) {
            ArrayList arrayList4 = new ArrayList();
            for (File file3 : fileArrListFiles2) {
                if (file3.isFile()) {
                    arrayList4.add(file3);
                }
            }
            arrayList2 = new ArrayList(kotlin.collections.u.h0(arrayList4));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((File) it2.next()).getAbsolutePath());
            }
        } else {
            arrayList2 = EmptyList.INSTANCE;
        }
        ArrayList<String> arrayListP0 = kotlin.collections.s.P0(arrayList2, arrayList);
        ArrayList arrayList5 = new ArrayList();
        File file4 = new File(outFolder, zipOutFileName);
        if (!file4.exists()) {
            file4.mkdirs();
        }
        for (String str : arrayListP0) {
            String path = file4.getPath();
            kotlin.jvm.internal.h.f(path, "getPath(...)");
            String strB = f.b(str, path, null, false);
            if (strB != null) {
                arrayList5.add(strB);
            }
        }
        String path2 = file4.getPath();
        kotlin.jvm.internal.h.f(path2, "getPath(...)");
        String strO = o(path2, zipOutFileName);
        Iterator it3 = arrayList5.iterator();
        while (it3.hasNext()) {
            File file5 = new File((String) it3.next());
            if (file5.exists()) {
                Log.i("ZipUtil", "cleanTemp: " + file5.getPath() + " = " + file5.delete());
            }
        }
        if (file4.exists()) {
            file4.delete();
        }
        function1.invoke(strO);
    }

    public static final boolean g(Context context) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        kotlin.jvm.internal.h.g(context, "context");
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(0);
    }

    public static final boolean h(Context context) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasCapability(12);
    }

    public static boolean i(S8.a aVar) throws InterruptedException {
        Object objM708constructorimpl;
        if (!kotlin.jvm.internal.h.b(Looper.myLooper(), Looper.getMainLooper())) {
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Handler(Looper.getMainLooper()).post(new D4.t(17, ref$BooleanRef, aVar, countDownLatch));
            countDownLatch.await();
            return ref$BooleanRef.element;
        }
        try {
            aVar.invoke();
            objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            boolean z10 = com.ugreen.common.l.f27667a;
            AbstractC1141j.z("FitCloudSDK init failed: ", thM711exceptionOrNullimpl.getMessage(), "FitCloudInitializer");
        }
        return Result.m715isSuccessimpl(objM708constructorimpl);
    }

    public static void j(RecyclerView recyclerView, int i3, int i10) {
        recyclerView.addItemDecoration(new h(i3, 1, 1));
    }

    public static void k(H h10, String str) {
        kotlin.jvm.internal.h.g(h10, "<this>");
        M activity = h10.getActivity();
        Handler handler = q.f27702a;
        if (activity == null || activity.isFinishing() || str == null || str.length() == 0) {
            return;
        }
        Y5.f fVar = new Y5.f(4, activity, str);
        if (kotlin.jvm.internal.h.b(Looper.myLooper(), Looper.getMainLooper())) {
            fVar.invoke();
        } else {
            q.f27702a.post(new com.facebook.react.packagerconnection.a(fVar, 22));
        }
    }

    public static final void l(View view) {
        Object tag = view.getTag(R.id.tag_refresh_anim);
        ObjectAnimator objectAnimator = tag instanceof ObjectAnimator ? (ObjectAnimator) tag : null;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        view.setRotation(CropImageView.DEFAULT_ASPECT_RATIO);
        view.setTag(R.id.tag_refresh_anim, null);
    }

    public static final String m(Object obj, boolean z10) {
        Gson gson;
        kotlin.jvm.internal.h.g(obj, "<this>");
        if ((z10 ? obj : null) == null || (gson = i.f27690a) == null) {
            gson = (Gson) i.f27691b.getValue();
        }
        String json = gson.toJson(obj);
        kotlin.jvm.internal.h.f(json, "toJson(...)");
        return json;
    }

    public static void n(ArrayList arrayList, String str, String str2) throws IOException {
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(new File(str2)));
        ArrayList<String> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strB = f.b((String) it.next(), str, null, false);
            if (strB != null) {
                arrayList2.add(strB);
            }
        }
        for (String str3 : arrayList2) {
            zipOutputStream.putNextEntry(new ZipEntry(new File(str3).getName()));
            byte[] bArr = new byte[1024];
            FileInputStream fileInputStream = new FileInputStream(str3);
            for (int i3 = fileInputStream.read(bArr); i3 > 0; i3 = fileInputStream.read(bArr)) {
                zipOutputStream.write(bArr, 0, i3);
            }
            zipOutputStream.flush();
            zipOutputStream.closeEntry();
            fileInputStream.close();
        }
        zipOutputStream.close();
    }

    public static String o(String str, String zipOutFileName) {
        kotlin.jvm.internal.h.g(zipOutFileName, "zipOutFileName");
        try {
            File file = new File(str);
            File file2 = new File(file.getParent(), zipOutFileName.concat(".zip"));
            if (file2.exists()) {
                file2.delete();
            }
            Log.i("ZipUtil", "zipFolder: " + file2.getPath());
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file2));
            String str2 = file.getParent() + File.separator;
            String name = file.getName();
            kotlin.jvm.internal.h.f(name, "getName(...)");
            p(str2, name, zipOutputStream);
            zipOutputStream.finish();
            zipOutputStream.close();
            return file2.getPath();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static void p(String str, String str2, ZipOutputStream zipOutputStream) {
        try {
            File file = new File(str + str2);
            if (!file.isFile()) {
                String[] list = file.list();
                kotlin.jvm.internal.h.d(list);
                if (list.length == 0) {
                    zipOutputStream.putNextEntry(new ZipEntry(str2 + File.separator));
                    zipOutputStream.closeEntry();
                }
                for (String str3 : list) {
                    kotlin.jvm.internal.h.f(str3, "get(...)");
                    p(str + str2 + "/", str3, zipOutputStream);
                }
                return;
            }
            Log.i("ZipUtil", "zipFolder: " + file.getPath());
            ZipEntry zipEntry = new ZipEntry(str2);
            FileInputStream fileInputStream = new FileInputStream(file);
            zipOutputStream.putNextEntry(zipEntry);
            byte[] bArr = new byte[4096];
            while (true) {
                int i3 = fileInputStream.read(bArr);
                if (i3 == -1) {
                    zipOutputStream.closeEntry();
                    return;
                }
                zipOutputStream.write(bArr, 0, i3);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
