package androidx.p011lifecycle;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"X", "Y", TmpConstant.PROPERTY_VALUE, "Lkotlin/m;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class Transformations$switchMap$1 extends Lambda implements Function1 {
    final /* synthetic */ Ref$ObjectRef<J> $liveData;
    final /* synthetic */ M $result;
    final /* synthetic */ Function1 $transform;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Transformations$switchMap$1(Function1 function1, Ref$ObjectRef<J> ref$ObjectRef, M m2) {
        super(1);
        this.$transform = function1;
        this.$liveData = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m385invoke(obj);
        return m.f33901a;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, androidx.lifecycle.J, java.lang.Object] */
    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m385invoke(Object obj) {
        ?? r5 = (J) this.$transform.invoke(obj);
        Ref$ObjectRef<J> ref$ObjectRef = this.$liveData;
        J j = ref$ObjectRef.element;
        if (j != r5) {
            M m2 = null;
            if (j != null) {
                h.d(j);
                throw null;
            }
            ref$ObjectRef.element = r5;
            if (r5 == 0) {
                return;
            }
            h.d(r5);
            new Function1(m2) { // from class: androidx.lifecycle.Transformations$switchMap$1.1
                final /* synthetic */ M $result;

                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m386invoke(obj2);
                    return m.f33901a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m386invoke(Object obj2) {
                    throw null;
                }
            };
            throw null;
        }
    }
}
