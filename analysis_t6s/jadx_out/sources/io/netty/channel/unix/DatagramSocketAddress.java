package io.netty.channel.unix;

import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class DatagramSocketAddress extends InetSocketAddress {
    private static final long serialVersionUID = 3094819287843178401L;
    private final int receivedAmount;

    public DatagramSocketAddress(String str, int i3, int i10) {
        super(str, i3);
        this.receivedAmount = i10;
    }

    public int receivedAmount() {
        return this.receivedAmount;
    }
}
