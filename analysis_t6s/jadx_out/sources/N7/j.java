package N7;

import com.facebook.react.views.scroll.ReactScrollViewHelper;
import java.util.function.Predicate;
import org.apache.commons.lang3.exception.DefaultExceptionContext;
import org.apache.commons.lang3.tuple.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3772b;

    public /* synthetic */ j(Object obj, int i3) {
        this.f3771a = i3;
        this.f3772b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f3771a) {
            case 0:
                return ((Boolean) ((i) this.f3772b).invoke(obj)).booleanValue();
            case 1:
                return ReactScrollViewHelper.removeScrollListener$lambda$1((K5.d) this.f3772b, obj);
            case 2:
                return ReactScrollViewHelper.removeLayoutChangeListener$lambda$3((K5.d) this.f3772b, obj);
            case 3:
                return ((Boolean) ((K5.d) this.f3772b).invoke(obj)).booleanValue();
            default:
                return DefaultExceptionContext.lambda$setContextValue$0((String) this.f3772b, (Pair) obj);
        }
    }
}
