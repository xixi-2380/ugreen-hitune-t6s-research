package com.google.common.util.concurrent;

import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.quick.qt.analytics.pro.az;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.common.util.concurrent.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1329q extends AbstractC1320h {
    public static final M j = new M(AbstractC1329q.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Set f22111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile int f22112i;

    static {
        try {
            AtomicReferenceFieldUpdater.newUpdater(AbstractC1329q.class, Set.class, LinkFormat.HOST);
            AtomicIntegerFieldUpdater.newUpdater(AbstractC1329q.class, az.aC);
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        if (th != null) {
            j.a().log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
