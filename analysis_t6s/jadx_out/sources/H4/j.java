package H4;

import Nb.x;
import android.media.MediaScannerConnection;
import android.os.Handler;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.ReactNativeBlobUtil.v;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.imagepipeline.producers.A;
import com.facebook.imagepipeline.producers.C1081e;
import com.facebook.imagepipeline.producers.C1101z;
import com.facebook.imagepipeline.producers.Q;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.google.android.material.appbar.AppBarLayout;
import com.ugreen.aiaudio.vendor.joygem.s;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.operators.observable.C1869c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.PriorityBlockingQueue;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2432b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f2433d;

    public /* synthetic */ j() {
        this.f2431a = 10;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02d4 A[Catch: Exception -> 0x02d0, TRY_LEAVE, TryCatch #9 {Exception -> 0x02d0, blocks: (B:142:0x02cc, B:146:0x02d4), top: B:230:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0300 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0302 A[Catch: Exception -> 0x02fe, TRY_LEAVE, TryCatch #21 {Exception -> 0x02fe, blocks: (B:155:0x02fa, B:159:0x0302), top: B:242:0x02fa }] */
    /* JADX WARN: Code duplicated, block: B:225:0x0118 A[EXC_TOP_SPLITTER, LOOP:1: B:225:0x0118->B:263:?, LOOP_START, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x02fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x019e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0124 A[Catch: all -> 0x0138, TRY_LEAVE, TryCatch #6 {, blocks: (B:46:0x0118, B:48:0x0124), top: B:225:0x0118 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01a3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.InputStream, java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r4v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        OverScroller overScroller;
        FileOutputStream fileOutputStream;
        String string;
        HttpURLConnection httpURLConnectionA;
        p098h6.e eVar;
        ?? r3 = 0;
        Object objCall = null;
        inputStream = null;
        inputStream = null;
        InputStream inputStream = null;
        r3 = 0;
        ?? r5 = 0;
        switch (this.f2431a) {
            case 0:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f2432b;
                k kVar = (k) this.f2433d;
                View view = (View) this.c;
                if (view == null || (overScroller = kVar.f2434d) == null) {
                    return;
                }
                if (overScroller.computeScrollOffset()) {
                    kVar.A(coordinatorLayout, view, kVar.f2434d.getCurrY());
                    view.postOnAnimation(this);
                    return;
                }
                AppBarLayout appBarLayout = (AppBarLayout) view;
                ((AppBarLayout.BaseBehavior) kVar).G(coordinatorLayout, appBarLayout);
                if (appBarLayout.f20992l) {
                    appBarLayout.g(appBarLayout.h(AppBarLayout.BaseBehavior.D(coordinatorLayout)));
                    return;
                }
                return;
            case 1:
                String str = (String) this.f2432b;
                String str2 = (String) this.c;
                Promise promise = (Promise) this.f2433d;
                try {
                    HashMap map = new HashMap();
                    map.put("md5", MessageDigestAlgorithms.MD5);
                    map.put("sha1", MessageDigestAlgorithms.SHA_1);
                    map.put("sha224", MessageDigestAlgorithms.SHA_224);
                    map.put(TmpConstant.VALUE_SHA256, MessageDigestAlgorithms.SHA_256);
                    map.put("sha384", MessageDigestAlgorithms.SHA_384);
                    map.put("sha512", MessageDigestAlgorithms.SHA_512);
                    if (!map.containsKey(str2)) {
                        promise.reject("EINVAL", "Invalid algorithm '" + str2 + "', must be one of md5, sha1, sha224, sha256, sha384, sha512");
                        return;
                    }
                    if (!str.startsWith("content://") && new File(v.b(str)).isDirectory()) {
                        promise.reject("EISDIR", "Expecting a file but '" + str + "' is a directory");
                        return;
                    }
                    MessageDigest messageDigest = MessageDigest.getInstance((String) map.get(str2));
                    InputStream inputStreamF = com.ReactNativeBlobUtil.g.f(str);
                    if (inputStreamF == null) {
                        promise.reject("ENOENT", "No such file '" + str + "'");
                        return;
                    }
                    byte[] bArr = new byte[1048576];
                    while (true) {
                        int i3 = inputStreamF.read(bArr);
                        if (i3 == -1) {
                            StringBuilder sb2 = new StringBuilder();
                            byte[] bArrDigest = messageDigest.digest();
                            int length = bArrDigest.length;
                            while (r5 < length) {
                                sb2.append(String.format("%02x", Byte.valueOf(bArrDigest[r5])));
                                r5++;
                            }
                            promise.resolve(sb2.toString());
                            return;
                        }
                        messageDigest.update(bArr, 0, i3);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    promise.reject("EUNSPECIFIED", e10.getLocalizedMessage());
                    return;
                }
                break;
            case 2:
                String str3 = (String) this.f2432b;
                ReadableArray readableArray = (ReadableArray) this.c;
                Promise promise2 = (Promise) this.f2433d;
                try {
                    String strB = v.b(str3);
                    File file = new File(strB);
                    if (!file.createNewFile()) {
                        promise2.reject("EEXIST", "File at path `" + strB + "` already exists");
                        return;
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                    byte[] bArr2 = new byte[readableArray.size()];
                    for (int i10 = 0; i10 < readableArray.size(); i10++) {
                        bArr2[i10] = (byte) readableArray.getInt(i10);
                    }
                    fileOutputStream2.write(bArr2);
                    promise2.resolve(strB);
                    return;
                } catch (Exception e11) {
                    promise2.reject("EUNSPECIFIED", e11.getLocalizedMessage());
                    return;
                }
            case 3:
                String str4 = (String) this.f2432b;
                String str5 = (String) this.c;
                Callback callback = (Callback) this.f2433d;
                String strB2 = v.b(str5);
                try {
                    InputStream inputStreamF2 = com.ReactNativeBlobUtil.g.f(str4);
                    try {
                        if (inputStreamF2 == null) {
                            callback.invoke("Source file at path`" + str4 + "` does not exist or can not be opened");
                            if (inputStreamF2 == null) {
                                return;
                            }
                        } else if (new File(strB2).exists() || new File(strB2).createNewFile()) {
                            FileOutputStream fileOutputStream3 = new FileOutputStream(strB2);
                            try {
                                byte[] bArr3 = new byte[10240];
                                while (true) {
                                    int i11 = inputStreamF2.read(bArr3);
                                    if (i11 > 0) {
                                        fileOutputStream3.write(bArr3, 0, i11);
                                    } else {
                                        try {
                                            inputStreamF2.close();
                                            fileOutputStream3.close();
                                            string = "";
                                        } catch (Exception e12) {
                                            string = "" + e12.getLocalizedMessage();
                                        }
                                    }
                                    if (string != "") {
                                        callback.invoke(string);
                                        return;
                                    } else {
                                        callback.invoke(new Object[0]);
                                        return;
                                    }
                                }
                            } catch (Exception e13) {
                                fileOutputStream = fileOutputStream3;
                                e = e13;
                                r3 = inputStreamF2;
                                try {
                                    string = "" + e.getLocalizedMessage();
                                    if (r3 != 0) {
                                        try {
                                            r3.close();
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                        } catch (Exception e14) {
                                            StringBuilder sbW = androidx.compose.foundation.text.o.w(string);
                                            sbW.append(e14.getLocalizedMessage());
                                            string = sbW.toString();
                                        }
                                    } else if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    if (r3 != 0) {
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        break;
                                    } else {
                                        try {
                                            r3.close();
                                            if (fileOutputStream != null) {
                                                fileOutputStream.close();
                                            }
                                        } catch (Exception e15) {
                                            e15.getLocalizedMessage();
                                            throw th;
                                        }
                                        break;
                                    }
                                    throw th;
                                }
                                break;
                            } catch (Throwable th2) {
                                fileOutputStream = fileOutputStream3;
                                th = th2;
                                r3 = inputStreamF2;
                                if (r3 != 0) {
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    break;
                                } else {
                                    r3.close();
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    break;
                                }
                                throw th;
                            }
                        } else {
                            callback.invoke("Destination file at '" + strB2 + "' already exists");
                        }
                        try {
                            inputStreamF2.close();
                            return;
                        } catch (Exception e16) {
                            e16.getLocalizedMessage();
                            return;
                        }
                    } catch (Exception e17) {
                        e = e17;
                        fileOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                } catch (Exception e18) {
                    e = e18;
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
                break;
            case 4:
                ReadableArray readableArray2 = (ReadableArray) this.f2432b;
                int size = readableArray2.size();
                String[] strArr = new String[size];
                String[] strArr2 = new String[size];
                for (int i12 = 0; i12 < size; i12++) {
                    ReadableMap map2 = readableArray2.getMap(i12);
                    if (map2.hasKey("path")) {
                        strArr[i12] = map2.getString("path");
                        if (map2.hasKey("mime")) {
                            strArr2[i12] = map2.getString("mime");
                        } else {
                            strArr2[i12] = null;
                        }
                    }
                }
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) this.c;
                Callback callback2 = (Callback) this.f2433d;
                try {
                    MediaScannerConnection.scanFile(reactApplicationContext, strArr, strArr2, new com.ReactNativeBlobUtil.f(callback2));
                    return;
                } catch (Exception e19) {
                    callback2.invoke(e19.getLocalizedMessage(), null);
                    return;
                }
            case 5:
                A a2 = (A) this.f2433d;
                C1101z c1101z = (C1101z) this.f2432b;
                Q q3 = (Q) this.c;
                try {
                    try {
                        httpURLConnectionA = a2.a(((C1081e) c1101z.f20211b).f20151a.getSourceUri(), 5);
                        try {
                            c1101z.f20215g = a2.c.now();
                            if (httpURLConnectionA != null) {
                                inputStream = httpURLConnectionA.getInputStream();
                                q3.b(inputStream, -1);
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                    break;
                                } catch (IOException unused) {
                                }
                            }
                            if (httpURLConnectionA == null) {
                                return;
                            }
                        } catch (IOException e20) {
                            e = e20;
                            q3.a(e);
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                    break;
                                } catch (IOException unused2) {
                                }
                            }
                            if (httpURLConnectionA == null) {
                                return;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        if (0 != 0) {
                            try {
                                r3.close();
                                break;
                            } catch (IOException unused3) {
                            }
                        }
                        if (0 != 0) {
                            throw th;
                        }
                        r3.disconnect();
                        throw th;
                    }
                    break;
                } catch (IOException e21) {
                    e = e21;
                    httpURLConnectionA = null;
                } catch (Throwable th6) {
                    th = th6;
                    if (0 != 0) {
                        r3.close();
                        break;
                    }
                    if (0 != 0) {
                        throw th;
                    }
                    r3.disconnect();
                    throw th;
                }
                httpURLConnectionA.disconnect();
                return;
            case 6:
                break;
            case 7:
                p019b6.c cVar = ((p098h6.g) this.f2433d).f30810b;
                s sVar = (s) this.f2432b;
                cVar.getClass();
                new C1869c(new X1.b(cVar, sVar), 1).t((x) this.c).subscribe(new p098h6.f(this, r5));
                return;
            case 8:
                ((SequentialDisposable) this.f2432b).replace(((io.reactivex.rxjava3.internal.schedulers.g) this.f2433d).a((Runnable) this.c));
                return;
            case 9:
                com.ugreen.unisdk.h6magic.custom.ota.e eVar2 = (com.ugreen.unisdk.h6magic.custom.ota.e) this.f2432b;
                p132k1.f fVar = (p132k1.f) eVar2.f29885b;
                try {
                    ((p132k1.d) this.c).a((p132k1.f) this.f2433d);
                    if (fVar.g(null)) {
                        return;
                    } else {
                        throw new IllegalStateException("Cannot set the result of a completed task.");
                    }
                } catch (CancellationException unused4) {
                    if (!fVar.f()) {
                        throw new IllegalStateException("Cannot cancel a completed task.");
                    }
                    return;
                } catch (Exception e22) {
                    eVar2.o(e22);
                    return;
                }
            default:
                try {
                    objCall = ((p143l0.d) this.f2432b).call();
                    break;
                } catch (Exception unused5) {
                }
                ((Handler) this.f2433d).post(new Ba.m((p143l0.e) this.c, 22, objCall, r5));
                return;
        }
        while (((p098h6.e) this.f2433d).f30804f) {
            try {
                p098h6.g gVar = (p098h6.g) ((PriorityBlockingQueue) ((p098h6.e) this.f2433d).f30802d.f26121b).take();
                p019b6.c cVar2 = gVar.f30810b;
                long jCurrentTimeMillis = System.currentTimeMillis();
                char[] cArr = e6.b.f30248a;
                if (p019b6.g.d(3)) {
                    p019b6.g.a("STARTED  %s(%d)", cVar2.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(cVar2)));
                }
                p019b6.g.c("RUNNING  %s", cVar2);
                s sVar2 = new s(1);
                gVar.a(sVar2, (x) this.f2432b);
                sVar2.a();
                e6.b.h(cVar2, jCurrentTimeMillis, System.currentTimeMillis());
            } catch (InterruptedException e23) {
                synchronized (((p098h6.e) this.f2433d)) {
                    try {
                        if (!((p098h6.e) this.f2433d).f30804f) {
                            eVar = (p098h6.e) this.f2433d;
                            synchronized (eVar) {
                                while (!((PriorityBlockingQueue) eVar.f30802d.f26121b).isEmpty()) {
                                    ((p098h6.g) ((PriorityBlockingQueue) eVar.f30802d.f26121b).poll()).c.tryOnError(eVar.f30805g);
                                }
                                p019b6.g.f("Terminated (%s)", e6.b.c((String) this.c));
                            }
                        }
                        p019b6.g.b(e23, "Error while processing connection operation queue", new Object[0]);
                    } catch (Throwable th7) {
                        throw th7;
                    }
                }
            }
        }
        eVar = (p098h6.e) this.f2433d;
        synchronized (eVar) {
            while (!((PriorityBlockingQueue) eVar.f30802d.f26121b).isEmpty()) {
                ((p098h6.g) ((PriorityBlockingQueue) eVar.f30802d.f26121b).poll()).c.tryOnError(eVar.f30805g);
            }
        }
        p019b6.g.f("Terminated (%s)", e6.b.c((String) this.c));
    }

    public /* synthetic */ j(int i3, Object obj, Object obj2, Object obj3) {
        this.f2431a = i3;
        this.f2433d = obj;
        this.f2432b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i3, boolean z10) {
        this.f2431a = i3;
        this.f2432b = obj;
        this.c = obj2;
        this.f2433d = obj3;
    }
}
