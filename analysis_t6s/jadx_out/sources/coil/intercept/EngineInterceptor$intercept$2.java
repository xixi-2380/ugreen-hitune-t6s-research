package coil.intercept;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.e;
import coil.i;
import coil.request.j;
import coil.request.m;
import coil.util.k;
import coil.util.p;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lcoil/request/p;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcoil/request/p;"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "coil.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", l = {77}, m = "invokeSuspend")
final class EngineInterceptor$intercept$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ p191p1.b $cacheKey;
    final /* synthetic */ c $chain;
    final /* synthetic */ e $eventListener;
    final /* synthetic */ Object $mappedData;
    final /* synthetic */ m $options;
    final /* synthetic */ j $request;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngineInterceptor$intercept$2(b bVar, j jVar, Object obj, m mVar, e eVar, p191p1.b bVar2, c cVar, Continuation<? super EngineInterceptor$intercept$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$request = jVar;
        this.$mappedData = obj;
        this.$options = mVar;
        this.$eventListener = eVar;
        this.$cacheKey = bVar2;
        this.$chain = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new EngineInterceptor$intercept$2(this.this$0, this.$request, this.$mappedData, this.$options, this.$eventListener, this.$cacheKey, this.$chain, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB;
        kotlin.m mVar;
        p191p1.d dVar;
        Bitmap bitmap;
        boolean z10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            b bVar = this.this$0;
            j jVar = this.$request;
            Object obj2 = this.$mappedData;
            m mVar2 = this.$options;
            e eVar = this.$eventListener;
            this.label = 1;
            objB = b.b(bVar, jVar, obj2, mVar2, eVar, this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            objB = obj;
        }
        a aVar = (a) objB;
        p pVar = this.this$0.f14324b;
        synchronized (pVar) {
            try {
                i iVar = (i) pVar.f14476a.get();
                if (iVar != null) {
                    if (pVar.f14477b == null) {
                        Context context = iVar.f14311a;
                        pVar.f14477b = context;
                        context.registerComponentCallbacks(pVar);
                    }
                    mVar = kotlin.m.f33901a;
                } else {
                    mVar = null;
                }
                if (mVar == null) {
                    pVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.ugreen.unisdk.h6magic.utlis.f fVar = this.this$0.f14325d;
        p191p1.b bVar2 = this.$cacheKey;
        if (!this.$request.f14405r.getWriteEnabled() || (dVar = (p191p1.d) ((i) fVar.f29946b).c.getValue()) == null || bVar2 == null) {
            z10 = false;
        } else {
            Drawable drawable = aVar.f14320a;
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                z10 = false;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(aVar.f14321b));
                String str = aVar.f14322d;
                if (str != null) {
                    linkedHashMap.put("coil#disk_cache_key", str);
                }
                ((p191p1.e) dVar).f36960a.g(new p191p1.b(bVar2.f36956a, coil.util.f.e(bVar2.f36957b)), bitmap, coil.util.f.e(linkedHashMap));
                z10 = true;
            }
        }
        Drawable drawable2 = aVar.f14320a;
        j jVar2 = this.$request;
        DataSource dataSource = aVar.c;
        p191p1.b bVar3 = z10 ? this.$cacheKey : null;
        String str2 = aVar.f14322d;
        boolean z11 = aVar.f14321b;
        c cVar = this.$chain;
        Bitmap.Config[] configArr = k.f14464a;
        return new coil.request.p(drawable2, jVar2, dataSource, bVar3, str2, z11, (cVar instanceof d) && ((d) cVar).f14331g);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super coil.request.p> continuation) {
        return ((EngineInterceptor$intercept$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
