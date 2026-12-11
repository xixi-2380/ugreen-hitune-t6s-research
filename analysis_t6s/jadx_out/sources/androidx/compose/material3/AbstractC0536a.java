package androidx.compose.material3;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: androidx.compose.material3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0536a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f10087a = new WeakHashMap();

    public static String a(int i3, int i10) {
        int i11 = (i10 & 1) == 0 ? 2 : 1;
        String str = i11 + ".40.false." + Locale.getDefault().toLanguageTag();
        WeakHashMap weakHashMap = f10087a;
        Object obj = weakHashMap.get(str);
        Object obj2 = obj;
        if (obj == null) {
            NumberFormat integerInstance = NumberFormat.getIntegerInstance();
            integerInstance.setGroupingUsed(false);
            integerInstance.setMinimumIntegerDigits(i11);
            integerInstance.setMaximumIntegerDigits(40);
            weakHashMap.put(str, integerInstance);
            obj2 = integerInstance;
        }
        return ((NumberFormat) obj2).format(Integer.valueOf(i3));
    }
}
