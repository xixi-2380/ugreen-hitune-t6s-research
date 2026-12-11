package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;
import java.net.InetSocketAddress;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
final class ShuffledDnsServerAddressStream implements DnsServerAddressStream {
    private final InetSocketAddress[] addresses;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f32678i;

    public ShuffledDnsServerAddressStream(InetSocketAddress[] inetSocketAddressArr) {
        this.addresses = inetSocketAddressArr;
        shuffle();
    }

    private void shuffle() {
        InetSocketAddress[] inetSocketAddressArr = this.addresses;
        Random randomThreadLocalRandom = PlatformDependent.threadLocalRandom();
        for (int length = inetSocketAddressArr.length - 1; length >= 0; length--) {
            InetSocketAddress inetSocketAddress = inetSocketAddressArr[length];
            int iNextInt = randomThreadLocalRandom.nextInt(length + 1);
            inetSocketAddressArr[length] = inetSocketAddressArr[iNextInt];
            inetSocketAddressArr[iNextInt] = inetSocketAddress;
        }
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public InetSocketAddress next() {
        int i3 = this.f32678i;
        InetSocketAddress[] inetSocketAddressArr = this.addresses;
        InetSocketAddress inetSocketAddress = inetSocketAddressArr[i3];
        int i10 = i3 + 1;
        if (i10 < inetSocketAddressArr.length) {
            this.f32678i = i10;
            return inetSocketAddress;
        }
        this.f32678i = 0;
        shuffle();
        return inetSocketAddress;
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public int size() {
        return this.addresses.length;
    }

    public String toString() {
        return SequentialDnsServerAddressStream.toString("shuffled", this.f32678i, this.addresses);
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public ShuffledDnsServerAddressStream duplicate() {
        return new ShuffledDnsServerAddressStream(this.addresses, this.f32678i);
    }

    private ShuffledDnsServerAddressStream(InetSocketAddress[] inetSocketAddressArr, int i3) {
        this.addresses = inetSocketAddressArr;
        this.f32678i = i3;
    }
}
