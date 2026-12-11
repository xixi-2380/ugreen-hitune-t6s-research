package io.netty.channel.local;

import io.netty.channel.Channel;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class LocalAddress extends SocketAddress implements Comparable<LocalAddress> {
    public static final LocalAddress ANY = new LocalAddress("ANY");
    private static final long serialVersionUID = 4644331421130916435L;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f32636id;
    private final String strVal;

    public LocalAddress(Channel channel) {
        StringBuilder sb2 = new StringBuilder(16);
        sb2.append("local:E");
        sb2.append(Long.toHexString((((long) channel.hashCode()) & 4294967295L) | 4294967296L));
        sb2.setCharAt(7, ':');
        this.f32636id = sb2.substring(6);
        this.strVal = sb2.toString();
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocalAddress) {
            return this.f32636id.equals(((LocalAddress) obj).f32636id);
        }
        return false;
    }

    public int hashCode() {
        return this.f32636id.hashCode();
    }

    public String id() {
        return this.f32636id;
    }

    public String toString() {
        return this.strVal;
    }

    @Override // java.lang.Comparable
    public int compareTo(LocalAddress localAddress) {
        return this.f32636id.compareTo(localAddress.f32636id);
    }

    public LocalAddress(String str) {
        if (str != null) {
            String lowerCase = str.trim().toLowerCase();
            if (!lowerCase.isEmpty()) {
                this.f32636id = lowerCase;
                this.strVal = "local:".concat(lowerCase);
                return;
            }
            throw new IllegalArgumentException("empty id");
        }
        throw new NullPointerException("id");
    }
}
