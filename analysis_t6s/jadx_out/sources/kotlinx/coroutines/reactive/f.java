package kotlinx.coroutines.reactive;

import java.util.Arrays;
import java.util.ServiceConfigurationError;
import kotlin.sequences.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b[] f35349a;

    static {
        try {
            f35349a = (b[]) m.d0(m.Q(Arrays.asList(new b[0]).iterator())).toArray(new b[0]);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
