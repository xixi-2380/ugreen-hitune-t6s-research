package io.netty.util.concurrent;

import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PromiseNotificationUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class PromiseNotifier<V, F extends Future<V>> implements GenericFutureListener<F> {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) PromiseNotifier.class);
    private final boolean logNotifyFailure;
    private final Promise<? super V>[] promises;

    @SafeVarargs
    public PromiseNotifier(Promise<? super V>... promiseArr) {
        this(true, promiseArr);
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(F f10) throws Exception {
        InternalLogger internalLogger = this.logNotifyFailure ? logger : null;
        int i3 = 0;
        if (f10.isSuccess()) {
            Object obj = f10.get();
            Promise<? super V>[] promiseArr = this.promises;
            int length = promiseArr.length;
            while (i3 < length) {
                PromiseNotificationUtil.trySuccess(promiseArr[i3], obj, internalLogger);
                i3++;
            }
            return;
        }
        if (f10.isCancelled()) {
            Promise<? super V>[] promiseArr2 = this.promises;
            int length2 = promiseArr2.length;
            while (i3 < length2) {
                PromiseNotificationUtil.tryCancel(promiseArr2[i3], internalLogger);
                i3++;
            }
            return;
        }
        Throwable thCause = f10.cause();
        Promise<? super V>[] promiseArr3 = this.promises;
        int length3 = promiseArr3.length;
        while (i3 < length3) {
            PromiseNotificationUtil.tryFailure(promiseArr3[i3], thCause, internalLogger);
            i3++;
        }
    }

    @SafeVarargs
    public PromiseNotifier(boolean z10, Promise<? super V>... promiseArr) {
        ObjectUtil.checkNotNull(promiseArr, "promises");
        for (Promise<? super V> promise : promiseArr) {
            if (promise == null) {
                throw new IllegalArgumentException("promises contains null Promise");
            }
        }
        this.promises = (Promise[]) promiseArr.clone();
        this.logNotifyFailure = z10;
    }
}
