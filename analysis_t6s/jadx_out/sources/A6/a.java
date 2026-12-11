package A6;

import Ac.e;
import Id.C0229a;
import T4.c;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.util.SparseArray;
import android.view.autofill.AutofillValue;
import android.webkit.WebView;
import androidx.appcompat.widget.d1;
import com.baidu.location.LocationClientOption;
import com.facebook.imagepipeline.cache.g;
import com.google.android.exoplayer2.AbstractC1141j;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.PlatformConfigDecryptor$Argon2SecurityLevel;
import com.ugreen.common.l;
import com.ugreen.unisdk.ai.service.LanguagePackDownloadService;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.h;
import org.bouncycastle.util.d;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static String a(byte[] bArr) {
        if (Build.VERSION.SDK_INT >= 26) {
            return Base64.getEncoder().encodeToString(bArr);
        }
        g gVar = new g(g.c);
        if (bArr != null && bArr.length != 0) {
            p009ad.a aVar = new p009ad.a();
            gVar.g(bArr, bArr.length, aVar);
            gVar.g(bArr, -1, aVar);
            int i3 = aVar.c - aVar.f7380d;
            byte[] bArr2 = new byte[i3];
            if (aVar.f7379b != null) {
                int iMin = Math.min(i3, i3);
                System.arraycopy(aVar.f7379b, aVar.f7380d, bArr2, 0, iMin);
                int i10 = aVar.f7380d + iMin;
                aVar.f7380d = i10;
                if (i10 >= aVar.c) {
                    aVar.f7379b = null;
                }
            }
            bArr = bArr2;
        }
        String str = bArr != null ? new String(bArr, p040d.a.f29991a) : null;
        p169n2.a.a("encodeToString ==> " + str);
        return str;
    }

    public static byte[] b(String str) {
        p169n2.a.a("decode data ==> " + str);
        String strReplaceAll = str.replaceAll("[\\t\\n\\r]", "");
        p169n2.a.a("decode result ====> " + strReplaceAll);
        g gVar = new g(g.c);
        byte[] bytes = strReplaceAll == null ? null : strReplaceAll.getBytes(p040d.a.f29991a);
        if (bytes == null || bytes.length == 0) {
            return bytes;
        }
        p009ad.a aVar = new p009ad.a();
        gVar.a(bytes, bytes.length, aVar);
        gVar.a(bytes, -1, aVar);
        int i3 = aVar.c;
        byte[] bArr = new byte[i3];
        if (aVar.f7379b != null) {
            int iMin = Math.min(i3 - aVar.f7380d, i3);
            System.arraycopy(aVar.f7379b, aVar.f7380d, bArr, 0, iMin);
            int i10 = aVar.f7380d + iMin;
            aVar.f7380d = i10;
            if (i10 >= aVar.c) {
                aVar.f7379b = null;
            }
        }
        return bArr;
    }

    public static void c(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (Build.VERSION.SDK_INT < 34 || context.getApplicationInfo().targetSdkVersion < 34) {
            context.registerReceiver(broadcastReceiver, intentFilter);
        } else {
            context.registerReceiver(broadcastReceiver, intentFilter, 4);
        }
    }

    public static String d(String str, String str2, HashMap map) throws Throwable {
        int i3;
        String str3;
        String str4;
        byte[] bArrF;
        int i10;
        e eVar;
        e eVar2;
        long j;
        int i11;
        int i12;
        e eVar3;
        int[] iArr;
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null && !((String) entry.getValue()).trim().isEmpty()) {
                map2.put((String) entry.getKey(), (String) entry.getValue());
            }
        }
        TreeMap treeMap = new TreeMap(map2);
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry2 : treeMap.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append((String) entry2.getKey());
            sb2.append("=");
            sb2.append((String) entry2.getValue());
        }
        String string = sb2.toString();
        byte[] bArrDecode = Base64.getDecoder().decode(str);
        int i13 = 1;
        int i14 = ((bArrDecode[0] & 255) << 8) | (bArrDecode[1] & 255);
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = str2.getBytes(charset);
        boolean z10 = l.f27667a;
        String str5 = "算法编号: ";
        String str6 = "PlatformConfigDecryptor";
        Log.d("PlatformConfigDecryptor", "算法编号: " + i14);
        int i15 = 32;
        if (i14 != 1) {
            if (i14 == 2) {
                byte[] bytes2 = string.getBytes(charset);
                if (bytes2 == null) {
                    throw new IllegalArgumentException("Passphrase P must be provided.");
                }
                if (bytes == null) {
                    throw new IllegalArgumentException("Salt S must be provided.");
                }
                byte[] bArrF2 = Gd.a.f(1024, bytes2, bytes);
                try {
                    int length = bArrF2.length >>> 2;
                    iArr = new int[length];
                    int i16 = 0;
                    for (int i17 = 0; i17 < length; i17++) {
                        try {
                            iArr[i17] = d.p(i16, bArrF2);
                            i16 += 4;
                        } catch (Throwable th) {
                            th = th;
                            Arrays.fill(bArrF2, (byte) 0);
                            if (iArr != null) {
                                Arrays.fill(iArr, 0);
                            }
                            throw th;
                        }
                    }
                    int i18 = 0;
                    for (int i19 = 131072; 16384 - i18 > 2 && i19 > 1024; i19 >>>= 1) {
                        i18++;
                    }
                    for (int i20 = 0; i20 < length; i20 += 256) {
                        Gd.a.e(i20, i18, iArr);
                    }
                    int i21 = 0;
                    for (int i22 = 0; i22 < length; i22++) {
                        d.o(iArr[i22], i21, bArrF2);
                        i21 += 4;
                    }
                    bArrF = Gd.a.f(32, bytes2, bArrF2);
                    Arrays.fill(bArrF2, (byte) 0);
                    Arrays.fill(iArr, 0);
                } catch (Throwable th2) {
                    th = th2;
                    iArr = null;
                }
            } else {
                if (i14 != 3) {
                    throw new IllegalArgumentException(B.b(i14, "不支持的算法编号: "));
                }
                bArrF = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(new PBEKeySpec(string.toCharArray(), bytes, LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL, 256)).getEncoded();
            }
            str3 = "算法编号: ";
            str4 = "PlatformConfigDecryptor";
            i3 = 32;
        } else {
            C0229a c0229aBuildParameters = PlatformConfigDecryptor$Argon2SecurityLevel.LOW.buildParameters(bytes);
            int i23 = c0229aBuildParameters.f2790f;
            if (i23 < 1) {
                throw new IllegalStateException("lanes must be greater than 1");
            }
            if (i23 > 16777216) {
                throw new IllegalStateException("lanes must be less than 16777216");
            }
            int i24 = c0229aBuildParameters.f2789e;
            int i25 = i23 * 2;
            if (i24 < i25) {
                throw new IllegalStateException(d1.k(i25, i25, "memory is less than: ", " expected "));
            }
            if (c0229aBuildParameters.f2788d < 1) {
                throw new IllegalStateException("iterations is less than: 1");
            }
            int i26 = i23 * 8;
            if (i24 < i26) {
                i24 = i26;
            }
            int i27 = i23 * 4;
            int i28 = i24 / i27;
            int i29 = i28 * 4;
            e[] eVarArr = new e[i27 * i28];
            int i30 = 0;
            while (true) {
                i3 = i15;
                if (i30 >= eVarArr.length) {
                    break;
                }
                eVarArr[i30] = new e(6);
                i30++;
                i15 = i3;
            }
            byte[] bArr = new byte[32];
            byte[] bArrConvert = c0229aBuildParameters.f2793i.convert(string.toCharArray());
            byte[] bArr2 = new byte[1024];
            int i31 = 4;
            Dd.a aVar = new Dd.a(512);
            int[] iArr2 = {c0229aBuildParameters.f2790f, 32, c0229aBuildParameters.f2789e, c0229aBuildParameters.f2788d, c0229aBuildParameters.f2791g, c0229aBuildParameters.f2792h};
            int i32 = 0;
            for (int i33 = 0; i33 < 6; i33++) {
                d.o(iArr2[i33], i32, bArr2);
                i32 += 4;
            }
            aVar.update(bArr2, 0, 24);
            Gd.a.g(bArr2, aVar, bArrConvert);
            Gd.a.g(bArr2, aVar, d.b(c0229aBuildParameters.f2786a));
            Gd.a.g(bArr2, aVar, d.b(c0229aBuildParameters.f2787b));
            Gd.a.g(bArr2, aVar, d.b(c0229aBuildParameters.c));
            byte[] bArr3 = new byte[72];
            aVar.d(0, bArr3);
            byte[] bArr4 = new byte[72];
            System.arraycopy(bArr3, 0, bArr4, 0, 64);
            bArr4[64] = 1;
            for (int i34 = 0; i34 < c0229aBuildParameters.f2790f; i34++) {
                d.o(i34, 68, bArr3);
                d.o(i34, 68, bArr4);
                Gd.a.h(1024, bArr3, bArr2);
                eVarArr[i34 * i29].A(bArr2);
                Gd.a.h(1024, bArr4, bArr2);
                eVarArr[(i34 * i29) + 1].A(bArr2);
            }
            D1.e eVar4 = new D1.e(i13, false);
            eVar4.f801b = new e(6);
            eVar4.c = new e(6);
            eVar4.f802d = new e(6);
            eVar4.f803e = new e(6);
            int i35 = 0;
            while (i35 < c0229aBuildParameters.f2788d) {
                int i36 = 0;
                while (true) {
                    i10 = i31;
                    if (i36 < i10) {
                        int i37 = 0;
                        while (i37 < c0229aBuildParameters.f2790f) {
                            int i38 = c0229aBuildParameters.f2792h;
                            boolean z11 = i38 == 1 || (i38 == 2 && i35 == 0 && i36 < 2);
                            int i39 = (i35 == 0 && i36 == 0) ? 2 : 0;
                            int i40 = (i36 * i28) + (i37 * i29) + i39;
                            int i41 = i40 % i29 == 0 ? (i40 + i29) - 1 : i40 - 1;
                            if (z11) {
                                e eVar5 = (e) eVar4.f802d;
                                Arrays.fill((long[]) eVar5.f161b, 0L);
                                eVar2 = (e) eVar4.f803e;
                                long[] jArr = (long[]) eVar2.f161b;
                                long[] jArr2 = (long[]) eVar2.f161b;
                                Arrays.fill(jArr, 0L);
                                jArr2[0] = ((long) i35) & 4294967295L;
                                jArr2[1] = ((long) i37) & 4294967295L;
                                jArr2[2] = ((long) i36) & 4294967295L;
                                jArr2[3] = ((long) eVarArr.length) & 4294967295L;
                                jArr2[4] = ((long) c0229aBuildParameters.f2788d) & 4294967295L;
                                jArr2[5] = ((long) c0229aBuildParameters.f2792h) & 4294967295L;
                                if (i35 == 0 && i36 == 0) {
                                    jArr2[6] = jArr2[6] + 1;
                                    e eVar6 = (e) eVar4.c;
                                    eVar6.getClass();
                                    long[] jArr3 = (long[]) eVar6.f161b;
                                    System.arraycopy(jArr2, 0, jArr3, 0, 128);
                                    eVar4.e();
                                    eVar3 = eVar5;
                                    e.u(eVar3, eVar2, eVar6);
                                    System.arraycopy((long[]) eVar3.f161b, 0, jArr3, 0, 128);
                                    eVar4.e();
                                    e.u(eVar3, eVar3, eVar6);
                                } else {
                                    eVar3 = eVar5;
                                }
                                eVar = eVar3;
                            } else {
                                i35 = i35;
                                i36 = i36;
                                eVar = null;
                                eVar2 = null;
                            }
                            boolean z12 = (i35 == 0 || c0229aBuildParameters.f2791g == 16) ? false : true;
                            int i42 = i39;
                            while (i42 < i28) {
                                if (z11) {
                                    int i43 = i42 % 128;
                                    if (i43 == 0) {
                                        long[] jArr4 = (long[]) eVar2.f161b;
                                        jArr4[6] = jArr4[6] + 1;
                                        e eVar7 = (e) eVar4.c;
                                        eVar7.getClass();
                                        long[] jArr5 = (long[]) eVar7.f161b;
                                        System.arraycopy((long[]) eVar2.f161b, 0, jArr5, 0, 128);
                                        eVar4.e();
                                        e.u(eVar, eVar2, eVar7);
                                        System.arraycopy((long[]) eVar.f161b, 0, jArr5, 0, 128);
                                        eVar4.e();
                                        e.u(eVar, eVar, eVar7);
                                    }
                                    j = ((long[]) eVar.f161b)[i43];
                                } else {
                                    z12 = z12;
                                    i28 = i28;
                                    i42 = i42;
                                    j = ((long[]) eVarArr[i41].f161b)[0];
                                }
                                long j2 = j;
                                int i44 = (int) ((j >>> i3) % ((long) c0229aBuildParameters.f2790f));
                                if (i35 == 0 && i36 == 0) {
                                    i44 = i37;
                                }
                                boolean z13 = i44 == i37;
                                if (i35 == 0) {
                                    int i45 = i36 * i28;
                                    i12 = z13 ? (i45 + i42) - 1 : i45 + (i42 != 0 ? 0 : -1);
                                    i11 = 0;
                                } else {
                                    i11 = ((i36 + 1) * i28) % i29;
                                    i12 = z13 ? ((i29 - i28) + i42) - 1 : (i29 - i28) + (i42 != 0 ? 0 : -1);
                                }
                                long j3 = j2 & 4294967295L;
                                e eVar8 = eVarArr[i41];
                                e eVar9 = eVarArr[(i44 * i29) + (((int) (((long) i11) + (((long) (i12 - 1)) - ((((long) i12) * ((j3 * j3) >>> i3)) >>> i3)))) % i29)];
                                e eVar10 = eVarArr[i40];
                                if (z12) {
                                    e eVar11 = (e) eVar4.f801b;
                                    e.u(eVar11, eVar8, eVar9);
                                    long[] jArr6 = (long[]) eVar11.f161b;
                                    e eVar12 = (e) eVar4.c;
                                    eVar12.getClass();
                                    long[] jArr7 = (long[]) eVar12.f161b;
                                    System.arraycopy(jArr6, 0, jArr7, 0, 128);
                                    eVar4.e();
                                    long[] jArr8 = (long[]) eVar10.f161b;
                                    int i46 = 0;
                                    for (int i47 = 128; i46 < i47; i47 = 128) {
                                        jArr8[i46] = jArr8[i46] ^ (jArr6[i46] ^ jArr7[i46]);
                                        i46++;
                                    }
                                } else {
                                    e eVar13 = (e) eVar4.f801b;
                                    e.u(eVar13, eVar8, eVar9);
                                    e eVar14 = (e) eVar4.c;
                                    eVar14.getClass();
                                    System.arraycopy((long[]) eVar13.f161b, 0, (long[]) eVar14.f161b, 0, 128);
                                    eVar4.e();
                                    e.u(eVar10, eVar13, eVar14);
                                }
                                i42++;
                                i41 = i40;
                                i28 = i28;
                                i40++;
                                z12 = z12;
                            }
                            i37++;
                            str5 = str5;
                            str6 = str6;
                            bArr = bArr;
                            i36 = i36;
                            i35 = i35;
                        }
                        i31 = 4;
                        i36++;
                    }
                }
                i31 = i10;
                i35++;
            }
            str3 = str5;
            str4 = str6;
            byte[] bArr5 = bArr;
            e eVar15 = eVarArr[i29 - 1];
            for (int i48 = 1; i48 < c0229aBuildParameters.f2790f; i48++) {
                e eVar16 = eVarArr[(i29 - 1) + (i48 * i29)];
                long[] jArr9 = (long[]) eVar15.f161b;
                long[] jArr10 = (long[]) eVar16.f161b;
                for (int i49 = 0; i49 < 128; i49++) {
                    jArr9[i49] = jArr9[i49] ^ jArr10[i49];
                }
            }
            eVar15.getClass();
            int i50 = 0;
            for (long j9 : (long[]) eVar15.f161b) {
                d.t(i50, j9, bArr2);
                i50 += 8;
            }
            Gd.a.h(32, bArr2, bArr5);
            for (e eVar17 : eVarArr) {
                if (eVar17 != null) {
                    Arrays.fill((long[]) eVar17.f161b, 0L);
                }
            }
            bArrF = bArr5;
        }
        byte[] bArr6 = new byte[34];
        int i51 = 0;
        bArr6[0] = (byte) ((i14 >> 8) & 255);
        bArr6[1] = (byte) (i14 & 255);
        int i52 = i3;
        System.arraycopy(bArrF, 0, bArr6, 2, i52);
        boolean z14 = l.f27667a;
        String str7 = str4;
        Log.d(str7, "开始解码...");
        int i53 = ((bArr6[0] & 255) << 8) | (bArr6[1] & 255);
        byte[] bArr7 = new byte[i52];
        System.arraycopy(bArr6, 2, bArr7, 0, i52);
        Log.d(str7, str3 + i53);
        if (bArrDecode.length >= 2) {
            int i54 = ((bArrDecode[0] & 255) << 8) | (bArrDecode[1] & 255);
            Log.d(str7, "密文前2字节: ".concat(String.format("%04X", Integer.valueOf(i54))));
            if (i54 == i53) {
                Log.d(str7, "提取实际密文...");
                int length2 = bArrDecode.length - 2;
                byte[] bArr8 = new byte[length2];
                i51 = 0;
                System.arraycopy(bArrDecode, 2, bArr8, 0, length2);
                bArrDecode = bArr8;
            } else {
                i51 = 0;
            }
        }
        if (bArrDecode.length % 16 != 0) {
            throw new IllegalArgumentException("密文长度必须是16的倍数，当前: " + bArrDecode.length);
        }
        Log.d(str7, "开始AES解密...");
        byte[] bArr9 = new byte[16];
        System.arraycopy(bArr7, 16, bArr9, i51, 16);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr7, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArr9));
        String str8 = new String(cipher.doFinal(bArrDecode), StandardCharsets.UTF_8);
        Log.d(str7, "解密成功...");
        return str8;
    }

    public static void e(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        int i3 = configuration.colorMode & 3;
        int i10 = configuration2.colorMode & 3;
        if (i3 != i10) {
            configuration3.colorMode |= i10;
        }
        int i11 = configuration.colorMode & 12;
        int i12 = configuration2.colorMode & 12;
        if (i11 != i12) {
            configuration3.colorMode |= i12;
        }
    }

    public static PackageInfo f() {
        return WebView.getCurrentWebViewPackage();
    }

    public static final void g(E.a aVar, SparseArray sparseArray) {
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            int iKeyAt = sparseArray.keyAt(i3);
            AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
            E.e eVar = E.e.f1163a;
            if (eVar.d(autofillValue)) {
                E.g gVar = aVar.f1160b;
                eVar.i(autofillValue).toString();
                if (gVar.f1165a.get(Integer.valueOf(iKeyAt)) != null) {
                    throw new ClassCastException();
                }
            } else {
                if (eVar.b(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (eVar.c(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (eVar.e(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static Intent h(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i3) {
        return (i3 & 4) != 0 ? context.registerReceiver(broadcastReceiver, intentFilter, c.g(context), null) : context.registerReceiver(broadcastReceiver, intentFilter, null, null, i3 & 1);
    }

    public static Intent i(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return Build.VERSION.SDK_INT >= 26 ? context.registerReceiver(broadcastReceiver, intentFilter, 2) : context.registerReceiver(broadcastReceiver, intentFilter);
    }

    public static Intent j(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, int i3) {
        return context.registerReceiver(broadcastReceiver, intentFilter, null, null, i3);
    }

    public static void k(byte[] bArr) {
        for (int i3 = 0; i3 < bArr.length / 2; i3++) {
            byte b10 = bArr[i3];
            bArr[i3] = bArr[(bArr.length - i3) - 1];
            bArr[(bArr.length - i3) - 1] = b10;
        }
    }

    public static void l(Context context) {
        h.g(context, "context");
        if (LanguagePackDownloadService.f29875a) {
            boolean z10 = l.f27667a;
            Log.d("LangPackDLService", "Service already running, skip start");
            return;
        }
        try {
            Intent intent = new Intent(context, (Class<?>) LanguagePackDownloadService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        } catch (Exception e10) {
            boolean z11 = l.f27667a;
            AbstractC1141j.z("start service error: ", e10.getMessage(), "LangPackDLService");
        }
    }

    public static void m(Context context, Intent intent) {
        context.startForegroundService(intent);
    }

    public static void n(Context context) {
        h.g(context, "context");
        if (LanguagePackDownloadService.f29875a) {
            try {
                context.stopService(new Intent(context, (Class<?>) LanguagePackDownloadService.class));
            } catch (Exception e10) {
                boolean z10 = l.f27667a;
                AbstractC1141j.z("stop service error: ", e10.getMessage(), "LangPackDLService");
            }
        }
    }
}
