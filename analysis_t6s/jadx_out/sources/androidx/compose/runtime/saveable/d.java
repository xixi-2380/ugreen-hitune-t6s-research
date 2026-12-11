package androidx.compose.runtime.saveable;

import androidx.compose.runtime.R0;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10886b = true;
    public final h c;

    public d(final e eVar, Object obj) {
        this.f10885a = obj;
        Map map = (Map) eVar.f10888a.get(obj);
        Function1 function1 = new Function1() { // from class: androidx.compose.runtime.saveable.SaveableStateHolderImpl$RegistryHolder$registry$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Object obj2) {
                g gVar = eVar.c;
                return Boolean.valueOf(gVar != null ? gVar.c(obj2) : true);
            }
        };
        R0 r3 = i.f10892a;
        this.c = new h(map, function1);
    }
}
