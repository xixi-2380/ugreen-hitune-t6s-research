package com.rnfs;

import B4.z;
import android.os.AsyncTask;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.yalantis.ucrop.view.CropImageView;
import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f25852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AtomicBoolean f25853b;
    public He.b c;

    /* JADX WARN: Code duplicated, block: B:79:0x01db  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e5  */
    public static void a(b bVar, a aVar, He.b bVar2) {
        HttpURLConnection httpURLConnection;
        BufferedInputStream bufferedInputStream;
        int i3;
        long j;
        long j2;
        int i10;
        int i11;
        FileOutputStream fileOutputStream = null;
        try {
            httpURLConnection = (HttpURLConnection) aVar.f25844a.openConnection();
            try {
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = aVar.c.keySetIterator();
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    httpURLConnection.setRequestProperty(strNextKey, aVar.c.getString(strNextKey));
                }
                httpURLConnection.setConnectTimeout(aVar.f25849g);
                httpURLConnection.setReadTimeout(aVar.f25848f);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                long contentLengthLong = httpURLConnection.getContentLengthLong();
                if (responseCode == 200 || !(responseCode == 301 || responseCode == 302 || responseCode == 307 || responseCode == 308)) {
                    if (responseCode >= 200 || responseCode >= 300) {
                        bufferedInputStream = null;
                    } else {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        HashMap map = new HashMap();
                        Iterator<Map.Entry<String, List<String>>> it = headerFields.entrySet().iterator();
                        while (true) {
                            i3 = 0;
                            if (!it.hasNext()) {
                                break;
                            }
                            Map.Entry<String, List<String>> next = it.next();
                            String key = next.getKey();
                            String str = next.getValue().get(0);
                            if (key != null && str != null) {
                                map.put(key, str);
                            }
                        }
                        f fVar = bVar.f25852a.f25851i;
                        if (fVar != null) {
                            fVar.a(responseCode, contentLengthLong, map);
                        }
                        bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream(), 8192);
                        try {
                            FileOutputStream fileOutputStream2 = new FileOutputStream(aVar.f25845b);
                            try {
                                byte[] bArr = new byte[8192];
                                boolean z10 = bVar.f25852a.j != null;
                                long j3 = 0;
                                long j9 = 0;
                                double d10 = 0.0d;
                                while (true) {
                                    int i12 = bufferedInputStream.read(bArr);
                                    int i13 = i3;
                                    if (i12 == -1) {
                                        fileOutputStream2.flush();
                                        bVar2.c = j9;
                                        fileOutputStream = fileOutputStream2;
                                        break;
                                    }
                                    if (bVar.f25853b.get()) {
                                        throw new Exception("Download has been aborted");
                                    }
                                    boolean z11 = z10;
                                    long j10 = j9 + ((long) i12);
                                    if (z11) {
                                        if (aVar.f25846d > 0) {
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            if (jCurrentTimeMillis - j3 > aVar.f25846d) {
                                                long[] jArr = new long[2];
                                                jArr[i13] = contentLengthLong;
                                                jArr[1] = j10;
                                                bVar.publishProgress(jArr);
                                                j3 = jCurrentTimeMillis;
                                            }
                                            j = contentLengthLong;
                                            i11 = i12;
                                            j2 = j10;
                                        } else if (aVar.f25847e <= CropImageView.DEFAULT_ASPECT_RATIO) {
                                            long[] jArr2 = new long[2];
                                            jArr2[i13] = contentLengthLong;
                                            jArr2[1] = j10;
                                            bVar.publishProgress(jArr2);
                                            j = contentLengthLong;
                                            i10 = i12;
                                            j2 = j10;
                                        } else {
                                            i10 = i12;
                                            j2 = j10;
                                            double dRound = Math.round((j2 * 100.0d) / contentLengthLong);
                                            j = contentLengthLong;
                                            if (dRound % ((double) aVar.f25847e) == 0.0d && (dRound != d10 || j2 == j)) {
                                                Log.d("Downloader", "EMIT: " + String.valueOf(dRound) + ", TOTAL:" + String.valueOf(j2));
                                                long[] jArr3 = new long[2];
                                                jArr3[i13] = j;
                                                jArr3[1] = j2;
                                                bVar.publishProgress(jArr3);
                                                d10 = dRound;
                                            }
                                        }
                                        fileOutputStream2.write(bArr, i13, i11);
                                        j9 = j2;
                                        z10 = z11;
                                        i3 = i13;
                                        contentLengthLong = j;
                                    } else {
                                        j = contentLengthLong;
                                        j2 = j10;
                                        i10 = i12;
                                    }
                                    i11 = i10;
                                    fileOutputStream2.write(bArr, i13, i11);
                                    j9 = j2;
                                    z10 = z11;
                                    i3 = i13;
                                    contentLengthLong = j;
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileOutputStream = fileOutputStream2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    bVar2.f2548b = responseCode;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    httpURLConnection.disconnect();
                    return;
                }
                String headerField = httpURLConnection.getHeaderField("Location");
                httpURLConnection.disconnect();
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(headerField).openConnection();
                try {
                    httpURLConnection2.setConnectTimeout(5000);
                    httpURLConnection2.connect();
                    int responseCode2 = httpURLConnection2.getResponseCode();
                    contentLengthLong = httpURLConnection2.getContentLengthLong();
                    responseCode = responseCode2;
                    httpURLConnection = httpURLConnection2;
                    if (responseCode >= 200) {
                        bufferedInputStream = null;
                    } else {
                        bufferedInputStream = null;
                    }
                    bVar2.f2548b = responseCode;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    httpURLConnection.disconnect();
                    return;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedInputStream = null;
                    httpURLConnection = httpURLConnection2;
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedInputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            httpURLConnection = null;
            bufferedInputStream = null;
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        throw th;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        this.f25852a = ((a[]) objArr)[0];
        this.c = new He.b(1);
        new Thread(new z(this, 24)).start();
        return this.c;
    }

    @Override // android.os.AsyncTask
    public final void onProgressUpdate(Object[] objArr) {
        long[][] jArr = (long[][]) objArr;
        super.onProgressUpdate(jArr);
        f fVar = this.f25852a.j;
        if (fVar != null) {
            long[] jArr2 = jArr[0];
            long j = jArr2[0];
            long j2 = jArr2[1];
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("jobId", fVar.f25862a);
            writableMapCreateMap.putDouble("contentLength", j);
            writableMapCreateMap.putDouble("bytesWritten", j2);
            RNFSManager rNFSManager = fVar.f25863b;
            rNFSManager.sendEvent(rNFSManager.getReactApplicationContext(), "DownloadProgress", writableMapCreateMap);
        }
    }
}
