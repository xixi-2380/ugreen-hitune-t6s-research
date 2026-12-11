package p177nc;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.h;
import kotlin.reflect.jvm.internal.impl.resolve.constants.C2009a;
import kotlin.reflect.jvm.internal.impl.resolve.constants.b;
import kotlin.reflect.jvm.internal.impl.resolve.constants.y;
import p152lc.g;
import p152lc.i;
import p152lc.n;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f36170a = h.e("message");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f36171b = h.e("replaceWith");
    public static final h c = h.e(MapBundleKey.MapObjKey.OBJ_LEVEL);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f36172d = h.e("expression");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f36173e = h.e("imports");

    public static final i a(i iVar, String message, String replaceWith, String str) {
        kotlin.jvm.internal.h.g(iVar, "<this>");
        kotlin.jvm.internal.h.g(message, "message");
        kotlin.jvm.internal.h.g(replaceWith, "replaceWith");
        i iVar2 = new i(iVar, n.f35739o, E.O(new Pair(f36172d, new y(replaceWith)), new Pair(f36173e, new b(new g(iVar, 1), EmptyList.INSTANCE))));
        c cVar = n.f35737m;
        Pair pair = new Pair(f36170a, new y(message));
        Pair pair2 = new Pair(f36171b, new C2009a((Object) iVar2));
        c topLevelFqName = n.f35738n;
        kotlin.jvm.internal.h.g(topLevelFqName, "topLevelFqName");
        c cVarE = topLevelFqName.e();
        h hVarF = topLevelFqName.f();
        kotlin.jvm.internal.h.f(hVarF, "shortName(...)");
        return new i(iVar, cVar, E.O(pair, pair2, new Pair(c, new kotlin.reflect.jvm.internal.impl.resolve.constants.i(new kotlin.reflect.jvm.internal.impl.name.b(cVarE, hVarF), h.e(str)))));
    }
}
