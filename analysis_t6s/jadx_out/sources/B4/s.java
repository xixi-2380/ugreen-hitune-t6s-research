package B4;

import C4.AbstractC0166a;
import C4.G;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f288e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final A3.a f290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final A3.a f291h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f292i;
    public HttpURLConnection j;
    public InputStream k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f293l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f294m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f295n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f296o;

    public s(int i3, int i10, A3.a aVar) {
        super(true);
        this.f288e = i3;
        this.f289f = i10;
        this.f290g = aVar;
        this.f291h = new A3.a(5);
    }

    public static void s(HttpURLConnection httpURLConnection, long j) {
        int i3;
        if (httpURLConnection == null || (i3 = G.f575a) < 19 || i3 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                superclass.getClass();
                Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // B4.l
    public final void close() {
        try {
            InputStream inputStream = this.k;
            if (inputStream != null) {
                long j = this.f295n;
                long j2 = -1;
                if (j != -1) {
                    j2 = j - this.f296o;
                }
                s(this.j, j2);
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    m mVar = this.f292i;
                    int i3 = G.f575a;
                    throw new HttpDataSource$HttpDataSourceException(e10, mVar, 2000, 3);
                }
            }
            this.k = null;
            q();
            if (this.f293l) {
                this.f293l = false;
                l();
            }
        } catch (Throwable th) {
            this.k = null;
            q();
            if (this.f293l) {
                this.f293l = false;
                l();
            }
            throw th;
        }
    }

    @Override // B4.l
    public final Map e() {
        HttpURLConnection httpURLConnection = this.j;
        return httpURLConnection == null ? Collections.EMPTY_MAP : httpURLConnection.getHeaderFields();
    }

    @Override // B4.l
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    @Override // B4.l
    public final long h(m mVar) throws HttpDataSource$HttpDataSourceException {
        s sVar;
        byte[] byteArray;
        boolean z10;
        long j;
        long jMax;
        this.f292i = mVar;
        this.f296o = 0L;
        this.f295n = 0L;
        n();
        try {
            URL url = new URL(mVar.f247a.toString());
            int i3 = mVar.f248b;
            byte[] bArr = mVar.c;
            long j2 = mVar.f250e;
            long j3 = mVar.f251f;
            boolean z11 = false;
            if ((mVar.f252g & 1) == 1) {
                z11 = true;
            }
            HttpURLConnection httpURLConnectionR = r(url, i3, bArr, j2, j3, z11, true, mVar.f249d);
            sVar = this;
            try {
                long j9 = mVar.f250e;
                long j10 = mVar.f251f;
                sVar.j = httpURLConnectionR;
                sVar.f294m = httpURLConnectionR.getResponseCode();
                String responseMessage = httpURLConnectionR.getResponseMessage();
                int i10 = sVar.f294m;
                if (i10 < 200 || i10 > 299) {
                    Map<String, List<String>> headerFields = httpURLConnectionR.getHeaderFields();
                    if (sVar.f294m == 416) {
                        String headerField = httpURLConnectionR.getHeaderField(HttpHeaders.Names.CONTENT_RANGE);
                        Pattern pattern = v.f301a;
                        if (TextUtils.isEmpty(headerField)) {
                            j = -1;
                            z10 = true;
                        } else {
                            Matcher matcher = v.f302b.matcher(headerField);
                            if (matcher.matches()) {
                                z10 = true;
                                String strGroup = matcher.group(1);
                                strGroup.getClass();
                                j = Long.parseLong(strGroup);
                            } else {
                                z10 = true;
                                j = -1;
                            }
                        }
                        if (j9 == j) {
                            sVar.f293l = z10;
                            p(mVar);
                            if (j10 != -1) {
                                return j10;
                            }
                            return 0;
                        }
                    }
                    InputStream errorStream = httpURLConnectionR.getErrorStream();
                    try {
                        if (errorStream != null) {
                            int i11 = G.f575a;
                            byte[] bArr2 = new byte[4096];
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            while (true) {
                                int i12 = errorStream.read(bArr2);
                                if (i12 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr2, 0, i12);
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                        } else {
                            byteArray = G.f579f;
                        }
                    } catch (IOException unused) {
                        byteArray = G.f579f;
                    }
                    byte[] bArr3 = byteArray;
                    sVar.q();
                    throw new HttpDataSource$InvalidResponseCodeException(sVar.f294m, responseMessage, sVar.f294m == 416 ? new DataSourceException(2008) : null, headerFields, mVar, bArr3);
                }
                httpURLConnectionR.getContentType();
                if (sVar.f294m != 200 || j9 == 0) {
                    j9 = 0;
                }
                boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionR.getHeaderField("Content-Encoding"));
                if (zEqualsIgnoreCase || j10 != -1) {
                    sVar.f295n = j10;
                } else {
                    String headerField2 = httpURLConnectionR.getHeaderField("Content-Length");
                    String headerField3 = httpURLConnectionR.getHeaderField(HttpHeaders.Names.CONTENT_RANGE);
                    Pattern pattern2 = v.f301a;
                    if (TextUtils.isEmpty(headerField2)) {
                        jMax = -1;
                    } else {
                        try {
                            jMax = Long.parseLong(headerField2);
                        } catch (NumberFormatException unused2) {
                            StringBuilder sb2 = new StringBuilder(AbstractC1141j.b(28, headerField2));
                            sb2.append("Unexpected Content-Length [");
                            sb2.append(headerField2);
                            sb2.append("]");
                            Log.e("HttpUtil", sb2.toString());
                            jMax = -1;
                        }
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        Matcher matcher2 = v.f301a.matcher(headerField3);
                        if (matcher2.matches()) {
                            try {
                                String strGroup2 = matcher2.group(2);
                                strGroup2.getClass();
                                long j11 = Long.parseLong(strGroup2);
                                String strGroup3 = matcher2.group(1);
                                strGroup3.getClass();
                                long j12 = (j11 - Long.parseLong(strGroup3)) + 1;
                                if (jMax < 0) {
                                    jMax = j12;
                                } else if (jMax != j12) {
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(headerField2).length() + 26 + String.valueOf(headerField3).length());
                                    sb3.append("Inconsistent headers [");
                                    sb3.append(headerField2);
                                    sb3.append("] [");
                                    sb3.append(headerField3);
                                    sb3.append("]");
                                    Log.w("HttpUtil", sb3.toString());
                                    jMax = Math.max(jMax, j12);
                                }
                            } catch (NumberFormatException unused3) {
                                StringBuilder sb4 = new StringBuilder(AbstractC1141j.b(27, headerField3));
                                sb4.append("Unexpected Content-Range [");
                                sb4.append(headerField3);
                                sb4.append("]");
                                Log.e("HttpUtil", sb4.toString());
                            }
                        }
                    }
                    sVar.f295n = jMax != -1 ? jMax - j9 : -1L;
                }
                try {
                    sVar.k = httpURLConnectionR.getInputStream();
                    if (zEqualsIgnoreCase) {
                        sVar.k = new GZIPInputStream(sVar.k);
                    }
                    sVar.f293l = true;
                    p(mVar);
                    try {
                        sVar.t(j9, mVar);
                        return sVar.f295n;
                    } catch (IOException e10) {
                        sVar.q();
                        if (e10 instanceof HttpDataSource$HttpDataSourceException) {
                            throw ((HttpDataSource$HttpDataSourceException) e10);
                        }
                        throw new HttpDataSource$HttpDataSourceException(e10, mVar, 2000, 1);
                    }
                } catch (IOException e11) {
                    sVar.q();
                    throw new HttpDataSource$HttpDataSourceException(e11, mVar, 2000, 1);
                }
            } catch (IOException e12) {
                e = e12;
                sVar.q();
                throw HttpDataSource$HttpDataSourceException.createForIOException(e, mVar, 1);
            }
        } catch (IOException e13) {
            e = e13;
            sVar = this;
        }
    }

    public final void q() {
        HttpURLConnection httpURLConnection = this.j;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                AbstractC0166a.l("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
            this.j = null;
        }
    }

    public final HttpURLConnection r(URL url, int i3, byte[] bArr, long j, long j2, boolean z10, boolean z11, Map map) throws IOException {
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f288e);
        httpURLConnection.setReadTimeout(this.f289f);
        HashMap map2 = new HashMap();
        A3.a aVar = this.f290g;
        if (aVar != null) {
            map2.putAll(aVar.G0());
        }
        map2.putAll(this.f291h.G0());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = v.f301a;
        if (j == 0 && j2 == -1) {
            string = null;
        } else {
            StringBuilder sbV = androidx.compose.foundation.text.o.v(j, "bytes=", "-");
            if (j2 != -1) {
                sbV.append((j + j2) - 1);
            }
            string = sbV.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z10 ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z11);
        httpURLConnection.setDoOutput(bArr != null);
        if (i3 == 1) {
            str = "GET";
        } else if (i3 == 2) {
            str = "POST";
        } else {
            if (i3 != 3) {
                throw new IllegalStateException();
            }
            str = OkHttpUtils.METHOD.HEAD;
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // B4.i
    public final int read(byte[] bArr, int i3, int i10) throws HttpDataSource$HttpDataSourceException {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        try {
            long j = this.f295n;
            if (j != -1) {
                long j2 = j - this.f296o;
                if (j2 != 0) {
                    i10 = (int) Math.min(i10, j2);
                    InputStream inputStream = this.k;
                    int i12 = G.f575a;
                    i11 = inputStream.read(bArr, i3, i10);
                    if (i11 != -1) {
                        this.f296o += (long) i11;
                        k(i11);
                        return i11;
                    }
                }
            } else {
                InputStream inputStream2 = this.k;
                int i13 = G.f575a;
                i11 = inputStream2.read(bArr, i3, i10);
                if (i11 != -1) {
                    this.f296o += (long) i11;
                    k(i11);
                    return i11;
                }
            }
            return -1;
        } catch (IOException e10) {
            m mVar = this.f292i;
            int i14 = G.f575a;
            throw HttpDataSource$HttpDataSourceException.createForIOException(e10, mVar, 2);
        }
    }

    public final void t(long j, m mVar) throws IOException {
        if (j == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j > 0) {
            int iMin = (int) Math.min(j, 4096);
            InputStream inputStream = this.k;
            int i3 = G.f575a;
            int i10 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), mVar, 2000, 1);
            }
            if (i10 == -1) {
                throw new HttpDataSource$HttpDataSourceException(mVar, 2008, 1);
            }
            j -= (long) i10;
            k(i10);
        }
    }
}
