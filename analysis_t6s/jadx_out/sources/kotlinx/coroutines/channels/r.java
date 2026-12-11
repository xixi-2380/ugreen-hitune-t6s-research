package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public interface r {
    void a(CancellationException cancellationException);

    Object b(ContinuationImpl continuationImpl);

    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i i();

    b iterator();

    kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i j();

    Object k();

    Object o(Continuation continuation);
}
