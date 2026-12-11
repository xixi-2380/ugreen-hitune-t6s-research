package io.reactivex.rxjava3.schedulers;

import io.reactivex.rxjava3.internal.schedulers.n;
import io.reactivex.rxjava3.internal.schedulers.u;
import io.reactivex.rxjava3.internal.schedulers.y;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f33110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final io.reactivex.rxjava3.internal.schedulers.d f33111b;
    public static final n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f33112d;

    static {
        try {
            u uVar = d.f33109a;
            Objects.requireNonNull(uVar, "Scheduler Supplier result can't be null");
            f33110a = uVar;
            try {
                io.reactivex.rxjava3.internal.schedulers.d dVar = a.f33106a;
                Objects.requireNonNull(dVar, "Scheduler Supplier result can't be null");
                f33111b = dVar;
                try {
                    n nVar = b.f33107a;
                    Objects.requireNonNull(nVar, "Scheduler Supplier result can't be null");
                    c = nVar;
                    f33112d = y.c;
                    try {
                        Objects.requireNonNull(c.f33108a, "Scheduler Supplier result can't be null");
                    } catch (Throwable th) {
                        throw io.reactivex.rxjava3.internal.util.d.f(th);
                    }
                } catch (Throwable th2) {
                    throw io.reactivex.rxjava3.internal.util.d.f(th2);
                }
            } catch (Throwable th3) {
                throw io.reactivex.rxjava3.internal.util.d.f(th3);
            }
        } catch (Throwable th4) {
            throw io.reactivex.rxjava3.internal.util.d.f(th4);
        }
    }
}
