package p143l0;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35430b;
    public final /* synthetic */ Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f35431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f35432e;

    public /* synthetic */ d(String str, Context context, Object obj, int i3, int i10) {
        this.f35429a = i10;
        this.f35430b = str;
        this.c = context;
        this.f35432e = obj;
        this.f35431d = i3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f35429a) {
            case 0:
                Object[] objArr = {(c) this.f35432e};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return g.b(this.f35430b, this.c, Collections.unmodifiableList(arrayList), this.f35431d);
            default:
                try {
                    return g.b(this.f35430b, this.c, (List) this.f35432e, this.f35431d);
                } catch (Throwable unused) {
                    return new f(-3);
                }
        }
    }
}
