package A4;

import android.text.Html;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f77a = Pattern.compile("(&#13;)?&#10;");

    public static String a(CharSequence charSequence) {
        return f77a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
