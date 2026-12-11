package com.aliyun.alink.h2.stream.biz;

import androidx.media3.common.d;
import com.aliyun.alink.h2.api.CompletableListener;
import com.aliyun.alink.h2.api.H2ClientException;
import com.aliyun.alink.h2.api.IotHttp2Client;
import com.aliyun.alink.h2.api.Profile;
import com.aliyun.alink.h2.api.StreamServiceContext;
import com.aliyun.alink.h2.api.StreamWriteContext;
import com.aliyun.alink.h2.connection.Connection;
import com.aliyun.alink.h2.connection.ConnectionStatus;
import com.aliyun.alink.h2.entity.Http2Request;
import com.aliyun.alink.h2.entity.Http2Response;
import com.aliyun.alink.h2.stream.api.CompletableDataListener;
import com.aliyun.alink.h2.stream.api.IDownStreamListener;
import com.aliyun.alink.h2.stream.api.IStreamSender;
import com.aliyun.alink.h2.stream.entity.StreamData;
import com.aliyun.alink.h2.stream.utils.StreamUtil;
import com.aliyun.alink.h2.utils.ThreadPool;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.http2.Http2Stream;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c implements IStreamSender {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IotHttp2Client f15084a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Profile f15087e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicBoolean f15086d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Connection f15088f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15089g = 90000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicBoolean f15085b = new AtomicBoolean(false);
    private AtomicBoolean c = new AtomicBoolean(false);

    public c(Profile profile) {
        this.f15087e = profile;
    }

    @Override // com.aliyun.alink.h2.stream.api.IStreamSender
    public void closeStream(final String str, final Http2Request http2Request, final CompletableListener<Http2Response> completableListener) {
        IotHttp2Client iotHttp2Client;
        com.aliyun.alink.h2.stream.b.a.b("StreamSenderImpl", "closeStream() called with: dataStreamId = [" + str + "], request = [" + http2Request + "], listener = [" + completableListener + "]");
        if (!isConnected()) {
            if (completableListener != null) {
                d.x("not connected.", completableListener);
                return;
            }
            return;
        }
        if (http2Request == null) {
            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "closeStream request is null.");
            if (completableListener != null) {
                d.x("closeStream request is null.", completableListener);
                return;
            }
            return;
        }
        if (this.f15088f == null || (iotHttp2Client = this.f15084a) == null) {
            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "closeStream connection is not created.");
            if (completableListener != null) {
                d.x("closeStream failed. connection not created.", completableListener);
                return;
            }
            return;
        }
        final StreamServiceContext dataStreamContext = StreamUtil.getDataStreamContext(iotHttp2Client.allConnections(), str);
        if (dataStreamContext != null) {
            ThreadPool.submit(new Runnable() { // from class: com.aliyun.alink.h2.stream.biz.c.5
                @Override // java.lang.Runnable
                public void run() {
                    Connection connection = dataStreamContext.getConnection();
                    String serviceName = dataStreamContext.getServiceName();
                    final Http2Headers headers = http2Request.getHeaders();
                    headers.path(StreamUtil.PATH_STREAM_CLOSE + serviceName);
                    headers.set(StreamUtil.DATA_STREAM_ID, str);
                    StreamUtil.removeDataStreamContext(connection, str);
                    c.this.f15084a.sendRequest(connection, http2Request, new com.aliyun.alink.h2.stream.a.a() { // from class: com.aliyun.alink.h2.stream.biz.c.5.1
                        @Override // com.aliyun.alink.h2.stream.a.a
                        public void a(Connection connection2, Http2Stream http2Stream, StreamData streamData) {
                            b bVar = new b(new Http2Response(streamData.getHeaders(), streamData.readAllData()));
                            if (HttpResponseStatus.OK.equals(bVar.getStatus())) {
                                bVar.getHeaders().path(headers.path());
                                CompletableListener completableListener2 = completableListener;
                                if (completableListener2 != null) {
                                    completableListener2.complete(bVar);
                                }
                                com.aliyun.alink.h2.stream.b.a.b("StreamSenderImpl", "close stream success, streamId: " + bVar.a());
                                return;
                            }
                            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "onStreamDataReceived closeStream failed " + bVar);
                            CompletableListener completableListener3 = completableListener;
                            if (completableListener3 != null) {
                                completableListener3.completeExceptionally(new H2ClientException("close stream failed " + bVar));
                            }
                        }

                        @Override // com.aliyun.alink.h2.api.Http2StreamListener
                        public void onStreamError(Connection connection2, Http2Stream http2Stream, IOException iOException) {
                            CompletableListener completableListener2 = completableListener;
                            if (completableListener2 != null) {
                                completableListener2.completeExceptionally(iOException);
                            }
                        }
                    }, new CompletableListener<StreamWriteContext>() { // from class: com.aliyun.alink.h2.stream.biz.c.5.2
                        @Override // com.aliyun.alink.h2.api.CompletableListener
                        public void completeExceptionally(Throwable th) {
                            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "completeExceptionally closeStream failed " + th);
                            CompletableListener completableListener2 = completableListener;
                            if (completableListener2 != null) {
                                completableListener2.completeExceptionally(new H2ClientException("close stream failed " + th));
                            }
                        }

                        @Override // com.aliyun.alink.h2.api.CompletableListener
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void complete(StreamWriteContext streamWriteContext) {
                        }
                    });
                }
            });
            return;
        }
        com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "closeStream StreamServiceContext=null");
        if (completableListener != null) {
            d.x("close stream StreamServiceContext is null.", completableListener);
        }
    }

    @Override // com.aliyun.alink.h2.stream.api.IStreamSender
    public void connect(final CompletableListener completableListener) {
        com.aliyun.alink.h2.stream.b.a.b("StreamSenderImpl", "connect() called started=" + this.f15085b.get() + ", isClosed=" + a());
        if (a() && this.f15085b.compareAndSet(false, true)) {
            ThreadPool.execute(new Runnable() { // from class: com.aliyun.alink.h2.stream.biz.c.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.aliyun.alink.h2.stream.b.a.a("StreamSenderImpl", "connect started=" + c.this.f15085b.get());
                        c cVar = c.this;
                        cVar.f15084a = new IotHttp2Client(cVar.f15087e, 1);
                        Connection connectionRandomConnection = c.this.f15084a.randomConnection();
                        if (connectionRandomConnection == null) {
                            c cVar2 = c.this;
                            cVar2.f15088f = cVar2.f15084a.newConnection();
                            com.aliyun.alink.h2.stream.b.a.a("StreamSenderImpl", "connect new connection " + c.this.f15088f);
                        } else {
                            com.aliyun.alink.h2.stream.b.a.a("StreamSenderImpl", "connect reuse connection " + connectionRandomConnection);
                            c.this.f15088f = connectionRandomConnection;
                        }
                        StreamUtil.setupConnection(c.this.f15088f, null);
                        c.this.f15088f.setStatus(ConnectionStatus.CREATED);
                        c.this.c.set(true);
                        c.this.f15085b.set(false);
                        CompletableListener completableListener2 = completableListener;
                        if (completableListener2 != null) {
                            completableListener2.complete(Boolean.TRUE);
                        }
                    } catch (Exception e10) {
                        c.this.c.set(false);
                        c.this.f15085b.set(false);
                        e10.printStackTrace();
                        CompletableListener completableListener3 = completableListener;
                        if (completableListener3 != null) {
                            completableListener3.completeExceptionally(e10);
                        }
                    }
                }
            });
            return;
        }
        if (this.c.get()) {
            this.f15085b.set(false);
            if (completableListener != null) {
                completableListener.complete(Boolean.TRUE);
                return;
            }
            return;
        }
        com.aliyun.alink.h2.stream.b.a.c("StreamSenderImpl", "is connecting.");
        if (completableListener != null) {
            completableListener.completeExceptionally(new IllegalStateException("H2 is connecting."));
        }
    }

    @Override // com.aliyun.alink.h2.stream.api.IStreamSender
    public void disconnect(final CompletableListener completableListener) {
        com.aliyun.alink.h2.stream.b.a.b("StreamSenderImpl", "disconnect() called");
        this.f15085b.set(false);
        this.c.set(false);
        this.f15086d.set(false);
        ThreadPool.execute(new Runnable() { // from class: com.aliyun.alink.h2.stream.biz.c.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (c.this.f15084a != null) {
                        c.this.f15084a.shutdown();
                        c.this.f15084a = null;
                    }
                    CompletableListener completableListener2 = completableListener;
                    if (completableListener2 != null) {
                        completableListener2.complete(Boolean.TRUE);
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                    CompletableListener completableListener3 = completableListener;
                    if (completableListener3 != null) {
                        completableListener3.completeExceptionally(e10);
                    }
                } catch (Throwable th) {
                    CompletableListener completableListener4 = completableListener;
                    if (completableListener4 != null) {
                        completableListener4.completeExceptionally(th);
                    }
                }
            }
        });
    }

    @Override // com.aliyun.alink.h2.stream.api.IStreamSender
    public ConnectionStatus getState() {
        Connection connection = this.f15088f;
        return connection == null ? ConnectionStatus.CLOSED : connection.getStatus();
    }

    @Override // com.aliyun.alink.h2.stream.api.IStreamSender
    public boolean isConnected() {
        Connection connection = this.f15088f;
        if (connection != null && connection.getStatus() != ConnectionStatus.CLOSED) {
            return (!this.c.get() || this.f15084a == null || this.f15088f == null) ? false : true;
        }
        this.c.set(false);
        return false;
    }

    @Override // com.aliyun.alink.h2.stream.api.IStreamSender
    public void openStream(String str, Http2Request http2Request, final CompletableListener<Http2Response> completableListener) {
        if (a(str, http2Request, completableListener)) {
            if (this.f15086d.compareAndSet(false, true)) {
                http2Request.getHeaders().add(this.f15084a.authHeader());
                a(str, http2Request, this.f15088f, new CompletableListener<Http2Response>() { // from class: com.aliyun.alink.h2.stream.biz.c.3
                    @Override // com.aliyun.alink.h2.api.CompletableListener
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void complete(Http2Response http2Response) {
                        com.aliyun.alink.h2.stream.b.a.a("StreamSenderImpl", "openStream complete() called with: result = [" + http2Response + "]");
                        c.this.f15086d.set(false);
                        CompletableListener completableListener2 = completableListener;
                        if (completableListener2 != null) {
                            completableListener2.complete(http2Response);
                        }
                    }

                    @Override // com.aliyun.alink.h2.api.CompletableListener
                    public void completeExceptionally(Throwable th) {
                        com.aliyun.alink.h2.stream.b.a.a("StreamSenderImpl", "openStream completeExceptionally() called with: throwable = [" + th + "]");
                        c.this.f15086d.set(false);
                        CompletableListener completableListener2 = completableListener;
                        if (completableListener2 != null) {
                            completableListener2.completeExceptionally(th);
                        }
                    }
                });
            } else if (completableListener != null) {
                d.x("Pls wait until last openStream finish.", completableListener);
            }
        }
    }

    @Override // com.aliyun.alink.h2.stream.api.IStreamSender
    public void sendStream(final String str, final Http2Request http2Request, final IDownStreamListener iDownStreamListener, final CompletableListener<StreamWriteContext> completableListener) {
        IotHttp2Client iotHttp2Client;
        com.aliyun.alink.h2.stream.b.a.b("StreamSenderImpl", "sendStream() called with: dataStreamId = [" + str + "], request = [" + http2Request + "], downStreamListener = [" + iDownStreamListener + "], completableListener = [" + completableListener + "]");
        if (!isConnected()) {
            if (completableListener != null) {
                d.x("not connected.", completableListener);
                return;
            }
            return;
        }
        if (http2Request == null) {
            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "sendStream request is null.");
            if (completableListener != null) {
                d.x("sendStream request is null.", completableListener);
                return;
            }
            return;
        }
        if (this.f15088f == null || (iotHttp2Client = this.f15084a) == null) {
            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "sendStream connection is not created.");
            if (completableListener != null) {
                d.x("sendStream failed. connection not created.", completableListener);
                return;
            }
            return;
        }
        final StreamServiceContext dataStreamContext = StreamUtil.getDataStreamContext(iotHttp2Client.allConnections(), str);
        if (dataStreamContext != null) {
            ThreadPool.submit(new Runnable() { // from class: com.aliyun.alink.h2.stream.biz.c.4
                @Override // java.lang.Runnable
                public void run() {
                    Connection connection = dataStreamContext.getConnection();
                    String serviceName = dataStreamContext.getServiceName();
                    Http2Headers headers = http2Request.getHeaders();
                    headers.path(StreamUtil.PATH_STREAM_SEND + serviceName);
                    headers.set(StreamUtil.DATA_STREAM_ID, str);
                    c.this.f15084a.sendRequest(connection, http2Request, new a(iDownStreamListener), completableListener);
                }
            });
            return;
        }
        com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "sendStream StreamServiceContext=null");
        if (completableListener != null) {
            d.x("send stream StreamServiceContext is null.", completableListener);
        }
    }

    @Override // com.aliyun.alink.h2.stream.api.IH2FileManager
    public void setDataFragmentSendTimeout(int i3) {
        if (i3 < 90000) {
            this.f15089g = 90000;
        } else {
            this.f15089g = i3;
        }
        StringBuilder sbP = D0.c.p(i3, "setFragmentSendTimeout() called with: timeout = [", ", sendTimeout=");
        sbP.append(this.f15089g);
        sbP.append("]");
        com.aliyun.alink.h2.stream.b.a.a("StreamSenderImpl", sbP.toString());
    }

    @Override // com.aliyun.alink.h2.stream.api.IH2FileManager
    public void upload(final String str, final String str2, final Http2Request http2Request, CompletableListener<Http2Response> completableListener) {
        final CompletableListener<Http2Response> completableListener2;
        if (!isConnected()) {
            if (completableListener != null) {
                d.x("not connected.", completableListener);
                return;
            }
            return;
        }
        if (str2 == null || str2.isEmpty()) {
            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "upload file failed path is null.");
            if (completableListener != null) {
                d.x("file path is null.", completableListener);
                return;
            }
            return;
        }
        if (http2Request == null) {
            com.aliyun.alink.h2.stream.b.a.c("StreamSenderImpl", "upload file request is null.");
            if (completableListener != null) {
                d.x("request is null.", completableListener);
                return;
            }
            return;
        }
        try {
            completableListener2 = completableListener;
            try {
                ThreadPool.submit(new Runnable() { // from class: com.aliyun.alink.h2.stream.biz.c.8
                    @Override // java.lang.Runnable
                    public void run() {
                        FileManager fileManager = new FileManager();
                        fileManager.a(c.this.f15089g);
                        fileManager.a(c.this.f15084a, str2, str, "", http2Request, completableListener2, FileManager.Type.ONCEHEAD, 0);
                    }
                });
            } catch (Exception e10) {
                e = e10;
                Exception exc = e;
                com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "upload failed exception=" + exc);
                exc.printStackTrace();
                if (completableListener2 != null) {
                    completableListener2.completeExceptionally(exc);
                }
            }
        } catch (Exception e11) {
            e = e11;
            completableListener2 = completableListener;
        }
    }

    @Override // com.aliyun.alink.h2.stream.api.IH2FileManager
    public void uploadFile(String str, final Http2Request http2Request, final String str2, final CompletableDataListener<Http2Response> completableDataListener) {
        if (a(str, http2Request, str2, completableDataListener)) {
            http2Request.getHeaders().add(this.f15084a.authHeader());
            a(str, http2Request, this.f15088f, new CompletableListener<Http2Response>() { // from class: com.aliyun.alink.h2.stream.biz.c.9
                @Override // com.aliyun.alink.h2.api.CompletableListener
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void complete(Http2Response http2Response) {
                    com.aliyun.alink.h2.stream.b.a.a("StreamSenderImpl", "openStream complete() called with: result = [" + http2Response + "]");
                    String dataStreamId = StreamUtil.getDataStreamId(http2Response.getHeaders());
                    String fileUploadId = StreamUtil.getFileUploadId(http2Request.getHeaders());
                    int iC = (fileUploadId == null || fileUploadId.isEmpty()) ? 0 : c.this.c(StreamUtil.getNextAppendPosition(http2Response.getHeaders()));
                    String fileUploadId2 = StreamUtil.getFileUploadId(http2Response.getHeaders());
                    http2Request.getHeaders().clear();
                    CompletableDataListener completableDataListener2 = completableDataListener;
                    if (completableDataListener2 != null) {
                        completableDataListener2.callBack(fileUploadId2);
                    }
                    c.this.a(str2, dataStreamId, fileUploadId2, iC, http2Request, completableDataListener);
                }

                @Override // com.aliyun.alink.h2.api.CompletableListener
                public void completeExceptionally(Throwable th) {
                    com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "openStream completeExceptionally() called with: throwable = [" + th + "]");
                    CompletableDataListener completableDataListener2 = completableDataListener;
                    if (completableDataListener2 != null) {
                        completableDataListener2.completeExceptionally(th);
                    }
                }
            });
        }
    }

    private boolean b(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return new File(str).length() >= 1;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c(String str) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    return Integer.parseInt(str);
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    private boolean a() {
        return getState() == ConnectionStatus.CLOSED;
    }

    private void a(final String str, final Http2Request http2Request, final Connection connection, final CompletableListener<Http2Response> completableListener) {
        if (isConnected()) {
            ThreadPool.submit(new Runnable() { // from class: com.aliyun.alink.h2.stream.biz.c.7
                @Override // java.lang.Runnable
                public void run() {
                    final Http2Headers headers = http2Request.getHeaders();
                    headers.path(StreamUtil.PATH_STREAM_OPEN + str);
                    c.this.f15084a.sendRequest(connection, http2Request, new com.aliyun.alink.h2.stream.a.a() { // from class: com.aliyun.alink.h2.stream.biz.c.7.1
                        @Override // com.aliyun.alink.h2.stream.a.a
                        public void a(Connection connection2, Http2Stream http2Stream, StreamData streamData) {
                            b bVar = new b(new Http2Response(streamData.getHeaders(), streamData.readAllData()));
                            if (!HttpResponseStatus.OK.equals(bVar.getStatus())) {
                                com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "onStreamDataReceived openStream failed " + bVar);
                                CompletableListener completableListener2 = completableListener;
                                if (completableListener2 != null) {
                                    completableListener2.completeExceptionally(new H2ClientException("open stream failed " + bVar));
                                    return;
                                }
                                return;
                            }
                            connection2.setStatus(ConnectionStatus.AUTHORIZED);
                            bVar.getHeaders().path(headers.path());
                            StreamUtil.putDataStreamContext(connection2, bVar.a(), new StreamServiceContext(connection2, bVar, str));
                            CompletableListener completableListener3 = completableListener;
                            if (completableListener3 != null) {
                                completableListener3.complete(bVar);
                            }
                            com.aliyun.alink.h2.stream.b.a.b("StreamSenderImpl", "open stream success, streamId: " + bVar.a());
                        }

                        @Override // com.aliyun.alink.h2.api.Http2StreamListener
                        public void onStreamError(Connection connection2, Http2Stream http2Stream, IOException iOException) {
                            CompletableListener completableListener2 = completableListener;
                            if (completableListener2 != null) {
                                completableListener2.completeExceptionally(iOException);
                            }
                        }
                    }, new CompletableListener<StreamWriteContext>() { // from class: com.aliyun.alink.h2.stream.biz.c.7.2
                        @Override // com.aliyun.alink.h2.api.CompletableListener
                        public void completeExceptionally(Throwable th) {
                            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "completeExceptionally openStream failed " + th);
                            CompletableListener completableListener2 = completableListener;
                            if (completableListener2 != null) {
                                completableListener2.completeExceptionally(new H2ClientException("open stream failed " + th));
                            }
                        }

                        @Override // com.aliyun.alink.h2.api.CompletableListener
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void complete(StreamWriteContext streamWriteContext) {
                        }
                    });
                }
            });
        } else if (completableListener != null) {
            d.x("not connected.", completableListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final String str2, final String str3, final int i3, final Http2Request http2Request, final CompletableListener<Http2Response> completableListener) {
        if (http2Request == null) {
            com.aliyun.alink.h2.stream.b.a.c("StreamSenderImpl", "uploadFile file request is null.");
            if (completableListener != null) {
                d.x("request is null.", completableListener);
                return;
            }
            return;
        }
        try {
            ThreadPool.submit(new Runnable() { // from class: com.aliyun.alink.h2.stream.biz.c.10
                @Override // java.lang.Runnable
                public void run() {
                    FileManager fileManager = new FileManager();
                    fileManager.a(c.this.f15089g);
                    fileManager.a(c.this.f15084a, str, str2, str3, http2Request, new CompletableListener<Http2Response>() { // from class: com.aliyun.alink.h2.stream.biz.c.10.1
                        @Override // com.aliyun.alink.h2.api.CompletableListener
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void complete(Http2Response http2Response) {
                            if (http2Request.isEndOfStream()) {
                                http2Request.getHeaders().clear();
                                AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                                c.this.a(str2, str3, http2Request, (CompletableListener<Http2Response>) completableListener);
                            }
                        }

                        @Override // com.aliyun.alink.h2.api.CompletableListener
                        public void completeExceptionally(Throwable th) {
                            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "uploadFile failed exception=" + th);
                            CompletableListener completableListener2 = completableListener;
                            if (completableListener2 != null) {
                                completableListener2.completeExceptionally(th);
                            }
                            http2Request.getHeaders().clear();
                            http2Request.setEndOfStream(true);
                            AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                            c.this.a(str2, str3, http2Request, (CompletableListener<Http2Response>) null);
                        }
                    }, FileManager.Type.REPEATEDLYHEAD, i3);
                }
            });
        } catch (Exception e10) {
            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "upload failed exception=" + e10);
            e10.printStackTrace();
            if (completableListener != null) {
                completableListener.completeExceptionally(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final String str2, final Http2Request http2Request, final CompletableListener<Http2Response> completableListener) {
        com.aliyun.alink.h2.stream.b.a.b("StreamSenderImpl", "closeStream() called with: dataStreamId = [" + str + "], request = [" + http2Request + "], listener = [" + completableListener + "]");
        if (http2Request == null) {
            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "closeStream request is null.");
            if (completableListener != null) {
                d.x("closeStream request is null.", completableListener);
                return;
            }
            return;
        }
        final StreamServiceContext dataStreamContext = StreamUtil.getDataStreamContext(this.f15084a.allConnections(), str);
        if (dataStreamContext == null) {
            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "closeStream StreamServiceContext=null");
            if (completableListener != null) {
                d.x("close stream StreamServiceContext is null.", completableListener);
                return;
            }
            return;
        }
        ThreadPool.submit(new Runnable() { // from class: com.aliyun.alink.h2.stream.biz.c.2
            @Override // java.lang.Runnable
            public void run() {
                Connection connection = dataStreamContext.getConnection();
                String serviceName = dataStreamContext.getServiceName();
                final Http2Headers headers = http2Request.getHeaders();
                headers.path(StreamUtil.PATH_STREAM_CLOSE + serviceName);
                headers.set(StreamUtil.DATA_STREAM_ID, str);
                headers.set(StreamUtil.FILE_UPLOAD_ID, str2);
                StreamUtil.removeDataStreamContext(connection, str);
                c.this.f15084a.sendRequest(connection, http2Request, new com.aliyun.alink.h2.stream.a.a() { // from class: com.aliyun.alink.h2.stream.biz.c.2.1
                    @Override // com.aliyun.alink.h2.stream.a.a
                    public void a(Connection connection2, Http2Stream http2Stream, StreamData streamData) {
                        b bVar = new b(new Http2Response(streamData.getHeaders(), streamData.readAllData()));
                        if (HttpResponseStatus.OK.equals(bVar.getStatus())) {
                            bVar.getHeaders().path(headers.path());
                            CompletableListener completableListener2 = completableListener;
                            if (completableListener2 != null) {
                                completableListener2.complete(bVar);
                            }
                            com.aliyun.alink.h2.stream.b.a.b("StreamSenderImpl", "close stream success, streamId: " + bVar.a());
                            return;
                        }
                        com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "onStreamDataReceived closeStream failed " + bVar);
                        CompletableListener completableListener3 = completableListener;
                        if (completableListener3 != null) {
                            completableListener3.completeExceptionally(new H2ClientException("close stream failed " + bVar));
                        }
                    }

                    @Override // com.aliyun.alink.h2.api.Http2StreamListener
                    public void onStreamError(Connection connection2, Http2Stream http2Stream, IOException iOException) {
                        CompletableListener completableListener2 = completableListener;
                        if (completableListener2 != null) {
                            completableListener2.completeExceptionally(iOException);
                        }
                    }
                }, new CompletableListener<StreamWriteContext>() { // from class: com.aliyun.alink.h2.stream.biz.c.2.2
                    @Override // com.aliyun.alink.h2.api.CompletableListener
                    public void completeExceptionally(Throwable th) {
                        com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "completeExceptionally closeStream failed " + th);
                        CompletableListener completableListener2 = completableListener;
                        if (completableListener2 != null) {
                            completableListener2.completeExceptionally(new H2ClientException("close stream failed " + th));
                        }
                    }

                    @Override // com.aliyun.alink.h2.api.CompletableListener
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void complete(StreamWriteContext streamWriteContext) {
                    }
                });
            }
        });
    }

    private boolean a(String str, Http2Request http2Request, CompletableListener<Http2Response> completableListener) {
        com.aliyun.alink.h2.stream.b.a.b("StreamSenderImpl", "openStreamThenUploadFile() called with: serviceName = [" + str + "], request = [" + http2Request + "], listener = [" + completableListener + "]");
        try {
            StreamUtil.checkServiceName(str);
            if (!isConnected()) {
                if (completableListener != null) {
                    d.x("not connected.", completableListener);
                }
                return false;
            }
            if (http2Request == null) {
                com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "openStream streamRequest is null.");
                if (completableListener != null) {
                    d.x("openStream request is null.", completableListener);
                }
                return false;
            }
            if (this.f15088f != null && this.f15084a != null) {
                return true;
            }
            com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "openStream connection is not created.");
            if (completableListener != null) {
                d.x("openStream failed. connection not created.", completableListener);
            }
            return false;
        } catch (Exception e10) {
            e10.printStackTrace();
            if (completableListener != null) {
                completableListener.completeExceptionally(e10);
            }
            return false;
        }
    }

    private boolean a(String str, Http2Request http2Request, String str2, CompletableListener<Http2Response> completableListener) {
        com.aliyun.alink.h2.stream.b.a.b("StreamSenderImpl", "checkOpenStreamAndUploadCondition() called with: serviceName = [" + str + "], request = [" + http2Request + "], listener = [" + completableListener + "]");
        if (!a(str, http2Request, completableListener)) {
            return false;
        }
        if (str2 != null && !str2.isEmpty()) {
            if (!a(str2)) {
                if (completableListener != null) {
                    d.x("fileUpdate failed file path invalid.", completableListener);
                }
                return false;
            }
            if (b(str2)) {
                return true;
            }
            if (completableListener != null) {
                d.x("uploadFile failed file data size empty.", completableListener);
            }
            return false;
        }
        com.aliyun.alink.h2.stream.b.a.d("StreamSenderImpl", "upload file failed path is null.");
        if (completableListener != null) {
            d.x("file path is null.", completableListener);
        }
        return false;
    }

    public boolean a(String str) {
        if (str != null && !str.isEmpty()) {
            try {
                return new File(str).exists();
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
