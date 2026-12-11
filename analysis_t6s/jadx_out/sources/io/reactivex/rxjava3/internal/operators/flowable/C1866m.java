package io.reactivex.rxjava3.internal.operators.flowable;

import androidx.appcompat.widget.d1;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;

/* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.flowable.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C1866m extends Nb.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f32812b;
    public final Object c;

    public /* synthetic */ C1866m(Object obj, int i3) {
        this.f32812b = i3;
        this.c = obj;
    }

    @Override // Nb.g
    public final void c(final Nb.i iVar) {
        int i3 = this.f32812b;
        Object obj = this.c;
        switch (i3) {
            case 0:
                final Object[] objArr = (Object[]) obj;
                if (!(iVar instanceof io.reactivex.rxjava3.operators.a)) {
                    iVar.onSubscribe(new FlowableFromArray$BaseArraySubscription<T>(iVar, objArr) { // from class: io.reactivex.rxjava3.internal.operators.flowable.FlowableFromArray$ArraySubscription
                        private static final long serialVersionUID = 2587302975077663557L;
                        final Ae.c downstream;

                        {
                            super(objArr);
                            this.downstream = iVar;
                        }

                        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
                        public void fastPath() {
                            T[] tArr = this.array;
                            int length = tArr.length;
                            Ae.c cVar = this.downstream;
                            for (int i10 = this.index; i10 != length; i10++) {
                                if (this.cancelled) {
                                    return;
                                }
                                T t3 = tArr[i10];
                                if (t3 == null) {
                                    cVar.onError(new NullPointerException(d1.m(i10, "The element at index ", " is null")));
                                    return;
                                }
                                cVar.onNext(t3);
                            }
                            if (this.cancelled) {
                                return;
                            }
                            cVar.onComplete();
                        }

                        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
                        public void slowPath(long j) {
                            T[] tArr = this.array;
                            int length = tArr.length;
                            int i10 = this.index;
                            Ae.c cVar = this.downstream;
                            do {
                                long j2 = 0;
                                while (true) {
                                    if (j2 == j || i10 == length) {
                                        if (i10 == length) {
                                            if (this.cancelled) {
                                                return;
                                            }
                                            cVar.onComplete();
                                            return;
                                        } else {
                                            j = get();
                                            if (j2 == j) {
                                                break;
                                            }
                                        }
                                    } else {
                                        if (this.cancelled) {
                                            return;
                                        }
                                        T t3 = tArr[i10];
                                        if (t3 == null) {
                                            cVar.onError(new NullPointerException(d1.m(i10, "The element at index ", " is null")));
                                            return;
                                        } else {
                                            cVar.onNext(t3);
                                            j2++;
                                            i10++;
                                        }
                                    }
                                }
                                this.index = i10;
                                j = addAndGet(-j2);
                            } while (j != 0);
                        }
                    });
                    return;
                } else {
                    final io.reactivex.rxjava3.operators.a aVar = (io.reactivex.rxjava3.operators.a) iVar;
                    iVar.onSubscribe(new FlowableFromArray$BaseArraySubscription<T>(aVar, objArr) { // from class: io.reactivex.rxjava3.internal.operators.flowable.FlowableFromArray$ArrayConditionalSubscription
                        private static final long serialVersionUID = 2587302975077663557L;
                        final io.reactivex.rxjava3.operators.a downstream;

                        {
                            super(objArr);
                            this.downstream = aVar;
                        }

                        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
                        public void fastPath() {
                            T[] tArr = this.array;
                            int length = tArr.length;
                            io.reactivex.rxjava3.operators.a aVar2 = this.downstream;
                            for (int i10 = this.index; i10 != length; i10++) {
                                if (this.cancelled) {
                                    return;
                                }
                                T t3 = tArr[i10];
                                if (t3 == null) {
                                    aVar2.onError(new NullPointerException(d1.m(i10, "The element at index ", " is null")));
                                    return;
                                }
                                aVar2.tryOnNext(t3);
                            }
                            if (this.cancelled) {
                                return;
                            }
                            aVar2.onComplete();
                        }

                        @Override // io.reactivex.rxjava3.internal.operators.flowable.FlowableFromArray$BaseArraySubscription
                        public void slowPath(long j) {
                            T[] tArr = this.array;
                            int length = tArr.length;
                            int i10 = this.index;
                            io.reactivex.rxjava3.operators.a aVar2 = this.downstream;
                            do {
                                long j2 = 0;
                                while (true) {
                                    if (j2 == j || i10 == length) {
                                        if (i10 == length) {
                                            if (this.cancelled) {
                                                return;
                                            }
                                            aVar2.onComplete();
                                            return;
                                        } else {
                                            j = get();
                                            if (j2 == j) {
                                                break;
                                            }
                                        }
                                    } else {
                                        if (this.cancelled) {
                                            return;
                                        }
                                        T t3 = tArr[i10];
                                        if (t3 == null) {
                                            aVar2.onError(new NullPointerException(d1.m(i10, "The element at index ", " is null")));
                                            return;
                                        } else {
                                            if (aVar2.tryOnNext(t3)) {
                                                j2++;
                                            }
                                            i10++;
                                        }
                                    }
                                }
                                this.index = i10;
                                j = addAndGet(-j2);
                            } while (j != 0);
                        }
                    });
                    return;
                }
            default:
                try {
                    Object obj2 = ((io.reactivex.rxjava3.internal.functions.b) obj).f32730a;
                    if (obj2 == null) {
                        throw io.reactivex.rxjava3.internal.util.d.b("Callable returned a null Throwable.");
                    }
                    Throwable th = io.reactivex.rxjava3.internal.util.d.f33081a;
                    th = (Throwable) obj2;
                    EmptySubscription.error(th, iVar);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    com.facebook.imagepipeline.nativecode.b.j0(th);
                }
                break;
        }
    }
}
