package androidx.compose.ui.text;

import com.facebook.react.uimanager.ViewProps;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "str", "start", "", ViewProps.END, "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class AnnotatedStringKt$toLowerCase$1 extends Lambda implements p051dc.o {
    final /* synthetic */ S.b $localeList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnotatedStringKt$toLowerCase$1(S.b bVar) {
        super(3);
        this.$localeList = bVar;
    }

    @Override // p051dc.o
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((String) obj, ((Number) obj2).intValue(), ((Number) obj3).intValue());
    }

    public final String invoke(String str, int i3, int i10) {
        String strSubstring = str.substring(i3, i10);
        kotlin.jvm.internal.h.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        S.b bVar = this.$localeList;
        String lowerCase = strSubstring.toLowerCase((Locale) (bVar.f4608a.isEmpty() ? S.c.f4610a.r().a() : bVar.a()).f4607a.f234b);
        kotlin.jvm.internal.h.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
