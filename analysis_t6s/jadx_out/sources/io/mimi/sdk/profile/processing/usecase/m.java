package io.mimi.sdk.profile.processing.usecase;

import Db.h0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f31925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h0 f31926b;

    public m(p051dc.a aVar, h0 h0Var) {
        this.f31925a = aVar;
        this.f31926b = h0Var;
    }

    public static Object b(p118ib.a aVar, double d10, Continuation continuation) {
        io.mimi.sdk.processing.internal.b bVar;
        if (aVar == null || (bVar = aVar.c) == null) {
            return null;
        }
        Object objE = bVar.e(new Double(d10), (ContinuationImpl) continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : (io.mimi.sdk.processing.i) objE;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c9, code lost:
    
        if (r15 == r1) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(int r13, final io.mimi.sdk.profile.processing.PresetType r14, kotlin.coroutines.jvm.internal.ContinuationImpl r15) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.profile.processing.usecase.m.a(int, io.mimi.sdk.profile.processing.PresetType, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
