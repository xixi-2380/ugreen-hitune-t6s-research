package io.netty.resolver.dns;

import D0.c;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class SequentialDnsServerAddressStream implements DnsServerAddressStream {
    private final InetSocketAddress[] addresses;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f32677i;

    public SequentialDnsServerAddressStream(InetSocketAddress[] inetSocketAddressArr, int i3) {
        this.addresses = inetSocketAddressArr;
        this.f32677i = i3;
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public InetSocketAddress next() {
        int i3 = this.f32677i;
        InetSocketAddress[] inetSocketAddressArr = this.addresses;
        InetSocketAddress inetSocketAddress = inetSocketAddressArr[i3];
        int i10 = i3 + 1;
        if (i10 < inetSocketAddressArr.length) {
            this.f32677i = i10;
            return inetSocketAddress;
        }
        this.f32677i = 0;
        return inetSocketAddress;
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public int size() {
        return this.addresses.length;
    }

    public String toString() {
        return toString(RequestParameters.SUBRESOURCE_SEQUENTIAL, this.f32677i, this.addresses);
    }

    public static String toString(String str, int i3, InetSocketAddress[] inetSocketAddressArr) {
        StringBuilder sb2 = new StringBuilder((inetSocketAddressArr.length * 16) + str.length() + 2);
        c.v(i3, str, "(index: ", ", addrs: (", sb2);
        for (InetSocketAddress inetSocketAddress : inetSocketAddressArr) {
            sb2.append(inetSocketAddress);
            sb2.append(", ");
        }
        sb2.setLength(sb2.length() - 2);
        sb2.append("))");
        return sb2.toString();
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public SequentialDnsServerAddressStream duplicate() {
        return new SequentialDnsServerAddressStream(this.addresses, this.f32677i);
    }
}
