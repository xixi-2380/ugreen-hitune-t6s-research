package kotlin.coroutines;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33865a;

    public /* synthetic */ e(int i3) {
        this.f33865a = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CombinedContext combinedContext;
        switch (this.f33865a) {
            case 0:
                h acc = (h) obj;
                f element = (f) obj2;
                kotlin.jvm.internal.h.g(acc, "acc");
                kotlin.jvm.internal.h.g(element, "element");
                h hVarMinusKey = acc.minusKey(element.getKey());
                EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
                if (hVarMinusKey == emptyCoroutineContext) {
                    return element;
                }
                c cVar = c.f33864a;
                d dVar = (d) hVarMinusKey.get(cVar);
                if (dVar == null) {
                    combinedContext = new CombinedContext(hVarMinusKey, element);
                } else {
                    h hVarMinusKey2 = hVarMinusKey.minusKey(cVar);
                    if (hVarMinusKey2 == emptyCoroutineContext) {
                        return new CombinedContext(element, dVar);
                    }
                    combinedContext = new CombinedContext(new CombinedContext(hVarMinusKey2, element), dVar);
                }
                return combinedContext;
            default:
                return CombinedContext.toString$lambda$2((String) obj, (f) obj2);
        }
    }
}
