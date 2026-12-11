package p307zc;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.ugreen.unisdk.h6magic.utlis.g;
import java.util.LinkedHashMap;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f39624a = new d(NullabilityQualifier.NULLABLE, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f39625b;
    public static final d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f39626d;

    static {
        NullabilityQualifier nullabilityQualifier = NullabilityQualifier.NOT_NULL;
        f39625b = new d(nullabilityQualifier, false);
        c = new d(nullabilityQualifier, true);
        String strConcat = "java/lang/".concat("Object");
        String strConcat2 = "java/util/function/".concat("Predicate");
        String strConcat3 = "java/util/function/".concat("Function");
        String strConcat4 = "java/util/function/".concat("Consumer");
        String strConcat5 = "java/util/function/".concat("BiFunction");
        String strConcat6 = "java/util/function/".concat("BiConsumer");
        String strConcat7 = "java/util/function/".concat("UnaryOperator");
        String strConcat8 = "java/util/".concat("stream/Stream");
        String strConcat9 = "java/util/".concat("Optional");
        g gVar = new g(21);
        new z(gVar, "java/util/".concat("Iterator")).W("forEachRemaining", null, new g(strConcat4, 0));
        new z(gVar, "java/lang/".concat("Iterable")).W("spliterator", null, new k(4));
        z zVar = new z(gVar, "java/util/".concat("Collection"));
        zVar.W("removeIf", null, new g(strConcat2, 15));
        zVar.W("stream", null, new g(strConcat8, 22));
        zVar.W("parallelStream", null, new g(strConcat8, 23));
        z zVar2 = new z(gVar, "java/util/".concat("List"));
        zVar2.W("replaceAll", null, new g(strConcat7, 24));
        zVar2.W("addFirst", "2.1", new g(strConcat, 25));
        zVar2.W("addLast", "2.1", new g(strConcat, 26));
        zVar2.W("removeFirst", "2.1", new g(strConcat, 27));
        zVar2.W("removeLast", "2.1", new g(strConcat, 28));
        z zVar3 = new z(gVar, "java/util/".concat("LinkedList"));
        zVar3.W("addFirst", "2.1", new g(strConcat, 1));
        zVar3.W("addLast", "2.1", new g(strConcat, 2));
        zVar3.W("removeFirst", "2.1", new g(strConcat, 3));
        zVar3.W("removeLast", "2.1", new g(strConcat, 4));
        z zVar4 = new z(gVar, "java/util/".concat("Map"));
        zVar4.W("forEach", null, new g(strConcat6, 5));
        zVar4.W("putIfAbsent", null, new g(strConcat, 6));
        zVar4.W("replace", null, new g(strConcat, 7));
        zVar4.W("replace", null, new g(strConcat, 8));
        zVar4.W("replaceAll", null, new g(strConcat5, 9));
        zVar4.W("compute", null, new h(strConcat, strConcat5, 0));
        zVar4.W("computeIfAbsent", null, new h(strConcat, strConcat3, 1));
        zVar4.W("computeIfPresent", null, new h(strConcat, strConcat5, 2));
        zVar4.W("merge", null, new h(strConcat, strConcat5, 3));
        z zVar5 = new z(gVar, strConcat9);
        zVar5.W("empty", null, new g(strConcat9, 10));
        zVar5.W(MapBundleKey.MapObjKey.OBJ_OFFSET, null, new h(strConcat, strConcat9, 4));
        zVar5.W("ofNullable", null, new h(strConcat, strConcat9, 5));
        zVar5.W(TmpConstant.PROPERTY_IDENTIFIER_GET, null, new g(strConcat, 11));
        zVar5.W("ifPresent", null, new g(strConcat4, 12));
        new z(gVar, "java/lang/".concat("ref/Reference")).W(TmpConstant.PROPERTY_IDENTIFIER_GET, null, new g(strConcat, 13));
        new z(gVar, strConcat2).W("test", null, new g(strConcat, 14));
        new z(gVar, "java/util/function/".concat("BiPredicate")).W("test", null, new g(strConcat, 16));
        new z(gVar, strConcat4).W("accept", null, new g(strConcat, 17));
        new z(gVar, strConcat6).W("accept", null, new g(strConcat, 18));
        new z(gVar, strConcat3).W("apply", null, new g(strConcat, 19));
        new z(gVar, strConcat5).W("apply", null, new g(strConcat, 20));
        new z(gVar, "java/util/function/".concat("Supplier")).W(TmpConstant.PROPERTY_IDENTIFIER_GET, null, new g(strConcat, 21));
        f39626d = (LinkedHashMap) gVar.f29948b;
    }
}
