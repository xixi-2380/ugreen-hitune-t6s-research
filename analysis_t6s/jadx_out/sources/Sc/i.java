package Sc;

import java.util.Arrays;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.name.h f4724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Regex f4725b;
    public final Collection c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f4726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e[] f4727e;

    public i(kotlin.reflect.jvm.internal.impl.name.h hVar, Regex regex, Collection collection, Function1 function1, e... eVarArr) {
        this.f4724a = hVar;
        this.f4725b = regex;
        this.c = collection;
        this.f4726d = function1;
        this.f4727e = eVarArr;
    }

    public /* synthetic */ i(kotlin.reflect.jvm.internal.impl.name.h hVar, e[] eVarArr) {
        this(hVar, eVarArr, h.f4716b);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(kotlin.reflect.jvm.internal.impl.name.h name, e[] eVarArr, Function1 function1) {
        this(name, null, null, function1, (e[]) Arrays.copyOf(eVarArr, eVarArr.length));
        kotlin.jvm.internal.h.g(name, "name");
    }

    public /* synthetic */ i(Collection collection, e[] eVarArr) {
        this(collection, eVarArr, h.f4717d);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(Collection nameList, e[] eVarArr, Function1 function1) {
        this(null, null, nameList, function1, (e[]) Arrays.copyOf(eVarArr, eVarArr.length));
        kotlin.jvm.internal.h.g(nameList, "nameList");
    }
}
