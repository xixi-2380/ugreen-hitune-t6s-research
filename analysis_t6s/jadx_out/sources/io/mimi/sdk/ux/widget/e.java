package io.mimi.sdk.ux.widget;

import android.text.style.StyleSpan;
import com.ugreen.iot.ui.f;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.E;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StyleSpan f32629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f32630b;
    public static final Function2[] c;

    static {
        Pair pair = new Pair('*', '*');
        f32629a = new StyleSpan(1);
        Pair[] pairArr = {new Pair(pair, new Function2() { // from class: io.mimi.sdk.ux.widget.StyledTextViewKt$stylingSpecs$1
            public final Object invoke(int i3, p051dc.a aVar) {
                return e.f32629a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (p051dc.a) obj2);
            }
        }), new Pair(new Pair('[', ']'), new Function2() { // from class: io.mimi.sdk.ux.widget.StyledTextViewKt$stylingSpecs$2
            public final Object invoke(int i3, p051dc.a aVar) {
                return new f(i3, aVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (p051dc.a) obj2);
            }
        })};
        LinkedHashMap linkedHashMap = new LinkedHashMap(E.M(2));
        E.R(linkedHashMap, pairArr);
        f32630b = linkedHashMap;
        Collection collectionValues = linkedHashMap.values();
        h.f(collectionValues, "stylingSpecs.values");
        c = (Function2[]) collectionValues.toArray(new Function2[0]);
    }
}
