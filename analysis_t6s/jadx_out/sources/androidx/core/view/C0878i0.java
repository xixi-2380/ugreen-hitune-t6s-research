package androidx.core.view;

import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.core.view.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0878i0 implements kotlin.sequences.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12761b;

    public /* synthetic */ C0878i0(Object obj, int i3) {
        this.f12760a = i3;
        this.f12761b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [kotlin.coroutines.jvm.internal.RestrictedSuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        switch (this.f12760a) {
            case 0:
                return new C0896t((ViewGroup) this.f12761b, 1);
            case 1:
                return kotlin.jvm.internal.h.k((Object[]) this.f12761b);
            case 2:
                float[] array = (float[]) this.f12761b;
                kotlin.jvm.internal.h.g(array, "array");
                return new C0896t(array);
            case 3:
                return ((Iterable) this.f12761b).iterator();
            case 4:
                return p289y3.a.I((RestrictedSuspendLambda) this.f12761b);
            case 5:
                return (Iterator) this.f12761b;
            default:
                return new kotlin.text.k((CharSequence) this.f12761b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0878i0(Function2 function2) {
        this.f12760a = 4;
        this.f12761b = (RestrictedSuspendLambda) function2;
    }
}
