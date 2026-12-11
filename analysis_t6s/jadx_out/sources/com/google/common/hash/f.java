package com.google.common.hash;

import java.util.zip.Checksum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Checksum f22006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ChecksumHashFunction f22007g;

    public f(ChecksumHashFunction checksumHashFunction, Checksum checksum) {
        this.f22007g = checksumHashFunction;
        checksum.getClass();
        this.f22006f = checksum;
    }

    @Override // com.google.common.hash.a
    public final void Z(byte b10) {
        this.f22006f.update(b10);
    }

    @Override // com.google.common.hash.a
    public final void c0(byte[] bArr, int i3, int i10) {
        this.f22006f.update(bArr, i3, i10);
    }

    @Override // com.google.common.hash.i
    public final g f() {
        long value = this.f22006f.getValue();
        return this.f22007g.bits == 32 ? g.fromInt((int) value) : g.fromLong(value);
    }
}
