package com.google.protobuf;

import androidx.appcompat.widget.d1;
import androidx.media3.common.d;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class RuntimeVersion {
    public static final RuntimeDomain DOMAIN;
    public static final int MAJOR = 4;
    private static final int MAX_WARNING_COUNT = 20;
    public static final int MINOR = 30;
    public static final RuntimeDomain OSS_DOMAIN;
    public static final int OSS_MAJOR = 4;
    public static final int OSS_MINOR = 30;
    public static final int OSS_PATCH = 2;
    public static final String OSS_SUFFIX = "";
    public static final int PATCH = 2;
    public static final String SUFFIX = "";
    private static final String VERSION_STRING;
    private static final Logger logger;
    static int majorWarningLoggedCount;
    static int minorWarningLoggedCount;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static final class ProtobufRuntimeVersionException extends RuntimeException {
        public ProtobufRuntimeVersionException(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum RuntimeDomain {
        GOOGLE_INTERNAL,
        PUBLIC
    }

    static {
        RuntimeDomain runtimeDomain = RuntimeDomain.PUBLIC;
        OSS_DOMAIN = runtimeDomain;
        DOMAIN = runtimeDomain;
        majorWarningLoggedCount = 0;
        minorWarningLoggedCount = 0;
        VERSION_STRING = versionString(4, 30, 2, "");
        logger = Logger.getLogger(RuntimeVersion.class.getName());
    }

    private RuntimeVersion() {
    }

    private static boolean checkDisabled() {
        String str = System.getenv("TEMPORARILY_DISABLE_PROTOBUF_VERSION_CHECK");
        return str != null && str.equals("true");
    }

    public static void validateProtobufGencodeVersion(RuntimeDomain runtimeDomain, int i3, int i10, int i11, String str, String str2) {
        validateProtobufGencodeVersionImpl(runtimeDomain, i3, i10, i11, str, str2);
    }

    private static void validateProtobufGencodeVersionImpl(RuntimeDomain runtimeDomain, int i3, int i10, int i11, String str, String str2) {
        String strVersionString;
        if (checkDisabled()) {
            return;
        }
        if (i3 < 0 || i10 < 0 || i11 < 0) {
            throw new ProtobufRuntimeVersionException("Invalid gencode version: " + versionString(i3, i10, i11, str));
        }
        RuntimeDomain runtimeDomain2 = DOMAIN;
        if (runtimeDomain != runtimeDomain2) {
            throw new ProtobufRuntimeVersionException("Detected mismatched Protobuf Gencode/Runtime domains when loading " + str2 + ": gencode " + runtimeDomain + ", runtime " + runtimeDomain2 + ". Cross-domain usage of Protobuf is not supported.");
        }
        if (i3 == 4) {
            strVersionString = null;
        } else {
            if (i3 != 3 || majorWarningLoggedCount >= 20) {
                throw new ProtobufRuntimeVersionException(d1.p(VERSION_STRING, ". Same major version is required.", d.o("Detected mismatched Protobuf Gencode/Runtime major versions when loading ", str2, ": gencode ", versionString(i3, i10, i11, str), ", runtime ")));
            }
            strVersionString = versionString(i3, i10, i11, str);
            Logger logger2 = logger;
            StringBuilder sbO = d.o(" Protobuf gencode version ", strVersionString, " is exactly one major version older than the runtime version ", VERSION_STRING, " at ");
            sbO.append(str2);
            sbO.append(". Please update the gencode to avoid compatibility violations in the next runtime release.");
            logger2.warning(sbO.toString());
            majorWarningLoggedCount++;
        }
        if (30 < i10 || (i10 == 30 && 2 < i11)) {
            if (strVersionString == null) {
                strVersionString = versionString(i3, i10, i11, str);
            }
            throw new ProtobufRuntimeVersionException(d1.p(VERSION_STRING, ". Runtime version cannot be older than the linked gencode version.", d.o("Detected incompatible Protobuf Gencode/Runtime versions when loading ", str2, ": gencode ", strVersionString, ", runtime ")));
        }
        if (str.equals("")) {
            return;
        }
        if (strVersionString == null) {
            strVersionString = versionString(i3, i10, i11, str);
        }
        throw new ProtobufRuntimeVersionException(d1.p(VERSION_STRING, ". Version suffixes must be the same.", d.o("Detected mismatched Protobuf Gencode/Runtime version suffixes when loading ", str2, ": gencode ", strVersionString, ", runtime ")));
    }

    private static String versionString(int i3, int i10, int i11, String str) {
        return String.format("%d.%d.%d%s", Integer.valueOf(i3), Integer.valueOf(i10), Integer.valueOf(i11), str);
    }
}
