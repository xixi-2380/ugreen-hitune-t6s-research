package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1461o0;
import com.ugreen.aiaudio.contract.InterfaceC1463p0;
import java.util.LinkedHashMap;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.B;
import kotlinx.coroutines.C2128q;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements InterfaceC1463p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f27152a = D.c(G2.a.H(L.f35054a, D.e()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f27153b = new Object();
    public final AtomicBoolean c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f27154d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C2128q f27155e;

    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c2, code lost:
    
        if (r9 == r1) goto L38;
     */
    /* JADX WARN: Type inference failed for: r9v22, types: [T, com.ugreen.aiaudio.contract.v] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c2 -> B:39:0x00c5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.core.s.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final G b(InterfaceC1461o0 lease) {
        boolean z10;
        kotlin.jvm.internal.h.g(lease, "lease");
        if (!w.f27194b.contains(((y) lease).f27199a)) {
            return new E(new C1464q("Operation resource cannot be registered in runtime scope"));
        }
        synchronized (this.f27153b) {
            if (this.c.get()) {
                this.f27154d.put(UUID.randomUUID().toString(), lease);
                z10 = false;
            } else {
                z10 = true;
            }
        }
        if (!z10) {
            return new F(kotlin.m.f33901a);
        }
        D.A(this.f27152a, null, null, new DefaultRuntimeResourceScope$register$1(lease, null), 3);
        return new E(new com.ugreen.aiaudio.contract.r("Runtime resource scope is closed"));
    }
}
