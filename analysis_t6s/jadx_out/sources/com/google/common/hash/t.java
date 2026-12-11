package com.google.common.hash;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class t extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MessageDigest f22010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f22011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f22012h;

    public t(MessageDigest messageDigest, int i3) {
        this.f22010f = messageDigest;
        this.f22011g = i3;
    }

    @Override // com.google.common.hash.a
    public final void Z(byte b10) {
        com.google.common.base.y.q("Cannot re-use a Hasher after calling hash() on it", !this.f22012h);
        this.f22010f.update(b10);
    }

    @Override // com.google.common.hash.a
    public final void b0(ByteBuffer byteBuffer) {
        com.google.common.base.y.q("Cannot re-use a Hasher after calling hash() on it", !this.f22012h);
        this.f22010f.update(byteBuffer);
    }

    @Override // com.google.common.hash.a
    public final void c0(byte[] bArr, int i3, int i10) {
        com.google.common.base.y.q("Cannot re-use a Hasher after calling hash() on it", !this.f22012h);
        this.f22010f.update(bArr, i3, i10);
    }

    @Override // com.google.common.hash.i
    public final g f() {
        com.google.common.base.y.q("Cannot re-use a Hasher after calling hash() on it", !this.f22012h);
        this.f22012h = true;
        MessageDigest messageDigest = this.f22010f;
        int digestLength = messageDigest.getDigestLength();
        int i3 = this.f22011g;
        return i3 == digestLength ? g.fromBytesNoCopy(messageDigest.digest()) : g.fromBytesNoCopy(Arrays.copyOf(messageDigest.digest(), i3));
    }
}
