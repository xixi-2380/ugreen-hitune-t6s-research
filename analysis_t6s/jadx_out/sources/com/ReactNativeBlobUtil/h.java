package com.ReactNativeBlobUtil;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.uimanager.ViewProps;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ReactApplicationContext f14506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f14507b;
    public final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f14510f;

    public h(ReactApplicationContext reactApplicationContext, String str, String str2, int i3, int i10, String str3) {
        this.f14506a = reactApplicationContext;
        this.f14507b = str;
        this.c = str2;
        this.f14508d = i3;
        this.f14509e = i10;
        this.f14510f = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = new u(this.f14506a);
        String str = this.c;
        String str2 = this.f14510f;
        ReactApplicationContext reactApplicationContext = n.f14523b;
        String str3 = this.f14507b;
        String strB = v.b(str3);
        if (strB != null) {
            str3 = strB;
        }
        try {
            int i3 = str.equalsIgnoreCase(HttpHeaders.Values.BASE64) ? 4095 : 4096;
            int i10 = this.f14508d;
            if (i10 > 0) {
                i3 = i10;
            }
            InputStream inputStreamOpenInputStream = (strB == null || !str3.startsWith("bundle-assets://")) ? strB == null ? n.f14523b.getContentResolver().openInputStream(Uri.parse(str3)) : new FileInputStream(new File(str3)) : n.f14523b.getAssets().open(str3.replace("bundle-assets://", ""));
            boolean zEqualsIgnoreCase = str.equalsIgnoreCase("utf8");
            int i11 = this.f14509e;
            int i12 = -1;
            int i13 = 0;
            if (zEqualsIgnoreCase) {
                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpenInputStream, Charset.forName("UTF-8"));
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader, i3);
                char[] cArr = new char[i3];
                while (true) {
                    int i14 = bufferedReader.read(cArr, i13, i3);
                    if (i14 == i12) {
                        break;
                    }
                    uVar.b(str2, "data", new String(cArr, i13, i14));
                    if (i11 > 0) {
                        SystemClock.sleep(i11);
                    }
                    i12 = -1;
                    i13 = 0;
                }
                bufferedReader.close();
                inputStreamReader.close();
            } else {
                if (!str.equalsIgnoreCase("ascii")) {
                    if (str.equalsIgnoreCase(HttpHeaders.Values.BASE64)) {
                        byte[] bArr = new byte[i3];
                        while (true) {
                            int i15 = inputStreamOpenInputStream.read(bArr);
                            if (i15 == -1) {
                                break;
                            }
                            if (i15 < i3) {
                                byte[] bArr2 = new byte[i15];
                                System.arraycopy(bArr, 0, bArr2, 0, i15);
                                uVar.b(str2, "data", Base64.encodeToString(bArr2, 2));
                            } else {
                                uVar.b(str2, "data", Base64.encodeToString(bArr, 2));
                            }
                            if (i11 > 0) {
                                SystemClock.sleep(i11);
                            }
                        }
                    } else {
                        uVar.c(str2, "EINVAL", "Unrecognized encoding `" + str + "`, should be one of `base64`, `utf8`, `ascii`");
                    }
                    inputStreamOpenInputStream.close();
                }
                byte[] bArr3 = new byte[i3];
                while (true) {
                    int i16 = inputStreamOpenInputStream.read(bArr3);
                    if (i16 == -1) {
                        break;
                    }
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    for (int i17 = 0; i17 < i16; i17++) {
                        writableArrayCreateArray.pushInt(bArr3[i17]);
                    }
                    uVar.a(str2, writableArrayCreateArray);
                    if (i11 > 0) {
                        SystemClock.sleep(i11);
                    }
                }
            }
            uVar.b(str2, ViewProps.END, "");
            inputStreamOpenInputStream.close();
        } catch (FileNotFoundException unused) {
            uVar.c(str2, "ENOENT", androidx.compose.foundation.text.o.C("No such file '", str3, "'"));
        } catch (Exception e10) {
            uVar.c(str2, "EUNSPECIFIED", androidx.compose.foundation.text.o.C("Failed to convert data to ", str, " encoded string. This might be because this encoding cannot be used for this data."));
            e10.printStackTrace();
        }
    }
}
