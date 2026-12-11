package jb;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p118ib.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f33572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SuspendLambda f33573b;
    public final SuspendLambda c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SuspendLambda f33574d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(long j, Function2 function2, Function2 function3, Function2 function4) {
        this.f33572a = j;
        this.f33573b = (SuspendLambda) function2;
        this.c = (SuspendLambda) function3;
        this.f33574d = (SuspendLambda) function4;
    }

    @Override // p118ib.b
    public final long a() {
        return this.f33572a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // p118ib.b
    public final Function2 getIntensity() {
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // p118ib.b
    public final Function2 getPreset() {
        return this.f33574d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // p118ib.b
    public final Function2 isEnabled() {
        return this.f33573b;
    }
}
