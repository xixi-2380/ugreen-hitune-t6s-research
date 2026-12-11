package p087g9;

import com.ugreen.care.domain.repo.c;
import com.ugreen.care.domain.repo.e;
import com.ugreen.data.EnvData;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.T0;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30622a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final U0 f30623b;
    public static final U0 c;

    static {
        AbstractC2086k.c(Boolean.FALSE);
        f30623b = AbstractC2086k.c(EmptyList.INSTANCE);
        c = AbstractC2086k.c(null);
    }

    @Override // com.ugreen.care.domain.repo.e
    public final Object a(EnvData envData) {
        return Result.m708constructorimpl(f.a(c.d("EnvRepository", "setEnv")));
    }

    @Override // com.ugreen.care.domain.repo.f
    public final Object c(boolean z10, Continuation continuation) {
        return c.b(this, true, (ContinuationImpl) continuation);
    }

    @Override // com.ugreen.care.domain.repo.e
    public final T0 d() {
        return c;
    }

    @Override // com.ugreen.care.domain.repo.f
    public final Object g(boolean z10, ContinuationImpl continuationImpl) {
        return Result.m708constructorimpl(f.a(c.d("EnvRepository", "refresh")));
    }

    @Override // com.ugreen.care.domain.repo.e
    public final T0 h() {
        return f30623b;
    }
}
