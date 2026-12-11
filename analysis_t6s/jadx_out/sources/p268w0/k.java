package p268w0;

import java.util.concurrent.ThreadPoolExecutor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i;
import p078fc.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f38019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f38020e;

    public k(b bVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f38019d = bVar;
        this.f38020e = threadPoolExecutor;
    }

    @Override // p078fc.b
    public final void O(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f38020e;
        try {
            this.f38019d.O(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p078fc.b
    public final void P(i iVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f38020e;
        try {
            this.f38019d.P(iVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
