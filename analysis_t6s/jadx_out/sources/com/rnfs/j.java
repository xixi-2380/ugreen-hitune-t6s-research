package com.rnfs;

import B4.z;
import C4.u;
import android.os.AsyncTask;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f25874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u f25875b;
    public AtomicBoolean c;

    /* JADX WARN: Code duplicated, block: B:112:0x0376  */
    /* JADX WARN: Code duplicated, block: B:114:0x037b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0380  */
    /* JADX WARN: Code duplicated, block: B:118:0x0385  */
    public static void a(j jVar, i iVar) {
        BufferedInputStream bufferedInputStream;
        BufferedReader bufferedReader;
        HttpURLConnection httpURLConnection;
        DataOutputStream dataOutputStream;
        boolean z10;
        long j;
        HttpURLConnection httpURLConnection2;
        long j2;
        String string;
        String string2;
        String mimeTypeFromExtension;
        String str = "filename";
        String str2 = "name";
        String str3 = "\r\n--*****--\r\n";
        try {
            Object[] array = iVar.f25867b.toArray();
            boolean z11 = iVar.c;
            httpURLConnection = (HttpURLConnection) iVar.f25866a.openConnection();
            boolean z12 = true;
            try {
                httpURLConnection.setDoOutput(true);
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = iVar.f25868d.keySetIterator();
                httpURLConnection.setRequestMethod(iVar.f25870f);
                if (!z11) {
                    httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data;boundary=*****");
                }
                while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                    String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                    httpURLConnection.setRequestProperty(strNextKey, iVar.f25868d.getString(strNextKey));
                }
                ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator2 = iVar.f25869e.keySetIterator();
                String str4 = "";
                while (true) {
                    boolean z13 = z12;
                    z10 = z11;
                    if (!readableMapKeySetIteratorKeySetIterator2.hasNextKey()) {
                        break;
                    }
                    String strNextKey2 = readableMapKeySetIteratorKeySetIterator2.nextKey();
                    ReadableMapKeySetIterator readableMapKeySetIterator = readableMapKeySetIteratorKeySetIterator2;
                    str4 = str4 + "--*****\r\nContent-Disposition: form-data; name=\"" + strNextKey2 + "\"\r\n\r\n" + iVar.f25869e.getString(strNextKey2) + "\r\n";
                    z12 = z13;
                    z11 = z10;
                    readableMapKeySetIteratorKeySetIterator2 = readableMapKeySetIterator;
                    str3 = str3;
                    httpURLConnection = httpURLConnection;
                    bufferedInputStream = null;
                    bufferedReader = null;
                    dataOutputStream = null;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
                String str5 = str3;
                String[] strArr = new String[array.length];
                Iterator it = iVar.f25867b.iterator();
                String str6 = "" + str4;
                int i3 = 0;
                String str7 = str4;
                long j3 = 0;
                while (true) {
                    j = j3;
                    if (!it.hasNext()) {
                        break;
                    }
                    try {
                        ReadableMap readableMap = (ReadableMap) it.next();
                        try {
                            string = readableMap.getString(str2);
                            string2 = readableMap.getString(str);
                            mimeTypeFromExtension = readableMap.getString("filetype");
                            str = str;
                        } catch (NoSuchKeyException unused) {
                            string = readableMap.getString(str2);
                            string2 = readableMap.getString(str);
                            try {
                                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(readableMap.getString("filepath"));
                                mimeTypeFromExtension = fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl.toLowerCase()) : null;
                                if (mimeTypeFromExtension == null) {
                                    mimeTypeFromExtension = "*/*";
                                }
                            } catch (Throwable th) {
                                th = th;
                                httpURLConnection2 = httpURLConnection;
                                httpURLConnection = httpURLConnection2;
                                bufferedInputStream = null;
                                bufferedReader = null;
                                dataOutputStream = null;
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                if (dataOutputStream != null) {
                                    dataOutputStream.close();
                                }
                                if (bufferedInputStream != null) {
                                    bufferedInputStream.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                throw th;
                            }
                        }
                        String str8 = string;
                        String str9 = str2;
                        String str10 = string2;
                        httpURLConnection2 = httpURLConnection;
                        try {
                            long length = new File(readableMap.getString("filepath")).length();
                            long j9 = j + length;
                            if (!z10) {
                                String str11 = "--*****\r\nContent-Disposition: form-data; name=\"" + str8 + "\"; filename=\"" + str10 + "\"\r\nContent-Type: " + mimeTypeFromExtension + "\r\n";
                                if (array.length - 1 == i3) {
                                    j9 += (long) 13;
                                }
                                String str12 = "Content-length: " + length + "\r\n";
                                strArr[i3] = str11 + str12 + "\r\n";
                                str6 = str6 + str11 + str12 + "\r\n";
                            }
                            j3 = j9;
                            i3++;
                            str2 = str9;
                            httpURLConnection = httpURLConnection2;
                            str = str;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    th = th2;
                    httpURLConnection = httpURLConnection2;
                    bufferedInputStream = null;
                    bufferedReader = null;
                    dataOutputStream = null;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
                httpURLConnection2 = httpURLConnection;
                try {
                    f fVar = jVar.f25874a.f25873i;
                    if (fVar != null) {
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putInt("jobId", fVar.f25862a);
                        RNFSManager rNFSManager = fVar.f25863b;
                        rNFSManager.sendEvent(rNFSManager.getReactApplicationContext(), "UploadBegin", writableMapCreateMap);
                    }
                    if (z10) {
                        httpURLConnection = httpURLConnection2;
                    } else {
                        long length2 = j + ((long) ((array.length * 2) + str6.length()));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("");
                        int i10 = (int) length2;
                        sb2.append(i10);
                        httpURLConnection = httpURLConnection2;
                        httpURLConnection.setRequestProperty("Content-length", sb2.toString());
                        httpURLConnection.setFixedLengthStreamingMode(i10);
                    }
                    httpURLConnection.connect();
                    dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                    try {
                        WritableByteChannel writableByteChannelNewChannel = Channels.newChannel(dataOutputStream);
                        if (!z10) {
                            dataOutputStream.writeBytes(str7);
                        }
                        Iterator it2 = iVar.f25867b.iterator();
                        int i11 = 0;
                        int i12 = 0;
                        while (it2.hasNext()) {
                            ReadableMap readableMap2 = (ReadableMap) it2.next();
                            if (!z10) {
                                dataOutputStream.writeBytes(strArr[i11]);
                            }
                            File file = new File(readableMap2.getString("filepath"));
                            long length3 = file.length();
                            long jCeil = (long) Math.ceil(length3 / 100.0f);
                            FileInputStream fileInputStream = new FileInputStream(file);
                            FileChannel channel = fileInputStream.getChannel();
                            long j10 = 0;
                            while (j10 < length3) {
                                long j11 = jCeil;
                                long jTransferTo = channel.transferTo(j10, j11, writableByteChannelNewChannel);
                                j10 += jTransferTo;
                                f fVar2 = jVar.f25874a.f25872h;
                                if (fVar2 != null) {
                                    int i13 = (int) (((long) i12) + jTransferTo);
                                    j2 = j;
                                    WritableMap writableMapCreateMap2 = Arguments.createMap();
                                    writableMapCreateMap2.putInt("jobId", fVar2.f25862a);
                                    writableMapCreateMap2.putInt("totalBytesExpectedToSend", (int) j2);
                                    writableMapCreateMap2.putInt("totalBytesSent", i13);
                                    RNFSManager rNFSManager2 = fVar2.f25863b;
                                    rNFSManager2.sendEvent(rNFSManager2.getReactApplicationContext(), "UploadProgress", writableMapCreateMap2);
                                    i12 = i13;
                                } else {
                                    j2 = j;
                                }
                                it2 = it2;
                                j = j2;
                                i11 = i11;
                                fileInputStream = fileInputStream;
                                jCeil = j11;
                            }
                            Iterator it3 = it2;
                            int i14 = i11;
                            FileInputStream fileInputStream2 = fileInputStream;
                            long j12 = j;
                            if (!z10) {
                                dataOutputStream.writeBytes("\r\n");
                            }
                            i11 = i14 + 1;
                            fileInputStream2.close();
                            it2 = it3;
                            j = j12;
                        }
                        if (!z10) {
                            dataOutputStream.writeBytes(str5);
                        }
                        dataOutputStream.flush();
                        dataOutputStream.close();
                        bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(bufferedInputStream));
                            try {
                                WritableMap writableMapCreateMap3 = Arguments.createMap();
                                for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
                                    writableMapCreateMap3.putString(entry.getKey(), entry.getValue().get(0));
                                }
                                StringBuilder sb3 = new StringBuilder();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        String string3 = sb3.toString();
                                        int responseCode = httpURLConnection.getResponseCode();
                                        u uVar = jVar.f25875b;
                                        uVar.f638b = writableMapCreateMap3;
                                        uVar.f639d = string3;
                                        uVar.c = responseCode;
                                        httpURLConnection.disconnect();
                                        dataOutputStream.close();
                                        bufferedInputStream.close();
                                        bufferedReader.close();
                                        return;
                                    }
                                    sb3.append(line);
                                    sb3.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                dataOutputStream = dataOutputStream;
                                httpURLConnection = httpURLConnection;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedReader = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedInputStream = null;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    httpURLConnection = httpURLConnection2;
                    httpURLConnection = httpURLConnection;
                    bufferedInputStream = null;
                    bufferedReader = null;
                    dataOutputStream = null;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
            bufferedInputStream = null;
            bufferedReader = null;
            httpURLConnection = null;
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        this.f25874a = ((i[]) objArr)[0];
        this.f25875b = new u(8, false);
        new Thread(new z(this, 25)).start();
        return this.f25875b;
    }
}
