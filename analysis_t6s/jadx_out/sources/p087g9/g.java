package p087g9;

import com.ugreen.care.domain.repo.c;
import com.ugreen.care.domain.repo.k;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.T0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f30630a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U0 f30631b = AbstractC2086k.c(Boolean.FALSE);
    public static final Map c = E.J();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final U0 f30632d = AbstractC2086k.c(EmptyList.INSTANCE);

    @Override // com.ugreen.care.domain.repo.f
    public final U0 b() {
        return f30631b;
    }

    @Override // com.ugreen.care.domain.repo.f
    public final Object c(boolean z10, Continuation continuation) {
        return c.d(this, z10, (ContinuationImpl) continuation);
    }

    @Override // com.ugreen.care.domain.repo.k
    public final T0 e() {
        return f30632d;
    }

    @Override // com.ugreen.care.domain.repo.k
    public final p022b9.g f(String name) {
        h.g(name, "name");
        return null;
    }

    @Override // com.ugreen.care.domain.repo.f
    public final Object g(boolean z10, ContinuationImpl continuationImpl) {
        return Result.m708constructorimpl(f.a(h.d("ProductRepository", "refresh")));
    }
}
