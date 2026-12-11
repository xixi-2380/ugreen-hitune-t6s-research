package C4;

import android.graphics.Color;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: C4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0167b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f588a = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f589b = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    public static final Pattern c = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f590d;

    static {
        HashMap map = new HashMap();
        f590d = map;
        D0.c.x(-984833, map, "aliceblue", -332841, "antiquewhite");
        D0.c.D(map, "aqua", -16711681, -8388652, "aquamarine");
        D0.c.x(-983041, map, "azure", -657956, "beige");
        D0.c.x(-6972, map, "bisque", -16777216, "black");
        D0.c.x(-5171, map, "blanchedalmond", -16776961, "blue");
        D0.c.x(-7722014, map, "blueviolet", -5952982, "brown");
        D0.c.x(-2180985, map, "burlywood", -10510688, "cadetblue");
        D0.c.x(-8388864, map, "chartreuse", -2987746, "chocolate");
        D0.c.x(-32944, map, "coral", -10185235, "cornflowerblue");
        D0.c.x(-1828, map, "cornsilk", -2354116, "crimson");
        D0.c.D(map, "cyan", -16711681, -16777077, "darkblue");
        D0.c.x(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
        D0.c.D(map, "darkgray", -5658199, -16751616, "darkgreen");
        D0.c.D(map, "darkgrey", -5658199, -4343957, "darkkhaki");
        D0.c.x(-7667573, map, "darkmagenta", -11179217, "darkolivegreen");
        D0.c.x(-29696, map, "darkorange", -6737204, "darkorchid");
        D0.c.x(-7667712, map, "darkred", -1468806, "darksalmon");
        D0.c.x(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        D0.c.D(map, "darkturquoise", -16724271, -7077677, "darkviolet");
        D0.c.x(-60269, map, "deeppink", -16728065, "deepskyblue");
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        D0.c.D(map, "dodgerblue", -14774017, -5103070, "firebrick");
        D0.c.x(-1296, map, "floralwhite", -14513374, "forestgreen");
        D0.c.D(map, "fuchsia", -65281, -2302756, "gainsboro");
        D0.c.x(-460545, map, "ghostwhite", -10496, "gold");
        map.put("goldenrod", -2448096);
        map.put("gray", -8355712);
        D0.c.x(-16744448, map, "green", -5374161, "greenyellow");
        D0.c.D(map, "grey", -8355712, -983056, "honeydew");
        D0.c.x(-38476, map, "hotpink", -3318692, "indianred");
        D0.c.x(-11861886, map, "indigo", -16, "ivory");
        D0.c.x(-989556, map, "khaki", -1644806, "lavender");
        D0.c.x(-3851, map, "lavenderblush", -8586240, "lawngreen");
        D0.c.x(-1331, map, "lemonchiffon", -5383962, "lightblue");
        D0.c.x(-1015680, map, "lightcoral", -2031617, "lightcyan");
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        D0.c.x(-18751, map, "lightpink", -24454, "lightsalmon");
        D0.c.x(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        D0.c.D(map, "lightsteelblue", -5192482, -32, "lightyellow");
        D0.c.x(-16711936, map, "lime", -13447886, "limegreen");
        map.put("linen", -331546);
        map.put("magenta", -65281);
        D0.c.x(-8388608, map, "maroon", -10039894, "mediumaquamarine");
        D0.c.x(-16777011, map, "mediumblue", -4565549, "mediumorchid");
        D0.c.x(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
        D0.c.x(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
        D0.c.x(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
        D0.c.x(-15132304, map, "midnightblue", -655366, "mintcream");
        D0.c.x(-6943, map, "mistyrose", -6987, "moccasin");
        D0.c.x(-8531, map, "navajowhite", -16777088, "navy");
        D0.c.x(-133658, map, "oldlace", -8355840, "olive");
        D0.c.x(-9728477, map, "olivedrab", -23296, "orange");
        D0.c.x(-47872, map, "orangered", -2461482, "orchid");
        D0.c.x(-1120086, map, "palegoldenrod", -6751336, "palegreen");
        D0.c.x(-5247250, map, "paleturquoise", -2396013, "palevioletred");
        D0.c.x(-4139, map, "papayawhip", -9543, "peachpuff");
        D0.c.x(-3308225, map, "peru", -16181, "pink");
        D0.c.x(-2252579, map, "plum", -5185306, "powderblue");
        D0.c.x(-8388480, map, "purple", -10079335, "rebeccapurple");
        D0.c.x(-65536, map, "red", -4419697, "rosybrown");
        D0.c.x(-12490271, map, "royalblue", -7650029, "saddlebrown");
        D0.c.x(-360334, map, "salmon", -744352, "sandybrown");
        D0.c.x(-13726889, map, "seagreen", -2578, "seashell");
        D0.c.x(-6270419, map, "sienna", -4144960, "silver");
        D0.c.x(-7876885, map, "skyblue", -9807155, "slateblue");
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        D0.c.D(map, "snow", -1286, -16711809, "springgreen");
        D0.c.x(-12156236, map, "steelblue", -2968436, "tan");
        D0.c.x(-16744320, map, "teal", -2572328, "thistle");
        D0.c.x(-40121, map, "tomato", 0, "transparent");
        D0.c.x(-12525360, map, "turquoise", -1146130, "violet");
        D0.c.x(-663885, map, "wheat", -1, "white");
        D0.c.x(-657931, map, "whitesmoke", -256, "yellow");
        map.put("yellowgreen", -6632142);
    }

    public static int a(String str, boolean z10) {
        int i3;
        AbstractC0166a.e(!TextUtils.isEmpty(str));
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i10 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i10;
            }
            if (strReplace.length() == 9) {
                return ((i10 & 255) << 24) | (i10 >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (strReplace.startsWith("rgba")) {
            Matcher matcher = (z10 ? c : f589b).matcher(strReplace);
            if (matcher.matches()) {
                if (z10) {
                    String strGroup = matcher.group(4);
                    strGroup.getClass();
                    i3 = (int) (Float.parseFloat(strGroup) * 255.0f);
                } else {
                    String strGroup2 = matcher.group(4);
                    strGroup2.getClass();
                    i3 = Integer.parseInt(strGroup2, 10);
                }
                String strGroup3 = matcher.group(1);
                strGroup3.getClass();
                int i11 = Integer.parseInt(strGroup3, 10);
                String strGroup4 = matcher.group(2);
                strGroup4.getClass();
                int i12 = Integer.parseInt(strGroup4, 10);
                String strGroup5 = matcher.group(3);
                strGroup5.getClass();
                return Color.argb(i3, i11, i12, Integer.parseInt(strGroup5, 10));
            }
        } else if (strReplace.startsWith("rgb")) {
            Matcher matcher2 = f588a.matcher(strReplace);
            if (matcher2.matches()) {
                String strGroup6 = matcher2.group(1);
                strGroup6.getClass();
                int i13 = Integer.parseInt(strGroup6, 10);
                String strGroup7 = matcher2.group(2);
                strGroup7.getClass();
                int i14 = Integer.parseInt(strGroup7, 10);
                String strGroup8 = matcher2.group(3);
                strGroup8.getClass();
                return Color.rgb(i13, i14, Integer.parseInt(strGroup8, 10));
            }
        } else {
            Integer num = (Integer) f590d.get(com.google.common.base.y.B(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }
}
