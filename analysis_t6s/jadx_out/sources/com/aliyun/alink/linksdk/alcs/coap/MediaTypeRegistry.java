package com.aliyun.alink.linksdk.alcs.coap;

import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Set;
import java.util.regex.Pattern;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MediaTypeRegistry {
    public static final int APPLICATION_ATOM_XML = 45;
    public static final int APPLICATION_CBOR = 60;
    public static final int APPLICATION_EXI = 47;
    public static final int APPLICATION_FASTINFOSET = 48;
    public static final int APPLICATION_JSON = 50;
    public static final int APPLICATION_LINK_FORMAT = 40;
    public static final int APPLICATION_OCTET_STREAM = 42;
    public static final int APPLICATION_RDF_XML = 43;
    public static final int APPLICATION_SOAP_FASTINFOSET = 49;
    public static final int APPLICATION_SOAP_XML = 44;
    public static final int APPLICATION_VND_OMA_LWM2M_JSON = 11543;
    public static final int APPLICATION_VND_OMA_LWM2M_TLV = 11542;
    public static final int APPLICATION_XML = 41;
    public static final int APPLICATION_XMPP_XML = 46;
    public static final int APPLICATION_X_OBIX_BINARY = 51;
    public static final int AUDIO_RAW = 25;
    public static final int IMAGE_GIF = 21;
    public static final int IMAGE_JPEG = 22;
    public static final int IMAGE_PNG = 23;
    public static final int IMAGE_TIFF = 24;
    public static final int TEXT_CSV = 2;
    public static final int TEXT_HTML = 3;
    public static final int TEXT_PLAIN = 0;
    public static final int TEXT_XML = 1;
    public static final int UNDEFINED = -1;
    public static final int VIDEO_RAW = 26;
    private static final HashMap<Integer, String[]> registry = new HashMap<>();

    static {
        add(-1, "unknown", "???");
        add(0, HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE, "txt");
        add(2, "text/csv", "csv");
        add(3, "text/html", "html");
        add(21, "image/gif", "gif");
        add(22, "image/jpeg", "jpg");
        add(23, "image/png", "png");
        add(24, "image/tiff", "tif");
        add(40, "application/link-format", "wlnk");
        add(41, "application/xml", "xml");
        add(42, "application/octet-stream", "bin");
        add(43, "application/rdf+xml", "rdf");
        add(44, "application/soap+xml", "soap");
        add(45, "application/atom+xml", "atom");
        add(46, "application/xmpp+xml", "xmpp");
        add(47, "application/exi", "exi");
        add(48, "application/fastinfoset", "finf");
        add(49, "application/soap+fastinfoset", "soap.finf");
        add(50, HttpHeaders.Values.APPLICATION_JSON, "json");
        add(51, "application/x-obix-binary", "obix");
        add(60, "application/cbor", "cbor");
        add(APPLICATION_VND_OMA_LWM2M_TLV, "application/vnd.oma.lwm2m+tlv", "tlv");
        add(APPLICATION_VND_OMA_LWM2M_JSON, "application/vnd.oma.lwm2m+json", "json");
    }

    private static void add(int i3, String str, String str2) {
        registry.put(Integer.valueOf(i3), new String[]{str, str2});
    }

    public static Set<Integer> getAllMediaTypes() {
        return registry.keySet();
    }

    public static boolean isPrintable(int i3) {
        if (i3 != -1 && i3 != 0 && i3 != 1 && i3 != 2 && i3 != 3 && i3 != 40 && i3 != 41 && i3 != 50 && i3 != 11543) {
            switch (i3) {
                case 43:
                case 44:
                case 45:
                case 46:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }

    public static int parse(String str) {
        if (str == null) {
            return -1;
        }
        for (Integer num : registry.keySet()) {
            if (registry.get(num)[0].equalsIgnoreCase(str)) {
                return num.intValue();
            }
        }
        return -1;
    }

    public static Integer[] parseWildcard(String str) {
        Pattern patternCompile = Pattern.compile(str.trim().substring(0, str.indexOf(42)).trim().concat(".*"));
        LinkedList linkedList = new LinkedList();
        for (Integer num : registry.keySet()) {
            if (patternCompile.matcher(registry.get(num)[0]).matches()) {
                linkedList.add(num);
            }
        }
        return (Integer[]) linkedList.toArray(new Integer[0]);
    }

    public static String toFileExtension(int i3) {
        String[] strArr = registry.get(Integer.valueOf(i3));
        return strArr != null ? strArr[1] : B.b(i3, "unknown_");
    }

    public static String toString(int i3) {
        String[] strArr = registry.get(Integer.valueOf(i3));
        return strArr != null ? strArr[0] : B.b(i3, "unknown/");
    }
}
