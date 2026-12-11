package com.ReactNativeBlobUtil;

import android.app.DownloadManager;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.util.Locale;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f14536a;

    public s(t tVar) {
        this.f14536a = tVar;
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException iOException) {
        t tVar = this.f14536a;
        t.a(tVar.f14542b);
        if (tVar.f14553p == null) {
            tVar.f14553p = Arguments.createMap();
        }
        if (iOException.getClass().equals(SocketTimeoutException.class)) {
            tVar.f14553p.putBoolean("timeout", true);
            tVar.e("The request timed out.", null, null);
        } else {
            tVar.e(iOException.getLocalizedMessage(), null, null);
        }
        tVar.f();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0272 A[Catch: IOException -> 0x027a, TryCatch #0 {IOException -> 0x027a, blocks: (B:77:0x01b2, B:79:0x01ba, B:80:0x01d6, B:82:0x01dd, B:83:0x01e1, B:84:0x01f7, B:86:0x0207, B:88:0x020f, B:92:0x0216, B:95:0x021f, B:97:0x022f, B:99:0x024b, B:101:0x0251, B:102:0x0262, B:103:0x0272, B:104:0x0279), top: B:109:0x01b2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01f7 A[Catch: IOException -> 0x027a, TryCatch #0 {IOException -> 0x027a, blocks: (B:77:0x01b2, B:79:0x01ba, B:80:0x01d6, B:82:0x01dd, B:83:0x01e1, B:84:0x01f7, B:86:0x0207, B:88:0x020f, B:92:0x0216, B:95:0x021f, B:97:0x022f, B:99:0x024b, B:101:0x0251, B:102:0x0262, B:103:0x0272, B:104:0x0279), top: B:109:0x01b2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0216 A[Catch: IOException -> 0x027a, TRY_LEAVE, TryCatch #0 {IOException -> 0x027a, blocks: (B:77:0x01b2, B:79:0x01ba, B:80:0x01d6, B:82:0x01dd, B:83:0x01e1, B:84:0x01f7, B:86:0x0207, B:88:0x020f, B:92:0x0216, B:95:0x021f, B:97:0x022f, B:99:0x024b, B:101:0x0251, B:102:0x0262, B:103:0x0272, B:104:0x0279), top: B:109:0x01b2, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x021f A[Catch: IOException -> 0x027a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x027a, blocks: (B:77:0x01b2, B:79:0x01ba, B:80:0x01d6, B:82:0x01dd, B:83:0x01e1, B:84:0x01f7, B:86:0x0207, B:88:0x020f, B:92:0x0216, B:95:0x021f, B:97:0x022f, B:99:0x024b, B:101:0x0251, B:102:0x0262, B:103:0x0272, B:104:0x0279), top: B:109:0x01b2, inners: #4 }] */
    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        boolean z10;
        byte[] bArrBytes;
        t tVar = this.f14536a;
        d dVar = tVar.f14541a;
        ReadableMap readableMap = dVar.f14495e;
        boolean z11 = false;
        if (readableMap != null) {
            ((DownloadManager) n.f14523b.getSystemService("download")).addCompletedDownload(readableMap.hasKey("title") ? dVar.f14495e.getString("title") : "", readableMap.hasKey("description") ? readableMap.getString("description") : "", readableMap.hasKey("mediaScannable") ? readableMap.getBoolean("mediaScannable") : false, readableMap.hasKey("mime") ? readableMap.getString("mime") : HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE, tVar.f14545f, 0L, readableMap.hasKey("notification") ? readableMap.getBoolean("notification") : false);
        }
        String strC = t.c(response.headers(), "Content-Type");
        boolean zEqualsIgnoreCase = strC.equalsIgnoreCase("text/");
        boolean zEqualsIgnoreCase2 = strC.equalsIgnoreCase(HttpHeaders.Values.APPLICATION_JSON);
        ReadableArray readableArray = dVar.f14502n;
        if (readableArray == null) {
            z10 = false;
            break;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= readableArray.size()) {
                z10 = false;
                break;
            }
            Locale locale = Locale.ROOT;
            if (strC.toLowerCase(locale).contains(readableArray.getString(i3).toLowerCase(locale))) {
                z10 = true;
                break;
            }
            i3++;
        }
        boolean z12 = (zEqualsIgnoreCase2 && zEqualsIgnoreCase) || z10;
        WritableMap writableMapD = tVar.d(response, z12);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) n.f14523b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilState", writableMapD.copy());
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) n.f14523b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilState", tVar.d(response, z12));
        int iOrdinal = tVar.f14551n.ordinal();
        String strString = null;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                try {
                    tVar.e(null, "utf8", new String(response.body().bytes(), "UTF-8"), writableMapD.copy());
                } catch (IOException unused) {
                    tVar.e("ReactNativeBlobUtil failed to encode response data to UTF8 string.", writableMapD.copy());
                }
            } else {
                ResponseBody responseBodyBody = response.body();
                try {
                    responseBodyBody.bytes();
                } catch (Exception unused2) {
                }
                try {
                    p251u1.d dVar2 = (p251u1.d) responseBodyBody;
                    if (dVar2 == null || dVar2.c == dVar2.getContentLength() || (dVar2.getContentLength() == -1 && dVar2.f37780f)) {
                        String strReplace = tVar.f14545f.replace("?append=true", "");
                        tVar.f14545f = strReplace;
                        tVar.e(null, "path", strReplace, writableMapD.copy());
                    } else {
                        tVar.e("Download interrupted.", writableMapD.copy());
                    }
                } catch (ClassCastException unused3) {
                    if (responseBodyBody == null) {
                        tVar.e("Unexpected FileStorage response with no file.", writableMapD.copy());
                        return;
                    }
                    try {
                        boolean z13 = responseBodyBody.getSource().getBufferField().size() > 0;
                        z11 = responseBodyBody.getContentLength() > 0;
                        if (z13 && z11) {
                            strString = responseBodyBody.string();
                        }
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                    tVar.e(D0.c.k("Unexpected FileStorage response file: ", strString), writableMapD.copy());
                    return;
                }
            }
        } else if (z12) {
            try {
                if (dVar.f14499i.booleanValue()) {
                    String strE = g.e(tVar.f14542b);
                    InputStream inputStreamByteStream = response.body().byteStream();
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(strE));
                    byte[] bArr = new byte[10240];
                    while (true) {
                        int i10 = inputStreamByteStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i10);
                        }
                    }
                    inputStreamByteStream.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    tVar.e(null, "path", strE, writableMapD.copy());
                } else {
                    bArrBytes = response.body().bytes();
                    if (dVar.f14493b.booleanValue() && (dVar.f14492a.booleanValue() || dVar.c != null)) {
                        z11 = true;
                    }
                    if (!z11) {
                        throw new IllegalStateException("Write file with transform was specified but the shared file transformer is not set");
                    }
                    if (tVar.f14552o == ReactNativeBlobUtilReq$ResponseFormat.BASE64) {
                        tVar.e(null, HttpHeaders.Values.BASE64, Base64.encodeToString(bArrBytes, 2), writableMapD.copy());
                        return;
                    }
                    try {
                        Charset charsetForName = Charset.forName("UTF-8");
                        charsetForName.newDecoder().decode(ByteBuffer.wrap(bArrBytes));
                        tVar.e(null, "utf8", new String(bArrBytes, charsetForName));
                    } catch (CharacterCodingException unused4) {
                        if (tVar.f14552o == ReactNativeBlobUtilReq$ResponseFormat.UTF8) {
                            tVar.e(null, "utf8", new String(bArrBytes), writableMapD.copy());
                        } else {
                            tVar.e(null, HttpHeaders.Values.BASE64, Base64.encodeToString(bArrBytes, 2), writableMapD.copy());
                        }
                    }
                }
            } catch (IOException unused5) {
                tVar.e("ReactNativeBlobUtil failed to encode response data to BASE64 string.", writableMapD.copy());
            }
        } else {
            bArrBytes = response.body().bytes();
            if (dVar.f14493b.booleanValue()) {
                z11 = true;
            }
            if (!z11) {
                throw new IllegalStateException("Write file with transform was specified but the shared file transformer is not set");
            }
            if (tVar.f14552o == ReactNativeBlobUtilReq$ResponseFormat.BASE64) {
                tVar.e(null, HttpHeaders.Values.BASE64, Base64.encodeToString(bArrBytes, 2), writableMapD.copy());
                return;
            } else {
                Charset charsetForName2 = Charset.forName("UTF-8");
                charsetForName2.newDecoder().decode(ByteBuffer.wrap(bArrBytes));
                tVar.e(null, "utf8", new String(bArrBytes, charsetForName2));
            }
        }
        response.body().close();
        tVar.f();
    }
}
