package com.aliyun.alink.h2.api;

import androidx.media3.common.d;
import com.aliyun.alink.h2.a.a;
import com.aliyun.alink.h2.connection.Connection;
import com.aliyun.alink.h2.connection.ConnectionStatus;
import com.aliyun.alink.h2.connection.b;
import com.aliyun.alink.h2.connection.c;
import com.aliyun.alink.h2.entity.Http2Request;
import com.aliyun.alink.h2.netty.g;
import com.aliyun.alink.h2.stream.utils.StreamUtil;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import io.netty.handler.codec.http2.DefaultHttp2Headers;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.http2.Http2Settings;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class IotHttp2Client {
    public static final int CONNECTION_COUNT_UNLIMITED = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long[] f14959b = {0, 1000, OkHttpUtils.DEFAULT_MILLISECONDS, 60000, 600000};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SocketAddress f14960a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ScheduledExecutorService f14963f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f14965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f14966i;
    private int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AtomicInteger f14961d = new AtomicInteger(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AtomicBoolean f14964g = new AtomicBoolean(false);
    private b j = new b() { // from class: com.aliyun.alink.h2.api.IotHttp2Client.1
        @Override // com.aliyun.alink.h2.connection.b
        public void onSettingReceive(Connection connection, Http2Settings http2Settings) {
            if (http2Settings.containsKey('c')) {
                int iIntValue = http2Settings.getIntValue('c').intValue();
                if (IotHttp2Client.this.f14962e != -1 && IotHttp2Client.this.f14962e >= 0) {
                    iIntValue = Math.min(IotHttp2Client.this.f14962e, iIntValue);
                    com.aliyun.alink.h2.b.a.b("IotHttp2Client", "maxConnectionCount: " + IotHttp2Client.this.f14962e + ", server setting: " + iIntValue);
                }
                IotHttp2Client.this.f14961d.set(iIntValue);
                com.aliyun.alink.h2.b.a.b("IotHttp2Client", "receive setting, connection: " + connection + ", subscription count : " + IotHttp2Client.this.f14961d);
            }
        }

        @Override // com.aliyun.alink.h2.connection.b
        public void onStatusChange(ConnectionStatus connectionStatus, Connection connection) {
            com.aliyun.alink.h2.b.a.b("IotHttp2Client", "connection status changed, connection: " + connection + ", status: " + connectionStatus);
            ConnectionStatus connectionStatus2 = ConnectionStatus.AUTHORIZED;
            if (connectionStatus == connectionStatus2 && IotHttp2Client.this.f14964g.compareAndSet(false, true) && IotHttp2Client.this.f14963f != null) {
                IotHttp2Client.this.f14963f.scheduleWithFixedDelay(new Runnable() { // from class: com.aliyun.alink.h2.api.IotHttp2Client.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IotHttp2Client.this.a();
                    }
                }, OkHttpUtils.DEFAULT_MILLISECONDS, OkHttpUtils.DEFAULT_MILLISECONDS, TimeUnit.MILLISECONDS);
            }
            if (connection.getStatus() == connectionStatus2 && connectionStatus == ConnectionStatus.CLOSED) {
                IotHttp2Client.this.f14963f.submit(new Runnable() { // from class: com.aliyun.alink.h2.api.IotHttp2Client.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        IotHttp2Client.this.a();
                    }
                });
            }
        }
    };

    public IotHttp2Client(Profile profile, int i3) {
        this.f14962e = -1;
        this.f14960a = new InetSocketAddress(profile.getHost(), profile.getPort());
        com.aliyun.alink.h2.connection.a.b bVar = new com.aliyun.alink.h2.connection.a.b(true, profile.getHeartBeatInterval(), profile.getHeartBeatTimeOut());
        this.f14965h = bVar;
        bVar.a(this.j);
        this.f14962e = i3;
        this.f14963f = new ScheduledThreadPoolExecutor(1, new g().a(true).a("iot-client-thread-%d").a());
        this.f14966i = com.aliyun.alink.h2.a.b.a(profile);
    }

    public void addConnectionListener(b bVar) {
        this.f14965h.a(bVar);
    }

    public List<Connection> allConnections() {
        return this.f14965h.a();
    }

    public Http2Headers authHeader() {
        DefaultHttp2Headers defaultHttp2Headers = new DefaultHttp2Headers();
        Map<String, String> mapA = this.f14966i.a();
        if (mapA != null) {
            for (Map.Entry<String, String> entry : mapA.entrySet()) {
                defaultHttp2Headers.set("x-auth-" + entry.getKey(), entry.getValue());
            }
        }
        return defaultHttp2Headers;
    }

    public Connection newConnection() {
        return this.f14965h.a(this.f14960a);
    }

    public Connection randomConnection() {
        List<Connection> listAllConnections = allConnections();
        ArrayList arrayList = new ArrayList();
        if (listAllConnections == null || listAllConnections.isEmpty()) {
            return null;
        }
        for (int i3 = 0; i3 < listAllConnections.size(); i3++) {
            Connection connection = listAllConnections.get(i3);
            if (connection != null && connection.isAuthorized()) {
                arrayList.add(connection);
            }
        }
        return (Connection) arrayList.get(new Random().nextInt(arrayList.size()));
    }

    public void removeConnectionListener(b bVar) {
        this.f14965h.b(bVar);
    }

    public void sendRequest(Connection connection, Http2Request http2Request, Http2StreamListener http2StreamListener, final CompletableListener<StreamWriteContext> completableListener) {
        if (http2Request == null) {
            if (completableListener != null) {
                d.x("param request is invalid.", completableListener);
                return;
            }
            return;
        }
        final boolean zIsEndOfStream = http2Request.isEndOfStream();
        final byte[] content = http2Request.getContent();
        Http2Headers headers = http2Request.getHeaders();
        int length = content != null ? content.length : 0;
        if (!headers.contains(StreamUtil.CONTENT_LENGTH)) {
            headers.set(StreamUtil.CONTENT_LENGTH, String.valueOf(length));
        }
        if (http2Request.getH2StreamId() == 0) {
            final boolean z10 = (content == null || content.length < 1) && zIsEndOfStream;
            connection.writeHeaders(headers, z10, http2StreamListener, new CompletableListener<StreamWriteContext>() { // from class: com.aliyun.alink.h2.api.IotHttp2Client.2
                @Override // com.aliyun.alink.h2.api.CompletableListener
                public void completeExceptionally(Throwable th) {
                    CompletableListener completableListener2;
                    com.aliyun.alink.h2.b.a.a("IotHttp2Client", "sendAsync completeExceptionally() called with: throwable = [" + th + "]");
                    if (!z10 || (completableListener2 = completableListener) == null) {
                        return;
                    }
                    completableListener2.completeExceptionally(th);
                }

                @Override // com.aliyun.alink.h2.api.CompletableListener
                public void complete(StreamWriteContext streamWriteContext) {
                    StringBuilder sb2 = new StringBuilder("sendAsync complete() called with: result = [");
                    sb2.append(streamWriteContext);
                    sb2.append("]state=");
                    sb2.append((streamWriteContext == null || streamWriteContext.getStream() == null) ? TmpConstant.GROUP_ROLE_UNKNOWN : streamWriteContext.getStream().state());
                    com.aliyun.alink.h2.b.a.a("IotHttp2Client", sb2.toString());
                    try {
                        byte[] bArr = content;
                        if (bArr != null && bArr.length > 0) {
                            IotHttp2Client.this.a(streamWriteContext, bArr, zIsEndOfStream, completableListener);
                            return;
                        }
                        CompletableListener completableListener2 = completableListener;
                        if (completableListener2 != null) {
                            completableListener2.complete(streamWriteContext);
                        }
                    } catch (Exception e10) {
                        CompletableListener completableListener3 = completableListener;
                        if (completableListener3 != null) {
                            completableListener3.completeExceptionally(e10);
                        }
                    }
                }
            });
            return;
        }
        StringBuilder sb2 = new StringBuilder("sendRequest send data=");
        sb2.append(content == null ? TmpConstant.GROUP_ROLE_UNKNOWN : Integer.valueOf(content.length));
        com.aliyun.alink.h2.b.a.b("IotHttp2Client", sb2.toString());
        if (content != null && content.length > 0) {
            connection.writeData(http2Request.getH2StreamId(), content, zIsEndOfStream, completableListener);
        } else if (completableListener != null) {
            d.x("send stream with stream id, data is null.", completableListener);
        }
    }

    public void shutdown() {
        com.aliyun.alink.h2.b.a.b("IotHttp2Client", "shutdown http2 client");
        try {
            List<Connection> listAllConnections = allConnections();
            if (listAllConnections != null) {
                for (int i3 = 0; i3 < listAllConnections.size(); i3++) {
                    Connection connection = listAllConnections.get(i3);
                    if (connection != null) {
                        connection.removeConnectListener();
                    }
                }
            }
            this.f14965h.b(this.j);
            this.f14965h.b();
            ScheduledExecutorService scheduledExecutorService = this.f14963f;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        long size = allConnections().size();
        int iMin = this.f14961d.get();
        int i3 = this.f14962e;
        if (i3 >= 0) {
            iMin = Math.min(i3, iMin);
        }
        long j = iMin;
        if (size >= j) {
            return;
        }
        com.aliyun.alink.h2.b.a.b("IotHttp2Client", "update connection count, current count " + size + ", expected count " + iMin);
        int i10 = this.c;
        if (i10 != 0) {
            long[] jArr = f14959b;
            long j2 = jArr[i10 % jArr.length];
            try {
                com.aliyun.alink.h2.b.a.b("IotHttp2Client", "backoff, create connection after " + j2 + "ms");
                Thread.sleep(j2);
            } catch (InterruptedException e10) {
                com.aliyun.alink.h2.b.a.a("IotHttp2Client", "error occurs while backoff, exception: ", e10);
            }
        }
        for (int i11 = 0; i11 < j - size; i11++) {
            try {
                newConnection();
            } catch (Throwable th) {
                this.c++;
                com.aliyun.alink.h2.b.a.d("failed to create connection, {}", th.getMessage());
            }
        }
        long size2 = allConnections().size();
        if (size2 == j) {
            this.c = 0;
        }
        com.aliyun.alink.h2.b.a.b("IotHttp2Client", "finish updating connection count, current count " + size2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(StreamWriteContext streamWriteContext, byte[] bArr, boolean z10, CompletableListener<StreamWriteContext> completableListener) {
        com.aliyun.alink.h2.b.a.a("IotHttp2Client", "writeData() called with: streamWriteContext = [" + streamWriteContext + "], data = [" + bArr + "], endStream = [" + z10 + "], completableListener = [" + completableListener + "]");
        if (streamWriteContext != null) {
            streamWriteContext.writeData(bArr, z10, completableListener);
        } else if (completableListener != null) {
            d.x("writeData streamWriteContext is null.", completableListener);
        }
    }
}
