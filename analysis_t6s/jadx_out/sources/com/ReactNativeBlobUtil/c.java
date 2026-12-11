package com.ReactNativeBlobUtil;

import android.net.Uri;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends RequestBody {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ReadableArray f14486b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ReactNativeBlobUtilReq$RequestType f14488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MediaType f14489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public File f14490g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14485a = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Boolean f14491h = Boolean.FALSE;

    public c(String str) {
        this.c = str;
    }

    public static void d(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[10240];
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 <= 0) {
                inputStream.close();
                return;
            }
            fileOutputStream.write(bArr, 0, i3);
        }
    }

    public final File a() {
        InputStream inputStream;
        InputStream inputStreamOpenInputStream;
        int length;
        InputStream inputStreamOpenInputStream2;
        String str = "ReactNativeBlobUtil-" + this.c;
        File fileCreateTempFile = File.createTempFile("rnfb-form-tmp", "", n.f14523b.getCacheDir());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        ArrayList arrayList = new ArrayList();
        ReactApplicationContext reactApplicationContext = n.f14523b;
        long jAvailable = 0;
        int i3 = 0;
        while (i3 < this.f14486b.size()) {
            ReadableMap map = this.f14486b.getMap(i3);
            b bVar = new b();
            File file = fileCreateTempFile;
            if (map.hasKey("name")) {
                bVar.f14482a = map.getString("name");
            }
            if (map.hasKey("filename")) {
                bVar.f14483b = map.getString("filename");
            }
            if (map.hasKey("type")) {
                bVar.c = map.getString("type");
            } else {
                bVar.c = bVar.f14483b == null ? HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE : "application/octet-stream";
            }
            if (map.hasKey("data")) {
                bVar.f14484d = map.getString("data");
            }
            arrayList.add(bVar);
            String str2 = bVar.f14484d;
            if (str2 == null) {
                v.a("ReactNativeBlobUtil multipart request builder has found a field without `data` property, the field `" + bVar.f14482a + "` will be removed implicitly.");
            } else {
                if (bVar.f14483b == null) {
                    length = str2.getBytes().length;
                } else if (str2.startsWith("ReactNativeBlobUtil-file://")) {
                    String strB = v.b(str2.substring(27));
                    if (strB == null || !strB.startsWith("bundle-assets://")) {
                        jAvailable += new File(v.b(strB)).length();
                    } else {
                        try {
                            length = reactApplicationContext.getAssets().open(strB.replace("bundle-assets://", "")).available();
                        } catch (IOException e10) {
                            v.a(e10.getLocalizedMessage());
                        }
                    }
                } else if (str2.startsWith("ReactNativeBlobUtil-content://")) {
                    String strSubstring = str2.substring(30);
                    try {
                        inputStreamOpenInputStream2 = reactApplicationContext.getContentResolver().openInputStream(Uri.parse(strSubstring));
                        try {
                            try {
                                jAvailable += (long) inputStreamOpenInputStream2.available();
                            } catch (Exception e11) {
                                e = e11;
                                v.a("Failed to estimate form data length from content URI:" + strSubstring + ", " + e.getLocalizedMessage());
                                if (inputStreamOpenInputStream2 != null) {
                                }
                                i3++;
                                fileCreateTempFile = file;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (inputStreamOpenInputStream2 != null) {
                                inputStreamOpenInputStream2.close();
                            }
                            throw th;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        inputStreamOpenInputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamOpenInputStream2 = null;
                    }
                    inputStreamOpenInputStream2.close();
                } else {
                    length = Base64.decode(str2, 0).length;
                }
                jAvailable += (long) length;
            }
            i3++;
            fileCreateTempFile = file;
        }
        File file2 = fileCreateTempFile;
        this.f14485a = jAvailable;
        ReactApplicationContext reactApplicationContext2 = n.f14523b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar2 = (b) it.next();
            String str3 = bVar2.f14484d;
            String str4 = bVar2.c;
            String str5 = bVar2.f14483b;
            String str6 = bVar2.f14482a;
            if (str6 != null && str3 != null) {
                String strC = androidx.compose.foundation.text.o.C("--", str, "\r\n");
                ReactApplicationContext reactApplicationContext3 = reactApplicationContext2;
                Iterator it2 = it;
                String str7 = str;
                if (str5 != null) {
                    fileOutputStream.write(((strC + "Content-Disposition: form-data; name=\"" + str6 + "\"; filename=\"" + str5 + "\"\r\n") + "Content-Type: " + str4 + "\r\n\r\n").getBytes());
                    if (str3.startsWith("ReactNativeBlobUtil-file://")) {
                        String strB2 = v.b(str3.substring(27));
                        if (strB2 == null || !strB2.startsWith("bundle-assets://")) {
                            File file3 = new File(v.b(strB2));
                            if (file3.exists()) {
                                d(new FileInputStream(file3), fileOutputStream);
                            } else {
                                v.a("Failed to create form data from path :" + strB2 + ", file not exists.");
                            }
                        } else {
                            try {
                                d(reactApplicationContext3.getAssets().open(strB2.replace("bundle-assets://", "")), fileOutputStream);
                            } catch (IOException e13) {
                                StringBuilder sbS = D0.c.s("Failed to create form data asset :", strB2, ", ");
                                sbS.append(e13.getLocalizedMessage());
                                v.a(sbS.toString());
                            }
                        }
                    } else if (str3.startsWith("ReactNativeBlobUtil-content://")) {
                        String strSubstring2 = str3.substring(30);
                        try {
                            inputStreamOpenInputStream = reactApplicationContext3.getContentResolver().openInputStream(Uri.parse(strSubstring2));
                            try {
                                try {
                                    d(inputStreamOpenInputStream, fileOutputStream);
                                } catch (Exception e14) {
                                    e = e14;
                                    v.a("Failed to create form data from content URI:" + strSubstring2 + ", " + e.getLocalizedMessage());
                                    if (inputStreamOpenInputStream != null) {
                                    }
                                    fileOutputStream.write("\r\n".getBytes());
                                    reactApplicationContext2 = reactApplicationContext3;
                                    it = it2;
                                    str = str7;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = inputStreamOpenInputStream;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            inputStreamOpenInputStream = null;
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                        }
                        inputStreamOpenInputStream.close();
                    } else {
                        fileOutputStream.write(Base64.decode(str3, 0));
                    }
                } else {
                    fileOutputStream.write((D0.c.l(strC, "Content-Disposition: form-data; name=\"", str6, "\"\r\n") + "Content-Type: " + str4 + "\r\n\r\n").getBytes());
                    fileOutputStream.write(bVar2.f14484d.getBytes());
                }
                fileOutputStream.write("\r\n".getBytes());
                reactApplicationContext2 = reactApplicationContext3;
                it = it2;
                str = str7;
            }
        }
        fileOutputStream.write(("--" + str + "--\r\n").getBytes());
        fileOutputStream.flush();
        fileOutputStream.close();
        return file2;
    }

    public final InputStream b() {
        try {
            if (this.f14486b != null) {
                return new FileInputStream(this.f14490g);
            }
            int i3 = a.f14481a[this.f14488e.ordinal()];
            if (i3 == 1) {
                return c();
            }
            if (i3 == 2) {
                return new ByteArrayInputStream(this.f14487d.getBytes());
            }
            if (i3 != 3) {
                return null;
            }
            v.a("ReactNativeBlobUtil could not create input stream for request type others");
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            v.a("ReactNativeBlobUtil failed to create input stream for request:" + e10.getLocalizedMessage());
            return null;
        }
    }

    public final InputStream c() throws Exception {
        if (!this.f14487d.startsWith("ReactNativeBlobUtil-file://")) {
            if (this.f14487d.startsWith("ReactNativeBlobUtil-content://")) {
                String strSubstring = this.f14487d.substring(30);
                try {
                    return n.f14523b.getContentResolver().openInputStream(Uri.parse(strSubstring));
                } catch (Exception e10) {
                    throw new Exception(D0.c.k("error when getting request stream for content URI: ", strSubstring), e10);
                }
            }
            try {
                return new ByteArrayInputStream(Base64.decode(this.f14487d, 0));
            } catch (Exception e11) {
                throw new Exception("error when getting request stream: " + e11.getLocalizedMessage());
            }
        }
        String strB = v.b(this.f14487d.substring(27));
        if (strB != null && strB.startsWith("bundle-assets://")) {
            try {
                return n.f14523b.getAssets().open(strB.replace("bundle-assets://", ""));
            } catch (Exception e12) {
                throw new Exception("error when getting request stream from asset : " + e12.getLocalizedMessage());
            }
        }
        File file = new File(v.b(strB));
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            return new FileInputStream(file);
        } catch (Exception e13) {
            throw new Exception("error when getting request stream: " + e13.getLocalizedMessage());
        }
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        if (this.f14491h.booleanValue()) {
            return -1L;
        }
        return this.f14485a;
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public final MediaType getContentType() {
        return this.f14489f;
    }

    public final void e(InputStream inputStream, BufferedSink bufferedSink) throws IOException {
        byte[] bArr = new byte[10240];
        long j = 0;
        while (true) {
            int i3 = inputStream.read(bArr, 0, 10240);
            if (i3 <= 0) {
                inputStream.close();
                return;
            }
            bufferedSink.write(bArr, 0, i3);
            j += (long) i3;
            HashMap map = t.f14537A;
            String str = this.c;
            o oVar = !map.containsKey(str) ? null : (o) map.get(str);
            if (oVar != null) {
                long j2 = this.f14485a;
                if (j2 != 0 && oVar.a(j / j2)) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    writableMapCreateMap.putString("taskId", str);
                    writableMapCreateMap.putString("written", String.valueOf(j));
                    writableMapCreateMap.putString("total", String.valueOf(this.f14485a));
                    ((DeviceEventManagerModule.RCTDeviceEventEmitter) n.f14523b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("ReactNativeBlobUtilProgress-upload", writableMapCreateMap);
                }
            }
        }
    }

    public final void f(String str) {
        this.f14487d = str;
        if (str == null) {
            this.f14487d = "";
            this.f14488e = ReactNativeBlobUtilReq$RequestType.AsIs;
        }
        try {
            int i3 = a.f14481a[this.f14488e.ordinal()];
            if (i3 == 1) {
                this.f14485a = c().available();
            } else {
                if (i3 != 2) {
                    return;
                }
                this.f14485a = this.f14487d.getBytes().length;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            v.a("ReactNativeBlobUtil failed to create single content request body :" + e10.getLocalizedMessage() + "\r\n");
        }
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) {
        try {
            e(b(), bufferedSink);
        } catch (Exception e10) {
            v.a(e10.getLocalizedMessage());
            e10.printStackTrace();
        }
    }
}
