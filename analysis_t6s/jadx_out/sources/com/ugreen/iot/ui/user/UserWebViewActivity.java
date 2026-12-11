package com.ugreen.iot.ui.user;

import android.content.ClipData;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.I0;
import androidx.core.view.L0;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.gson.Gson;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.reactnativecommunity.clipboard.ClipboardModule;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.data.DeviceBean;
import com.ugreen.iot.R;
import com.ugreen.iot.viewModel.C1611c0;
import com.ugreen.uikit.widget.UTitleBar;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/UserWebViewActivity;", "Lcom/ugreen/iot/base/f;", "<init>", "()V", "com/ugreen/iot/ui/user/o0", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserWebViewActivity extends com.ugreen.iot.base.f {
    public static final /* synthetic */ int w = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Eb.f f28958i;
    public final I2.b j;
    public ValueCallback k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public File f28961n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f28962o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f28963p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f28964q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f28965r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f28966s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f28967t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f28969v;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f28959l = new LinkedHashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.ugreen.care.repo.file.a f28960m = new com.ugreen.care.repo.file.a();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Set f28968u = kotlin.collections.p.U0(new String[]{"ugreeniot.com", "privacy.qq.com"});

    public UserWebViewActivity() {
        final p051dc.a aVar = null;
        this.j = new I2.b(kotlin.jvm.internal.k.f33897a.b(C1611c0.class), new p051dc.a() { // from class: com.ugreen.iot.ui.user.UserWebViewActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final androidx.p011lifecycle.n0 invoke() {
                return this.getViewModelStore();
            }
        }, new com.ugreen.iot.ui.fragment.datamanager.j(16), new p051dc.a() { // from class: com.ugreen.iot.ui.user.UserWebViewActivity$special$$inlined$viewModels$default$3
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

    public static void G(UserWebViewActivity userWebViewActivity, int i3, String str, String str2, int i10) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        String json = new Gson().toJson(kotlin.collections.E.O(new Pair("action", "logObjectKey"), new Pair(TmpConstant.PAYLOAD_CODE, Integer.valueOf(i3)), new Pair("data", p167n.B.f("logObjectKey", str)), new Pair("message", str2)));
        Eb.f fVar = userWebViewActivity.f28958i;
        if (fVar != null) {
            ((WebView) fVar.f1382f).evaluateJavascript(androidx.compose.foundation.text.o.C("updateNativeData(", json, ")"), new com.ugreen.common.webbridge.a(1));
        } else {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0093 A[RETURN] */
    public static final String w(UserWebViewActivity userWebViewActivity, Uri uri) {
        String lowerCase;
        String lowerCase2;
        String type = userWebViewActivity.getContentResolver().getType(uri);
        if (type != null) {
            lowerCase = type.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == -1487394660) {
                if (!lowerCase.equals("image/jpeg")) {
                }
                return "image/jpeg";
            }
            if (iHashCode == -879264467) {
                if (!lowerCase.equals(ClipboardModule.MIMETYPE_JPG)) {
                }
                return "image/jpeg";
            }
            if (iHashCode != -879258763 || !lowerCase.equals("image/png")) {
            }
            return "image/png";
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment != null) {
            lowerCase2 = kotlin.text.q.e1('.', lastPathSegment, "").toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.h.f(lowerCase2, "toLowerCase(...)");
        } else {
            lowerCase2 = null;
        }
        if (lowerCase2 != null) {
            int iHashCode2 = lowerCase2.hashCode();
            if (iHashCode2 != 105441) {
                if (iHashCode2 != 111145) {
                    if (iHashCode2 == 3268712 && lowerCase2.equals("jpeg")) {
                        return "image/jpeg";
                    }
                } else if (lowerCase2.equals("png")) {
                    return "image/png";
                }
            } else if (lowerCase2.equals("jpg")) {
                return "image/jpeg";
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x013e A[Catch: Exception -> 0x0142, TryCatch #2 {Exception -> 0x0142, blocks: (B:52:0x0129, B:54:0x013e, B:57:0x0144), top: B:83:0x0129 }] */
    public static final Object x(UserWebViewActivity userWebViewActivity, String str, File file, String str2, SuspendLambda suspendLambda) throws Throwable {
        int i3;
        Bitmap bitmap;
        Matrix matrix;
        Matrix matrix2;
        Matrix matrix3;
        Bitmap bitmapCreateBitmap;
        userWebViewActivity.getClass();
        long length = file.length();
        kotlin.m mVar = kotlin.m.f33901a;
        if (length > 5242880) {
            file.delete();
            Zc.e eVar = kotlinx.coroutines.L.f35054a;
            Object objN = kotlinx.coroutines.D.N(kotlinx.coroutines.internal.m.f35302a, new UserWebViewActivity$processFeedbackImageFile$2(userWebViewActivity, null), suspendLambda);
            return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : mVar;
        }
        if (!file.exists() || file.length() <= 0) {
            file.delete();
            throw new IOException(D0.c.k("image file is empty: ", file.getAbsolutePath()));
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        int attributeInt = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i10 = options.outWidth;
        if (i10 <= 0 || (i3 = options.outHeight) <= 0) {
            throw new IOException(D0.c.k("Failed to decode image bounds: ", file.getAbsolutePath()));
        }
        int i11 = 1;
        while (true) {
            if (i10 <= 2160 && i3 <= 2160) {
                break;
            }
            i11 *= 2;
            i10 /= 2;
            i3 /= 2;
        }
        String absolutePath = file.getAbsolutePath();
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = i11;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(absolutePath, options2);
        if (bitmapDecodeFile == null) {
            throw new IOException(D0.c.k("Failed to decode image: ", file.getAbsolutePath()));
        }
        float f10 = 1080;
        float fMin = Math.min(f10 / bitmapDecodeFile.getWidth(), Math.min(f10 / bitmapDecodeFile.getHeight(), 1.0f));
        if (fMin < 1.0f) {
            int width = (int) (bitmapDecodeFile.getWidth() * fMin);
            if (width < 1) {
                width = 1;
            }
            int height = (int) (bitmapDecodeFile.getHeight() * fMin);
            if (height < 1) {
                height = 1;
            }
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, width, height, true);
            bitmapDecodeFile.recycle();
            bitmap = bitmapCreateScaledBitmap;
        } else {
            bitmap = bitmapDecodeFile;
        }
        kotlin.jvm.internal.h.d(bitmap);
        if (str2.equals("image/jpeg")) {
            try {
                attributeInt = new ExifInterface(file.getAbsolutePath()).getAttributeInt("Orientation", 1);
            } catch (Exception e10) {
                boolean z10 = com.ugreen.common.l.f27667a;
                AbstractC1141j.z("read image exif orientation failed: ", e10.getMessage(), "UserWebViewActivity");
            }
            try {
                switch (attributeInt) {
                    case 2:
                        matrix = new Matrix();
                        matrix.setScale(-1.0f, 1.0f);
                        matrix3 = matrix;
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix3, true);
                        if (!kotlin.jvm.internal.h.b(bitmapCreateBitmap, bitmap)) {
                            bitmap.recycle();
                        }
                        kotlin.jvm.internal.h.d(bitmapCreateBitmap);
                        bitmap = bitmapCreateBitmap;
                        break;
                    case 3:
                        matrix = new Matrix();
                        matrix.setRotate(180.0f);
                        matrix3 = matrix;
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix3, true);
                        if (!kotlin.jvm.internal.h.b(bitmapCreateBitmap, bitmap)) {
                            bitmap.recycle();
                        }
                        kotlin.jvm.internal.h.d(bitmapCreateBitmap);
                        bitmap = bitmapCreateBitmap;
                        break;
                    case 4:
                        matrix = new Matrix();
                        matrix.setScale(1.0f, -1.0f);
                        matrix3 = matrix;
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix3, true);
                        if (!kotlin.jvm.internal.h.b(bitmapCreateBitmap, bitmap)) {
                            bitmap.recycle();
                        }
                        kotlin.jvm.internal.h.d(bitmapCreateBitmap);
                        bitmap = bitmapCreateBitmap;
                        break;
                    case 5:
                        matrix2 = new Matrix();
                        matrix2.setRotate(90.0f);
                        matrix2.postScale(-1.0f, 1.0f);
                        break;
                    case 6:
                        matrix2 = new Matrix();
                        matrix2.setRotate(90.0f);
                        break;
                    case 7:
                        matrix = new Matrix();
                        matrix.setRotate(270.0f);
                        matrix.postScale(-1.0f, 1.0f);
                        matrix3 = matrix;
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix3, true);
                        if (!kotlin.jvm.internal.h.b(bitmapCreateBitmap, bitmap)) {
                            bitmap.recycle();
                        }
                        kotlin.jvm.internal.h.d(bitmapCreateBitmap);
                        bitmap = bitmapCreateBitmap;
                        break;
                    case 8:
                        matrix = new Matrix();
                        matrix.setRotate(270.0f);
                        matrix3 = matrix;
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix3, true);
                        if (!kotlin.jvm.internal.h.b(bitmapCreateBitmap, bitmap)) {
                            bitmap.recycle();
                        }
                        kotlin.jvm.internal.h.d(bitmapCreateBitmap);
                        bitmap = bitmapCreateBitmap;
                        break;
                }
                bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix3, true);
                if (!kotlin.jvm.internal.h.b(bitmapCreateBitmap, bitmap)) {
                    bitmap.recycle();
                }
                kotlin.jvm.internal.h.d(bitmapCreateBitmap);
                bitmap = bitmapCreateBitmap;
            } catch (Exception e11) {
                boolean z11 = com.ugreen.common.l.f27667a;
                AbstractC1141j.z("apply image exif orientation failed: ", e11.getMessage(), "UserWebViewActivity");
            }
            matrix3 = matrix2;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
            bitmap.recycle();
            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            byteArrayOutputStream.close();
            kotlin.jvm.internal.h.f(strEncodeToString, "use(...)");
            Zc.e eVar2 = kotlinx.coroutines.L.f35054a;
            Object objN2 = kotlinx.coroutines.D.N(kotlinx.coroutines.internal.m.f35302a, new UserWebViewActivity$processFeedbackImageFile$3(userWebViewActivity, str, file, strEncodeToString, null), suspendLambda);
            return objN2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objN2 : mVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                R5.a.k(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    public final boolean A() {
        return this.f28965r == 12;
    }

    public final boolean B(String str) {
        try {
            String host = Uri.parse(str).getHost();
            if (host == null) {
                return false;
            }
            Set<String> set = this.f28968u;
            if ((set instanceof Collection) && set.isEmpty()) {
                return false;
            }
            for (String str2 : set) {
                if (!host.equalsIgnoreCase(str2)) {
                    if (kotlin.text.x.m0(host, "." + str2, true)) {
                    }
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final void C(Map map) {
        String json = new Gson().toJson(map);
        Eb.f fVar = this.f28958i;
        if (fVar != null) {
            ((WebView) fVar.f1382f).evaluateJavascript(androidx.compose.foundation.text.o.C("updateNativeData(", json, ")"), new com.ugreen.common.webbridge.a(1));
        } else {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
    }

    public final void D() {
        Eb.f fVar = this.f28958i;
        if (fVar == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar.f1382f).setWebChromeClient(new Ba.g(this, 1));
        Eb.f fVar2 = this.f28958i;
        if (fVar2 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar2.f1382f).getSettings().setJavaScriptEnabled(true);
        Eb.f fVar3 = this.f28958i;
        if (fVar3 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar3.f1382f).getSettings().setAllowUniversalAccessFromFileURLs(true);
        Eb.f fVar4 = this.f28958i;
        if (fVar4 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar4.f1382f).setBackgroundResource(R.color.white);
        if (Build.VERSION.SDK_INT >= 26) {
            Eb.f fVar5 = this.f28958i;
            if (fVar5 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((WebView) fVar5.f1382f).getSettings().setSafeBrowsingEnabled(false);
        }
        Eb.f fVar6 = this.f28958i;
        if (fVar6 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar6.f1382f).getSettings().setDomStorageEnabled(true);
        Eb.f fVar7 = this.f28958i;
        if (fVar7 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar7.f1382f).getSettings().setAllowFileAccess(true);
        Eb.f fVar8 = this.f28958i;
        if (fVar8 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar8.f1382f).setBackgroundColor(getColor(R.color.white));
        o0 o0Var = new o0(this);
        Eb.f fVar9 = this.f28958i;
        if (fVar9 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar9.f1382f).addJavascriptInterface(o0Var, "AndroidBridge");
        Eb.f fVar10 = this.f28958i;
        if (fVar10 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar10.f1382f).addJavascriptInterface(o0Var, "androidBridge");
        Eb.f fVar11 = this.f28958i;
        if (fVar11 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar11.f1382f).addJavascriptInterface(o0Var, "nativeBridge");
        Eb.f fVar12 = this.f28958i;
        if (fVar12 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar12.f1382f).setWebViewClient(new com.reactnativecommunity.webview.b(this, 2));
        String str = this.f28963p;
        if (str != null) {
            if (!B(str)) {
                boolean z10 = com.ugreen.common.l.f27667a;
                Log.e("UserWebViewActivity", "Blocked loading of non-whitelisted URL: ".concat(str));
                return;
            }
            Eb.f fVar13 = this.f28958i;
            if (fVar13 != null) {
                ((WebView) fVar13.f1382f).loadUrl(str);
            } else {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
        }
    }

    public final void E() {
        View viewFindViewById;
        Eb.f fVar = this.f28958i;
        if (fVar == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((UTitleBar) fVar.f1380d).setVisibility(0);
        Eb.f fVar2 = this.f28958i;
        if (fVar2 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar2.f1382f).setVisibility(8);
        if (this.f28962o != null) {
            Eb.f fVar3 = this.f28958i;
            if (fVar3 == null) {
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
            ((UTitleBar) fVar3.f1380d).setVisibility(0);
            View view = this.f28962o;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        Eb.f fVar4 = this.f28958i;
        if (fVar4 == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        View viewInflate = ((ViewStub) fVar4.f1381e).inflate();
        this.f28962o = viewInflate;
        if (viewInflate == null || (viewFindViewById = viewInflate.findViewById(R.id.tvReset)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new j0(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    public final void F() {
        Object objM708constructorimpl;
        MMKV mmkv = this.f28352b;
        String strJ = AbstractC1141j.i(mmkv.i(ak.f23976a), "-info", com.ugreen.common.h.f27662b.q()).j(com.ugreen.common.g.f27661z, "");
        Type type = new p0().getType();
        kotlin.jvm.internal.h.f(type, "getType(...)");
        try {
            objM708constructorimpl = Result.m708constructorimpl((ArrayList) new Gson().fromJson(strJ, type));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        if (Result.m714isFailureimpl(objM708constructorimpl)) {
            objM708constructorimpl = null;
        }
        ArrayList arrayList = (ArrayList) objM708constructorimpl;
        Iterable<DeviceBean> iterableT0 = arrayList != null ? kotlin.collections.s.t0(arrayList) : new ArrayList();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.u.h0(iterableT0));
        for (DeviceBean deviceBean : iterableT0) {
            String productModel = deviceBean.getProductModel();
            if (productModel == null) {
                productModel = deviceBean.getSerialNo();
                if (productModel == null) {
                    productModel = "";
                }
            } else {
                if (kotlin.text.q.N0(productModel)) {
                    productModel = null;
                }
                if (productModel == null) {
                    productModel = deviceBean.getSerialNo();
                    if (productModel == null) {
                        productModel = "";
                    }
                }
            }
            Pair pair = new Pair("productModel", productModel);
            String name = deviceBean.getName();
            if (name == null) {
                name = "";
            }
            Pair pair2 = new Pair("productName", name);
            String serialNo = deviceBean.getSerialNo();
            if (serialNo == null) {
                serialNo = "";
            }
            arrayList2.add(kotlin.collections.E.O(pair, pair2, new Pair("deviceUniqueCode", serialNo)));
        }
        String strJ2 = mmkv.j("languageCode", "zh-Hans");
        String json = new Gson().toJson(kotlin.collections.E.O(new Pair(TmpConstant.DEVICES, arrayList2), new Pair("token", mmkv.j("token", "")), new Pair("countryCode", mmkv.j("countryId", "")), new Pair(az.f24034N, kotlin.text.x.n0(strJ2, "zh", false) ? "zh-Hans" : kotlin.text.x.n0(strJ2, "pt", false) ? "pt-BR" : strJ2), new Pair("homePage", "/feedback"), new Pair("x-ugreen-app-name", "Ugreen Audio"), new Pair("x-ugreen-app-serialNo", "com.ugreen.iot.home")));
        Eb.f fVar = this.f28958i;
        if (fVar == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        ((WebView) fVar.f1382f).evaluateJavascript(androidx.compose.foundation.text.o.C("window.updateAuthConfig(", json, ")"), new com.ugreen.common.webbridge.a(1));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00dd  */
    @Override // androidx.fragment.app.M, androidx.activity.o, android.app.Activity
    public final void onActivityResult(int i3, int i10, Intent intent) {
        Uri[] uriArr;
        super.onActivityResult(i3, i10, intent);
        switch (i3) {
            case 1001:
                if (this.k != null) {
                    if (i10 != -1 || intent == null) {
                        uriArr = null;
                    } else {
                        if (intent.getClipData() != null) {
                            ClipData clipData = intent.getClipData();
                            kotlin.jvm.internal.h.d(clipData);
                            int itemCount = clipData.getItemCount();
                            uriArr = new Uri[itemCount];
                            for (int i11 = 0; i11 < itemCount; i11++) {
                                ClipData clipData2 = intent.getClipData();
                                kotlin.jvm.internal.h.d(clipData2);
                                Uri uri = clipData2.getItemAt(i11).getUri();
                                kotlin.jvm.internal.h.f(uri, "getUri(...)");
                                uriArr[i11] = uri;
                            }
                        } else if (intent.getData() != null) {
                            Uri data = intent.getData();
                            kotlin.jvm.internal.h.d(data);
                            uriArr = new Uri[]{data};
                        } else {
                            uriArr = null;
                        }
                    }
                    ValueCallback valueCallback = this.k;
                    if (valueCallback != null) {
                        valueCallback.onReceiveValue(uriArr);
                    }
                    this.k = null;
                    break;
                }
                break;
            case 1002:
                Uri data2 = (i10 != -1 || intent == null) ? null : intent.getData();
                if (data2 != null) {
                    kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(this), kotlinx.coroutines.L.f35055b, null, new UserWebViewActivity$processFeedbackImageUri$1(this, data2, null), 2);
                } else {
                    C(kotlin.collections.E.O(new Pair("action", "selectFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, 41001), new Pair("message", "user cancelled gallery")));
                }
                break;
            case 1003:
                File file = this.f28961n;
                this.f28961n = null;
                if (i10 == -1 && file != null && file.exists()) {
                    kotlinx.coroutines.D.A(androidx.p011lifecycle.A.h(this), kotlinx.coroutines.L.f35055b, null, new UserWebViewActivity$processFeedbackCameraFile$1(this, file, null), 2);
                } else {
                    if (file != null) {
                        file.delete();
                    }
                    C(kotlin.collections.E.O(new Pair("action", "selectFeedbackImages"), new Pair(TmpConstant.PAYLOAD_CODE, 41001), new Pair("message", "user cancelled camera")));
                }
                break;
        }
    }

    @Override // com.ugreen.iot.base.f, androidx.fragment.app.M, androidx.activity.o, p055e0.h, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String strValueOf;
        String str;
        setTheme(R.style.Theme_MyApplication);
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setSoftInputMode(16);
        int i3 = 0;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_user_webview, (ViewGroup) null, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        int i10 = R.id.titleBar;
        UTitleBar uTitleBar = (UTitleBar) p095h3.d.t(R.id.titleBar, viewInflate);
        if (uTitleBar != null) {
            i10 = R.id.vsError;
            ViewStub viewStub = (ViewStub) p095h3.d.t(R.id.vsError, viewInflate);
            if (viewStub != null) {
                i10 = R.id.webView;
                WebView webView = (WebView) p095h3.d.t(R.id.webView, viewInflate);
                if (webView != null) {
                    this.f28958i = new Eb.f(linearLayout, linearLayout, uTitleBar, viewStub, webView, 5);
                    setContentView(linearLayout);
                    Eb.f fVar = this.f28958i;
                    if (fVar == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    LinearLayout linearLayout2 = (LinearLayout) fVar.f1379b;
                    kotlin.jvm.internal.h.f(linearLayout2, "getRoot(...)");
                    final int paddingLeft = linearLayout2.getPaddingLeft();
                    final int paddingTop = linearLayout2.getPaddingTop();
                    final int paddingRight = linearLayout2.getPaddingRight();
                    final int paddingBottom = linearLayout2.getPaddingBottom();
                    androidx.core.view.B b10 = new androidx.core.view.B() { // from class: com.ugreen.iot.ui.user.k0
                        @Override // androidx.core.view.B
                        public final L0 onApplyWindowInsets(View view, L0 l3) {
                            int i11 = UserWebViewActivity.w;
                            kotlin.jvm.internal.h.g(view, "view");
                            I0 i12 = l3.f12715a;
                            p093h0.c cVarG = i12.g(519);
                            kotlin.jvm.internal.h.f(cVarG, "getInsets(...)");
                            p093h0.c cVarG2 = i12.g(8);
                            kotlin.jvm.internal.h.f(cVarG2, "getInsets(...)");
                            int i13 = 0;
                            int i14 = i12.q(8) ? cVarG2.f30717d : 0;
                            UserWebViewActivity userWebViewActivity = this.f29017a;
                            if (!userWebViewActivity.A() || !userWebViewActivity.f28967t) {
                                i13 = paddingTop + cVarG.f30716b;
                            }
                            view.setPadding(paddingLeft, i13, paddingRight, paddingBottom + i14);
                            return l3;
                        }
                    };
                    WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
                    androidx.core.view.W.m(linearLayout2, b10);
                    androidx.core.view.U.c(linearLayout2);
                    this.f28965r = getIntent().getIntExtra("type", 0);
                    String stringExtra = getIntent().getStringExtra("countryId");
                    String stringExtra2 = getIntent().getStringExtra("title");
                    String stringExtra3 = getIntent().getStringExtra("webUrl");
                    this.f28969v = getIntent().getBooleanExtra("forceMerge", false);
                    Eb.f fVar2 = this.f28958i;
                    if (fVar2 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((UTitleBar) fVar2.f1380d).setTitle(stringExtra2);
                    Eb.f fVar3 = this.f28958i;
                    if (fVar3 == null) {
                        kotlin.jvm.internal.h.n("binding");
                        throw null;
                    }
                    ((UTitleBar) fVar3.f1380d).setOnBackClickListener(new j0(this, i3));
                    int i11 = this.f28965r;
                    if (i11 == 1) {
                        MMKV mmkv = com.ugreen.common.b.f27550a;
                        String strValueOf2 = String.valueOf(stringExtra);
                        Locale locale = F0.a.f1569b;
                        if (locale == null) {
                            locale = Locale.getDefault();
                            kotlin.jvm.internal.h.f(locale, "getDefault(...)");
                        }
                        String country = locale.getCountry();
                        kotlin.jvm.internal.h.f(country, "getCountry(...)");
                        boolean zZ0 = kotlin.text.q.z0(country, "CN", false);
                        strValueOf = String.valueOf(com.ugreen.common.b.f27550a.j(com.ugreen.common.g.f27647h, ""));
                        if (kotlin.text.q.N0(strValueOf)) {
                            strValueOf = "https://cms-eu.ugreeniot.com/prod/ugreenaudio/doc/ugreen-app-protocol-v3.3.0/user-agreement.html";
                            if (zZ0 && kotlin.text.q.z0(strValueOf2, "CN", false)) {
                                str = "https://cms.ugreeniot.com/prod/ugreenaudio/doc/ugreen-app-protocol-v3.3.0/user-agreement.html";
                                stringExtra3 = str;
                            }
                        }
                        stringExtra3 = strValueOf;
                    } else if (i11 == 2) {
                        MMKV mmkv2 = com.ugreen.common.b.f27550a;
                        String strValueOf3 = String.valueOf(stringExtra);
                        Locale locale2 = F0.a.f1569b;
                        if (locale2 == null) {
                            locale2 = Locale.getDefault();
                            kotlin.jvm.internal.h.f(locale2, "getDefault(...)");
                        }
                        String country2 = locale2.getCountry();
                        kotlin.jvm.internal.h.f(country2, "getCountry(...)");
                        boolean zZ1 = kotlin.text.q.z0(country2, "CN", false);
                        strValueOf = String.valueOf(com.ugreen.common.b.f27550a.j(com.ugreen.common.g.c, ""));
                        if (kotlin.text.q.N0(strValueOf)) {
                            strValueOf = "https://cms-eu.ugreeniot.com/prod/ugreenaudio/doc/ugreen-app-protocol-v3.3.0/privacy-policy.html";
                            if (zZ1 && kotlin.text.q.z0(strValueOf3, "CN", false)) {
                                str = "https://cms.ugreeniot.com/prod/ugreenaudio/doc/ugreen-app-protocol-v3.3.0/privacy-policy.html";
                                stringExtra3 = str;
                            }
                        }
                        stringExtra3 = strValueOf;
                    } else if (i11 == 3) {
                        MMKV mmkv3 = com.ugreen.common.b.f27550a;
                        String strValueOf4 = String.valueOf(stringExtra);
                        Locale locale3 = F0.a.f1569b;
                        if (locale3 == null) {
                            locale3 = Locale.getDefault();
                            kotlin.jvm.internal.h.f(locale3, "getDefault(...)");
                        }
                        String country3 = locale3.getCountry();
                        kotlin.jvm.internal.h.f(country3, "getCountry(...)");
                        boolean zZ2 = kotlin.text.q.z0(country3, "CN", false);
                        strValueOf = String.valueOf(com.ugreen.common.b.f27550a.j(com.ugreen.common.g.f27650m, ""));
                        if (kotlin.text.q.N0(strValueOf)) {
                            strValueOf = "https://cms-eu.ugreeniot.com/prod/ugreenaudio/doc/ugreen-app-protocol-v3.3.0/collection-list.html";
                            if (zZ2 && kotlin.text.q.z0(strValueOf4, "CN", false)) {
                                str = "https://cms.ugreeniot.com/prod/ugreenaudio/doc/ugreen-app-protocol-v3.3.0/collection-list.html";
                                stringExtra3 = str;
                            }
                        }
                        stringExtra3 = strValueOf;
                    } else if (i11 != 4) {
                        w2.c cVar = com.ugreen.common.h.f27662b;
                        MMKV mmkv4 = this.f28352b;
                        if (i11 == 11) {
                            MMKV mmkvI = AbstractC1141j.i(mmkv4.i(ak.f23976a), "-info", cVar.q());
                            Eb.f fVar4 = this.f28958i;
                            if (fVar4 == null) {
                                kotlin.jvm.internal.h.n("binding");
                                throw null;
                            }
                            UTitleBar uTitleBar2 = (UTitleBar) fVar4.f1380d;
                            Resources resources = getResources();
                            ThreadLocal threadLocal = p081g0.k.f30444a;
                            uTitleBar2.setBackgroundColor(resources.getColor(R.color.white, null));
                            Eb.f fVar5 = this.f28958i;
                            if (fVar5 == null) {
                                kotlin.jvm.internal.h.n("binding");
                                throw null;
                            }
                            ((UTitleBar) fVar5.f1380d).setVisibility(8);
                            Eb.f fVar6 = this.f28958i;
                            if (fVar6 == null) {
                                kotlin.jvm.internal.h.n("binding");
                                throw null;
                            }
                            ((LinearLayout) fVar6.c).setBackgroundColor(getResources().getColor(R.color.white, null));
                            List list = com.ugreen.common.g.f27641a;
                            stringExtra3 = mmkvI.i("feedback_link");
                        } else if (i11 == 12) {
                            MMKV mmkvI2 = AbstractC1141j.i(mmkv4.i(ak.f23976a), "-info", cVar.q());
                            Eb.f fVar7 = this.f28958i;
                            if (fVar7 == null) {
                                kotlin.jvm.internal.h.n("binding");
                                throw null;
                            }
                            UTitleBar uTitleBar3 = (UTitleBar) fVar7.f1380d;
                            Resources resources2 = getResources();
                            ThreadLocal threadLocal2 = p081g0.k.f30444a;
                            uTitleBar3.setBackgroundColor(resources2.getColor(R.color.white, null));
                            Eb.f fVar8 = this.f28958i;
                            if (fVar8 == null) {
                                kotlin.jvm.internal.h.n("binding");
                                throw null;
                            }
                            ((UTitleBar) fVar8.f1380d).setVisibility(8);
                            Eb.f fVar9 = this.f28958i;
                            if (fVar9 == null) {
                                kotlin.jvm.internal.h.n("binding");
                                throw null;
                            }
                            ((LinearLayout) fVar9.c).setBackgroundColor(getResources().getColor(R.color.white, null));
                            stringExtra3 = mmkvI2.i(com.ugreen.common.g.f27638R);
                        }
                    } else {
                        MMKV mmkv5 = com.ugreen.common.b.f27550a;
                        String strValueOf5 = String.valueOf(stringExtra);
                        Locale locale4 = F0.a.f1569b;
                        if (locale4 == null) {
                            locale4 = Locale.getDefault();
                            kotlin.jvm.internal.h.f(locale4, "getDefault(...)");
                        }
                        String country4 = locale4.getCountry();
                        kotlin.jvm.internal.h.f(country4, "getCountry(...)");
                        boolean zZ3 = kotlin.text.q.z0(country4, "CN", false);
                        strValueOf = String.valueOf(com.ugreen.common.b.f27550a.j(com.ugreen.common.g.f27655r, ""));
                        if (kotlin.text.q.N0(strValueOf)) {
                            strValueOf = "https://cms-eu.ugreeniot.com/prod/ugreenaudio/doc/ugreen-app-protocol-v3.3.0/personal-info-share-list.html";
                            if (zZ3 && kotlin.text.q.z0(strValueOf5, "CN", false)) {
                                str = "https://cms.ugreeniot.com/prod/ugreenaudio/doc/ugreen-app-protocol-v3.3.0/personal-info-share-list.html";
                                stringExtra3 = str;
                            }
                        }
                        stringExtra3 = strValueOf;
                    }
                    this.f28963p = stringExtra3;
                    getOnBackPressedDispatcher().a(this, new androidx.activity.G(this, 7));
                    if (com.ugreen.common.utils.g.h(this)) {
                        D();
                        return;
                    } else {
                        E();
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    @Override // com.ugreen.iot.base.f, p107i.AbstractActivityC1757j, androidx.fragment.app.M, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ValueCallback valueCallback = this.k;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
        this.k = null;
        LinkedHashMap linkedHashMap = this.f28959l;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            new File((String) it.next()).delete();
        }
        linkedHashMap.clear();
        File file = this.f28961n;
        if (file != null) {
            file.delete();
        }
        this.f28961n = null;
        Eb.f fVar = this.f28958i;
        if (fVar != null) {
            ((WebView) fVar.f1382f).destroy();
        } else {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
    }

    @Override // p107i.AbstractActivityC1757j, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        if (i3 != 4) {
            return super.onKeyDown(i3, keyEvent);
        }
        Eb.f fVar = this.f28958i;
        if (fVar == null) {
            kotlin.jvm.internal.h.n("binding");
            throw null;
        }
        if (!((WebView) fVar.f1382f).canGoBack()) {
            z();
            return true;
        }
        Eb.f fVar2 = this.f28958i;
        if (fVar2 != null) {
            ((WebView) fVar2.f1382f).goBack();
            return true;
        }
        kotlin.jvm.internal.h.n("binding");
        throw null;
    }

    public final void y() {
        Lazy lazy = com.ugreen.common.session.c.f27675e;
        p000a.a.M().e();
        MMKV mmkv = this.f28352b;
        mmkv.m("userId", "");
        mmkv.m("token", "");
        mmkv.m("refreshToken", "");
        mmkv.m("account", "");
        mmkv.m("nickName", "");
        mmkv.m("realName", "");
        mmkv.m("pic", "");
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.i("UserWebViewActivity", "UserWebViewActivity isLoginApp userId is null, token is null");
    }

    public final void z() {
        if (!A() || !this.f28969v || !this.f28967t) {
            finish();
        } else {
            y();
            p();
        }
    }
}
