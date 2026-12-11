package io.netty.channel.oio;

import io.netty.channel.ThreadPerChannelEventLoopGroup;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class OioEventLoopGroup extends ThreadPerChannelEventLoopGroup {
    public OioEventLoopGroup() {
        this(0);
    }

    public OioEventLoopGroup(int i3) {
        this(i3, Executors.defaultThreadFactory());
    }

    public OioEventLoopGroup(int i3, Executor executor) {
        super(i3, executor, new Object[0]);
    }

    public OioEventLoopGroup(int i3, ThreadFactory threadFactory) {
        super(i3, threadFactory, new Object[0]);
    }
}
