package coil.intercept;

import coil.e;
import coil.request.j;
import coil.request.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lcoil/intercept/a;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lcoil/intercept/a;"}, k = 3, mv = {1, 9, 0})
@Wb.c(c = "coil.intercept.EngineInterceptor$transform$3", f = "EngineInterceptor.kt", l = {246}, m = "invokeSuspend")
final class EngineInterceptor$transform$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ e $eventListener;
    final /* synthetic */ m $options;
    final /* synthetic */ j $request;
    final /* synthetic */ a $result;
    final /* synthetic */ List<p218r1.b> $transformations;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EngineInterceptor$transform$3(b bVar, a aVar, m mVar, List<? extends p218r1.b> list, e eVar, j jVar, Continuation<? super EngineInterceptor$transform$3> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$result = aVar;
        this.$options = mVar;
        this.$transformations = list;
        this.$eventListener = eVar;
        this.$request = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        EngineInterceptor$transform$3 engineInterceptor$transform$3 = new EngineInterceptor$transform$3(this.this$0, this.$result, this.$options, this.$transformations, this.$eventListener, this.$request, continuation);
        engineInterceptor$transform$3.L$0 = obj;
        return engineInterceptor$transform$3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    /* JADX WARN: Code duplicated, block: B:21:0x0090 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008e -> B:22:0x0091). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 1
            if (r1 == 0) goto L26
            if (r1 != r2) goto L1e
            int r1 = r10.I$1
            int r3 = r10.I$0
            java.lang.Object r4 = r10.L$2
            coil.request.m r4 = (coil.request.m) r4
            java.lang.Object r5 = r10.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r10.L$0
            kotlinx.coroutines.B r6 = (kotlinx.coroutines.B) r6
            kotlin.f.b(r11)
            goto L91
        L1e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L26:
            kotlin.f.b(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.B r11 = (kotlinx.coroutines.B) r11
            coil.intercept.b r1 = r10.this$0
            coil.intercept.a r3 = r10.$result
            android.graphics.drawable.Drawable r3 = r3.f14320a
            coil.request.m r4 = r10.$options
            r1.getClass()
            boolean r1 = r3 instanceof android.graphics.drawable.BitmapDrawable
            if (r1 == 0) goto L54
            r1 = r3
            android.graphics.drawable.BitmapDrawable r1 = (android.graphics.drawable.BitmapDrawable) r1
            android.graphics.Bitmap r1 = r1.getBitmap()
            android.graphics.Bitmap$Config r5 = r1.getConfig()
            if (r5 != 0) goto L4b
            android.graphics.Bitmap$Config r5 = android.graphics.Bitmap.Config.ARGB_8888
        L4b:
            android.graphics.Bitmap$Config[] r6 = coil.util.k.f14464a
            boolean r5 = kotlin.collections.p.c0(r5, r6)
            if (r5 == 0) goto L54
            goto L60
        L54:
            android.graphics.Bitmap$Config r1 = r4.f14415b
            coil.size.f r5 = r4.f14416d
            coil.size.Scale r6 = r4.f14417e
            boolean r4 = r4.f14418f
            android.graphics.Bitmap r1 = coil.util.f.b(r3, r1, r5, r6, r4)
        L60:
            coil.e r3 = r10.$eventListener
            r3.getClass()
            java.util.List<r1.b> r3 = r10.$transformations
            coil.request.m r4 = r10.$options
            int r5 = r3.size()
            r6 = 0
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r5
            r5 = r3
            r3 = r9
        L74:
            if (r3 >= r1) goto L9c
            java.lang.Object r7 = r5.get(r3)
            r1.b r7 = (p218r1.b) r7
            coil.size.f r8 = r4.f14416d
            r10.L$0 = r6
            r10.L$1 = r5
            r10.L$2 = r4
            r10.I$0 = r3
            r10.I$1 = r1
            r10.label = r2
            android.graphics.Bitmap r11 = r7.b(r11)
            if (r11 != r0) goto L91
            return r0
        L91:
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            kotlin.coroutines.h r7 = r6.J()
            kotlinx.coroutines.D.o(r7)
            int r3 = r3 + r2
            goto L74
        L9c:
            coil.e r0 = r10.$eventListener
            r0.getClass()
            coil.intercept.a r0 = r10.$result
            coil.request.j r1 = r10.$request
            android.content.Context r1 = r1.f14391a
            android.content.res.Resources r1 = r1.getResources()
            android.graphics.drawable.BitmapDrawable r2 = new android.graphics.drawable.BitmapDrawable
            r2.<init>(r1, r11)
            boolean r11 = r0.f14321b
            coil.decode.DataSource r1 = r0.c
            java.lang.String r0 = r0.f14322d
            coil.intercept.a r3 = new coil.intercept.a
            r3.<init>(r2, r11, r1, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.EngineInterceptor$transform$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super a> continuation) {
        return ((EngineInterceptor$transform$3) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
