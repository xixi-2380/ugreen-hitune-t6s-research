package V3;

import C4.AbstractC0166a;
import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.C1196c1;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f5299a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f5300b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static Gb.a a(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!AbstractC0166a.r(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.createForMalformedContainer("Couldn't find xmp metadata", null);
        }
        ImmutableList immutableListOf = ImmutableList.of();
        long j = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (AbstractC0166a.r(xmlPullParserNewPullParser, "rdf:Description")) {
                int i3 = 0;
                for (int i10 = 0; i10 < 4; i10++) {
                    String strO = AbstractC0166a.o(xmlPullParserNewPullParser, f5299a[i10]);
                    if (strO != null) {
                        if (Integer.parseInt(strO) != 1) {
                            break loop0;
                        }
                        int i11 = 0;
                        while (true) {
                            if (i11 < 4) {
                                String strO2 = AbstractC0166a.o(xmlPullParserNewPullParser, f5300b[i11]);
                                if (strO2 != null) {
                                    j = Long.parseLong(strO2);
                                    if (j != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i11++;
                            }
                            j = -9223372036854775807L;
                            break;
                        }
                        while (true) {
                            if (i3 >= 2) {
                                immutableListOf = ImmutableList.of();
                                break;
                            }
                            String strO3 = AbstractC0166a.o(xmlPullParserNewPullParser, c[i3]);
                            if (strO3 != null) {
                                immutableListOf = ImmutableList.of(new b("image/jpeg", 0L, 0L), new b("video/mp4", Long.parseLong(strO3), 0L));
                                break;
                            }
                            i3++;
                        }
                    }
                }
                return null;
            }
            if (AbstractC0166a.r(xmlPullParserNewPullParser, "Container:Directory")) {
                immutableListOf = b(xmlPullParserNewPullParser, "Container", "Item");
            } else if (AbstractC0166a.r(xmlPullParserNewPullParser, "GContainer:Directory")) {
                immutableListOf = b(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!AbstractC0166a.q(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (immutableListOf.isEmpty()) {
            break loop0;
        }
        return new Gb.a(j, 2, immutableListOf);
        return null;
    }

    public static ImmutableList b(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        C1196c1 c1196c1Builder = ImmutableList.builder();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (AbstractC0166a.r(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strO = AbstractC0166a.o(xmlPullParser, strConcat3);
                String strO2 = AbstractC0166a.o(xmlPullParser, strConcat4);
                String strO3 = AbstractC0166a.o(xmlPullParser, strConcat5);
                String strO4 = AbstractC0166a.o(xmlPullParser, strConcat6);
                if (strO == null || strO2 == null) {
                    return ImmutableList.of();
                }
                c1196c1Builder.d(new b(strO, strO3 != null ? Long.parseLong(strO3) : 0L, strO4 != null ? Long.parseLong(strO4) : 0L));
            }
        } while (!AbstractC0166a.q(xmlPullParser, strConcat2));
        return c1196c1Builder.b();
    }
}
