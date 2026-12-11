package com.ReactNativeBlobUtil;

import android.net.Uri;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.soloader.z;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14515b;
    public final /* synthetic */ boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f14516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14517e;

    public /* synthetic */ l(String str, Object obj, boolean z10, Promise promise, int i3) {
        this.f14514a = i3;
        this.f14515b = str;
        this.f14517e = obj;
        this.c = z10;
        this.f14516d = promise;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0164 A[Catch: Exception -> 0x015c, FileNotFoundException -> 0x015f, TryCatch #6 {FileNotFoundException -> 0x015f, Exception -> 0x015c, blocks: (B:53:0x0138, B:55:0x013e, B:64:0x019b, B:68:0x01b8, B:87:0x020f, B:75:0x01d2, B:77:0x01da, B:79:0x01e1, B:80:0x01e9, B:81:0x01ed, B:83:0x01f5, B:84:0x01fe, B:86:0x0206, B:88:0x0218, B:89:0x021f, B:61:0x0164, B:62:0x0180), top: B:101:0x0138 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0180 A[Catch: Exception -> 0x015c, FileNotFoundException -> 0x015f, TryCatch #6 {FileNotFoundException -> 0x015f, Exception -> 0x015c, blocks: (B:53:0x0138, B:55:0x013e, B:64:0x019b, B:68:0x01b8, B:87:0x020f, B:75:0x01d2, B:77:0x01da, B:79:0x01e1, B:80:0x01e9, B:81:0x01ed, B:83:0x01f5, B:84:0x01fe, B:86:0x0206, B:88:0x0218, B:89:0x021f, B:61:0x0164, B:62:0x0180), top: B:101:0x0138 }] */
    @Override // java.lang.Runnable
    public final void run() {
        int iAvailable;
        byte[] bArr;
        int i3;
        switch (this.f14514a) {
            case 0:
                String str = (String) this.f14515b;
                String str2 = (String) this.f14517e;
                Promise promise = (Promise) this.f14516d;
                String strB = v.b(str);
                if (strB != null) {
                    str = strB;
                }
                if (strB != null) {
                    try {
                        if (strB.startsWith("bundle-assets://")) {
                            InputStream inputStreamOpen = n.f14523b.getAssets().open(str.replace("bundle-assets://", ""));
                            iAvailable = inputStreamOpen.available();
                            bArr = new byte[iAvailable];
                            i3 = inputStreamOpen.read(bArr, 0, iAvailable);
                            inputStreamOpen.close();
                        } else if (strB == null) {
                            InputStream inputStreamOpenInputStream = n.f14523b.getContentResolver().openInputStream(Uri.parse(str));
                            iAvailable = inputStreamOpenInputStream.available();
                            bArr = new byte[iAvailable];
                            i3 = inputStreamOpenInputStream.read(bArr);
                            inputStreamOpenInputStream.close();
                        } else {
                            File file = new File(str);
                            iAvailable = (int) file.length();
                            bArr = new byte[iAvailable];
                            FileInputStream fileInputStream = new FileInputStream(file);
                            int i10 = fileInputStream.read(bArr);
                            fileInputStream.close();
                            i3 = i10;
                        }
                    } catch (FileNotFoundException e10) {
                        String localizedMessage = e10.getLocalizedMessage();
                        if (localizedMessage.contains("EISDIR")) {
                            promise.reject("EISDIR", androidx.media3.common.d.h("Expecting a file but '", str, "' is a directory; ", localizedMessage));
                            return;
                        } else {
                            promise.reject("ENOENT", androidx.media3.common.d.h("No such file '", str, "'; ", localizedMessage));
                            return;
                        }
                    } catch (Exception e11) {
                        promise.reject("EUNSPECIFIED", e11.getLocalizedMessage());
                        return;
                    }
                } else if (strB == null) {
                    InputStream inputStreamOpenInputStream2 = n.f14523b.getContentResolver().openInputStream(Uri.parse(str));
                    iAvailable = inputStreamOpenInputStream2.available();
                    bArr = new byte[iAvailable];
                    i3 = inputStreamOpenInputStream2.read(bArr);
                    inputStreamOpenInputStream2.close();
                } else {
                    File file2 = new File(str);
                    iAvailable = (int) file2.length();
                    bArr = new byte[iAvailable];
                    FileInputStream fileInputStream2 = new FileInputStream(file2);
                    int i11 = fileInputStream2.read(bArr);
                    fileInputStream2.close();
                    i3 = i11;
                }
                if (i3 < iAvailable) {
                    promise.reject("EUNSPECIFIED", "Read only " + i3 + " bytes of " + iAvailable);
                    return;
                }
                if (this.c) {
                    throw new IllegalStateException("Read file with transform was specified but the shared file transformer is not set");
                }
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != -1396204209) {
                    if (iHashCode != 3600241) {
                        if (iHashCode == 93106001 && lowerCase.equals("ascii")) {
                            WritableArray writableArrayCreateArray = Arguments.createArray();
                            for (byte b10 : bArr) {
                                writableArrayCreateArray.pushInt(b10);
                            }
                            promise.resolve(writableArrayCreateArray);
                            return;
                        }
                    } else if (lowerCase.equals("utf8")) {
                        promise.resolve(new String(bArr));
                        return;
                    }
                } else if (lowerCase.equals(HttpHeaders.Values.BASE64)) {
                    promise.resolve(Base64.encodeToString(bArr, 2));
                    return;
                }
                promise.resolve(new String(bArr));
                return;
            case 1:
                String str3 = (String) this.f14515b;
                ReadableArray readableArray = (ReadableArray) this.f14517e;
                boolean z10 = this.c;
                Promise promise2 = (Promise) this.f14516d;
                try {
                    File file3 = new File(str3);
                    File parentFile = file3.getParentFile();
                    if (!file3.exists()) {
                        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs() && !parentFile.exists()) {
                            promise2.reject("ENOTDIR", "Failed to create parent directory of '" + str3 + "'");
                            return;
                        }
                        if (!file3.createNewFile()) {
                            promise2.reject("ENOENT", "File '" + str3 + "' does not exist and could not be created");
                            return;
                        }
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(file3, z10);
                    try {
                        byte[] bArr2 = new byte[readableArray.size()];
                        for (int i12 = 0; i12 < readableArray.size(); i12++) {
                            bArr2[i12] = (byte) readableArray.getInt(i12);
                        }
                        fileOutputStream.write(bArr2);
                        fileOutputStream.close();
                        promise2.resolve(Integer.valueOf(readableArray.size()));
                        return;
                    } catch (Throwable th) {
                        fileOutputStream.close();
                        throw th;
                    }
                } catch (FileNotFoundException unused) {
                    promise2.reject("ENOENT", "File '" + str3 + "' does not exist and could not be created");
                    return;
                } catch (Exception e12) {
                    promise2.reject("EUNSPECIFIED", e12.getLocalizedMessage());
                    return;
                }
            default:
                com.facebook.soloader.q qVar = (com.facebook.soloader.q) this.f14517e;
                File file4 = ((z) this.f14516d).f20423a;
                com.facebook.soloader.r.h("fb-UnpackingSoSource", "starting syncer worker");
                boolean z11 = this.c;
                if (z11) {
                    try {
                        try {
                            com.facebook.soloader.v.c(file4);
                        } finally {
                            com.facebook.soloader.r.h("fb-UnpackingSoSource", "releasing dso store lock for " + file4 + " (from syncer thread)");
                            qVar.close();
                        }
                    } catch (IOException e13) {
                        throw new RuntimeException(e13);
                    }
                }
                z.i((File) this.f14515b, (byte) 1, z11);
                return;
        }
    }

    public l(z zVar, boolean z10, File file, com.facebook.soloader.q qVar) {
        this.f14514a = 2;
        this.f14516d = zVar;
        this.c = z10;
        this.f14515b = file;
        this.f14517e = qVar;
    }
}
