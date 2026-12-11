package p087g9;

import com.ugreen.care.domain.repo.c;
import kotlin.Result;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlinx.coroutines.flow.AbstractC2086k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements com.ugreen.care.domain.repo.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f30627a = new d();

    static {
        AbstractC2086k.c(Boolean.FALSE);
        AbstractC2086k.c(EmptyList.INSTANCE);
        AbstractC2086k.c(E.J());
    }

    @Override // com.ugreen.care.domain.repo.f
    public final Object c(boolean z10, Continuation continuation) {
        return c.c(this, true, (ContinuationImpl) continuation);
    }

    @Override // com.ugreen.care.domain.repo.f
    public final Object g(boolean z10, ContinuationImpl continuationImpl) {
        return Result.m708constructorimpl(f.a(h.d("DeviceRepository", "refresh")));
    }
}
