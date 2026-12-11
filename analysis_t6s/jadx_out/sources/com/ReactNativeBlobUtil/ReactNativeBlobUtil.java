package com.ReactNativeBlobUtil;

import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import androidx.core.content.FileProvider;
import androidx.core.view.RunnableC0892p0;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.fbreact.specs.NativeBlobUtilsSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p107i.J;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ReactNativeBlobUtil extends NativeBlobUtilsSpec {
    private final n delegate;

    public ReactNativeBlobUtil(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.delegate = new n(reactApplicationContext);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018 A[Catch: Exception -> 0x0016, TryCatch #1 {Exception -> 0x0016, blocks: (B:4:0x0009, B:6:0x0011, B:10:0x003a, B:12:0x004f, B:13:0x0053, B:16:0x006f, B:15:0x005e, B:9:0x0018), top: B:22:0x0009, inners: #0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0018, please report this as an issue */
    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void actionViewIntent(String str, String str2, String str3, Promise promise) {
        Uri uriForFile;
        this.delegate.getClass();
        if (str != null) {
            try {
                if (str.startsWith("content://")) {
                    uriForFile = Uri.parse(str);
                } else {
                    uriForFile = FileProvider.getUriForFile(n.f14523b, n.f14523b.getPackageName() + ".provider", new File(str));
                }
            } catch (Exception e10) {
                promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
                return;
            }
        } else {
            uriForFile = FileProvider.getUriForFile(n.f14523b, n.f14523b.getPackageName() + ".provider", new File(str));
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uriForFile, str2);
        intent.setFlags(1);
        intent.addFlags(ClientDefaults.MAX_MSG_SIZE);
        if (str3 != null) {
            intent = Intent.createChooser(intent, str3);
        }
        try {
            n.f14523b.startActivity(intent);
            promise.resolve(Boolean.TRUE);
        } catch (ActivityNotFoundException unused) {
            promise.reject("ENOAPP", "No app installed for " + str2);
        }
        n.f14525e = true;
        n.f14523b.addLifecycleEventListener(new k(promise));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void addCompleteDownload(ReadableMap readableMap, Promise promise) {
        this.delegate.getClass();
        DownloadManager downloadManager = (DownloadManager) n.f14523b.getSystemService("download");
        if (readableMap == null || !readableMap.hasKey("path")) {
            promise.reject("EINVAL", "ReactNativeBlobUtil.addCompleteDownload config or path missing.");
            return;
        }
        String strB = v.b(readableMap.getString("path"));
        if (strB == null) {
            promise.reject("EINVAL", "ReactNativeBlobUtil.addCompleteDownload can not resolve URI:" + readableMap.getString("path"));
        } else {
            try {
                downloadManager.addCompletedDownload(readableMap.hasKey("title") ? readableMap.getString("title") : "", readableMap.hasKey("description") ? readableMap.getString("description") : "", true, readableMap.hasKey("mime") ? readableMap.getString("mime") : null, strB, Long.valueOf(g.g(strB).getString(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE)).longValue(), readableMap.hasKey("showNotification") && readableMap.getBoolean("showNotification"));
                promise.resolve(null);
            } catch (Exception e10) {
                promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
            }
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void cancelRequest(String str, Callback callback) {
        this.delegate.getClass();
        try {
            t.a(str);
            callback.invoke(null, str);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage(), null);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void closeStream(String str, Callback callback) {
        this.delegate.getClass();
        try {
            HashMap map = u.f14560d;
            OutputStream outputStream = ((u) map.get(str)).c;
            map.remove(str);
            outputStream.close();
            callback.invoke(new Object[0]);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[SYNTHETIC] */
    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void copyToInternal(String str, String str2, Promise promise) throws Throwable {
        FileOutputStream fileOutputStream;
        this.delegate.getClass();
        Uri uri = Uri.parse(str);
        ContentResolver contentResolver = n.f14523b.getApplicationContext().getContentResolver();
        File file = new File(str2);
        if (!file.exists()) {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    promise.reject("ReactNativeBlobUtil.copyToInternal: Cannot create parent folders<'" + str2);
                    return;
                } else if (!file.createNewFile()) {
                    promise.reject("ReactNativeBlobUtil.copyToInternal: Destination file at '" + str2 + "' already exists");
                    return;
                }
            } catch (IOException e10) {
                promise.reject("ReactNativeBlobUtil.copyToInternal: Could not create file: " + e10.getLocalizedMessage());
            }
        }
        InputStream inputStream = null;
        try {
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            try {
                fileOutputStream = new FileOutputStream(str2);
                try {
                    byte[] bArr = new byte[10240];
                    while (true) {
                        int i3 = inputStreamOpenInputStream.read(bArr);
                        if (i3 > 0) {
                            fileOutputStream.write(bArr, 0, i3);
                        } else {
                            try {
                                break;
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    inputStreamOpenInputStream.close();
                } catch (IOException e12) {
                    e = e12;
                    inputStream = inputStreamOpenInputStream;
                    try {
                        promise.reject("ReactNativeBlobUtil.copyToInternal:  Could not write data: " + e.getLocalizedMessage());
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                        }
                        promise.resolve("");
                    } catch (Throwable th) {
                        th = th;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        if (fileOutputStream != null) {
                            throw th;
                        }
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e15) {
                            e15.printStackTrace();
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpenInputStream;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        throw th;
                    }
                    fileOutputStream.close();
                    throw th;
                }
            } catch (IOException e16) {
                e = e16;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (IOException e17) {
            e = e17;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
        try {
            fileOutputStream.close();
        } catch (IOException e18) {
            e18.printStackTrace();
        }
        promise.resolve("");
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void copyToMediaStore(ReadableMap readableMap, String str, String str2, Promise promise) {
        this.delegate.getClass();
        if (!readableMap.hasKey("name") || !readableMap.hasKey("parentFolder") || !readableMap.hasKey("mimeType")) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "invalid filedata: " + readableMap.toString());
            return;
        }
        if (str == null) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "invalid mediatype");
            return;
        }
        if (str2 == null) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "invalid path");
            return;
        }
        J j = new J(readableMap.getString("name"), readableMap.getString("mimeType"), readableMap.getString("parentFolder"));
        ReactNativeBlobUtilMediaCollection$MediaType reactNativeBlobUtilMediaCollection$MediaTypeValueOf = ReactNativeBlobUtilMediaCollection$MediaType.valueOf(str);
        ReactApplicationContext reactApplicationContext = n.f14523b;
        Uri uriC = T4.c.c(j, reactNativeBlobUtilMediaCollection$MediaTypeValueOf);
        if (uriC == null) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "File could not be created");
        } else if (T4.c.m(uriC, str2, false, promise, n.f14523b)) {
            promise.resolve(uriC.toString());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void cp(String str, String str2, Callback callback) {
        this.delegate.getClass();
        n.c.execute(new H4.j(str, str2, callback, 3, false));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void createFile(String str, String str2, String str3, Promise promise) {
        this.delegate.getClass();
        n.c.execute(new RunnableC0892p0(str, str2, str3, promise, 1));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void createFileASCII(String str, ReadableArray readableArray, Promise promise) {
        this.delegate.getClass();
        n.c.execute(new H4.j(str, readableArray, promise, 2, false));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void createMediaFile(ReadableMap readableMap, String str, Promise promise) {
        this.delegate.getClass();
        if (!readableMap.hasKey("name") || !readableMap.hasKey("parentFolder") || !readableMap.hasKey("mimeType")) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "invalid filedata: " + readableMap.toString());
            return;
        }
        if (str == null) {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "invalid mediatype");
        }
        J j = new J(readableMap.getString("name"), readableMap.getString("mimeType"), readableMap.getString("parentFolder"));
        ReactNativeBlobUtilMediaCollection$MediaType reactNativeBlobUtilMediaCollection$MediaTypeValueOf = ReactNativeBlobUtilMediaCollection$MediaType.valueOf(str);
        ReactApplicationContext reactApplicationContext = n.f14523b;
        Uri uriC = T4.c.c(j, reactNativeBlobUtilMediaCollection$MediaTypeValueOf);
        if (uriC != null) {
            promise.resolve(uriC.toString());
        } else {
            promise.reject("ReactNativeBlobUtil.createMediaFile", "File could not be created");
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void df(Callback callback) {
        this.delegate.getClass();
        n.f14524d.execute(new i(callback, 0));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void enableProgressReport(String str, double d10, double d11) {
        this.delegate.getClass();
        ReactNativeBlobUtilProgressConfig$ReportType reactNativeBlobUtilProgressConfig$ReportType = ReactNativeBlobUtilProgressConfig$ReportType.Upload;
        t.f14540z.put(str, new o((int) d10, (int) d11));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void enableUploadProgressReport(String str, double d10, double d11) {
        this.delegate.getClass();
        ReactNativeBlobUtilProgressConfig$ReportType reactNativeBlobUtilProgressConfig$ReportType = ReactNativeBlobUtilProgressConfig$ReportType.Upload;
        t.f14537A.put(str, new o((int) d10, (int) d11));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void exists(String str, Callback callback) {
        this.delegate.getClass();
        if (str != null && str.startsWith("bundle-assets://")) {
            try {
                n.f14523b.getAssets().openFd(str.replace("bundle-assets://", ""));
                callback.invoke(Boolean.TRUE, Boolean.FALSE);
                return;
            } catch (IOException unused) {
                Boolean bool = Boolean.FALSE;
                callback.invoke(bool, bool);
                return;
            }
        }
        String strB = v.b(str);
        if (strB == null) {
            Boolean bool2 = Boolean.FALSE;
            callback.invoke(bool2, bool2);
        } else {
            callback.invoke(Boolean.valueOf(new File(strB).exists()), Boolean.valueOf(new File(strB).isDirectory()));
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void fetchBlob(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, String str4, Callback callback) {
        n nVar = this.delegate;
        nVar.getClass();
        new t(readableMap, str, str2, str3, readableMap2, str4, null, nVar.f14527a, callback).run();
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void fetchBlobForm(ReadableMap readableMap, String str, String str2, String str3, ReadableMap readableMap2, ReadableArray readableArray, Callback callback) {
        n nVar = this.delegate;
        nVar.getClass();
        new t(readableMap, str, str2, str3, readableMap2, null, readableArray, nVar.f14527a, callback).run();
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void getBlob(String str, String str2, Promise promise) {
        this.delegate.getClass();
        try {
            InputStream inputStreamOpenInputStream = n.f14523b.getApplicationContext().getContentResolver().openInputStream(Uri.parse(str));
            int iAvailable = inputStreamOpenInputStream.available();
            byte[] bArr = new byte[iAvailable];
            int i3 = inputStreamOpenInputStream.read(bArr);
            inputStreamOpenInputStream.close();
            if (i3 < iAvailable) {
                promise.reject("EUNSPECIFIED", "Read only " + i3 + " bytes of " + iAvailable);
                return;
            }
            String lowerCase = str2.toLowerCase();
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1396204209) {
                if (iHashCode == 93106001 && lowerCase.equals("ascii")) {
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    for (int i10 = 0; i10 < iAvailable; i10++) {
                        writableArrayCreateArray.pushInt(bArr[i10]);
                    }
                    promise.resolve(writableArrayCreateArray);
                    return;
                }
            } else if (lowerCase.equals(HttpHeaders.Values.BASE64)) {
                promise.resolve(Base64.encodeToString(bArr, 2));
                return;
            }
            promise.resolve(new String(bArr));
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void getContentIntent(String str, Promise promise) {
        this.delegate.getClass();
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        if (str != null) {
            intent.setType(str);
        } else {
            intent.setType("*/*");
        }
        n.f14526f.put(99900, promise);
        n.f14523b.startActivityForResult(intent, 99900, null);
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NativeBlobUtilsSpec.NAME;
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void getSDCardApplicationDir(Promise promise) {
        this.delegate.getClass();
        ReactApplicationContext reactApplicationContext = n.f14523b;
        if (!Environment.getExternalStorageState().equals("mounted")) {
            promise.reject("ReactNativeBlobUtil.getSDCardApplicationDir", "External storage not mounted");
            return;
        }
        try {
            promise.resolve(reactApplicationContext.getExternalFilesDir(null).getParentFile().getAbsolutePath());
        } catch (Exception e10) {
            promise.reject("ReactNativeBlobUtil.getSDCardApplicationDir", e10.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void getSDCardDir(Promise promise) {
        this.delegate.getClass();
        ReactApplicationContext reactApplicationContext = n.f14523b;
        if (!Environment.getExternalStorageState().equals("mounted")) {
            promise.reject("ReactNativeBlobUtil.getSDCardDir", "External storage not mounted");
            return;
        }
        try {
            promise.resolve(reactApplicationContext.getExternalFilesDir(null).getAbsolutePath());
        } catch (Exception e10) {
            promise.reject("ReactNativeBlobUtil.getSDCardDir", e10.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public Map<String, Object> getTypedExportedConstants() {
        HashMap map = new HashMap();
        map.putAll(g.d(getReactApplicationContext()));
        getReactApplicationContext();
        map.putAll(g.c());
        return map;
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void hash(String str, String str2, Promise promise) {
        this.delegate.getClass();
        n.c.execute(new H4.j(str, str2, promise, 1, false));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void ls(String str, Promise promise) {
        this.delegate.getClass();
        try {
            String strB = v.b(str);
            File file = new File(strB);
            if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + strB + "'");
                return;
            }
            if (!file.isDirectory()) {
                promise.reject("ENOTDIR", "Not a directory '" + strB + "'");
                return;
            }
            String[] list = new File(strB).list();
            WritableArray writableArrayCreateArray = Arguments.createArray();
            for (String str2 : list) {
                writableArrayCreateArray.pushString(str2);
            }
            promise.resolve(writableArrayCreateArray);
        } catch (Exception e10) {
            e10.printStackTrace();
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void lstat(String str, Callback callback) {
        this.delegate.getClass();
        new e(callback, 0).execute(v.b(str));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void mkdir(String str, Promise promise) {
        this.delegate.getClass();
        String strB = v.b(str);
        File file = new File(strB);
        if (file.exists()) {
            promise.reject("EEXIST", androidx.media3.common.d.k(new StringBuilder(), file.isDirectory() ? "Folder" : "File", " '", strB, "' already exists"));
            return;
        }
        try {
            if (file.mkdirs()) {
                promise.resolve(Boolean.TRUE);
                return;
            }
            promise.reject("EUNSPECIFIED", "mkdir failed to create some or all directories in '" + strB + "'");
        } catch (Exception e10) {
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void mv(String str, String str2, Callback callback) {
        this.delegate.getClass();
        String strB = v.b(str);
        String strB2 = v.b(str2);
        File file = new File(strB);
        if (!file.exists()) {
            callback.invoke(androidx.compose.foundation.text.o.C("Source file at path `", strB, "` does not exist"));
            return;
        }
        try {
            File file2 = new File(strB2);
            File parentFile = file2.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                callback.invoke("mv failed because the destination directory doesn't exist");
                return;
            }
            if (file2.exists()) {
                file2.delete();
            }
            if (file.renameTo(file2)) {
                callback.invoke(new Object[0]);
            } else {
                callback.invoke("mv failed for unknown reasons");
            }
        } catch (Exception e10) {
            callback.invoke(e10.toString());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void readFile(String str, String str2, boolean z10, Promise promise) {
        this.delegate.getClass();
        n.c.execute(new l(str, str2, z10, promise, 0));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void readStream(String str, String str2, double d10, double d11, String str3) {
        this.delegate.getClass();
        n.f14524d.execute(new h(n.f14523b, str, str2, (int) d10, (int) d11, str3));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void removeSession(ReadableArray readableArray, Callback callback) {
        this.delegate.getClass();
        new e(callback, 1).execute(readableArray);
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void scanFile(ReadableArray readableArray, Callback callback) {
        this.delegate.getClass();
        n.c.execute(new H4.j(readableArray, n.f14523b, callback, 4, false));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void slice(String str, String str2, double d10, double d11, Promise promise) {
        long j = (long) d10;
        long j2 = (long) d11;
        this.delegate.getClass();
        try {
            String strB = v.b(str2);
            if (!str.startsWith("content://") && new File(v.b(str)).isDirectory()) {
                promise.reject("EISDIR", "Expecting a file but '" + str + "' is a directory");
                return;
            }
            InputStream inputStreamF = g.f(str);
            if (inputStreamF == null) {
                promise.reject("ENOENT", "No such file '" + str + "'");
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(new File(strB));
            long jSkip = inputStreamF.skip(j);
            if (jSkip != j) {
                promise.reject("EUNSPECIFIED", "Skipped " + jSkip + " instead of the specified " + j + " bytes");
                return;
            }
            byte[] bArr = new byte[10240];
            int i3 = (int) (j2 - j);
            while (i3 > 0) {
                int i10 = inputStreamF.read(bArr, 0, 10240);
                if (i10 <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, Math.min(i3, i10));
                i3 -= i10;
            }
            inputStreamF.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            promise.resolve(strB);
        } catch (Exception e10) {
            e10.printStackTrace();
            promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void stat(String str, Callback callback) {
        this.delegate.getClass();
        try {
            String strB = v.b(str);
            WritableMap writableMapG = g.g(strB);
            if (writableMapG != null) {
                callback.invoke(null, writableMapG);
                return;
            }
            callback.invoke("failed to stat path `" + strB + "` because it does not exist or it is not a folder", null);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public String syncPathAppGroup(String str) {
        return null;
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void unlink(String str, Callback callback) {
        this.delegate.getClass();
        try {
            g.a(new File(v.b(str)));
            callback.invoke(null, Boolean.TRUE);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage(), Boolean.FALSE);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeArrayChunk(String str, ReadableArray readableArray, Callback callback) {
        this.delegate.getClass();
        try {
            OutputStream outputStream = ((u) u.f14560d.get(str)).c;
            byte[] bArr = new byte[readableArray.size()];
            for (int i3 = 0; i3 < readableArray.size(); i3++) {
                bArr[i3] = (byte) readableArray.getInt(i3);
            }
            outputStream.write(bArr);
            callback.invoke(new Object[0]);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeChunk(String str, String str2, Callback callback) {
        this.delegate.getClass();
        u uVar = (u) u.f14560d.get(str);
        try {
            uVar.c.write(v.c(str2, uVar.f14562b));
            callback.invoke(new Object[0]);
        } catch (Exception e10) {
            callback.invoke(e10.getLocalizedMessage());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeFile(String str, String str2, String str3, boolean z10, boolean z11, Promise promise) {
        this.delegate.getClass();
        n.c.execute(new m(str, str2, str3, z10, z11, promise));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeFileArray(String str, ReadableArray readableArray, boolean z10, Promise promise) {
        this.delegate.getClass();
        n.c.execute(new l(str, readableArray, z10, promise, 1));
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeStream(String str, String str2, boolean z10, Callback callback) {
        OutputStream outputStreamOpenOutputStream;
        this.delegate.getClass();
        u uVar = new u(n.f14523b);
        String strB = v.b(str);
        if (strB != null) {
            str = strB;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (strB == null || file.exists()) {
                if (file.isDirectory()) {
                    callback.invoke("EISDIR", "Expecting a file but '" + str + "' is a directory");
                    return;
                }
            } else {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    callback.invoke("ENOTDIR", "Failed to create parent directory of '" + str + "'");
                    return;
                }
                if (!file.createNewFile()) {
                    callback.invoke("ENOENT", "File '" + str + "' does not exist and could not be created");
                    return;
                }
            }
            if (strB == null || !str.startsWith("bundle-assets://")) {
                outputStreamOpenOutputStream = strB == null ? n.f14523b.getContentResolver().openOutputStream(Uri.parse(str)) : new FileOutputStream(str, z10);
            } else {
                outputStreamOpenOutputStream = n.f14523b.getAssets().openFd(str.replace("bundle-assets://", "")).createOutputStream();
            }
            uVar.f14562b = str2;
            String string = UUID.randomUUID().toString();
            u.f14560d.put(string, uVar);
            uVar.c = outputStreamOpenOutputStream;
            callback.invoke(null, null, string);
        } catch (Exception e10) {
            StringBuilder sbS = D0.c.s("Failed to create write stream at path `", str, "`; ");
            sbS.append(e10.getLocalizedMessage());
            callback.invoke("EUNSPECIFIED", sbS.toString());
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void writeToMediaFile(String str, String str2, boolean z10, Promise promise) {
        this.delegate.getClass();
        if (T4.c.m(Uri.parse(str), str2, z10, promise, n.f14523b)) {
            promise.resolve("Success");
        }
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    @ReactMethod
    public void addListener(String str) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void emitExpiredEvent(Callback callback) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void getEnvironmentDirs(Callback callback) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    @ReactMethod
    public void removeListeners(double d10) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void excludeFromBackupKey(String str, Promise promise) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void pathForAppGroup(String str, Promise promise) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void presentOpenInMenu(String str, String str2, Promise promise) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void presentOptionsMenu(String str, String str2, Promise promise) {
    }

    @Override // com.facebook.fbreact.specs.NativeBlobUtilsSpec
    public void presentPreview(String str, String str2, Promise promise) {
    }
}
