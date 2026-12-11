package com.aliyun.alink.h2.connection.a;

import com.aliyun.alink.h2.connection.Connection;
import com.aliyun.alink.h2.connection.ConnectionStatus;
import com.aliyun.alink.h2.connection.c;
import com.aliyun.alink.h2.netty.d;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.group.ChannelGroup;
import io.netty.channel.group.DefaultChannelGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.codec.http2.Http2Settings;
import io.netty.handler.timeout.IdleStateHandler;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.GlobalEventExecutor;
import java.net.SocketAddress;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f15042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bootstrap f15043b;
    private ChannelGroup c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EventLoopGroup f15044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f15045e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f15046f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.aliyun.alink.h2.connection.b f15048h = new com.aliyun.alink.h2.connection.b() { // from class: com.aliyun.alink.h2.connection.a.b.1
        @Override // com.aliyun.alink.h2.connection.b
        public void onSettingReceive(Connection connection, Http2Settings http2Settings) {
            if (b.this.f15047g == null) {
                return;
            }
            for (int i3 = 0; i3 < b.this.f15047g.size(); i3++) {
                ((com.aliyun.alink.h2.connection.b) b.this.f15047g.get(i3)).onSettingReceive(connection, http2Settings);
            }
        }

        @Override // com.aliyun.alink.h2.connection.b
        public void onStatusChange(ConnectionStatus connectionStatus, Connection connection) {
            if (b.this.f15047g == null) {
                return;
            }
            for (int i3 = 0; i3 < b.this.f15047g.size(); i3++) {
                ((com.aliyun.alink.h2.connection.b) b.this.f15047g.get(i3)).onStatusChange(connectionStatus, connection);
            }
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<com.aliyun.alink.h2.connection.b> f15047g = new ArrayList();

    public b(boolean z10, long j, long j2) {
        this.f15042a = z10;
        this.f15045e = j;
        this.f15046f = j2;
        c();
    }

    private void c() {
        com.aliyun.alink.h2.b.a.b("ConnectionManagerImpl", "[ConnectionManagerImpl]initialize netty");
        d dVarD = d();
        this.f15044d = new NioEventLoopGroup();
        Bootstrap bootstrap = new Bootstrap();
        this.f15043b = bootstrap;
        bootstrap.group(this.f15044d);
        this.f15043b.channel(NioSocketChannel.class);
        this.f15043b.option(ChannelOption.SO_KEEPALIVE, Boolean.TRUE);
        this.f15043b.handler(dVarD);
        this.c = new DefaultChannelGroup(GlobalEventExecutor.INSTANCE);
    }

    private d d() {
        try {
            return new d(new com.aliyun.alink.h2.netty.c(this.f15046f), this.f15042a);
        } catch (KeyManagementException | NoSuchAlgorithmException e10) {
            com.aliyun.alink.h2.b.a.a("ConnectionManagerImpl", "failed to initialize netty, {}", e10);
            return null;
        }
    }

    private List<Channel> e() {
        ArrayList arrayList = new ArrayList();
        for (Channel channel : this.c) {
            if (channel != null && channel.isOpen() && channel.isActive()) {
                arrayList.add(channel);
            }
        }
        return arrayList;
    }

    @Override // com.aliyun.alink.h2.connection.c
    public void b() {
        this.c.close();
        this.f15044d.shutdownGracefully();
    }

    @Override // com.aliyun.alink.h2.connection.c
    public List<Connection> a() {
        ArrayList arrayList = new ArrayList();
        List<Channel> listE = e();
        if (listE == null || listE.size() < 1) {
            return null;
        }
        for (int i3 = 0; i3 < listE.size(); i3++) {
            arrayList.add(a(listE.get(i3)));
        }
        return arrayList;
    }

    @Override // com.aliyun.alink.h2.connection.c
    public void b(com.aliyun.alink.h2.connection.b bVar) {
        this.f15047g.remove(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Connection a(Channel channel) {
        return ((com.aliyun.alink.h2.netty.b) channel.pipeline().get(com.aliyun.alink.h2.netty.b.class)).a();
    }

    @Override // com.aliyun.alink.h2.connection.c
    public Connection a(SocketAddress socketAddress) throws ExecutionException, InterruptedException {
        com.aliyun.alink.h2.b.a.b("ConnectionManagerImpl", "connecting to {}" + socketAddress);
        ChannelFuture channelFutureConnect = this.f15043b.connect(socketAddress);
        channelFutureConnect.get();
        if (channelFutureConnect.isSuccess()) {
            Channel channel = channelFutureConnect.channel();
            this.c.add(channel);
            channel.closeFuture().addListener((GenericFutureListener<? extends Future<? super Void>>) new ChannelFutureListener() { // from class: com.aliyun.alink.h2.connection.a.b.2
                @Override // io.netty.util.concurrent.GenericFutureListener
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void operationComplete(ChannelFuture channelFuture) {
                    b.this.a(channelFuture.channel()).onConnectionClosed();
                }
            });
            ChannelPipeline channelPipelinePipeline = channel.pipeline();
            long j = this.f15045e;
            channelPipelinePipeline.addFirst("heartBeatHandler", new IdleStateHandler(j, j, 0L, TimeUnit.MILLISECONDS));
            Connection connectionA = a(channel);
            connectionA.setConnectionListener(this.f15048h);
            return connectionA;
        }
        throw new ExecutionException(channelFutureConnect.cause());
    }

    @Override // com.aliyun.alink.h2.connection.c
    public void a(com.aliyun.alink.h2.connection.b bVar) {
        this.f15047g.add(bVar);
    }
}
