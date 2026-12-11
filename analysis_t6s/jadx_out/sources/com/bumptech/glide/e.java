package com.bumptech.glide;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.B;
import androidx.core.view.L0;
import androidx.core.view.W;
import com.aliyun.alink.linkkit.api.LinkKitErrorCode;
import com.facebook.drawee.drawable.s;
import com.facebook.drawee.drawable.t;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.material.internal.m;
import com.mixpanel.android.util.RemoteService$ServiceUnavailableException;
import com.ugreen.iot.ui.dialog.C1575a;
import com.ugreen.uikit.dialog.S;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.testflow.activity.TestType;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.internal.h;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1965f;
import kotlin.reflect.jvm.internal.impl.load.kotlin.u;
import kotlin.text.q;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;
import p051dc.p;
import p129jc.C1905b;
import p281x9.x;
import p281x9.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f19271b;
    public static Context c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19272a;

    public static boolean A(long[] jArr) {
        for (int i3 = 0; i3 < 9; i3++) {
            if (jArr[i3] != 0) {
                return false;
            }
        }
        return true;
    }

    public static final int B(int i3, int i10) {
        if (i10 == 255) {
            return i3;
        }
        if (i10 == 0) {
            return i3 & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
        }
        return (i3 & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND) | ((((i3 >>> 24) * (i10 + (i10 >> 7))) >> 8) << 24);
    }

    public static C1575a C(String str, String content, String str2, String str3, boolean z10, boolean z11) {
        kotlin.jvm.internal.h.g(content, "content");
        C1575a c1575a = new C1575a();
        S.y(c1575a, 0, str, 0, z11, str2, 0, z11 ? str3 : null, 0, z11, Boolean.FALSE, 300, 0, 127653);
        Bundle arguments = c1575a.getArguments();
        Bundle bundleD = c.d(new Pair("content", content), new Pair("dismiss_on_positive", Boolean.valueOf(z10)));
        bundleD.putAll(arguments);
        c1575a.setArguments(bundleD);
        return c1575a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void D(p093h0.e[] eVarArr, Path path) {
        int i3;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        p093h0.e[] eVarArr2 = eVarArr;
        float[] fArr = new float[6];
        int length = eVarArr2.length;
        int i10 = 0;
        int i11 = 0;
        char c10 = 'm';
        while (i11 < length) {
            p093h0.e eVar = eVarArr2[i11];
            char c11 = eVar.f30719a;
            float[] fArr2 = eVar.f30720b;
            float f20 = fArr[i10];
            float f21 = fArr[1];
            float f22 = fArr[2];
            float f23 = fArr[3];
            float f24 = fArr[4];
            int i12 = i10;
            float f25 = fArr[5];
            switch (c11) {
                case 'A':
                case 'a':
                    i3 = 7;
                    break;
                case 'C':
                case 'c':
                    i3 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i3 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i3 = 4;
                    break;
                case 'Z':
                case LinkKitErrorCode.ERROR_PARAMS_SECURE_MODE_ITLS_WITH_PS_NULL /* 122 */:
                    path.close();
                    path.moveTo(f24, f25);
                    f20 = f24;
                    f22 = f20;
                    f21 = f25;
                    f23 = f21;
                default:
                    i3 = 2;
                    break;
            }
            float f26 = f24;
            float f27 = f25;
            float f28 = f20;
            float f29 = f21;
            int i13 = i12;
            while (i13 < fArr2.length) {
                if (c11 == 'A') {
                    fArr2 = fArr2;
                    i13 = i13;
                    eVar = eVar;
                    float f30 = f29;
                    i11 = i11;
                    int i14 = i13 + 5;
                    int i15 = i13 + 6;
                    p093h0.e.a(path, f28, f30, fArr2[i14], fArr2[i15], fArr2[i13], fArr2[i13 + 1], fArr2[i13 + 2], fArr2[i13 + 3] != CropImageView.DEFAULT_ASPECT_RATIO ? 1 : i12, fArr2[i13 + 4] != CropImageView.DEFAULT_ASPECT_RATIO ? 1 : i12);
                    f22 = fArr2[i14];
                    f10 = fArr2[i15];
                    f23 = f10;
                    f11 = f22;
                } else if (c11 == 'C') {
                    fArr2 = fArr2;
                    i13 = i13;
                    i11 = i11;
                    eVar = eVar;
                    int i16 = i13 + 2;
                    int i17 = i13 + 3;
                    int i18 = i13 + 4;
                    int i19 = i13 + 5;
                    path.cubicTo(fArr2[i13], fArr2[i13 + 1], fArr2[i16], fArr2[i17], fArr2[i18], fArr2[i19]);
                    float f31 = fArr2[i18];
                    float f32 = fArr2[i19];
                    f22 = fArr2[i16];
                    f23 = fArr2[i17];
                    f10 = f32;
                    f11 = f31;
                } else if (c11 == 'H') {
                    fArr2 = fArr2;
                    i13 = i13;
                    eVar = eVar;
                    f10 = f29;
                    i11 = i11;
                    path.lineTo(fArr2[i13], f10);
                    f11 = fArr2[i13];
                } else if (c11 == 'Q') {
                    fArr2 = fArr2;
                    i13 = i13;
                    i11 = i11;
                    eVar = eVar;
                    int i20 = i13 + 1;
                    int i21 = i13 + 2;
                    int i22 = i13 + 3;
                    path.quadTo(fArr2[i13], fArr2[i20], fArr2[i21], fArr2[i22]);
                    float f33 = fArr2[i13];
                    float f34 = fArr2[i20];
                    float f35 = fArr2[i21];
                    float f36 = fArr2[i22];
                    f22 = f33;
                    f23 = f34;
                    f11 = f35;
                    f10 = f36;
                } else if (c11 == 'V') {
                    fArr2 = fArr2;
                    i13 = i13;
                    i11 = i11;
                    eVar = eVar;
                    f11 = f28;
                    path.lineTo(f11, fArr2[i13]);
                    f10 = fArr2[i13];
                } else if (c11 != 'a') {
                    if (c11 == 'c') {
                        fArr2 = fArr2;
                        i13 = i13;
                        int i23 = i13 + 2;
                        int i24 = i13 + 3;
                        int i25 = i13 + 4;
                        int i26 = i13 + 5;
                        path.rCubicTo(fArr2[i13], fArr2[i13 + 1], fArr2[i23], fArr2[i24], fArr2[i25], fArr2[i26]);
                        float f37 = fArr2[i23] + f28;
                        float f38 = fArr2[i24] + f29;
                        f28 += fArr2[i25];
                        f29 += fArr2[i26];
                        f22 = f37;
                        f23 = f38;
                    } else if (c11 != 'h') {
                        if (c11 != 'q') {
                            if (c11 != 'v') {
                                if (c11 == 'L') {
                                    fArr2 = fArr2;
                                    i13 = i13;
                                    int i27 = i13 + 1;
                                    path.lineTo(fArr2[i13], fArr2[i27]);
                                    f11 = fArr2[i13];
                                    f10 = fArr2[i27];
                                } else if (c11 == 'M') {
                                    fArr2 = fArr2;
                                    i13 = i13;
                                    f11 = fArr2[i13];
                                    f10 = fArr2[i13 + 1];
                                    if (i13 > 0) {
                                        path.lineTo(f11, f10);
                                    } else {
                                        path.moveTo(f11, f10);
                                        f26 = f11;
                                        f27 = f10;
                                    }
                                } else if (c11 == 'S') {
                                    fArr2 = fArr2;
                                    i13 = i13;
                                    if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                        f28 = (f28 * 2.0f) - f22;
                                        f29 = (f29 * 2.0f) - f23;
                                    }
                                    float f39 = f28;
                                    float f40 = f29;
                                    int i28 = i13 + 1;
                                    int i29 = i13 + 2;
                                    int i30 = i13 + 3;
                                    path.cubicTo(f39, f40, fArr2[i13], fArr2[i28], fArr2[i29], fArr2[i30]);
                                    f22 = fArr2[i13];
                                    f23 = fArr2[i28];
                                    f11 = fArr2[i29];
                                    f10 = fArr2[i30];
                                } else if (c11 == 'T') {
                                    fArr2 = fArr2;
                                    i13 = i13;
                                    if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                        f28 = (f28 * 2.0f) - f22;
                                        f29 = (f29 * 2.0f) - f23;
                                    }
                                    int i31 = i13 + 1;
                                    path.quadTo(f28, f29, fArr2[i13], fArr2[i31]);
                                    f11 = fArr2[i13];
                                    f10 = fArr2[i31];
                                    eVar = eVar;
                                    f22 = f28;
                                    f23 = f29;
                                } else if (c11 == 'l') {
                                    fArr2 = fArr2;
                                    i13 = i13;
                                    int i32 = i13 + 1;
                                    path.rLineTo(fArr2[i13], fArr2[i32]);
                                    f28 += fArr2[i13];
                                    f15 = fArr2[i32];
                                } else if (c11 == 'm') {
                                    fArr2 = fArr2;
                                    i13 = i13;
                                    float f41 = fArr2[i13];
                                    f28 += f41;
                                    float f42 = fArr2[i13 + 1];
                                    f29 += f42;
                                    if (i13 > 0) {
                                        path.rLineTo(f41, f42);
                                    } else {
                                        path.rMoveTo(f41, f42);
                                        eVar = eVar;
                                        f11 = f28;
                                        f26 = f11;
                                        f10 = f29;
                                        f27 = f10;
                                    }
                                } else if (c11 != 's') {
                                    if (c11 != 't') {
                                        f11 = f28;
                                    } else {
                                        if (c10 == 'q' || c10 == 't' || c10 == 'Q' || c10 == 'T') {
                                            f18 = f28 - f22;
                                            f19 = f29 - f23;
                                        } else {
                                            f19 = CropImageView.DEFAULT_ASPECT_RATIO;
                                            f18 = CropImageView.DEFAULT_ASPECT_RATIO;
                                        }
                                        int i33 = i13 + 1;
                                        path.rQuadTo(f18, f19, fArr2[i13], fArr2[i33]);
                                        float f43 = f18 + f28;
                                        float f44 = f19 + f29;
                                        float f45 = f28 + fArr2[i13];
                                        f29 += fArr2[i33];
                                        f23 = f44;
                                        f11 = f45;
                                        f22 = f43;
                                    }
                                    f10 = f29;
                                } else {
                                    if (c10 == 'c' || c10 == 's' || c10 == 'C' || c10 == 'S') {
                                        f16 = f29 - f23;
                                        f17 = f28 - f22;
                                    } else {
                                        f17 = CropImageView.DEFAULT_ASPECT_RATIO;
                                        f16 = CropImageView.DEFAULT_ASPECT_RATIO;
                                    }
                                    int i34 = i13;
                                    int i35 = i34 + 1;
                                    int i36 = i34 + 2;
                                    int i37 = i34 + 3;
                                    fArr2 = fArr2;
                                    i13 = i34;
                                    path.rCubicTo(f17, f16, fArr2[i34], fArr2[i35], fArr2[i36], fArr2[i37]);
                                    f12 = fArr2[i13] + f28;
                                    f13 = fArr2[i35] + f29;
                                    f28 += fArr2[i36];
                                    f14 = fArr2[i37];
                                }
                                eVar = eVar;
                            } else {
                                fArr2 = fArr2;
                                i13 = i13;
                                path.rLineTo(CropImageView.DEFAULT_ASPECT_RATIO, fArr2[i13]);
                                f15 = fArr2[i13];
                            }
                            f29 += f15;
                        } else {
                            fArr2 = fArr2;
                            i13 = i13;
                            int i38 = i13 + 1;
                            int i39 = i13 + 2;
                            int i40 = i13 + 3;
                            path.rQuadTo(fArr2[i13], fArr2[i38], fArr2[i39], fArr2[i40]);
                            f12 = fArr2[i13] + f28;
                            f13 = fArr2[i38] + f29;
                            f28 += fArr2[i39];
                            f14 = fArr2[i40];
                        }
                        f29 += f14;
                        f22 = f12;
                        f23 = f13;
                    } else {
                        fArr2 = fArr2;
                        i13 = i13;
                        path.rLineTo(fArr2[i13], CropImageView.DEFAULT_ASPECT_RATIO);
                        f28 += fArr2[i13];
                    }
                    eVar = eVar;
                    f11 = f28;
                    f10 = f29;
                } else {
                    fArr2 = fArr2;
                    i13 = i13;
                    int i41 = i13 + 5;
                    float f46 = fArr2[i41] + f28;
                    int i42 = i13 + 6;
                    float f47 = fArr2[i42] + f29;
                    eVar = eVar;
                    float f48 = f28;
                    float f49 = f29;
                    i11 = i11;
                    p093h0.e.a(path, f48, f49, f46, f47, fArr2[i13], fArr2[i13 + 1], fArr2[i13 + 2], fArr2[i13 + 3] != CropImageView.DEFAULT_ASPECT_RATIO ? 1 : i12, fArr2[i13 + 4] != CropImageView.DEFAULT_ASPECT_RATIO ? 1 : i12);
                    f11 = f48 + fArr2[i41];
                    f10 = f49 + fArr2[i42];
                    f22 = f11;
                    f23 = f10;
                }
                i13 += i3;
                path = path;
                eVar = eVar;
                c11 = c11;
                i11 = i11;
                f28 = f11;
                f29 = f10;
                c10 = c11;
                fArr2 = fArr2;
            }
            fArr[i12] = f28;
            fArr[1] = f29;
            fArr[2] = f22;
            fArr[3] = f23;
            fArr[4] = f26;
            fArr[5] = f27;
            c10 = eVar.f30719a;
            i11++;
            eVarArr2 = eVarArr;
            i10 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0062 A[Catch: all -> 0x0034, IOException -> 0x0039, EOFException -> 0x0040, LOOP:1: B:22:0x005c->B:24:0x0062, LOOP_END, TryCatch #17 {EOFException -> 0x0040, IOException -> 0x0039, all -> 0x0034, blocks: (B:8:0x0029, B:10:0x002d, B:21:0x0045, B:22:0x005c, B:24:0x0062, B:25:0x007a, B:29:0x00ae), top: B:110:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9 A[Catch: all -> 0x010f, TryCatch #9 {all -> 0x010f, blocks: (B:54:0x00f1, B:56:0x00f9, B:58:0x0101, B:59:0x010e, B:62:0x0112), top: B:95:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0143  */
    /* JADX WARN: Code duplicated, block: B:93:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.io.BufferedOutputStream, java.io.OutputStream] */
    public static byte[] E(String str, HashMap map, SSLSocketFactory sSLSocketFactory) throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        ?? outputStream;
        ?? bufferedOutputStream;
        ?? r8;
        InputStream inputStream2;
        Object obj;
        ?? r10;
        ?? r11;
        Uri.Builder builder;
        com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.Message", "Attempting request to " + str);
        HttpURLConnection httpURLConnection2 = null;
         = 0;
         = 0;
        ?? r3 = 0;
        int i3 = 0;
        byte[] bArrR = null;
        boolean z10 = false;
        while (i3 < 3 && !z10) {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                if (sSLSocketFactory != null) {
                    try {
                        if (httpURLConnection instanceof HttpsURLConnection) {
                            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLSocketFactory);
                        }
                        httpURLConnection.setConnectTimeout(2000);
                        httpURLConnection.setReadTimeout(30000);
                        builder = new Uri.Builder();
                        for (Map.Entry entry : map.entrySet()) {
                            builder.appendQueryParameter((String) entry.getKey(), entry.getValue().toString());
                        }
                        String encodedQuery = builder.build().getEncodedQuery();
                        httpURLConnection.setFixedLengthStreamingMode(encodedQuery.getBytes().length);
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setRequestMethod("POST");
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            bufferedOutputStream = new BufferedOutputStream(outputStream);
                            try {
                                bufferedOutputStream.write(encodedQuery.getBytes("UTF-8"));
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                outputStream.close();
                                inputStream = httpURLConnection.getInputStream();
                                try {
                                    bArrR = R(inputStream);
                                    inputStream.close();
                                    httpURLConnection.disconnect();
                                    z10 = true;
                                } catch (EOFException unused) {
                                    inputStream2 = null;
                                    bufferedOutputStream = inputStream2;
                                    outputStream = inputStream2;
                                    try {
                                        com.th3rdwave.safeareacontext.g.t("MixpanelAPI.Message", "Failure to connect, likely caused by a known issue with Android lib. Retrying.");
                                        i3++;
                                        if (bufferedOutputStream != 0) {
                                            try {
                                                bufferedOutputStream.close();
                                            } catch (IOException unused2) {
                                            }
                                        }
                                        if (outputStream != 0) {
                                            try {
                                                outputStream.close();
                                            } catch (IOException unused3) {
                                            }
                                        }
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException unused4) {
                                            }
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        r3 = bufferedOutputStream;
                                        r8 = outputStream;
                                        if (r3 != 0) {
                                            try {
                                                r3.close();
                                            } catch (IOException unused5) {
                                            }
                                        }
                                        if (r8 != 0) {
                                            try {
                                                r8.close();
                                            } catch (IOException unused6) {
                                            }
                                        }
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException unused7) {
                                            }
                                        }
                                        if (httpURLConnection == null) {
                                            throw th;
                                        }
                                        httpURLConnection.disconnect();
                                        throw th;
                                    }
                                } catch (IOException e10) {
                                    e = e10;
                                    obj = null;
                                    r10 = obj;
                                    r11 = obj;
                                    httpURLConnection2 = httpURLConnection;
                                    outputStream = r11;
                                    bufferedOutputStream = r10;
                                    if (httpURLConnection2 != null) {
                                        try {
                                            if (httpURLConnection2.getResponseCode() >= 500) {
                                                throw new RemoteService$ServiceUnavailableException("Service Unavailable", httpURLConnection2.getHeaderField("Retry-After"));
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            httpURLConnection = httpURLConnection2;
                                            r3 = bufferedOutputStream;
                                            r8 = outputStream;
                                            if (r3 != 0) {
                                                r3.close();
                                            }
                                            if (r8 != 0) {
                                                r8.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (httpURLConnection == null) {
                                                throw th;
                                            }
                                            httpURLConnection.disconnect();
                                            throw th;
                                        }
                                    }
                                    throw e;
                                } catch (Throwable th3) {
                                    th = th3;
                                    r8 = 0;
                                }
                            } catch (EOFException unused8) {
                                inputStream = null;
                                outputStream = outputStream;
                                bufferedOutputStream = bufferedOutputStream;
                                com.th3rdwave.safeareacontext.g.t("MixpanelAPI.Message", "Failure to connect, likely caused by a known issue with Android lib. Retrying.");
                                i3++;
                                if (bufferedOutputStream != 0) {
                                    bufferedOutputStream.close();
                                }
                                if (outputStream != 0) {
                                    outputStream.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                            } catch (IOException e11) {
                                e = e11;
                                inputStream = null;
                                r11 = outputStream;
                                r10 = bufferedOutputStream;
                                httpURLConnection2 = httpURLConnection;
                                outputStream = r11;
                                bufferedOutputStream = r10;
                                if (httpURLConnection2 != null) {
                                    if (httpURLConnection2.getResponseCode() >= 500) {
                                        throw new RemoteService$ServiceUnavailableException("Service Unavailable", httpURLConnection2.getHeaderField("Retry-After"));
                                    }
                                }
                                throw e;
                            } catch (Throwable th4) {
                                th = th4;
                                inputStream = null;
                                r3 = bufferedOutputStream;
                                r8 = outputStream;
                            }
                        } catch (EOFException unused9) {
                            inputStream = null;
                            bufferedOutputStream = 0;
                            outputStream = outputStream;
                        } catch (IOException e12) {
                            e = e12;
                            inputStream = null;
                            r10 = 0;
                            r11 = outputStream;
                        } catch (Throwable th5) {
                            th = th5;
                            inputStream = null;
                            r8 = outputStream;
                        }
                    } catch (EOFException unused10) {
                        inputStream = null;
                        inputStream2 = inputStream;
                        bufferedOutputStream = inputStream2;
                        outputStream = inputStream2;
                        com.th3rdwave.safeareacontext.g.t("MixpanelAPI.Message", "Failure to connect, likely caused by a known issue with Android lib. Retrying.");
                        i3++;
                        if (bufferedOutputStream != 0) {
                            bufferedOutputStream.close();
                        }
                        if (outputStream != 0) {
                            outputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (IOException e13) {
                        e = e13;
                        inputStream = null;
                        obj = null;
                        r10 = obj;
                        r11 = obj;
                        httpURLConnection2 = httpURLConnection;
                        outputStream = r11;
                        bufferedOutputStream = r10;
                        if (httpURLConnection2 != null) {
                            if (httpURLConnection2.getResponseCode() >= 500 && httpURLConnection2.getResponseCode() <= 599) {
                                throw new RemoteService$ServiceUnavailableException("Service Unavailable", httpURLConnection2.getHeaderField("Retry-After"));
                            }
                        }
                        throw e;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = null;
                        r8 = inputStream;
                    }
                } else {
                    httpURLConnection.setConnectTimeout(2000);
                    httpURLConnection.setReadTimeout(30000);
                    builder = new Uri.Builder();
                    while (r7.hasNext()) {
                        builder.appendQueryParameter((String) entry.getKey(), entry.getValue().toString());
                    }
                    String encodedQuery2 = builder.build().getEncodedQuery();
                    httpURLConnection.setFixedLengthStreamingMode(encodedQuery2.getBytes().length);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    outputStream = httpURLConnection.getOutputStream();
                    bufferedOutputStream = new BufferedOutputStream(outputStream);
                    bufferedOutputStream.write(encodedQuery2.getBytes("UTF-8"));
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                    outputStream.close();
                    inputStream = httpURLConnection.getInputStream();
                    bArrR = R(inputStream);
                    inputStream.close();
                    httpURLConnection.disconnect();
                    z10 = true;
                }
            } catch (EOFException unused11) {
                httpURLConnection = null;
                inputStream = null;
            } catch (IOException e14) {
                e = e14;
                inputStream = null;
                outputStream = 0;
                bufferedOutputStream = 0;
            } catch (Throwable th7) {
                th = th7;
                httpURLConnection = null;
                inputStream = null;
            }
            if (r3 != 0) {
                r3.close();
            }
            if (r8 != 0) {
                r8.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            if (httpURLConnection == null) {
                throw th;
            }
            httpURLConnection.disconnect();
            throw th;
        }
        if (i3 >= 3) {
            com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.Message", "Could not connect to Mixpanel service after three retries.");
        }
        return bArrR;
    }

    public static int G(int i3, int i10) {
        int i11 = i3 + i10;
        if ((i3 ^ i11) >= 0 || (i3 ^ i10) < 0) {
            return i11;
        }
        throw new ArithmeticException(d1.k(i3, i10, "The calculation caused an overflow: ", " + "));
    }

    public static long H(long j, long j2) {
        long j3 = j + j2;
        if ((j ^ j3) >= 0 || (j ^ j2) < 0) {
            return j3;
        }
        StringBuilder sbV = o.v(j, "The calculation caused an overflow: ", " + ");
        sbV.append(j2);
        throw new ArithmeticException(sbV.toString());
    }

    public static int I(int i3, int i10) {
        long j = ((long) i3) * ((long) i10);
        if (j < -2147483648L || j > 2147483647L) {
            throw new ArithmeticException(d1.k(i3, i10, "Multiplication overflows an int: ", " * "));
        }
        return (int) j;
    }

    public static long J(int i3, long j) {
        if (i3 == -1) {
            if (j != Long.MIN_VALUE) {
                return -j;
            }
            throw new ArithmeticException("Multiplication overflows a long: " + j + " * " + i3);
        }
        if (i3 == 0) {
            return 0L;
        }
        if (i3 == 1) {
            return j;
        }
        long j2 = i3;
        long j3 = j * j2;
        if (j3 / j2 == j) {
            return j3;
        }
        throw new ArithmeticException("Multiplication overflows a long: " + j + " * " + i3);
    }

    public static long K(long j, long j2) {
        if (j2 == 1) {
            return j;
        }
        if (j == 1) {
            return j2;
        }
        if (j == 0 || j2 == 0) {
            return 0L;
        }
        long j3 = j * j2;
        if (j3 / j2 == j && ((j != Long.MIN_VALUE || j2 != -1) && (j2 != Long.MIN_VALUE || j != -1))) {
            return j3;
        }
        StringBuilder sbV = o.v(j, "Multiplication overflows a long: ", " * ");
        sbV.append(j2);
        throw new ArithmeticException(sbV.toString());
    }

    public static int L(int i3) {
        if (i3 != Integer.MIN_VALUE) {
            return -i3;
        }
        throw new ArithmeticException("Integer.MIN_VALUE cannot be negated");
    }

    public static long M(long j, long j2) {
        long j3 = j - j2;
        if ((j ^ j3) >= 0 || (j ^ j2) >= 0) {
            return j3;
        }
        StringBuilder sbV = o.v(j, "The calculation caused an overflow: ", " - ");
        sbV.append(j2);
        throw new ArithmeticException(sbV.toString());
    }

    public static int N(long j) {
        if (-2147483648L > j || j > 2147483647L) {
            throw new ArithmeticException(o.i(j, "Value cannot fit in an int: "));
        }
        return (int) j;
    }

    public static final void O(ProgressBar progressBar, float f10) {
        ObjectAnimator.ofInt(progressBar, ReactProgressBarViewManager.PROP_PROGRESS, p078fc.b.X(f10 * 100)).setDuration(150L).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void P(Drawable drawable, Drawable.Callback callback, t tVar) {
        if (drawable == 0) {
            return;
        }
        drawable.setCallback(callback);
        s sVar = drawable instanceof s ? (s) drawable : null;
        if (sVar != null) {
            sVar.setTransformCallback(tVar);
        }
    }

    public static final void Q(Drawable drawable, com.facebook.drawee.drawable.d dVar) {
        if (drawable == null || dVar == null) {
            return;
        }
        int i3 = dVar.f19940a;
        if (i3 != -1) {
            drawable.setAlpha(i3);
        }
        if (dVar.f19941b) {
            drawable.setColorFilter(dVar.c);
        }
        int i10 = dVar.f19942d;
        if (i10 != -1) {
            drawable.setDither(i10 != 0);
        }
        int i11 = dVar.f19943e;
        if (i11 != -1) {
            drawable.setFilterBitmap(i11 != 0);
        }
    }

    public static byte[] R(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i3 = inputStream.read(bArr, 0, 8192);
            if (i3 == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }

    public static void S(org.joda.time.b bVar, int i3, int i10, int i11) {
        if (i3 < i10 || i3 > i11) {
            throw new IllegalFieldValueException(bVar.getType(), Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11));
        }
    }

    public static void T(DateTimeFieldType dateTimeFieldType, int i3, int i10, int i11) {
        if (i3 < i10 || i3 > i11) {
            throw new IllegalFieldValueException(dateTimeFieldType, Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11));
        }
    }

    public static void U(File file, p229s2.a aVar) {
        aVar.m(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    U(file2, aVar);
                } else {
                    aVar.i(file2);
                }
            }
        }
        aVar.d(file);
    }

    public static final LinkedHashMap V(Map map, TestType testType) {
        kotlin.jvm.internal.h.g(testType, "testType");
        return E.Q(map, E.N(new Pair("test_type", testType.name())));
    }

    public static final void b(View view, final p pVar) {
        final p093h0.c cVarB = p093h0.c.b(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        int i3 = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        int i10 = marginLayoutParams2 != null ? marginLayoutParams2.topMargin : 0;
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
        int i11 = marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0;
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
        final p093h0.c cVarB2 = p093h0.c.b(i3, i10, i11, marginLayoutParams4 != null ? marginLayoutParams4.bottomMargin : 0);
        B b10 = new B() { // from class: io.mimi.sdk.ux.widget.d
            @Override // androidx.core.view.B
            public final L0 onApplyWindowInsets(View insetView, L0 l3) {
                p windowInsetsListener = pVar;
                h.g(windowInsetsListener, "$windowInsetsListener");
                h.g(insetView, "insetView");
                windowInsetsListener.invoke(insetView, l3, cVarB, cVarB2);
                return l3;
            }
        };
        WeakHashMap weakHashMap = AbstractC0872f0.f12745a;
        W.m(view, b10);
        view.addOnAttachStateChangeListener(new m(1));
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        }
    }

    public static void e(boolean z10, String str) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void f(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void g(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static U2.a h(U2.a aVar, InterfaceC1965f interfaceC1965f, kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j jVar, int i3) {
        if ((i3 & 2) != 0) {
            jVar = null;
        }
        kotlin.jvm.internal.h.g(aVar, "<this>");
        return new U2.a((p266vc.a) aVar.f5075b, jVar != null ? new Y6.a(aVar, interfaceC1965f, jVar, 0) : (p266vc.e) aVar.c, kotlin.d.c(LazyThreadSafetyMode.NONE, new C1905b(16, aVar, interfaceC1965f)));
    }

    public static List i(y type) {
        kotlin.jvm.internal.h.g(type, "type");
        if (type.equals(x.c)) {
            return kotlin.collections.t.b0("1", "COMMON");
        }
        if (type.equals(x.f38458d)) {
            return kotlin.collections.t.b0("2", "TTS");
        }
        if (type.equals(x.f38457b)) {
            return kotlin.collections.t.b0("3", "ASR");
        }
        if (type.equals(x.f38459e)) {
            return kotlin.collections.t.b0("4", "TRANS");
        }
        if (type.equals(x.f38460f)) {
            return kotlin.collections.t.b0("0", "UNKNOWN");
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void j(int i3, long[] jArr, long[] jArr2) {
        jArr2[i3] = jArr[0];
        jArr2[i3 + 1] = jArr[1];
        jArr2[i3 + 2] = jArr[2];
        jArr2[i3 + 3] = jArr[3];
        jArr2[i3 + 4] = jArr[4];
        jArr2[i3 + 5] = jArr[5];
        jArr2[i3 + 6] = jArr[6];
        jArr2[i3 + 7] = jArr[7];
        jArr2[i3 + 8] = jArr[8];
    }

    public static float[] k(float[] fArr, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i3, length);
        float[] fArr2 = new float[i3];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    public static final void l(Drawable drawable, Drawable drawable2) {
        if (drawable2 == null || drawable == null || drawable == drawable2) {
            return;
        }
        drawable.setBounds(drawable2.getBounds());
        drawable.setChangingConfigurations(drawable2.getChangingConfigurations());
        drawable.setLevel(drawable2.getLevel());
        drawable.setVisible(drawable2.isVisible(), false);
        drawable.setState(drawable2.getState());
    }

    public static final U2.a m(U2.a aVar, p177nc.g additionalAnnotations) {
        kotlin.jvm.internal.h.g(aVar, "<this>");
        kotlin.jvm.internal.h.g(additionalAnnotations, "additionalAnnotations");
        return additionalAnnotations.isEmpty() ? aVar : new U2.a((p266vc.a) aVar.f5075b, (p266vc.e) aVar.c, kotlin.d.c(LazyThreadSafetyMode.NONE, new C1905b(17, aVar, additionalAnnotations)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d7 A[SYNTHETIC] */
    public static p093h0.e[] n(String str) {
        int i3;
        String strTrim;
        float[] fArrK;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        int i11 = 0;
        int i12 = 1;
        while (i12 < str.length()) {
            while (i12 < str.length()) {
                char cCharAt = str.charAt(i12);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i11, i12).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i10) != 'z' || strTrim.charAt(i10) == 'Z') {
                                fArrK = new float[i10];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i13 = i10;
                                    int i14 = 1;
                                    while (i14 < length) {
                                        int i15 = i10;
                                        int i16 = i15;
                                        int i17 = i16;
                                        int i18 = i17;
                                        for (int i19 = i14; i19 < strTrim.length(); i19++) {
                                            char cCharAt2 = strTrim.charAt(i19);
                                            if (cCharAt2 == ' ') {
                                                i15 = 0;
                                                i17 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i15 = 0;
                                                        i17 = 1;
                                                        break;
                                                    case '-':
                                                        if (i19 == i14 || i15 != 0) {
                                                            i15 = 0;
                                                        } else {
                                                            i15 = 0;
                                                            i17 = 1;
                                                            i18 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i16 == 0) {
                                                            i15 = 0;
                                                            i16 = 1;
                                                        } else {
                                                            i15 = 0;
                                                            i17 = 1;
                                                            i18 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i15 = 0;
                                                        break;
                                                }
                                            } else {
                                                i15 = 1;
                                            }
                                            if (i17 != 0) {
                                                if (i14 < i19) {
                                                    fArr[i13] = Float.parseFloat(strTrim.substring(i14, i19));
                                                    i13++;
                                                }
                                                if (i18 != 0) {
                                                    i14 = i19;
                                                } else {
                                                    i14 = i19 + 1;
                                                }
                                                i10 = 0;
                                            }
                                        }
                                        if (i14 < i19) {
                                            fArr[i13] = Float.parseFloat(strTrim.substring(i14, i19));
                                            i13++;
                                        }
                                        if (i18 != 0) {
                                            i14 = i19;
                                        } else {
                                            i14 = i19 + 1;
                                        }
                                        i10 = 0;
                                    }
                                    fArrK = k(fArr, i13);
                                    i10 = 0;
                                } catch (NumberFormatException e10) {
                                    throw new RuntimeException(o.C("error in parsing \"", strTrim, "\""), e10);
                                }
                            }
                            arrayList.add(new p093h0.e(strTrim.charAt(i10), fArrK));
                        }
                        i11 = i12;
                        i12++;
                        i10 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i12++;
            }
            strTrim = str.substring(i11, i12).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i10) != 'z') {
                    fArrK = new float[i10];
                } else {
                    fArrK = new float[i10];
                }
                arrayList.add(new p093h0.e(strTrim.charAt(i10), fArrK));
            }
            i11 = i12;
            i12++;
            i10 = 0;
        }
        if (i12 - i11 != 1 || i11 >= str.length()) {
            i3 = 0;
        } else {
            i3 = 0;
            arrayList.add(new p093h0.e(str.charAt(i11), new float[0]));
        }
        return (p093h0.e[]) arrayList.toArray(new p093h0.e[i3]);
    }

    public static p093h0.e[] o(p093h0.e[] eVarArr) {
        p093h0.e[] eVarArr2 = new p093h0.e[eVarArr.length];
        for (int i3 = 0; i3 < eVarArr.length; i3++) {
            eVarArr2[i3] = new p093h0.e(eVarArr[i3]);
        }
        return eVarArr2;
    }

    public static boolean p(String current, String str) {
        kotlin.jvm.internal.h.g(current, "current");
        if (current.equals(str)) {
            return true;
        }
        if (current.length() != 0) {
            int i3 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i3 < current.length()) {
                char cCharAt = current.charAt(i3);
                int i12 = i11 + 1;
                if (i11 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i10++;
                    } else if (cCharAt != ')' || (i10 = i10 - 1) != 0 || i11 == current.length() - 1) {
                    }
                    i3++;
                    i11 = i12;
                }
            }
            if (i10 == 0) {
                String strSubstring = current.substring(1, current.length() - 1);
                kotlin.jvm.internal.h.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return kotlin.jvm.internal.h.b(q.l1(strSubstring).toString(), str);
            }
        }
        return false;
    }

    public static boolean q(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                q(file2);
            }
        }
        return file.delete();
    }

    public static final WritableMap r(com.th3rdwave.safeareacontext.a insets) {
        kotlin.jvm.internal.h.g(insets, "insets");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble(ViewProps.TOP, PixelUtil.toDIPFromPixel(insets.f26785a));
        writableMapCreateMap.putDouble(ViewProps.RIGHT, PixelUtil.toDIPFromPixel(insets.f26786b));
        writableMapCreateMap.putDouble(ViewProps.BOTTOM, PixelUtil.toDIPFromPixel(insets.c));
        writableMapCreateMap.putDouble(ViewProps.LEFT, PixelUtil.toDIPFromPixel(insets.f26787d));
        return writableMapCreateMap;
    }

    public static boolean s(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public static androidx.compose.foundation.text.modifiers.b t(androidx.compose.foundation.text.modifiers.b bVar, LayoutDirection layoutDirection, androidx.compose.ui.text.B b10, T.b bVar2, androidx.compose.ui.text.font.j jVar) {
        if (bVar != null && layoutDirection == bVar.f9276a && kotlin.jvm.internal.h.b(b10, bVar.f9277b) && bVar2.b() == bVar.c.b() && jVar == bVar.f9278d) {
            return bVar;
        }
        androidx.compose.foundation.text.modifiers.b bVar3 = androidx.compose.foundation.text.modifiers.b.f9275h;
        if (bVar3 != null && layoutDirection == bVar3.f9276a && kotlin.jvm.internal.h.b(b10, bVar3.f9277b) && bVar2.b() == bVar3.c.b() && jVar == bVar3.f9278d) {
            return bVar3;
        }
        androidx.compose.foundation.text.modifiers.b bVar4 = new androidx.compose.foundation.text.modifiers.b(layoutDirection, androidx.compose.ui.text.x.k(b10, layoutDirection), bVar2, jVar);
        androidx.compose.foundation.text.modifiers.b.f9275h = bVar4;
        return bVar4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        if (r1.equals("COMMON") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        if (r1.equals("TRANS") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (r1.equals("TTS") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r1.equals("ASR") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        if (r1.equals("4") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        return p281x9.x.f38459e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
    
        if (r1.equals("3") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005e, code lost:
    
        return p281x9.x.f38457b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
    
        if (r1.equals("2") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006a, code lost:
    
        return p281x9.x.f38458d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0071, code lost:
    
        if (r1.equals("1") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0076, code lost:
    
        return p281x9.x.c;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p281x9.y u(java.lang.String r1) {
        /*
            if (r1 == 0) goto L18
            java.lang.CharSequence r1 = kotlin.text.q.l1(r1)
            java.lang.String r1 = r1.toString()
            if (r1 == 0) goto L18
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r1 = r1.toUpperCase(r0)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.h.f(r1, r0)
            goto L19
        L18:
            r1 = 0
        L19:
            if (r1 == 0) goto L77
            int r0 = r1.hashCode()
            switch(r0) {
                case 49: goto L6b;
                case 50: goto L5f;
                case 51: goto L53;
                case 52: goto L47;
                case 65120: goto L3e;
                case 83411: goto L35;
                case 80083592: goto L2c;
                case 1993481707: goto L23;
                default: goto L22;
            }
        L22:
            goto L77
        L23:
            java.lang.String r0 = "COMMON"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L74
            goto L77
        L2c:
            java.lang.String r0 = "TRANS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L50
            goto L77
        L35:
            java.lang.String r0 = "TTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L68
            goto L77
        L3e:
            java.lang.String r0 = "ASR"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5c
            goto L77
        L47:
            java.lang.String r0 = "4"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L50
            goto L77
        L50:
            x9.x r1 = p281x9.x.f38459e
            return r1
        L53:
            java.lang.String r0 = "3"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5c
            goto L77
        L5c:
            x9.x r1 = p281x9.x.f38457b
            return r1
        L5f:
            java.lang.String r0 = "2"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L68
            goto L77
        L68:
            x9.x r1 = p281x9.x.f38458d
            return r1
        L6b:
            java.lang.String r0 = "1"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L74
            goto L77
        L74:
            x9.x r1 = p281x9.x.c
            return r1
        L77:
            x9.x r1 = p281x9.x.f38460f
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.e.u(java.lang.String):x9.y");
    }

    public static u v(e eVar) {
        if (eVar instanceof Fc.e) {
            Fc.e eVar2 = (Fc.e) eVar;
            String name = eVar2.f2076d;
            String desc = eVar2.f2077e;
            kotlin.jvm.internal.h.g(name, "name");
            kotlin.jvm.internal.h.g(desc, "desc");
            return new u(name.concat(desc));
        }
        if (!(eVar instanceof Fc.d)) {
            throw new NoWhenBranchMatchedException();
        }
        Fc.d dVar = (Fc.d) eVar;
        String name2 = dVar.f2074d;
        String desc2 = dVar.f2075e;
        kotlin.jvm.internal.h.g(name2, "name");
        kotlin.jvm.internal.h.g(desc2, "desc");
        return new u(o.g('#', name2, desc2));
    }

    public static String w(int i3, int i10) {
        String str;
        if (i3 == 64) {
            str = "[APPLICATION ";
        } else if (i3 != 128) {
            str = i3 != 192 ? "[UNIVERSAL " : "[PRIVATE ";
        } else {
            str = "[CONTEXT ";
        }
        return d1.m(i10, str, "]");
    }

    public static int x(int i3, int i10, int i11, int i12) {
        int i13 = i3 + i10;
        if (i11 >= i12) {
            throw new IllegalArgumentException("MIN > MAX");
        }
        int i14 = (i12 - i11) + 1;
        int i15 = i13 - i11;
        if (i15 >= 0) {
            return (i15 % i14) + i11;
        }
        int i16 = (-i15) % i14;
        return i16 == 0 ? i11 : (i14 - i16) + i11;
    }

    public static final boolean z(float f10) {
        return Float.compare(f10, Float.NaN) == 0;
    }

    public abstract void F();

    public abstract byte[] a();

    public abstract String c();

    public abstract int d();

    public String toString() {
        switch (this.f19272a) {
            case 2:
                return c();
            default:
                return super.toString();
        }
    }

    public boolean y() {
        return !(this instanceof L8.f) || ((L8.f) this).f3218d;
    }
}
