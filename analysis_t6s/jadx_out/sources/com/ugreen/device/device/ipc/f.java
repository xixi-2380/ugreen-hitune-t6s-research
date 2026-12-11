package com.ugreen.device.device.ipc;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f28171a = new AtomicInteger(1);

    public abstract Object a(ContinuationImpl continuationImpl);

    public abstract Object b(String str, ContinuationImpl continuationImpl);

    public abstract Object c(ContinuationImpl continuationImpl);

    public abstract Object d(a aVar, long j, c cVar, ContinuationImpl continuationImpl);

    public abstract Object e(a aVar, long j, e eVar, ContinuationImpl continuationImpl);
}
