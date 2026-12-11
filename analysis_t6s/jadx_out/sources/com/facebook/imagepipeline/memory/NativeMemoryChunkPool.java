package com.facebook.imagepipeline.memory;

import b3.p;
import b3.u;
import b3.v;
import p242t2.c;
import w2.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@c
public class NativeMemoryChunkPool extends p {
    @c
    public NativeMemoryChunkPool(b bVar, u uVar, v vVar) {
        super(bVar, uVar, vVar);
    }

    @Override // b3.b
    public final Object a(int i3) {
        return new NativeMemoryChunk(i3);
    }
}
