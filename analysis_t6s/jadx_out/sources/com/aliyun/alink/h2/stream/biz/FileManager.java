package com.aliyun.alink.h2.stream.biz;

import androidx.media3.common.d;
import com.aliyun.alink.h2.api.CompletableListener;
import com.aliyun.alink.h2.api.H2ClientException;
import com.aliyun.alink.h2.api.IotHttp2Client;
import com.aliyun.alink.h2.api.StreamServiceContext;
import com.aliyun.alink.h2.api.StreamWriteContext;
import com.aliyun.alink.h2.connection.Connection;
import com.aliyun.alink.h2.entity.Http2Request;
import com.aliyun.alink.h2.entity.Http2Response;
import com.aliyun.alink.h2.stream.entity.StreamData;
import com.aliyun.alink.h2.stream.utils.StreamUtil;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.http2.Http2Stream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class FileManager {
    private int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15076d = 90000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AtomicBoolean f15077e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f15078f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CompletableListener<Http2Response> f15079g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.aliyun.alink.h2.stream.a.a f15074a = new com.aliyun.alink.h2.stream.a.a() { // from class: com.aliyun.alink.h2.stream.biz.FileManager.1
        @Override // com.aliyun.alink.h2.stream.a.a
        public void a(Connection connection, Http2Stream http2Stream, StreamData streamData) {
            com.aliyun.alink.h2.stream.b.a.a("FileManager", "onStreamDataReceived() called with: connection = [" + connection + "], stream = [" + http2Stream + "], streamData = [" + streamData + "]");
            FileManager.this.f15077e.set(true);
            synchronized (FileManager.this.f15078f) {
                FileManager.this.f15078f.notify();
                com.aliyun.alink.h2.stream.b.a.a("FileManager", "notify");
            }
            b bVar = new b(new Http2Response(streamData.getHeaders(), streamData.readAllData()));
            if (HttpResponseStatus.OK.equals(bVar.getStatus())) {
                if (FileManager.this.f15079g != null) {
                    FileManager.this.f15079g.complete(bVar);
                }
                com.aliyun.alink.h2.stream.b.a.b("FileManager", "upload file stream success, streamId: " + bVar.a());
                return;
            }
            com.aliyun.alink.h2.stream.b.a.d("FileManager", "upload file stream failed, response=" + bVar);
            if (FileManager.this.f15079g != null) {
                FileManager.this.f15079g.completeExceptionally(new IllegalStateException("upload file failed " + bVar));
            }
        }

        @Override // com.aliyun.alink.h2.api.Http2StreamListener
        public void onStreamError(Connection connection, Http2Stream http2Stream, IOException iOException) {
            com.aliyun.alink.h2.stream.b.a.c("FileManager", "onStreamError() called with: connection = [" + connection + "], http2Stream = [" + http2Stream + "], e = [" + iOException + "]");
            FileManager.this.c = 0;
            if (FileManager.this.f15077e.compareAndSet(false, true) && FileManager.this.f15079g != null) {
                com.aliyun.alink.h2.stream.b.a.d("FileManager", "uploadFile onStreamError " + iOException);
                FileManager.this.f15079g.completeExceptionally(iOException);
            }
            synchronized (FileManager.this.f15078f) {
                FileManager.this.f15078f.notify();
                com.aliyun.alink.h2.stream.b.a.a("FileManager", "notify");
            }
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CompletableListener<StreamWriteContext> f15075b = new CompletableListener<StreamWriteContext>() { // from class: com.aliyun.alink.h2.stream.biz.FileManager.2
        @Override // com.aliyun.alink.h2.api.CompletableListener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void complete(StreamWriteContext streamWriteContext) {
            com.aliyun.alink.h2.stream.b.a.a("FileManager", "complete() called with: streamWriteContext = [" + streamWriteContext + "]");
            if (streamWriteContext != null && FileManager.this.c == 0 && streamWriteContext.getStream() != null && streamWriteContext.getStream().id() != 0) {
                FileManager.this.c = streamWriteContext.getStream().id();
            }
            synchronized (FileManager.this.f15078f) {
                FileManager.this.f15078f.notify();
                com.aliyun.alink.h2.stream.b.a.a("FileManager", "notify");
            }
        }

        @Override // com.aliyun.alink.h2.api.CompletableListener
        public void completeExceptionally(Throwable th) {
            if (FileManager.this.f15077e.compareAndSet(false, true) && FileManager.this.f15079g != null) {
                com.aliyun.alink.h2.stream.b.a.d("FileManager", "sendFile completeExceptionally throwable=" + th);
                FileManager.this.f15079g.completeExceptionally(th);
            }
            FileManager.this.c = 0;
            synchronized (FileManager.this.f15078f) {
                FileManager.this.f15078f.notify();
                com.aliyun.alink.h2.stream.b.a.a("FileManager", "notify");
            }
            com.aliyun.alink.h2.stream.b.a.d("FileManager", "completeExceptionally() called with: throwable = [" + th + "]");
        }
    };

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum Type {
        ONCEHEAD,
        REPEATEDLYHEAD
    }

    public void a(int i3) {
        if (i3 < 90000) {
            this.f15076d = 90000;
        } else {
            this.f15076d = i3;
        }
        StringBuilder sbP = D0.c.p(i3, "setFragmentSendTimeout() called with: timeout = [", ", sendTimeout=");
        sbP.append(this.f15076d);
        sbP.append("]");
        com.aliyun.alink.h2.stream.b.a.a("FileManager", sbP.toString());
    }

    public void a(IotHttp2Client iotHttp2Client, String str, String str2, String str3, Http2Request http2Request, CompletableListener<Http2Response> completableListener, Type type, int i3) {
        int i10;
        int i11;
        int i12;
        String str4 = str2;
        if (str != null && !str.isEmpty()) {
            this.f15079g = completableListener;
            boolean z10 = false;
            FileInputStream fileInputStream = null;
            try {
                try {
                    try {
                        FileInputStream fileInputStream2 = new FileInputStream(str);
                        try {
                            int iAvailable = fileInputStream2.available();
                            if (iAvailable < 1) {
                                com.aliyun.alink.h2.stream.b.a.d("FileManager", "uploadFile failed file data size empty.");
                                if (completableListener != null) {
                                    completableListener.completeExceptionally(new H2ClientException("inputstream data size empty."));
                                }
                                this.f15077e.set(true);
                                this.c = 0;
                                fileInputStream2.close();
                                return;
                            }
                            com.aliyun.alink.h2.stream.b.a.a("FileManager", "upload fileSzie = " + iAvailable);
                            byte[] bArr = new byte[524288];
                            StreamServiceContext dataStreamContext = StreamUtil.getDataStreamContext(iotHttp2Client.allConnections(), str4);
                            if (dataStreamContext == null) {
                                com.aliyun.alink.h2.stream.b.a.d("FileManager", "uploadFile failed StreamServiceContext is null.");
                                if (completableListener != null) {
                                    completableListener.completeExceptionally(new H2ClientException("uploadFile error, StreamServiceContext=null."));
                                }
                                this.f15077e.set(true);
                                this.c = 0;
                                fileInputStream2.close();
                                return;
                            }
                            Connection connection = dataStreamContext.getConnection();
                            String serviceName = dataStreamContext.getServiceName();
                            Http2Headers headers = http2Request.getHeaders();
                            headers.path(StreamUtil.PATH_STREAM_SEND + serviceName);
                            headers.set(StreamUtil.DATA_STREAM_ID, str4);
                            if (i3 != 0) {
                                iAvailable -= i3;
                            }
                            headers.set(StreamUtil.CONTENT_LENGTH, String.valueOf(iAvailable));
                            if (type != Type.ONCEHEAD && str3 != null && !str3.isEmpty()) {
                                headers.set(StreamUtil.FILE_UPLOAD_ID, str3);
                            }
                            this.f15077e.set(false);
                            if (i3 != 0) {
                                fileInputStream2.skip(i3);
                            }
                            int i13 = 0;
                            while (true) {
                                int i14 = fileInputStream2.read(bArr);
                                if (i14 != -1 && this.f15077e.compareAndSet(z10, z10)) {
                                    StreamUtil.getDataStreamContext(connection, str4);
                                    com.aliyun.alink.h2.stream.b.a.a("FileManager", "toSend readSize=" + i14);
                                    i10 = i13 + i14;
                                    http2Request.setEndOfStream(z10);
                                    if (i10 >= iAvailable) {
                                        http2Request.setEndOfStream(true);
                                    } else {
                                        http2Request.setEndOfStream(z10);
                                    }
                                    http2Request.setContent(i14 < 524288 ? Arrays.copyOf(bArr, i14) : bArr);
                                    if (type == Type.ONCEHEAD && (i12 = this.c) != 0) {
                                        http2Request.setH2StreamId(i12);
                                    }
                                    int i15 = this.f15076d;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    com.aliyun.alink.h2.stream.b.a.a("FileManager", "waitTime=" + jCurrentTimeMillis);
                                    synchronized (this.f15078f) {
                                        try {
                                            i11 = iAvailable;
                                            iotHttp2Client.sendRequest(connection, http2Request, this.f15074a, this.f15075b);
                                            long j = i15;
                                            this.f15078f.wait(j);
                                            com.aliyun.alink.h2.stream.b.a.a("FileManager", "interval=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                            if ((System.currentTimeMillis() - jCurrentTimeMillis) + 100 > j) {
                                                this.f15077e.set(true);
                                                if (completableListener != null) {
                                                    completableListener.completeExceptionally(new H2ClientException("send File timeout > " + i15 + " no response."));
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    break;
                                }
                                break;
                                str4 = str2;
                                i13 = i10;
                                iAvailable = i11;
                                z10 = false;
                            }
                            this.f15077e.set(true);
                            this.c = 0;
                            fileInputStream2.close();
                        } catch (IOException e10) {
                            e = e10;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            com.aliyun.alink.h2.stream.b.a.d("FileManager", "uploadFile failed e=" + e);
                            if (completableListener != null) {
                                completableListener.completeExceptionally(e);
                            }
                            this.f15077e.set(true);
                            this.c = 0;
                            if (fileInputStream == null) {
                                return;
                            }
                            fileInputStream.close();
                        } catch (Exception e11) {
                            e = e11;
                            fileInputStream = fileInputStream2;
                            e.printStackTrace();
                            com.aliyun.alink.h2.stream.b.a.d("FileManager", "uploadFile failed e=" + e);
                            if (completableListener != null) {
                                completableListener.completeExceptionally(e);
                            }
                            this.f15077e.set(true);
                            this.c = 0;
                            if (fileInputStream == null) {
                                return;
                            }
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream2;
                            com.aliyun.alink.h2.stream.b.a.d("FileManager", "uploadFile failed e=" + th);
                            th.printStackTrace();
                            if (completableListener != null) {
                                completableListener.completeExceptionally(th);
                            }
                            this.f15077e.set(true);
                            this.c = 0;
                            if (fileInputStream == null) {
                                return;
                            }
                            fileInputStream.close();
                        }
                    } catch (Throwable th3) {
                        try {
                            this.f15077e.set(true);
                            this.c = 0;
                            if (0 != 0) {
                                fileInputStream.close();
                                throw th3;
                            }
                            throw th3;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            throw th3;
                        } catch (Exception e13) {
                            e13.printStackTrace();
                            throw th3;
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                            throw th3;
                        }
                    }
                } catch (IOException e14) {
                    e = e14;
                } catch (Exception e15) {
                    e = e15;
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (IOException e16) {
                e16.printStackTrace();
            } catch (Exception e17) {
                e17.printStackTrace();
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
        } else {
            com.aliyun.alink.h2.stream.b.a.d("FileManager", "uploadFile failed path is null.");
            if (completableListener != null) {
                d.x("file path is null.", completableListener);
            }
        }
    }
}
