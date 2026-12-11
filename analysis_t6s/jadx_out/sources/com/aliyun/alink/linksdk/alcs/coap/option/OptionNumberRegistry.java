package com.aliyun.alink.linksdk.alcs.coap.option;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class OptionNumberRegistry {
    public static final int ACCEPT = 17;
    public static final int BLOCK1 = 27;
    public static final int BLOCK2 = 23;
    public static final int CONTENT_FORMAT = 12;
    public static final int ETAG = 4;
    public static final int IF_MATCH = 1;
    public static final int IF_NONE_MATCH = 5;
    public static final int LOCATION_PATH = 8;
    public static final int LOCATION_QUERY = 20;
    public static final int MAX_AGE = 14;
    public static final int OBSERVE = 6;
    public static final int PROXY_SCHEME = 39;
    public static final int PROXY_URI = 35;
    public static final int RESERVED_0 = 0;
    public static final int RESERVED_1 = 128;
    public static final int RESERVED_2 = 132;
    public static final int RESERVED_3 = 136;
    public static final int RESERVED_4 = 140;
    public static final int SIZE1 = 60;
    public static final int SIZE2 = 28;
    public static final int UNKNOWN = -1;
    public static final int URI_HOST = 3;
    public static final int URI_PATH = 11;
    public static final int URI_PORT = 7;
    public static final int URI_QUERY = 15;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Defaults {
        public static final long MAX_AGE = 60;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Names {
        public static final String Accept = "Accept";
        public static final String Block1 = "Block1";
        public static final String Block2 = "Block2";
        public static final String Content_Format = "Content-Format";
        public static final String ETag = "ETag";
        public static final String If_Match = "If-Match";
        public static final String If_None_Match = "If-None-Match";
        public static final String Location_Path = "Location-Path";
        public static final String Location_Query = "Location-Query";
        public static final String Max_Age = "Max-Age";
        public static final String Observe = "Observe";
        public static final String Proxy_Scheme = "Proxy-Scheme";
        public static final String Proxy_Uri = "Proxy-Uri";
        public static final String Reserved = "Reserved";
        public static final String Size1 = "Size1";
        public static final String Size2 = "Size2";
        public static final String Uri_Host = "Uri-Host";
        public static final String Uri_Path = "Uri-Path";
        public static final String Uri_Port = "Uri-Port";
        public static final String Uri_Query = "Uri-Query";
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum optionFormats {
        INTEGER,
        STRING,
        OPAQUE,
        UNKNOWN
    }

    private OptionNumberRegistry() {
    }

    public static optionFormats getFormatByNr(int i3) {
        if (i3 != 1) {
            if (i3 != 17) {
                if (i3 != 20) {
                    if (i3 != 23) {
                        if (i3 != 35 && i3 != 39) {
                            if (i3 != 60) {
                                if (i3 != 11) {
                                    if (i3 != 12 && i3 != 14) {
                                        if (i3 != 15) {
                                            if (i3 != 27 && i3 != 28) {
                                                switch (i3) {
                                                    case 3:
                                                    case 8:
                                                        break;
                                                    case 4:
                                                        break;
                                                    case 5:
                                                    case 6:
                                                    case 7:
                                                        break;
                                                    default:
                                                        return optionFormats.UNKNOWN;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return optionFormats.STRING;
            }
            return optionFormats.INTEGER;
        }
        return optionFormats.OPAQUE;
    }

    public static boolean isCacheKey(int i3) {
        return !isNoCacheKey(i3);
    }

    public static boolean isCritical(int i3) {
        return (i3 & 1) != 0;
    }

    public static boolean isElective(int i3) {
        return (i3 & 1) == 0;
    }

    public static boolean isNoCacheKey(int i3) {
        return (i3 & 30) == 28;
    }

    public static boolean isSafe(int i3) {
        return !isUnsafe(i3);
    }

    public static boolean isSingleValue(int i3) {
        return (i3 == 1 || i3 == 4 || i3 == 8 || i3 == 11 || i3 == 15 || i3 == 20) ? false : true;
    }

    public static boolean isUnsafe(int i3) {
        return (i3 & 2) > 0;
    }

    public static boolean isUriOption(int i3) {
        return i3 == 3 || i3 == 11 || i3 == 7 || i3 == 15;
    }

    public static int toNumber(String str) {
        if ("If-Match".equals(str)) {
            return 1;
        }
        if (Names.Uri_Host.equals(str)) {
            return 3;
        }
        if ("ETag".equals(str)) {
            return 4;
        }
        if ("If-None-Match".equals(str)) {
            return 5;
        }
        if (Names.Uri_Port.equals(str)) {
            return 7;
        }
        if (Names.Location_Path.equals(str)) {
            return 8;
        }
        if (Names.Uri_Path.equals(str)) {
            return 11;
        }
        if (Names.Content_Format.equals(str)) {
            return 12;
        }
        if ("Max-Age".equals(str)) {
            return 14;
        }
        if (Names.Uri_Query.equals(str)) {
            return 15;
        }
        if ("Accept".equals(str)) {
            return 17;
        }
        if (Names.Location_Query.equals(str)) {
            return 20;
        }
        if (Names.Proxy_Uri.equals(str)) {
            return 35;
        }
        if (Names.Proxy_Scheme.equals(str)) {
            return 39;
        }
        if (Names.Observe.equals(str)) {
            return 6;
        }
        if (Names.Block2.equals(str)) {
            return 23;
        }
        if (Names.Block1.equals(str)) {
            return 27;
        }
        if (Names.Size2.equals(str)) {
            return 28;
        }
        return Names.Size1.equals(str) ? 60 : -1;
    }

    public static String toString(int i3) {
        if (i3 == 0) {
            return Names.Reserved;
        }
        if (i3 == 1) {
            return "If-Match";
        }
        if (i3 == 11) {
            return Names.Uri_Path;
        }
        if (i3 == 12) {
            return Names.Content_Format;
        }
        if (i3 == 14) {
            return "Max-Age";
        }
        if (i3 == 15) {
            return Names.Uri_Query;
        }
        if (i3 == 17) {
            return "Accept";
        }
        if (i3 == 20) {
            return Names.Location_Query;
        }
        if (i3 == 23) {
            return Names.Block2;
        }
        if (i3 == 35) {
            return Names.Proxy_Uri;
        }
        if (i3 == 39) {
            return Names.Proxy_Scheme;
        }
        if (i3 == 60) {
            return Names.Size1;
        }
        if (i3 == 128 || i3 == 132 || i3 == 136 || i3 == 140) {
            return Names.Reserved;
        }
        if (i3 == 27) {
            return Names.Block1;
        }
        if (i3 == 28) {
            return Names.Size2;
        }
        switch (i3) {
            case 3:
                return Names.Uri_Host;
            case 4:
                return "ETag";
            case 5:
                return "If-None-Match";
            case 6:
                return Names.Observe;
            case 7:
                return Names.Uri_Port;
            case 8:
                return Names.Location_Path;
            default:
                return String.format("Unknown (%d)", Integer.valueOf(i3));
        }
    }
}
