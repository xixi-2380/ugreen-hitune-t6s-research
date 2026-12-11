package p286y0;

import D0.c;
import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.linksdk.tmp.utils.ErrorCode;
import com.facebook.react.common.assets.ReactFontManager;
import com.quick.qt.analytics.autotrack.r;
import com.quick.qt.analytics.pro.bg;
import com.realsil.sdk.bbpro.params.Mmi;
import com.realsil.sdk.dfu.DfuException;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.ugreen.unisdk.h6magic.custom.ota.a;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import j$.util.DesugarTimeZone;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.codec.CharEncoding;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final e f39143U;
    public static final e[][] V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final e[] f39144W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final HashMap[] f39145X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final HashMap[] f39146Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final HashSet f39147Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final HashMap f39148a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final Charset f39149b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final byte[] f39150c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final byte[] f39151d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final Pattern f39152e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final Pattern f39153f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final Pattern f39154g0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FileDescriptor f39161b;
    public final AssetManager.AssetInputStream c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f39162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap[] f39163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f39164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ByteOrder f39165g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f39166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f39167i;
    public boolean j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f39168l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f39169m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f39170n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f39171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f39172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f39173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f39174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f39175s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final boolean f39155t = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final List f39156u = Arrays.asList(1, 6, 3, 8);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final List f39157v = Arrays.asList(2, 7, 4, 5);
    public static final int[] w = {8, 8, 8};
    public static final int[] x = {8};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f39158y = {-1, -40, -1};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f39159z = {Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_RWS_SYNC_RINGTONE, 112};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final byte[] f39123A = {Mmi.AU_MMI_LED2_SWITCH, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, 49};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final byte[] f39124B = {Mmi.AU_MMI_OUTPUT_INDICATION_2, Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_OUTPUT_INDICATION_3, Mmi.AU_MMI_AUDIO_EFFECT_NEXT};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final byte[] f39125C = {79, 76, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, 77, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 0};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final byte[] f39126D = {79, 76, Mmi.AU_MMI_DEV_DISCONNECT_ALL_LINK, 77, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, 0, 73, 73};

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final byte[] f39127E = {Mmi.AU_MMI_AUDIO_DUAL_EFFECT_SWITCH, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE, 78, 71, 13, 10, BinaryMemcacheOpcodes.PREPENDQ, 10};

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final byte[] f39128F = {Mmi.AU_MMI_AUDIO_PASS_THROUGH, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, 73, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE};

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final byte[] f39129G = {73, 72, 68, 82};

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final byte[] f39130H = {73, 69, 78, 68};

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final byte[] f39131I = {82, 73, 70, 70};

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final byte[] f39132J = {Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, 69, 66, Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE};

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final byte[] f39133K = {69, Mmi.AU_MMI_DEV_FACTORY_RESET_TO_DEFAULT, 73, 70};

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final byte[] f39134L = {-99, 1, 42};

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final byte[] f39135M = "VP8X".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final byte[] f39136N = "VP8L".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final byte[] f39137O = "VP8 ".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final byte[] f39138P = "ANIM".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final byte[] f39139Q = "ANMF".getBytes(Charset.defaultCharset());

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final String[] f39140R = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final int[] f39141S = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final byte[] f39142T = {65, Mmi.AU_MMI_DEV_LINK_LAST_DEVICE, 67, 73, 73, 0, 0, 0};

    static {
        e[] eVarArr = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ImageWidth", 256, 3, 4), new e("ImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", DfuException.ERROR_READ_DEVICE_INFO_ERROR, 2), new e("Make", DfuException.ERROR_READ_APP_INFO_ERROR, 2), new e("Model", DfuException.ERROR_READ_PATCH_INFO_ERROR, 2), new e("StripOffsets", 273, 3, 4), new e("Orientation", DfuException.ERROR_USER_NOT_ACTIVE_IMAGE_ERROR, 3), new e("SamplesPerPixel", DfuException.ERROR_READ_REMOTE_MAC_ADDR, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", DfuException.ERROR_SEND_COMMAND_FAIL, 3, 4), new e("XResolution", 282, 5), new e("YResolution", DfuException.ERROR_DFU_ROLE_SWAP_FAILED, 5), new e("PlanarConfiguration", DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", ErrorCode.ERROR_CODE_ONLINEFAIL, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", DMErrorCode.ERROR_CMP_REGISTER_CONNECT_IS_REGISTERING, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("SensorTopBorder", 4, 4), new e("SensorLeftBorder", 5, 4), new e("SensorBottomBorder", 6, 4), new e("SensorRightBorder", 7, 4), new e("ISO", 23, 3), new e("JpgFromRaw", 46, 7), new e("Xmp", ReactFontManager.TypefaceStyle.BOLD, 1)};
        e[] eVarArr2 = {new e("ExposureTime", 33434, 5), new e("FNumber", 33437, 5), new e("ExposureProgram", 34850, 3), new e("SpectralSensitivity", 34852, 2), new e("PhotographicSensitivity", 34855, 3), new e("OECF", 34856, 7), new e("SensitivityType", 34864, 3), new e("StandardOutputSensitivity", 34865, 4), new e("RecommendedExposureIndex", 34866, 4), new e("ISOSpeed", 34867, 4), new e("ISOSpeedLatitudeyyy", 34868, 4), new e("ISOSpeedLatitudezzz", 34869, 4), new e("ExifVersion", 36864, 2), new e("DateTimeOriginal", 36867, 2), new e("DateTimeDigitized", 36868, 2), new e("OffsetTime", 36880, 2), new e("OffsetTimeOriginal", 36881, 2), new e("OffsetTimeDigitized", 36882, 2), new e("ComponentsConfiguration", bg.f24133a, 7), new e("CompressedBitsPerPixel", 37122, 5), new e("ShutterSpeedValue", 37377, 10), new e("ApertureValue", 37378, 5), new e("BrightnessValue", 37379, 10), new e("ExposureBiasValue", 37380, 10), new e("MaxApertureValue", 37381, 5), new e("SubjectDistance", 37382, 5), new e("MeteringMode", 37383, 3), new e("LightSource", 37384, 3), new e("Flash", 37385, 3), new e("FocalLength", 37386, 5), new e("SubjectArea", 37396, 3), new e("MakerNote", 37500, 7), new e("UserComment", 37510, 7), new e("SubSecTime", 37520, 2), new e("SubSecTimeOriginal", 37521, 2), new e("SubSecTimeDigitized", 37522, 2), new e("FlashpixVersion", 40960, 7), new e("ColorSpace", 40961, 3), new e("PixelXDimension", 40962, 3, 4), new e("PixelYDimension", 40963, 3, 4), new e("RelatedSoundFile", 40964, 2), new e("InteroperabilityIFDPointer", 40965, 4), new e("FlashEnergy", 41483, 5), new e("SpatialFrequencyResponse", 41484, 7), new e("FocalPlaneXResolution", 41486, 5), new e("FocalPlaneYResolution", 41487, 5), new e("FocalPlaneResolutionUnit", 41488, 3), new e("SubjectLocation", 41492, 3), new e("ExposureIndex", 41493, 5), new e("SensingMethod", 41495, 3), new e("FileSource", 41728, 7), new e("SceneType", 41729, 7), new e("CFAPattern", 41730, 7), new e("CustomRendered", 41985, 3), new e("ExposureMode", 41986, 3), new e("WhiteBalance", 41987, 3), new e("DigitalZoomRatio", 41988, 5), new e("FocalLengthIn35mmFilm", 41989, 3), new e("SceneCaptureType", 41990, 3), new e("GainControl", 41991, 3), new e("Contrast", 41992, 3), new e("Saturation", 41993, 3), new e("Sharpness", 41994, 3), new e("DeviceSettingDescription", 41995, 7), new e("SubjectDistanceRange", 41996, 3), new e("ImageUniqueID", 42016, 2), new e("CameraOwnerName", 42032, 2), new e("BodySerialNumber", 42033, 2), new e("LensSpecification", 42034, 5), new e("LensMake", 42035, 2), new e("LensModel", 42036, 2), new e("Gamma", 42240, 5), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        e[] eVarArr3 = {new e("GPSVersionID", 0, 1), new e("GPSLatitudeRef", 1, 2), new e("GPSLatitude", 2, 5, 10), new e("GPSLongitudeRef", 3, 2), new e("GPSLongitude", 4, 5, 10), new e("GPSAltitudeRef", 5, 1), new e("GPSAltitude", 6, 5), new e("GPSTimeStamp", 7, 5), new e("GPSSatellites", 8, 2), new e("GPSStatus", 9, 2), new e("GPSMeasureMode", 10, 2), new e("GPSDOP", 11, 5), new e("GPSSpeedRef", 12, 2), new e("GPSSpeed", 13, 5), new e("GPSTrackRef", 14, 2), new e("GPSTrack", 15, 5), new e("GPSImgDirectionRef", 16, 2), new e("GPSImgDirection", 17, 5), new e("GPSMapDatum", 18, 2), new e("GPSDestLatitudeRef", 19, 2), new e("GPSDestLatitude", 20, 5), new e("GPSDestLongitudeRef", 21, 2), new e("GPSDestLongitude", 22, 5), new e("GPSDestBearingRef", 23, 2), new e("GPSDestBearing", 24, 5), new e("GPSDestDistanceRef", 25, 2), new e("GPSDestDistance", 26, 5), new e("GPSProcessingMethod", 27, 7), new e("GPSAreaInformation", 28, 7), new e("GPSDateStamp", 29, 2), new e("GPSDifferential", 30, 3), new e("GPSHPositioningError", 31, 5)};
        e[] eVarArr4 = {new e("InteroperabilityIndex", 1, 2)};
        e[] eVarArr5 = {new e("NewSubfileType", 254, 4), new e("SubfileType", 255, 4), new e("ThumbnailImageWidth", 256, 3, 4), new e("ThumbnailImageLength", 257, 3, 4), new e("BitsPerSample", 258, 3), new e("Compression", 259, 3), new e("PhotometricInterpretation", 262, 3), new e("ImageDescription", DfuException.ERROR_READ_DEVICE_INFO_ERROR, 2), new e("Make", DfuException.ERROR_READ_APP_INFO_ERROR, 2), new e("Model", DfuException.ERROR_READ_PATCH_INFO_ERROR, 2), new e("StripOffsets", 273, 3, 4), new e("ThumbnailOrientation", DfuException.ERROR_USER_NOT_ACTIVE_IMAGE_ERROR, 3), new e("SamplesPerPixel", DfuException.ERROR_READ_REMOTE_MAC_ADDR, 3), new e("RowsPerStrip", 278, 3, 4), new e("StripByteCounts", DfuException.ERROR_SEND_COMMAND_FAIL, 3, 4), new e("XResolution", 282, 5), new e("YResolution", DfuException.ERROR_DFU_ROLE_SWAP_FAILED, 5), new e("PlanarConfiguration", DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE, 3), new e("ResolutionUnit", 296, 3), new e("TransferFunction", 301, 3), new e("Software", 305, 2), new e("DateTime", ErrorCode.ERROR_CODE_ONLINEFAIL, 2), new e("Artist", 315, 2), new e("WhitePoint", 318, 5), new e("PrimaryChromaticities", 319, 5), new e("SubIFDPointer", 330, 4), new e("JPEGInterchangeFormat", 513, 4), new e("JPEGInterchangeFormatLength", 514, 4), new e("YCbCrCoefficients", DMErrorCode.ERROR_CMP_REGISTER_CONNECT_IS_REGISTERING, 5), new e("YCbCrSubSampling", 530, 3), new e("YCbCrPositioning", 531, 3), new e("ReferenceBlackWhite", 532, 5), new e("Copyright", 33432, 2), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("DNGVersion", 50706, 1), new e("DefaultCropSize", 50720, 3, 4)};
        f39143U = new e("StripOffsets", 273, 3);
        V = new e[][]{eVarArr, eVarArr2, eVarArr3, eVarArr4, eVarArr5, eVarArr, new e[]{new e("ThumbnailImage", 256, 7), new e("CameraSettingsIFDPointer", 8224, 4), new e("ImageProcessingIFDPointer", 8256, 4)}, new e[]{new e("PreviewImageStart", 257, 4), new e("PreviewImageLength", 258, 4)}, new e[]{new e("AspectFrame", 4371, 3)}, new e[]{new e("ColorSpace", 55, 3)}};
        f39144W = new e[]{new e("SubIFDPointer", 330, 4), new e("ExifIFDPointer", 34665, 4), new e("GPSInfoIFDPointer", 34853, 4), new e("InteroperabilityIFDPointer", 40965, 4), new e("CameraSettingsIFDPointer", 8224, 1), new e("ImageProcessingIFDPointer", 8256, 1)};
        f39145X = new HashMap[10];
        f39146Y = new HashMap[10];
        f39147Z = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        f39148a0 = new HashMap();
        Charset charsetForName = Charset.forName(CharEncoding.US_ASCII);
        f39149b0 = charsetForName;
        f39150c0 = "Exif\u0000\u0000".getBytes(charsetForName);
        f39151d0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        new SimpleDateFormat(r.c, locale).setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        int i3 = 0;
        while (true) {
            e[][] eVarArr6 = V;
            if (i3 >= eVarArr6.length) {
                HashMap map = f39148a0;
                e[] eVarArr7 = f39144W;
                map.put(Integer.valueOf(eVarArr7[0].f39118a), 5);
                map.put(Integer.valueOf(eVarArr7[1].f39118a), 1);
                map.put(Integer.valueOf(eVarArr7[2].f39118a), 2);
                map.put(Integer.valueOf(eVarArr7[3].f39118a), 3);
                map.put(Integer.valueOf(eVarArr7[4].f39118a), 7);
                map.put(Integer.valueOf(eVarArr7[5].f39118a), 8);
                Pattern.compile(".*[1-9].*");
                f39152e0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f39153f0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f39154g0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f39145X[i3] = new HashMap();
            f39146Y[i3] = new HashMap();
            for (e eVar : eVarArr6[i3]) {
                f39145X[i3].put(Integer.valueOf(eVar.f39118a), eVar);
                f39146Y[i3].put(eVar.f39119b, eVar);
            }
            i3++;
        }
    }

    public h(String str) throws Throwable {
        e[][] eVarArr = V;
        this.f39163e = new HashMap[eVarArr.length];
        this.f39164f = new HashSet(eVarArr.length);
        this.f39165g = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.c = null;
        this.f39160a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (q(fileInputStream2.getFD())) {
                    this.f39161b = fileInputStream2.getFD();
                } else {
                    this.f39161b = null;
                }
                s(fileInputStream2);
                a.k(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                a.k(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static Pair o(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairO = o(strArrSplit[0]);
            if (((Integer) pairO.first).intValue() == 2) {
                return pairO;
            }
            for (int i3 = 1; i3 < strArrSplit.length; i3++) {
                Pair pairO2 = o(strArrSplit[i3]);
                int iIntValue = (((Integer) pairO2.first).equals(pairO.first) || ((Integer) pairO2.second).equals(pairO.first)) ? ((Integer) pairO.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairO.second).intValue() == -1 || !(((Integer) pairO2.first).equals(pairO.second) || ((Integer) pairO2.second).equals(pairO.second))) ? -1 : ((Integer) pairO.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairO = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairO = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairO;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j = Long.parseLong(str);
                    if (j < 0 || j > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                        return j < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public static boolean q(FileDescriptor fileDescriptor) {
        try {
            i.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f39155t) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    public static ByteOrder v(b bVar) throws IOException {
        short s10 = bVar.readShort();
        boolean z10 = f39155t;
        if (s10 == 18761) {
            if (z10) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s10 == 19789) {
            if (z10) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s10));
    }

    public final void A(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        if (f39155t) {
            Log.d("ExifInterface", "saveJpegAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        b bVar = new b(bufferedInputStream);
        c cVar = new c(bufferedOutputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.a(-40);
        String strB = b("Xmp");
        HashMap[] mapArr = this.f39163e;
        d dVar = (strB == null || !this.f39175s) ? null : (d) mapArr[0].remove("Xmp");
        cVar.a(-1);
        cVar.a(-31);
        I(cVar);
        if (dVar != null) {
            mapArr[0].put("Xmp", dVar);
        }
        byte[] bArr = new byte[4096];
        while (bVar.readByte() == -1) {
            byte b10 = bVar.readByte();
            if (b10 == -39 || b10 == -38) {
                cVar.a(-1);
                cVar.a(b10);
                a.m(bVar, cVar);
                return;
            }
            if (b10 != -31) {
                cVar.a(-1);
                cVar.a(b10);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.m(unsignedShort);
                int i3 = unsignedShort - 2;
                if (i3 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i3 > 0) {
                    int i10 = bVar.read(bArr, 0, Math.min(i3, 4096));
                    if (i10 < 0) {
                        break;
                    }
                    cVar.write(bArr, 0, i10);
                    i3 -= i10;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int i11 = unsignedShort2 - 2;
                if (i11 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i11 >= 6) {
                    bVar.readFully(bArr2);
                    if (Arrays.equals(bArr2, f39150c0)) {
                        bVar.a(unsignedShort2 - 8);
                    }
                }
                cVar.a(-1);
                cVar.a(b10);
                cVar.m(unsignedShort2);
                if (i11 >= 6) {
                    i11 = unsignedShort2 - 8;
                    cVar.write(bArr2);
                }
                while (i11 > 0) {
                    int i12 = bVar.read(bArr, 0, Math.min(i11, 4096));
                    if (i12 < 0) {
                        break;
                    }
                    cVar.write(bArr, 0, i12);
                    i11 -= i12;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    public final void B(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        if (f39155t) {
            Log.d("ExifInterface", "savePngAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        b bVar = new b(bufferedInputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(bufferedOutputStream, byteOrder);
        byte[] bArr = f39127E;
        a.n(bVar, cVar, bArr.length);
        int i3 = this.f39171o;
        if (i3 == 0) {
            int i10 = bVar.readInt();
            cVar.c(i10);
            a.n(bVar, cVar, i10 + 8);
        } else {
            a.n(bVar, cVar, (i3 - bArr.length) - 8);
            bVar.a(bVar.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                I(cVar2);
                byte[] byteArray = ((ByteArrayOutputStream) cVar2.f39113a).toByteArray();
                cVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                cVar.c((int) crc32.getValue());
                a.k(byteArrayOutputStream2);
                a.m(bVar, cVar);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                a.k(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void C(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        int i3;
        int i10;
        int i11;
        ByteArrayOutputStream byteArrayOutputStream2;
        byte[] bArr;
        boolean z10;
        if (f39155t) {
            Log.d("ExifInterface", "saveWebpAttributes starting with (inputStream: " + bufferedInputStream + ", outputStream: " + bufferedOutputStream + ")");
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(bufferedInputStream, byteOrder);
        c cVar = new c(bufferedOutputStream, byteOrder);
        byte[] bArr2 = f39131I;
        a.n(bVar, cVar, bArr2.length);
        byte[] bArr3 = f39132J;
        bVar.a(bArr3.length + 4);
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream4, byteOrder);
                    int i12 = this.f39171o;
                    try {
                        try {
                            if (i12 != 0) {
                                a.n(bVar, cVar2, (i12 - ((bArr2.length + 4) + bArr3.length)) - 8);
                                bVar.a(4);
                                int i13 = bVar.readInt();
                                if (i13 % 2 != 0) {
                                    i13++;
                                }
                                bVar.a(i13);
                                I(cVar2);
                            } else {
                                byte[] bArr4 = new byte[4];
                                bVar.readFully(bArr4);
                                byte[] bArr5 = f39135M;
                                boolean zEquals = Arrays.equals(bArr4, bArr5);
                                byte[] bArr6 = f39137O;
                                byte[] bArr7 = f39136N;
                                if (!zEquals) {
                                    if (Arrays.equals(bArr4, bArr6) || Arrays.equals(bArr4, bArr7)) {
                                        int i14 = bVar.readInt();
                                        int i15 = i14 % 2 == 1 ? i14 + 1 : i14;
                                        byte[] bArr8 = new byte[3];
                                        boolean zEquals2 = Arrays.equals(bArr4, bArr6);
                                        boolean z11 = true;
                                        byte[] bArr9 = f39134L;
                                        if (zEquals2) {
                                            bVar.readFully(bArr8);
                                            byte[] bArr10 = new byte[3];
                                            bVar.readFully(bArr10);
                                            if (!Arrays.equals(bArr9, bArr10)) {
                                                throw new IOException("Error checking VP8 signature");
                                            }
                                            i3 = bVar.readInt();
                                            i15 -= 10;
                                            i10 = (i3 << 18) >> 18;
                                            i11 = (i3 << 2) >> 18;
                                            z11 = false;
                                        } else if (!Arrays.equals(bArr4, bArr7)) {
                                            i3 = 0;
                                            i10 = 0;
                                            z11 = false;
                                            i11 = 0;
                                        } else {
                                            if (bVar.readByte() != 47) {
                                                throw new IOException("Error checking VP8L signature");
                                            }
                                            i3 = bVar.readInt();
                                            i10 = (i3 & 16383) + 1;
                                            i11 = ((i3 & 268419072) >>> 14) + 1;
                                            if ((i3 & ClientDefaults.MAX_MSG_SIZE) == 0) {
                                                z11 = false;
                                            }
                                            i15 -= 5;
                                        }
                                        cVar2.write(bArr5);
                                        cVar2.c(10);
                                        byte[] bArr11 = new byte[10];
                                        if (z11) {
                                            bArr11[0] = (byte) (bArr11[0] | 16);
                                        }
                                        bArr11[0] = (byte) (bArr11[0] | 8);
                                        int i16 = i10 - 1;
                                        byteArrayOutputStream2 = byteArrayOutputStream4;
                                        int i17 = i11 - 1;
                                        try {
                                            bArr11[4] = (byte) i16;
                                            bArr11[5] = (byte) (i16 >> 8);
                                            bArr11[6] = (byte) (i16 >> 16);
                                            bArr11[7] = (byte) i17;
                                            bArr11[8] = (byte) (i17 >> 8);
                                            bArr11[9] = (byte) (i17 >> 16);
                                            cVar2.write(bArr11);
                                            cVar2.write(bArr4);
                                            cVar2.c(i14);
                                            try {
                                                if (Arrays.equals(bArr4, bArr6)) {
                                                    cVar2.write(bArr8);
                                                    cVar2.write(bArr9);
                                                    cVar2.c(i3);
                                                } else {
                                                    if (Arrays.equals(bArr4, bArr7)) {
                                                        cVar2.write(47);
                                                        cVar2.c(i3);
                                                    }
                                                    a.n(bVar, cVar2, i15);
                                                    I(cVar2);
                                                }
                                                a.n(bVar, cVar2, i15);
                                                I(cVar2);
                                            } catch (Exception e10) {
                                                e = e10;
                                                byteArrayOutputStream3 = byteArrayOutputStream2;
                                                throw new IOException("Failed to save WebP file", e);
                                            } catch (Throwable th) {
                                                th = th;
                                                byteArrayOutputStream3 = byteArrayOutputStream2;
                                                a.k(byteArrayOutputStream3);
                                                throw th;
                                            }
                                        } catch (Exception e11) {
                                            e = e11;
                                            byteArrayOutputStream = byteArrayOutputStream2;
                                            byteArrayOutputStream3 = byteArrayOutputStream;
                                            throw new IOException("Failed to save WebP file", e);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            byteArrayOutputStream = byteArrayOutputStream2;
                                            byteArrayOutputStream3 = byteArrayOutputStream;
                                            a.k(byteArrayOutputStream3);
                                            throw th;
                                        }
                                    }
                                    a.m(bVar, cVar2);
                                    cVar.c(byteArrayOutputStream2.size() + bArr3.length);
                                    cVar.write(bArr3);
                                    byteArrayOutputStream = byteArrayOutputStream2;
                                    byteArrayOutputStream.writeTo(cVar);
                                    a.k(byteArrayOutputStream);
                                    return;
                                }
                                int i18 = bVar.readInt();
                                byte[] bArr12 = new byte[i18 % 2 == 1 ? i18 + 1 : i18];
                                bVar.readFully(bArr12);
                                byte b10 = (byte) (8 | bArr12[0]);
                                bArr12[0] = b10;
                                boolean z12 = ((b10 >> 1) & 1) == 1;
                                cVar2.write(bArr5);
                                cVar2.c(i18);
                                cVar2.write(bArr12);
                                if (z12) {
                                    byte[] bArr13 = f39138P;
                                    do {
                                        bArr = new byte[4];
                                        bVar.readFully(bArr);
                                        int i19 = bVar.readInt();
                                        cVar2.write(bArr);
                                        cVar2.c(i19);
                                        if (i19 % 2 == 1) {
                                            i19++;
                                        }
                                        a.n(bVar, cVar2, i19);
                                    } while (!Arrays.equals(bArr, bArr13));
                                    while (true) {
                                        byte[] bArr14 = new byte[4];
                                        try {
                                            bVar.readFully(bArr14);
                                            z10 = !Arrays.equals(bArr14, f39139Q);
                                        } catch (EOFException unused) {
                                            z10 = true;
                                        }
                                        if (z10) {
                                            break;
                                        }
                                        int i20 = bVar.readInt();
                                        cVar2.write(bArr14);
                                        cVar2.c(i20);
                                        if (i20 % 2 == 1) {
                                            i20++;
                                        }
                                        a.n(bVar, cVar2, i20);
                                    }
                                    I(cVar2);
                                } else {
                                    while (true) {
                                        byte[] bArr15 = new byte[4];
                                        bVar.readFully(bArr15);
                                        int i21 = bVar.readInt();
                                        cVar2.write(bArr15);
                                        cVar2.c(i21);
                                        if (i21 % 2 == 1) {
                                            i21++;
                                        }
                                        a.n(bVar, cVar2, i21);
                                        if (Arrays.equals(bArr15, bArr6) || (bArr7 != null && Arrays.equals(bArr15, bArr7))) {
                                            break;
                                        }
                                    }
                                    I(cVar2);
                                }
                            }
                            byteArrayOutputStream.writeTo(cVar);
                            a.k(byteArrayOutputStream);
                            return;
                        } catch (Exception e12) {
                            e = e12;
                            byteArrayOutputStream3 = byteArrayOutputStream;
                            throw new IOException("Failed to save WebP file", e);
                        } catch (Throwable th3) {
                            th = th3;
                            byteArrayOutputStream3 = byteArrayOutputStream;
                            a.k(byteArrayOutputStream3);
                            throw th;
                        }
                        byteArrayOutputStream2 = byteArrayOutputStream4;
                        a.m(bVar, cVar2);
                        cVar.c(byteArrayOutputStream2.size() + bArr3.length);
                        cVar.write(bArr3);
                        byteArrayOutputStream = byteArrayOutputStream2;
                    } catch (Exception e13) {
                        e = e13;
                        byteArrayOutputStream3 = byteArrayOutputStream4;
                    } catch (Throwable th4) {
                        th = th4;
                        byteArrayOutputStream3 = byteArrayOutputStream4;
                    }
                } catch (Exception e14) {
                    e = e14;
                    byteArrayOutputStream = byteArrayOutputStream4;
                } catch (Throwable th5) {
                    th = th5;
                    byteArrayOutputStream = byteArrayOutputStream4;
                }
            } catch (Exception e15) {
                e = e15;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:103:0x02f0 A[LOOP:5: B:101:0x02ed->B:103:0x02f0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0311 A[LOOP:6: B:105:0x030f->B:106:0x0311, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x0326  */
    /* JADX WARN: Code duplicated, block: B:111:0x0338 A[LOOP:7: B:109:0x0335->B:111:0x0338, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x036a  */
    /* JADX WARN: Code duplicated, block: B:117:0x037d A[LOOP:8: B:115:0x037a->B:117:0x037d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x0394  */
    /* JADX WARN: Code duplicated, block: B:122:0x03a7 A[LOOP:9: B:120:0x03a4->B:122:0x03a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x03be  */
    /* JADX WARN: Code duplicated, block: B:125:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:127:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:132:0x0402 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:80:0x0206 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0208  */
    /* JADX WARN: Code duplicated, block: B:82:0x020f  */
    /* JADX WARN: Code duplicated, block: B:85:0x021a A[LOOP:1: B:83:0x0217->B:85:0x021a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:88:0x023a A[LOOP:2: B:87:0x0238->B:88:0x023a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x025e  */
    /* JADX WARN: Code duplicated, block: B:93:0x026e A[LOOP:3: B:91:0x026b->B:93:0x026e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x02b8 A[LOOP:4: B:95:0x02b6->B:96:0x02b8, LOOP_END] */
    public final void D(String str, String str2) {
        e eVar;
        int[] iArr;
        int i3;
        String str3;
        int i10;
        d dVar;
        int i11;
        boolean z10;
        String[] strArrSplit;
        int[] iArr2;
        int i12;
        String[] strArrSplit2;
        long[] jArr;
        int i13;
        String[] strArrSplit3;
        f[] fVarArr;
        int i14;
        boolean z11;
        String[] strArrSplit4;
        int length;
        int[] iArr3;
        int i15;
        ByteBuffer byteBufferWrap;
        int i16;
        String[] strArrSplit5;
        int length2;
        f[] fVarArr2;
        int i17;
        f[] fVarArr3;
        ByteBuffer byteBufferWrap2;
        int i18;
        String[] strArrSplit6;
        int length3;
        double[] dArr;
        int i19;
        ByteBuffer byteBufferWrap3;
        int i20;
        String str4 = str;
        String strReplaceAll = str2;
        String str5 = "ExifInterface";
        if (("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) && strReplaceAll != null) {
            boolean zFind = f39153f0.matcher(strReplaceAll).find();
            boolean zFind2 = f39154g0.matcher(strReplaceAll).find();
            if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        boolean zEquals = "ISOSpeedRatings".equals(str4);
        boolean z12 = f39155t;
        if (zEquals) {
            if (z12) {
                Log.d("ExifInterface", "setAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str4 = "PhotographicSensitivity";
        }
        int i21 = 2;
        int i22 = 1;
        if (strReplaceAll != null && f39147Z.contains(str4)) {
            if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = f39152e0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = ((long) (Double.parseDouble(strReplaceAll) * 10000.0d)) + "/" + OkHttpUtils.DEFAULT_MILLISECONDS;
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str4 + " : " + strReplaceAll);
                    return;
                }
            }
        }
        int i23 = 0;
        while (i23 < V.length) {
            if ((i23 != 4 || this.f39166h) && (eVar = (e) f39146Y[i23].get(str4)) != null) {
                int i24 = eVar.f39120d;
                int i25 = eVar.c;
                HashMap[] mapArr = this.f39163e;
                if (strReplaceAll != null) {
                    Pair pairO = o(strReplaceAll);
                    if (i25 == ((Integer) pairO.first).intValue() || i25 == ((Integer) pairO.second).intValue()) {
                        i24 = i25;
                        iArr = f39141S;
                        switch (i24) {
                            case 1:
                                i3 = i23;
                                str3 = str5;
                                HashMap map = mapArr[i3];
                                i10 = i22;
                                if (strReplaceAll.length() == i10 || strReplaceAll.charAt(0) < '0' || strReplaceAll.charAt(0) > '1') {
                                    byte[] bytes = strReplaceAll.getBytes(f39149b0);
                                    dVar = new d(i10, bytes.length, bytes);
                                } else {
                                    byte[] bArr = new byte[i10];
                                    bArr[0] = (byte) (strReplaceAll.charAt(0) - '0');
                                    dVar = new d(i10, i10, bArr);
                                }
                                map.put(str4, dVar);
                                break;
                            case 2:
                            case 7:
                                i3 = i23;
                                str3 = str5;
                                i11 = i22;
                                z10 = false;
                                mapArr[i3].put(str4, d.a(strReplaceAll));
                                i10 = i11;
                                break;
                            case 3:
                                i3 = i23;
                                str3 = str5;
                                i11 = i22;
                                z10 = false;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i12 < strArrSplit.length) {
                                    iArr2[i12] = Integer.parseInt(strArrSplit[i12]);
                                }
                                mapArr[i3].put(str4, d.f(iArr2, this.f39165g));
                                i10 = i11;
                                break;
                            case 4:
                                i3 = i23;
                                str3 = str5;
                                i11 = i22;
                                z10 = false;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i13 < strArrSplit2.length) {
                                    jArr[i13] = Long.parseLong(strArrSplit2[i13]);
                                }
                                mapArr[i3].put(str4, d.c(jArr, this.f39165g));
                                i10 = i11;
                                break;
                            case 5:
                                i3 = i23;
                                i11 = i22;
                                z10 = false;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                fVarArr = new f[strArrSplit3.length];
                                i14 = 0;
                                while (i14 < strArrSplit3.length) {
                                    String[] strArrSplit7 = strArrSplit3[i14].split("/", -1);
                                    int i26 = i14;
                                    fVarArr[i26] = new f((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i11]));
                                    i14 = i26 + 1;
                                    str5 = str5;
                                }
                                str3 = str5;
                                mapArr[i3].put(str4, d.d(fVarArr, this.f39165g));
                                i10 = i11;
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z12) {
                                    B.i(i24, "Data format isn't one of expected formats: ", str5);
                                }
                                break;
                            case 9:
                                i3 = i23;
                                i11 = i22;
                                z11 = false;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i15 < strArrSplit4.length) {
                                    iArr3[i15] = Integer.parseInt(strArrSplit4[i15]);
                                }
                                HashMap map2 = mapArr[i3];
                                ByteOrder byteOrder = this.f39165g;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                byteBufferWrap.order(byteOrder);
                                while (i16 < length) {
                                    byteBufferWrap.putInt(iArr3[i16]);
                                }
                                map2.put(str4, new d(9, length, byteBufferWrap.array()));
                                str3 = str5;
                                i10 = i11;
                                break;
                            case 10:
                                i3 = i23;
                                z11 = false;
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                fVarArr2 = new f[length2];
                                i17 = 0;
                                while (i17 < strArrSplit5.length) {
                                    String[] strArrSplit8 = strArrSplit5[i17].split("/", -1);
                                    int i27 = i22;
                                    f[] fVarArr4 = fVarArr2;
                                    fVarArr4[i17] = new f((long) Double.parseDouble(strArrSplit8[0]), (long) Double.parseDouble(strArrSplit8[i27]));
                                    i17++;
                                    iArr = iArr;
                                    i22 = i27;
                                    fVarArr2 = fVarArr4;
                                    strArrSplit5 = strArrSplit5;
                                }
                                int[] iArr4 = iArr;
                                i11 = i22;
                                fVarArr3 = fVarArr2;
                                HashMap map3 = mapArr[i3];
                                ByteOrder byteOrder2 = this.f39165g;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr4[10] * length2]);
                                byteBufferWrap2.order(byteOrder2);
                                while (i18 < length2) {
                                    f fVar = fVarArr3[i18];
                                    byteBufferWrap2.putInt((int) fVar.f39121a);
                                    byteBufferWrap2.putInt((int) fVar.f39122b);
                                }
                                map3.put(str4, new d(10, length2, byteBufferWrap2.array()));
                                str3 = str5;
                                i10 = i11;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i19 < strArrSplit6.length) {
                                    dArr[i19] = Double.parseDouble(strArrSplit6[i19]);
                                }
                                HashMap map4 = mapArr[i23];
                                ByteOrder byteOrder3 = this.f39165g;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                byteBufferWrap3.order(byteOrder3);
                                i20 = 0;
                                while (i20 < length3) {
                                    byteBufferWrap3.putDouble(dArr[i20]);
                                    i20++;
                                    i23 = i23;
                                }
                                i3 = i23;
                                map4.put(str4, new d(12, length3, byteBufferWrap3.array()));
                                str3 = str5;
                                i10 = i22;
                                break;
                        }
                    } else if (i24 != -1 && (i24 == ((Integer) pairO.first).intValue() || i24 == ((Integer) pairO.second).intValue())) {
                        iArr = f39141S;
                        switch (i24) {
                            case 1:
                                i3 = i23;
                                str3 = str5;
                                HashMap map5 = mapArr[i3];
                                i10 = i22;
                                if (strReplaceAll.length() == i10) {
                                    break;
                                }
                                byte[] bytes2 = strReplaceAll.getBytes(f39149b0);
                                dVar = new d(i10, bytes2.length, bytes2);
                                map5.put(str4, dVar);
                                break;
                            case 2:
                            case 7:
                                i3 = i23;
                                str3 = str5;
                                i11 = i22;
                                z10 = false;
                                mapArr[i3].put(str4, d.a(strReplaceAll));
                                i10 = i11;
                                break;
                            case 3:
                                i3 = i23;
                                str3 = str5;
                                i11 = i22;
                                z10 = false;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                for (i12 = 0; i12 < strArrSplit.length; i12++) {
                                    iArr2[i12] = Integer.parseInt(strArrSplit[i12]);
                                }
                                mapArr[i3].put(str4, d.f(iArr2, this.f39165g));
                                i10 = i11;
                                break;
                            case 4:
                                i3 = i23;
                                str3 = str5;
                                i11 = i22;
                                z10 = false;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                for (i13 = 0; i13 < strArrSplit2.length; i13++) {
                                    jArr[i13] = Long.parseLong(strArrSplit2[i13]);
                                }
                                mapArr[i3].put(str4, d.c(jArr, this.f39165g));
                                i10 = i11;
                                break;
                            case 5:
                                i3 = i23;
                                i11 = i22;
                                z10 = false;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                fVarArr = new f[strArrSplit3.length];
                                i14 = 0;
                                while (i14 < strArrSplit3.length) {
                                    String[] strArrSplit9 = strArrSplit3[i14].split("/", -1);
                                    int i28 = i14;
                                    fVarArr[i28] = new f((long) Double.parseDouble(strArrSplit9[0]), (long) Double.parseDouble(strArrSplit9[i11]));
                                    i14 = i28 + 1;
                                    str5 = str5;
                                }
                                str3 = str5;
                                mapArr[i3].put(str4, d.d(fVarArr, this.f39165g));
                                i10 = i11;
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z12) {
                                    B.i(i24, "Data format isn't one of expected formats: ", str5);
                                }
                                break;
                            case 9:
                                i3 = i23;
                                i11 = i22;
                                z11 = false;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                for (i15 = 0; i15 < strArrSplit4.length; i15++) {
                                    iArr3[i15] = Integer.parseInt(strArrSplit4[i15]);
                                }
                                HashMap map6 = mapArr[i3];
                                ByteOrder byteOrder4 = this.f39165g;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                byteBufferWrap.order(byteOrder4);
                                for (i16 = 0; i16 < length; i16++) {
                                    byteBufferWrap.putInt(iArr3[i16]);
                                }
                                map6.put(str4, new d(9, length, byteBufferWrap.array()));
                                str3 = str5;
                                i10 = i11;
                                break;
                            case 10:
                                i3 = i23;
                                z11 = false;
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                fVarArr2 = new f[length2];
                                i17 = 0;
                                while (i17 < strArrSplit5.length) {
                                    String[] strArrSplit10 = strArrSplit5[i17].split("/", -1);
                                    int i29 = i22;
                                    f[] fVarArr5 = fVarArr2;
                                    fVarArr5[i17] = new f((long) Double.parseDouble(strArrSplit10[0]), (long) Double.parseDouble(strArrSplit10[i29]));
                                    i17++;
                                    iArr = iArr;
                                    i22 = i29;
                                    fVarArr2 = fVarArr5;
                                    strArrSplit5 = strArrSplit5;
                                }
                                int[] iArr5 = iArr;
                                i11 = i22;
                                fVarArr3 = fVarArr2;
                                HashMap map7 = mapArr[i3];
                                ByteOrder byteOrder5 = this.f39165g;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr5[10] * length2]);
                                byteBufferWrap2.order(byteOrder5);
                                for (i18 = 0; i18 < length2; i18++) {
                                    f fVar2 = fVarArr3[i18];
                                    byteBufferWrap2.putInt((int) fVar2.f39121a);
                                    byteBufferWrap2.putInt((int) fVar2.f39122b);
                                }
                                map7.put(str4, new d(10, length2, byteBufferWrap2.array()));
                                str3 = str5;
                                i10 = i11;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                for (i19 = 0; i19 < strArrSplit6.length; i19++) {
                                    dArr[i19] = Double.parseDouble(strArrSplit6[i19]);
                                }
                                HashMap map8 = mapArr[i23];
                                ByteOrder byteOrder6 = this.f39165g;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                byteBufferWrap3.order(byteOrder6);
                                i20 = 0;
                                while (i20 < length3) {
                                    byteBufferWrap3.putDouble(dArr[i20]);
                                    i20++;
                                    i23 = i23;
                                }
                                i3 = i23;
                                map8.put(str4, new d(12, length3, byteBufferWrap3.array()));
                                str3 = str5;
                                i10 = i22;
                                break;
                        }
                    } else if (i25 == i22 || i25 == 7 || i25 == i21) {
                        i24 = i25;
                        iArr = f39141S;
                        switch (i24) {
                            case 1:
                                i3 = i23;
                                str3 = str5;
                                HashMap map9 = mapArr[i3];
                                i10 = i22;
                                if (strReplaceAll.length() == i10) {
                                    break;
                                }
                                byte[] bytes3 = strReplaceAll.getBytes(f39149b0);
                                dVar = new d(i10, bytes3.length, bytes3);
                                map9.put(str4, dVar);
                                break;
                            case 2:
                            case 7:
                                i3 = i23;
                                str3 = str5;
                                i11 = i22;
                                z10 = false;
                                mapArr[i3].put(str4, d.a(strReplaceAll));
                                i10 = i11;
                                break;
                            case 3:
                                i3 = i23;
                                str3 = str5;
                                i11 = i22;
                                z10 = false;
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i12 < strArrSplit.length) {
                                    iArr2[i12] = Integer.parseInt(strArrSplit[i12]);
                                }
                                mapArr[i3].put(str4, d.f(iArr2, this.f39165g));
                                i10 = i11;
                                break;
                            case 4:
                                i3 = i23;
                                str3 = str5;
                                i11 = i22;
                                z10 = false;
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i13 < strArrSplit2.length) {
                                    jArr[i13] = Long.parseLong(strArrSplit2[i13]);
                                }
                                mapArr[i3].put(str4, d.c(jArr, this.f39165g));
                                i10 = i11;
                                break;
                            case 5:
                                i3 = i23;
                                i11 = i22;
                                z10 = false;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                fVarArr = new f[strArrSplit3.length];
                                i14 = 0;
                                while (i14 < strArrSplit3.length) {
                                    String[] strArrSplit11 = strArrSplit3[i14].split("/", -1);
                                    int i210 = i14;
                                    fVarArr[i210] = new f((long) Double.parseDouble(strArrSplit11[0]), (long) Double.parseDouble(strArrSplit11[i11]));
                                    i14 = i210 + 1;
                                    str5 = str5;
                                }
                                str3 = str5;
                                mapArr[i3].put(str4, d.d(fVarArr, this.f39165g));
                                i10 = i11;
                                break;
                            case 6:
                            case 8:
                            case 11:
                            default:
                                if (z12) {
                                    B.i(i24, "Data format isn't one of expected formats: ", str5);
                                }
                                break;
                            case 9:
                                i3 = i23;
                                i11 = i22;
                                z11 = false;
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i15 < strArrSplit4.length) {
                                    iArr3[i15] = Integer.parseInt(strArrSplit4[i15]);
                                }
                                HashMap map10 = mapArr[i3];
                                ByteOrder byteOrder7 = this.f39165g;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                byteBufferWrap.order(byteOrder7);
                                while (i16 < length) {
                                    byteBufferWrap.putInt(iArr3[i16]);
                                }
                                map10.put(str4, new d(9, length, byteBufferWrap.array()));
                                str3 = str5;
                                i10 = i11;
                                break;
                            case 10:
                                i3 = i23;
                                z11 = false;
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                fVarArr2 = new f[length2];
                                i17 = 0;
                                while (i17 < strArrSplit5.length) {
                                    String[] strArrSplit12 = strArrSplit5[i17].split("/", -1);
                                    int i211 = i22;
                                    f[] fVarArr6 = fVarArr2;
                                    fVarArr6[i17] = new f((long) Double.parseDouble(strArrSplit12[0]), (long) Double.parseDouble(strArrSplit12[i211]));
                                    i17++;
                                    iArr = iArr;
                                    i22 = i211;
                                    fVarArr2 = fVarArr6;
                                    strArrSplit5 = strArrSplit5;
                                }
                                int[] iArr6 = iArr;
                                i11 = i22;
                                fVarArr3 = fVarArr2;
                                HashMap map11 = mapArr[i3];
                                ByteOrder byteOrder8 = this.f39165g;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr6[10] * length2]);
                                byteBufferWrap2.order(byteOrder8);
                                while (i18 < length2) {
                                    f fVar3 = fVarArr3[i18];
                                    byteBufferWrap2.putInt((int) fVar3.f39121a);
                                    byteBufferWrap2.putInt((int) fVar3.f39122b);
                                }
                                map11.put(str4, new d(10, length2, byteBufferWrap2.array()));
                                str3 = str5;
                                i10 = i11;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i19 < strArrSplit6.length) {
                                    dArr[i19] = Double.parseDouble(strArrSplit6[i19]);
                                }
                                HashMap map12 = mapArr[i23];
                                ByteOrder byteOrder9 = this.f39165g;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                byteBufferWrap3.order(byteOrder9);
                                i20 = 0;
                                while (i20 < length3) {
                                    byteBufferWrap3.putDouble(dArr[i20]);
                                    i20++;
                                    i23 = i23;
                                }
                                i3 = i23;
                                map12.put(str4, new d(12, length3, byteBufferWrap3.array()));
                                str3 = str5;
                                i10 = i22;
                                break;
                        }
                    } else if (z12) {
                        StringBuilder sbS = c.s("Given tag (", str4, ") value didn't match with one of expected formats: ");
                        String[] strArr = f39140R;
                        sbS.append(strArr[i25]);
                        sbS.append(i24 == -1 ? "" : ", " + strArr[i24]);
                        sbS.append(" (guess: ");
                        sbS.append(strArr[((Integer) pairO.first).intValue()]);
                        sbS.append(((Integer) pairO.second).intValue() != -1 ? ", " + strArr[((Integer) pairO.second).intValue()] : "");
                        sbS.append(")");
                        Log.d(str5, sbS.toString());
                    }
                } else {
                    mapArr[i23].remove(str4);
                }
                i3 = i23;
                str3 = str5;
                i10 = i22;
            } else {
                i3 = i23;
                str3 = str5;
                i10 = i22;
            }
            i22 = i10;
            str5 = str3;
            i23 = i3 + 1;
            i21 = 2;
        }
    }

    public final void E(b bVar) throws IOException {
        String str;
        d dVar;
        int iH;
        HashMap map = this.f39163e[4];
        d dVar2 = (d) map.get("Compression");
        if (dVar2 == null) {
            this.f39170n = 6;
            p(bVar, map);
            return;
        }
        int iH2 = dVar2.h(this.f39165g);
        this.f39170n = iH2;
        int i3 = 1;
        if (iH2 != 1) {
            if (iH2 == 6) {
                p(bVar, map);
                return;
            } else if (iH2 != 7) {
                return;
            }
        }
        d dVar3 = (d) map.get("BitsPerSample");
        String str2 = "ExifInterface";
        if (dVar3 != null) {
            int[] iArr = (int[]) dVar3.j(this.f39165g);
            int[] iArr2 = w;
            if (Arrays.equals(iArr2, iArr) || (this.f39162d == 3 && (dVar = (d) map.get("PhotometricInterpretation")) != null && (((iH = dVar.h(this.f39165g)) == 1 && Arrays.equals(iArr, x)) || (iH == 6 && Arrays.equals(iArr, iArr2))))) {
                d dVar4 = (d) map.get("StripOffsets");
                d dVar5 = (d) map.get("StripByteCounts");
                if (dVar4 == null || dVar5 == null) {
                    return;
                }
                long[] jArrL = a.l(dVar4.j(this.f39165g));
                long[] jArrL2 = a.l(dVar5.j(this.f39165g));
                if (jArrL == null || jArrL.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrL2 == null || jArrL2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrL.length != jArrL2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j2 : jArrL2) {
                    j += j2;
                }
                int i10 = (int) j;
                byte[] bArr = new byte[i10];
                this.j = true;
                this.f39167i = true;
                this.f39166h = true;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                while (i11 < jArrL.length) {
                    int i14 = (int) jArrL[i11];
                    int i15 = (int) jArrL2[i11];
                    if (i11 < jArrL.length - i3) {
                        str = str2;
                        if (i14 + i15 != jArrL[i11 + 1]) {
                            this.j = false;
                        }
                    } else {
                        str = str2;
                    }
                    int i16 = i14 - i12;
                    if (i16 < 0) {
                        Log.d(str, "Invalid strip offset value");
                        return;
                    }
                    String str3 = str;
                    try {
                        bVar.a(i16);
                        int i17 = i12 + i16;
                        byte[] bArr2 = new byte[i15];
                        try {
                            bVar.readFully(bArr2);
                            i12 = i17 + i15;
                            System.arraycopy(bArr2, 0, bArr, i13, i15);
                            i13 += i15;
                            i11++;
                            str2 = str3;
                            i3 = 1;
                        } catch (EOFException unused) {
                            Log.d(str3, "Failed to read " + i15 + " bytes.");
                            return;
                        }
                    } catch (EOFException unused2) {
                        Log.d(str3, "Failed to skip " + i16 + " bytes.");
                        return;
                    }
                }
                this.f39169m = bArr;
                if (this.j) {
                    this.k = (int) jArrL[0];
                    this.f39168l = i10;
                    return;
                }
                return;
            }
        }
        if (f39155t) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void F(int i3, int i10) {
        HashMap[] mapArr = this.f39163e;
        boolean zIsEmpty = mapArr[i3].isEmpty();
        boolean z10 = f39155t;
        if (zIsEmpty || mapArr[i10].isEmpty()) {
            if (z10) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        d dVar = (d) mapArr[i3].get("ImageLength");
        d dVar2 = (d) mapArr[i3].get("ImageWidth");
        d dVar3 = (d) mapArr[i10].get("ImageLength");
        d dVar4 = (d) mapArr[i10].get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            if (z10) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (dVar3 == null || dVar4 == null) {
            if (z10) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iH = dVar.h(this.f39165g);
        int iH2 = dVar2.h(this.f39165g);
        int iH3 = dVar3.h(this.f39165g);
        int iH4 = dVar4.h(this.f39165g);
        if (iH >= iH3 || iH2 >= iH4) {
            return;
        }
        HashMap map = mapArr[i3];
        mapArr[i3] = mapArr[i10];
        mapArr[i10] = map;
    }

    public final void G(g gVar, int i3) throws IOException {
        d dVarE;
        d dVarE2;
        HashMap[] mapArr = this.f39163e;
        d dVar = (d) mapArr[i3].get("DefaultCropSize");
        d dVar2 = (d) mapArr[i3].get("SensorTopBorder");
        d dVar3 = (d) mapArr[i3].get("SensorLeftBorder");
        d dVar4 = (d) mapArr[i3].get("SensorBottomBorder");
        d dVar5 = (d) mapArr[i3].get("SensorRightBorder");
        if (dVar != null) {
            if (dVar.f39115a == 5) {
                f[] fVarArr = (f[]) dVar.j(this.f39165g);
                if (fVarArr == null || fVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(fVarArr));
                    return;
                } else {
                    dVarE = d.d(new f[]{fVarArr[0]}, this.f39165g);
                    dVarE2 = d.d(new f[]{fVarArr[1]}, this.f39165g);
                }
            } else {
                int[] iArr = (int[]) dVar.j(this.f39165g);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                dVarE = d.e(iArr[0], this.f39165g);
                dVarE2 = d.e(iArr[1], this.f39165g);
            }
            mapArr[i3].put("ImageWidth", dVarE);
            mapArr[i3].put("ImageLength", dVarE2);
            return;
        }
        if (dVar2 != null && dVar3 != null && dVar4 != null && dVar5 != null) {
            int iH = dVar2.h(this.f39165g);
            int iH2 = dVar4.h(this.f39165g);
            int iH3 = dVar5.h(this.f39165g);
            int iH4 = dVar3.h(this.f39165g);
            if (iH2 <= iH || iH3 <= iH4) {
                return;
            }
            d dVarE3 = d.e(iH2 - iH, this.f39165g);
            d dVarE4 = d.e(iH3 - iH4, this.f39165g);
            mapArr[i3].put("ImageLength", dVarE3);
            mapArr[i3].put("ImageWidth", dVarE4);
            return;
        }
        d dVar6 = (d) mapArr[i3].get("ImageLength");
        d dVar7 = (d) mapArr[i3].get("ImageWidth");
        if (dVar6 == null || dVar7 == null) {
            d dVar8 = (d) mapArr[i3].get("JPEGInterchangeFormat");
            d dVar9 = (d) mapArr[i3].get("JPEGInterchangeFormatLength");
            if (dVar8 == null || dVar9 == null) {
                return;
            }
            int iH5 = dVar8.h(this.f39165g);
            int iH6 = dVar8.h(this.f39165g);
            gVar.c(iH5);
            byte[] bArr = new byte[iH6];
            gVar.readFully(bArr);
            f(new b(bArr), iH5, i3);
        }
    }

    public final void H() {
        F(0, 5);
        F(0, 4);
        F(5, 4);
        HashMap[] mapArr = this.f39163e;
        d dVar = (d) mapArr[1].get("PixelXDimension");
        d dVar2 = (d) mapArr[1].get("PixelYDimension");
        if (dVar != null && dVar2 != null) {
            mapArr[0].put("ImageWidth", dVar);
            mapArr[0].put("ImageLength", dVar2);
        }
        if (mapArr[4].isEmpty() && r(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!r(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        z(0, "ThumbnailOrientation", "Orientation");
        z(0, "ThumbnailImageLength", "ImageLength");
        z(0, "ThumbnailImageWidth", "ImageWidth");
        z(5, "ThumbnailOrientation", "Orientation");
        z(5, "ThumbnailImageLength", "ImageLength");
        z(5, "ThumbnailImageWidth", "ImageWidth");
        z(4, "Orientation", "ThumbnailOrientation");
        z(4, "ImageLength", "ThumbnailImageLength");
        z(4, "ImageWidth", "ThumbnailImageWidth");
    }

    public final void I(c cVar) throws IOException {
        HashMap[] mapArr;
        int[] iArr;
        e[][] eVarArr = V;
        int[] iArr2 = new int[eVarArr.length];
        int[] iArr3 = new int[eVarArr.length];
        e[] eVarArr2 = f39144W;
        for (e eVar : eVarArr2) {
            y(eVar.f39119b);
        }
        if (this.f39166h) {
            if (this.f39167i) {
                y("StripOffsets");
                y("StripByteCounts");
            } else {
                y("JPEGInterchangeFormat");
                y("JPEGInterchangeFormatLength");
            }
        }
        int i3 = 0;
        while (true) {
            int length = eVarArr.length;
            mapArr = this.f39163e;
            if (i3 >= length) {
                break;
            }
            Object[] array = mapArr[i3].entrySet().toArray();
            int length2 = array.length;
            int i10 = 0;
            while (i10 < length2) {
                Map.Entry entry = (Map.Entry) array[i10];
                if (entry.getValue() == null) {
                    mapArr[i3].remove(entry.getKey());
                }
                i10++;
                iArr2 = iArr2;
            }
            i3++;
        }
        int[] iArr4 = iArr2;
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(eVarArr2[1].f39119b, d.b(0L, this.f39165g));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(eVarArr2[2].f39119b, d.b(0L, this.f39165g));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(eVarArr2[3].f39119b, d.b(0L, this.f39165g));
        }
        if (this.f39166h) {
            if (this.f39167i) {
                mapArr[4].put("StripOffsets", d.e(0, this.f39165g));
                mapArr[4].put("StripByteCounts", d.e(this.f39168l, this.f39165g));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", d.b(0L, this.f39165g));
                mapArr[4].put("JPEGInterchangeFormatLength", d.b(this.f39168l, this.f39165g));
            }
        }
        int i11 = 0;
        while (true) {
            int length3 = eVarArr.length;
            iArr = f39141S;
            if (i11 >= length3) {
                break;
            }
            Iterator it = mapArr[i11].entrySet().iterator();
            int i12 = 0;
            while (it.hasNext()) {
                d dVar = (d) ((Map.Entry) it.next()).getValue();
                dVar.getClass();
                int i13 = iArr[dVar.f39115a] * dVar.f39116b;
                if (i13 > 4) {
                    i12 += i13;
                }
            }
            iArr3[i11] = iArr3[i11] + i12;
            i11++;
        }
        int size = 8;
        for (int i14 = 0; i14 < eVarArr.length; i14++) {
            if (!mapArr[i14].isEmpty()) {
                iArr4[i14] = size;
                size = (mapArr[i14].size() * 12) + 6 + iArr3[i14] + size;
            }
        }
        if (this.f39166h) {
            if (this.f39167i) {
                mapArr[4].put("StripOffsets", d.e(size, this.f39165g));
            } else {
                mapArr[4].put("JPEGInterchangeFormat", d.b(size, this.f39165g));
            }
            this.k = size;
            size += this.f39168l;
        }
        if (this.f39162d == 4) {
            size += 8;
        }
        if (f39155t) {
            for (int i15 = 0; i15 < eVarArr.length; i15++) {
                Log.d("ExifInterface", String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i15), Integer.valueOf(iArr4[i15]), Integer.valueOf(mapArr[i15].size()), Integer.valueOf(iArr3[i15]), Integer.valueOf(size)));
            }
        }
        if (!mapArr[r3].isEmpty()) {
            mapArr[0].put(eVarArr2[r3].f39119b, d.b(iArr4[r3], this.f39165g));
        }
        if (!mapArr[r6].isEmpty()) {
            mapArr[0].put(eVarArr2[r6].f39119b, d.b(iArr4[2], this.f39165g));
        }
        if (!mapArr[r6].isEmpty()) {
            mapArr[r3].put(eVarArr2[r6].f39119b, d.b(iArr4[3], this.f39165g));
        }
        int i16 = this.f39162d;
        if (i16 == 4) {
            if (size > 65535) {
                throw new IllegalStateException(d1.m(size, "Size of exif data (", " bytes) exceeds the max size of a JPEG APP1 segment (65536 bytes)"));
            }
            cVar.m(size);
            cVar.write(f39150c0);
        } else if (i16 == 13) {
            cVar.c(size);
            cVar.write(f39128F);
        } else if (i16 == 14) {
            cVar.write(f39133K);
            cVar.c(size);
        }
        cVar.d(this.f39165g == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        cVar.f39114b = this.f39165g;
        cVar.m(42);
        cVar.l(8L);
        for (int i17 = 0; i17 < eVarArr.length; i17++) {
            if (!mapArr[i17].isEmpty()) {
                cVar.m(mapArr[i17].size());
                int size2 = (mapArr[i17].size() * 12) + iArr4[i17] + 2 + 4;
                for (Map.Entry entry2 : mapArr[i17].entrySet()) {
                    int i18 = ((e) f39146Y[i17].get(entry2.getKey())).f39118a;
                    d dVar2 = (d) entry2.getValue();
                    dVar2.getClass();
                    int i19 = dVar2.f39116b;
                    int i20 = dVar2.f39115a;
                    int i21 = iArr[i20] * i19;
                    cVar.m(i18);
                    cVar.m(i20);
                    cVar.c(i19);
                    if (i21 > 4) {
                        cVar.l(size2);
                        size2 += i21;
                    } else {
                        cVar.write(dVar2.f39117d);
                        if (i21 < 4) {
                            while (i21 < 4) {
                                cVar.a(0);
                                i21++;
                            }
                        }
                    }
                }
                if (i17 != 0 || mapArr[4].isEmpty()) {
                    cVar.l(0L);
                } else {
                    cVar.l(iArr4[4]);
                }
                Iterator it2 = mapArr[i17].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((d) ((Map.Entry) it2.next()).getValue()).f39117d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.f39166h) {
            cVar.write(m());
        }
        if (this.f39162d == 14 && size % 2 == 1) {
            cVar.a(0);
        }
        cVar.f39114b = ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.f39163e;
        if (strB != null && b("DateTime") == null) {
            mapArr[0].put("DateTime", d.a(strB));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", d.b(0L, this.f39165g));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", d.b(0L, this.f39165g));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", d.b(0L, this.f39165g));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", d.b(0L, this.f39165g));
        }
    }

    public final String b(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d dVarD = d(str);
        if (dVarD != null) {
            int i3 = dVarD.f39115a;
            if (!f39147Z.contains(str)) {
                return dVarD.i(this.f39165g);
            }
            if (str.equals("GPSTimeStamp")) {
                if (i3 != 5 && i3 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i3);
                    return null;
                }
                f[] fVarArr = (f[]) dVarD.j(this.f39165g);
                if (fVarArr == null || fVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(fVarArr));
                    return null;
                }
                f fVar = fVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (fVar.f39121a / fVar.f39122b));
                f fVar2 = fVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (fVar2.f39121a / fVar2.f39122b));
                f fVar3 = fVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (fVar3.f39121a / fVar3.f39122b)));
            }
            try {
                return Double.toString(dVarD.g(this.f39165g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int c() {
        d dVarD = d("Orientation");
        if (dVarD == null) {
            return 1;
        }
        try {
            return dVarD.h(this.f39165g);
        } catch (NumberFormatException unused) {
            return 1;
        }
    }

    public final d d(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f39155t) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i3 = 0; i3 < V.length; i3++) {
            d dVar = (d) this.f39163e[i3].get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    public final void e(g gVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i3;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                j.a(mediaMetadataRetriever, new a(gVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.f39163e;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", d.e(Integer.parseInt(strExtractMetadata), this.f39165g));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", d.e(Integer.parseInt(strExtractMetadata2), this.f39165g));
                }
                if (strExtractMetadata3 != null) {
                    int i10 = Integer.parseInt(strExtractMetadata3);
                    if (i10 == 90) {
                        i3 = 6;
                    } else if (i10 != 180) {
                        i3 = i10 != 270 ? 1 : 8;
                    } else {
                        i3 = 3;
                    }
                    mapArr[0].put("Orientation", d.e(i3, this.f39165g));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata4);
                    int i12 = Integer.parseInt(strExtractMetadata5);
                    if (i12 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    gVar.c(i11);
                    byte[] bArr = new byte[6];
                    gVar.readFully(bArr);
                    int i13 = i11 + 6;
                    int i14 = i12 - 6;
                    if (!Arrays.equals(bArr, f39150c0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i14];
                    gVar.readFully(bArr2);
                    this.f39171o = i13;
                    w(0, bArr2);
                }
                if (f39155t) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1067)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void f(p286y0.b r24, int r25, int r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p286y0.h.f(y0.b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:109:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x0142  */
    /* JADX WARN: Code duplicated, block: B:114:0x0149  */
    /* JADX WARN: Code duplicated, block: B:117:0x0152 A[LOOP:2: B:112:0x0144->B:117:0x0152, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0158 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x015b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0162  */
    /* JADX WARN: Code duplicated, block: B:128:0x016b A[LOOP:3: B:123:0x015d->B:128:0x016b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0175  */
    /* JADX WARN: Code duplicated, block: B:135:0x017f A[LOOP:4: B:130:0x0170->B:135:0x017f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x0184 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:139:0x0187 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:156:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0168 A[EDGE_INSN: B:173:0x0168->B:127:0x0168 BREAK  A[LOOP:3: B:123:0x015d->B:128:0x016b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0182 A[EDGE_INSN: B:174:0x0182->B:136:0x0182 BREAK  A[LOOP:4: B:130:0x0170->B:135:0x017f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0168 A[EDGE_INSN: B:175:0x0168->B:127:0x0168 BREAK  A[LOOP:3: B:123:0x015d->B:128:0x016b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x0107 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x011e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    public final int g(BufferedInputStream bufferedInputStream) throws Throwable {
        b bVar;
        int i3;
        b bVar2;
        b bVar3;
        b bVar4;
        int i10;
        b bVar5;
        b bVar6;
        int i11;
        int i12;
        byte[] bArr;
        int i13;
        int i14;
        byte[] bArr2;
        int i15;
        byte[] bArr3;
        b bVar7;
        short s10;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i16 = 0;
        while (true) {
            byte[] bArr5 = f39158y;
            if (i16 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i16] != bArr5[i16]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i17 = 0; i17 < bytes.length; i17++) {
                    if (bArr4[i17] != bytes[i17]) {
                        int i18 = 1;
                        try {
                            try {
                                try {
                                    bVar2 = new b(bArr4);
                                    try {
                                        try {
                                            long j2 = bVar2.readInt();
                                            byte[] bArr6 = new byte[4];
                                            bVar2.readFully(bArr6);
                                            if (Arrays.equals(bArr6, f39159z)) {
                                                if (j2 == 1) {
                                                    j2 = bVar2.readLong();
                                                    j = 16;
                                                    if (j2 < 16) {
                                                    }
                                                    bVar4 = new b(bArr4);
                                                    ByteOrder byteOrderV = v(bVar4);
                                                    this.f39165g = byteOrderV;
                                                    bVar4.c = byteOrderV;
                                                    s10 = bVar4.readShort();
                                                    if (s10 != 20306 || s10 == 21330) {
                                                        i10 = 1;
                                                    } else {
                                                        i10 = i3;
                                                    }
                                                    bVar4.close();
                                                    if (i10 != 0) {
                                                        return 7;
                                                    }
                                                    try {
                                                        bVar7 = new b(bArr4);
                                                        try {
                                                            ByteOrder byteOrderV2 = v(bVar7);
                                                            this.f39165g = byteOrderV2;
                                                            bVar7.c = byteOrderV2;
                                                            if (bVar7.readShort() == 85) {
                                                                i11 = 1;
                                                            } else {
                                                                i11 = i3;
                                                            }
                                                            bVar7.close();
                                                        } catch (Exception unused) {
                                                            bVar6 = bVar7;
                                                            if (bVar6 != null) {
                                                                bVar6.close();
                                                            }
                                                            i11 = i3;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            bVar5 = bVar7;
                                                            if (bVar5 != null) {
                                                                bVar5.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception unused2) {
                                                        bVar6 = null;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        bVar5 = null;
                                                    }
                                                    if (i11 != 0) {
                                                        return 10;
                                                    }
                                                    i12 = i3;
                                                    while (true) {
                                                        bArr = f39127E;
                                                        if (i12 < bArr.length) {
                                                            i13 = 1;
                                                            break;
                                                        }
                                                        if (bArr4[i12] != bArr[i12]) {
                                                            i13 = i3;
                                                            break;
                                                        }
                                                        i12++;
                                                    }
                                                    if (i13 != 0) {
                                                        return 13;
                                                    }
                                                    i14 = i3;
                                                    while (true) {
                                                        bArr2 = f39131I;
                                                        if (i14 < bArr2.length) {
                                                            i15 = i3;
                                                            while (true) {
                                                                bArr3 = f39132J;
                                                                if (i15 >= bArr3.length) {
                                                                    break;
                                                                }
                                                                if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                                                    break;
                                                                }
                                                                i15++;
                                                            }
                                                            if (i18 != 0) {
                                                                return 14;
                                                            }
                                                            return i3;
                                                        }
                                                        if (bArr4[i14] != bArr2[i14]) {
                                                            break;
                                                        }
                                                        i14++;
                                                    }
                                                    i18 = i3;
                                                    if (i18 != 0) {
                                                        return 14;
                                                    }
                                                    return i3;
                                                }
                                                j = 8;
                                                i3 = 0;
                                                long j3 = 5000;
                                                if (j2 > j3) {
                                                    j2 = j3;
                                                }
                                                long j9 = j2 - j;
                                                if (j9 >= 8) {
                                                    try {
                                                        byte[] bArr7 = new byte[4];
                                                        boolean z10 = false;
                                                        boolean z11 = false;
                                                        for (long j10 = 0; j10 < j9 / 4; j10++) {
                                                            try {
                                                                bVar2.readFully(bArr7);
                                                                if (j10 != 1) {
                                                                    if (Arrays.equals(bArr7, f39123A)) {
                                                                        z10 = true;
                                                                    } else if (Arrays.equals(bArr7, f39124B)) {
                                                                        z11 = true;
                                                                    }
                                                                    if (z10 && z11) {
                                                                        bVar2.close();
                                                                        return 12;
                                                                    }
                                                                }
                                                            } catch (EOFException unused3) {
                                                            }
                                                        }
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        if (f39155t) {
                                                            Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                        }
                                                        if (bVar2 != null) {
                                                        }
                                                        bVar4 = new b(bArr4);
                                                        ByteOrder byteOrderV3 = v(bVar4);
                                                        this.f39165g = byteOrderV3;
                                                        bVar4.c = byteOrderV3;
                                                        s10 = bVar4.readShort();
                                                        if (s10 != 20306) {
                                                            i10 = 1;
                                                        } else {
                                                            i10 = 1;
                                                        }
                                                        bVar4.close();
                                                        if (i10 != 0) {
                                                            return 7;
                                                        }
                                                        bVar7 = new b(bArr4);
                                                        ByteOrder byteOrderV4 = v(bVar7);
                                                        this.f39165g = byteOrderV4;
                                                        bVar7.c = byteOrderV4;
                                                        if (bVar7.readShort() == 85) {
                                                            i11 = 1;
                                                        } else {
                                                            i11 = i3;
                                                        }
                                                        bVar7.close();
                                                        if (i11 != 0) {
                                                            return 10;
                                                        }
                                                        i12 = i3;
                                                        while (true) {
                                                            bArr = f39127E;
                                                            if (i12 < bArr.length) {
                                                                i13 = 1;
                                                                break;
                                                            }
                                                            if (bArr4[i12] != bArr[i12]) {
                                                                i13 = i3;
                                                                break;
                                                            }
                                                            i12++;
                                                        }
                                                        if (i13 != 0) {
                                                            return 13;
                                                        }
                                                        i14 = i3;
                                                        while (true) {
                                                            bArr2 = f39131I;
                                                            if (i14 < bArr2.length) {
                                                                i15 = i3;
                                                                while (true) {
                                                                    bArr3 = f39132J;
                                                                    if (i15 >= bArr3.length) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i15++;
                                                                }
                                                                if (i18 != 0) {
                                                                    return 14;
                                                                }
                                                                return i3;
                                                            }
                                                            if (bArr4[i14] != bArr2[i14]) {
                                                                break;
                                                                break;
                                                            }
                                                            i14++;
                                                        }
                                                        i18 = i3;
                                                        if (i18 != 0) {
                                                            return 14;
                                                        }
                                                        return i3;
                                                    }
                                                }
                                                bVar2.close();
                                                bVar4 = new b(bArr4);
                                                ByteOrder byteOrderV5 = v(bVar4);
                                                this.f39165g = byteOrderV5;
                                                bVar4.c = byteOrderV5;
                                                s10 = bVar4.readShort();
                                                if (s10 != 20306) {
                                                    i10 = 1;
                                                } else {
                                                    i10 = 1;
                                                }
                                                bVar4.close();
                                                if (i10 != 0) {
                                                    return 7;
                                                }
                                                bVar7 = new b(bArr4);
                                                ByteOrder byteOrderV6 = v(bVar7);
                                                this.f39165g = byteOrderV6;
                                                bVar7.c = byteOrderV6;
                                                if (bVar7.readShort() == 85) {
                                                    i11 = 1;
                                                } else {
                                                    i11 = i3;
                                                }
                                                bVar7.close();
                                                if (i11 != 0) {
                                                    return 10;
                                                }
                                                i12 = i3;
                                                while (true) {
                                                    bArr = f39127E;
                                                    if (i12 < bArr.length) {
                                                        i13 = 1;
                                                        break;
                                                    }
                                                    if (bArr4[i12] != bArr[i12]) {
                                                        i13 = i3;
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (i13 != 0) {
                                                    return 13;
                                                }
                                                i14 = i3;
                                                while (true) {
                                                    bArr2 = f39131I;
                                                    if (i14 < bArr2.length) {
                                                        i15 = i3;
                                                        while (true) {
                                                            bArr3 = f39132J;
                                                            if (i15 >= bArr3.length) {
                                                                break;
                                                                break;
                                                            }
                                                            if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                                                break;
                                                                break;
                                                            }
                                                            i15++;
                                                        }
                                                        if (i18 != 0) {
                                                            return 14;
                                                        }
                                                        return i3;
                                                    }
                                                    if (bArr4[i14] != bArr2[i14]) {
                                                        break;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                i18 = i3;
                                                if (i18 != 0) {
                                                    return 14;
                                                }
                                                return i3;
                                            }
                                            bVar2.close();
                                            i3 = 0;
                                        } catch (Exception e11) {
                                            e = e11;
                                            i3 = 0;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bVar = bVar2;
                                        if (bVar != null) {
                                            bVar.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    i3 = 0;
                                    bVar2 = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                    bVar = null;
                                }
                                ByteOrder byteOrderV7 = v(bVar4);
                                this.f39165g = byteOrderV7;
                                bVar4.c = byteOrderV7;
                                s10 = bVar4.readShort();
                                if (s10 != 20306) {
                                    i10 = 1;
                                } else {
                                    i10 = 1;
                                }
                                bVar4.close();
                            } catch (Exception unused4) {
                                if (bVar4 != null) {
                                    bVar4.close();
                                }
                                i10 = i3;
                            } catch (Throwable th5) {
                                th = th5;
                                bVar3 = bVar4;
                                if (bVar3 != null) {
                                    bVar3.close();
                                }
                                throw th;
                            }
                            bVar4 = new b(bArr4);
                        } catch (Exception unused5) {
                            bVar4 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            bVar3 = null;
                        }
                        if (i10 != 0) {
                            return 7;
                        }
                        bVar7 = new b(bArr4);
                        ByteOrder byteOrderV8 = v(bVar7);
                        this.f39165g = byteOrderV8;
                        bVar7.c = byteOrderV8;
                        if (bVar7.readShort() == 85) {
                            i11 = 1;
                        } else {
                            i11 = i3;
                        }
                        bVar7.close();
                        if (i11 != 0) {
                            return 10;
                        }
                        i12 = i3;
                        while (true) {
                            bArr = f39127E;
                            if (i12 < bArr.length) {
                                i13 = 1;
                                break;
                            }
                            if (bArr4[i12] != bArr[i12]) {
                                i13 = i3;
                                break;
                            }
                            i12++;
                        }
                        if (i13 != 0) {
                            return 13;
                        }
                        i14 = i3;
                        while (true) {
                            bArr2 = f39131I;
                            if (i14 < bArr2.length) {
                                i15 = i3;
                                while (true) {
                                    bArr3 = f39132J;
                                    if (i15 >= bArr3.length) {
                                        break;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                        break;
                                        break;
                                    }
                                    i15++;
                                }
                                if (i18 != 0) {
                                    return 14;
                                }
                                return i3;
                            }
                            if (bArr4[i14] != bArr2[i14]) {
                                break;
                                break;
                            }
                            i14++;
                        }
                        i18 = i3;
                        if (i18 != 0) {
                            return 14;
                        }
                        return i3;
                    }
                }
                return 9;
            }
            i16++;
        }
    }

    public final void h(g gVar) throws IOException {
        int i3;
        int i10;
        k(gVar);
        HashMap[] mapArr = this.f39163e;
        d dVar = (d) mapArr[1].get("MakerNote");
        if (dVar != null) {
            g gVar2 = new g(dVar.f39117d);
            gVar2.c = this.f39165g;
            byte[] bArr = f39125C;
            byte[] bArr2 = new byte[bArr.length];
            gVar2.readFully(bArr2);
            gVar2.c(0L);
            byte[] bArr3 = f39126D;
            byte[] bArr4 = new byte[bArr3.length];
            gVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                gVar2.c(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                gVar2.c(12L);
            }
            x(gVar2, 6);
            d dVar2 = (d) mapArr[7].get("PreviewImageStart");
            d dVar3 = (d) mapArr[7].get("PreviewImageLength");
            if (dVar2 != null && dVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", dVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", dVar3);
            }
            d dVar4 = (d) mapArr[8].get("AspectFrame");
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.j(this.f39165g);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i11 = iArr[2];
                int i12 = iArr[0];
                if (i11 <= i12 || (i3 = iArr[3]) <= (i10 = iArr[1])) {
                    return;
                }
                int i13 = (i11 - i12) + 1;
                int i14 = (i3 - i10) + 1;
                if (i13 < i14) {
                    int i15 = i13 + i14;
                    i14 = i15 - i14;
                    i13 = i15 - i14;
                }
                d dVarE = d.e(i13, this.f39165g);
                d dVarE2 = d.e(i14, this.f39165g);
                mapArr[0].put("ImageWidth", dVarE);
                mapArr[0].put("ImageLength", dVarE2);
            }
        }
    }

    public final void i(b bVar) throws IOException {
        if (f39155t) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.c = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f39127E;
        bVar.a(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i3 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i10 = length + 8;
                if (i10 == 16 && !Arrays.equals(bArr2, f39129G)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f39130H)) {
                    return;
                }
                if (Arrays.equals(bArr2, f39128F)) {
                    byte[] bArr3 = new byte[i3];
                    bVar.readFully(bArr3);
                    int i11 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i11) {
                        this.f39171o = i10;
                        w(0, bArr3);
                        H();
                        E(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i11 + ", calculated CRC value: " + crc32.getValue());
                }
                int i12 = i3 + 4;
                bVar.a(i12);
                length = i10 + i12;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void j(b bVar) throws IOException {
        boolean z10 = f39155t;
        if (z10) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.a(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i3 = ByteBuffer.wrap(bArr).getInt();
        int i10 = ByteBuffer.wrap(bArr2).getInt();
        int i11 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i10];
        bVar.a(i3 - bVar.f39110b);
        bVar.readFully(bArr4);
        f(new b(bArr4), i3, 5);
        bVar.a(i11 - bVar.f39110b);
        bVar.c = ByteOrder.BIG_ENDIAN;
        int i12 = bVar.readInt();
        if (z10) {
            B.i(i12, "numberOfDirectoryEntry: ", "ExifInterface");
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == f39143U.f39118a) {
                short s10 = bVar.readShort();
                short s11 = bVar.readShort();
                d dVarE = d.e(s10, this.f39165g);
                d dVarE2 = d.e(s11, this.f39165g);
                HashMap[] mapArr = this.f39163e;
                mapArr[0].put("ImageLength", dVarE);
                mapArr[0].put("ImageWidth", dVarE2);
                if (z10) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s10) + ", width: " + ((int) s11));
                    return;
                }
                return;
            }
            bVar.a(unsignedShort2);
        }
    }

    public final void k(g gVar) throws IOException {
        t(gVar);
        x(gVar, 0);
        G(gVar, 0);
        G(gVar, 5);
        G(gVar, 4);
        H();
        if (this.f39162d == 8) {
            HashMap[] mapArr = this.f39163e;
            d dVar = (d) mapArr[1].get("MakerNote");
            if (dVar != null) {
                g gVar2 = new g(dVar.f39117d);
                gVar2.c = this.f39165g;
                gVar2.a(6);
                x(gVar2, 9);
                d dVar2 = (d) mapArr[9].get("ColorSpace");
                if (dVar2 != null) {
                    mapArr[1].put("ColorSpace", dVar2);
                }
            }
        }
    }

    public final void l(g gVar) throws IOException {
        if (f39155t) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + gVar);
        }
        k(gVar);
        HashMap[] mapArr = this.f39163e;
        d dVar = (d) mapArr[0].get("JpgFromRaw");
        if (dVar != null) {
            f(new b(dVar.f39117d), (int) dVar.c, 5);
        }
        d dVar2 = (d) mapArr[0].get("ISO");
        d dVar3 = (d) mapArr[1].get("PhotographicSensitivity");
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", dVar2);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    public final byte[] m() throws Throwable {
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Exception e10;
        InputStream inputStream = null;
        if (this.f39166h) {
            byte[] bArr = this.f39169m;
            if (bArr != null) {
                return bArr;
            }
            try {
                fileInputStream = this.c;
                if (fileInputStream != null) {
                    try {
                        if (!fileInputStream.markSupported()) {
                            Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                            a.k(fileInputStream);
                            return null;
                        }
                        fileInputStream.reset();
                        fileDescriptor = null;
                        try {
                            try {
                                b bVar = new b(fileInputStream);
                                bVar.a(this.k + this.f39171o);
                                byte[] bArr2 = new byte[this.f39168l];
                                bVar.readFully(bArr2);
                                this.f39169m = bArr2;
                                a.k(fileInputStream);
                                if (fileDescriptor != null) {
                                    a.j(fileDescriptor);
                                }
                                return bArr2;
                            } catch (Exception e11) {
                                e10 = e11;
                                Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
                                a.k(fileInputStream);
                                if (fileDescriptor != null) {
                                    a.j(fileDescriptor);
                                }
                                return null;
                            }
                        } catch (Throwable th) {
                            th = th;
                            inputStream = fileInputStream;
                            a.k(inputStream);
                            if (fileDescriptor != null) {
                                a.j(fileDescriptor);
                            }
                            throw th;
                        }
                    } catch (Exception e12) {
                        e10 = e12;
                        fileDescriptor = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileDescriptor = null;
                        inputStream = fileInputStream;
                        a.k(inputStream);
                        if (fileDescriptor != null) {
                            a.j(fileDescriptor);
                        }
                        throw th;
                    }
                } else {
                    if (this.f39160a != null) {
                        fileInputStream = new FileInputStream(this.f39160a);
                        fileDescriptor = null;
                        b bVar2 = new b(fileInputStream);
                        bVar2.a(this.k + this.f39171o);
                        byte[] bArr3 = new byte[this.f39168l];
                        bVar2.readFully(bArr3);
                        this.f39169m = bArr3;
                        a.k(fileInputStream);
                        if (fileDescriptor != null) {
                            a.j(fileDescriptor);
                        }
                        return bArr3;
                    }
                    FileDescriptor fileDescriptorB = i.b(this.f39161b);
                    try {
                        i.c(fileDescriptorB, 0L, OsConstants.SEEK_SET);
                        fileDescriptor = fileDescriptorB;
                        fileInputStream = new FileInputStream(fileDescriptorB);
                        b bVar3 = new b(fileInputStream);
                        bVar3.a(this.k + this.f39171o);
                        byte[] bArr4 = new byte[this.f39168l];
                        bVar3.readFully(bArr4);
                        this.f39169m = bArr4;
                        a.k(fileInputStream);
                        if (fileDescriptor != null) {
                            a.j(fileDescriptor);
                        }
                        return bArr4;
                    } catch (Exception e13) {
                        e10 = e13;
                        fileDescriptor = fileDescriptorB;
                        fileInputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileDescriptor = fileDescriptorB;
                        a.k(inputStream);
                        if (fileDescriptor != null) {
                            a.j(fileDescriptor);
                        }
                        throw th;
                    }
                }
            } catch (Exception e14) {
                fileInputStream = null;
                e10 = e14;
                fileDescriptor = null;
            } catch (Throwable th4) {
                th = th4;
                fileDescriptor = null;
            }
            Log.d("ExifInterface", "Encountered exception while getting thumbnail", e10);
            a.k(fileInputStream);
            if (fileDescriptor != null) {
                a.j(fileDescriptor);
            }
        }
        return null;
    }

    public final void n(b bVar) throws IOException {
        if (f39155t) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.c = ByteOrder.LITTLE_ENDIAN;
        bVar.a(f39131I.length);
        int i3 = bVar.readInt() + 8;
        byte[] bArr = f39132J;
        bVar.a(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int i10 = bVar.readInt();
                int i11 = length + 8;
                if (Arrays.equals(f39133K, bArr2)) {
                    byte[] bArr3 = new byte[i10];
                    bVar.readFully(bArr3);
                    this.f39171o = i11;
                    w(0, bArr3);
                    E(new b(bArr3));
                    return;
                }
                if (i10 % 2 == 1) {
                    i10++;
                }
                length = i11 + i10;
                if (length == i3) {
                    return;
                }
                if (length > i3) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.a(i10);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void p(b bVar, HashMap map) throws IOException {
        d dVar = (d) map.get("JPEGInterchangeFormat");
        d dVar2 = (d) map.get("JPEGInterchangeFormatLength");
        if (dVar == null || dVar2 == null) {
            return;
        }
        int iH = dVar.h(this.f39165g);
        int iH2 = dVar2.h(this.f39165g);
        if (this.f39162d == 7) {
            iH += this.f39172p;
        }
        if (iH > 0 && iH2 > 0) {
            this.f39166h = true;
            if (this.f39160a == null && this.c == null && this.f39161b == null) {
                byte[] bArr = new byte[iH2];
                bVar.a(iH);
                bVar.readFully(bArr);
                this.f39169m = bArr;
            }
            this.k = iH;
            this.f39168l = iH2;
        }
        if (f39155t) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iH + ", length: " + iH2);
        }
    }

    public final boolean r(HashMap map) {
        d dVar = (d) map.get("ImageLength");
        d dVar2 = (d) map.get("ImageWidth");
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.h(this.f39165g) <= 512 && dVar2.h(this.f39165g) <= 512;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0091 A[Catch: all -> 0x0017, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:5:0x0006, B:7:0x000b, B:14:0x0020, B:20:0x003d, B:22:0x0048, B:30:0x005e, B:25:0x004f, B:28:0x0057, B:29:0x005b, B:31:0x0068, B:33:0x0071, B:35:0x0077, B:37:0x007d, B:39:0x0083, B:45:0x0091), top: B:57:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public final void s(InputStream inputStream) {
        boolean z10 = f39155t;
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i3 = 0; i3 < V.length; i3++) {
            try {
                try {
                    this.f39163e[i3] = new HashMap();
                } catch (Throwable th) {
                    a();
                    if (z10) {
                        u();
                    }
                    throw th;
                }
            } catch (IOException e10) {
                e = e10;
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (z10) {
                    u();
                    return;
                }
                return;
            } catch (UnsupportedOperationException e11) {
                e = e11;
                if (z10) {
                    Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                a();
                if (z10) {
                    u();
                    return;
                }
                return;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iG = g(bufferedInputStream);
        this.f39162d = iG;
        if (iG == 4 || iG == 9 || iG == 13 || iG == 14) {
            b bVar = new b(bufferedInputStream);
            int i10 = this.f39162d;
            if (i10 == 4) {
                f(bVar, 0, 0);
            } else if (i10 == 13) {
                i(bVar);
            } else if (i10 == 9) {
                j(bVar);
            } else if (i10 == 14) {
                n(bVar);
            }
        } else {
            g gVar = new g(bufferedInputStream);
            int i11 = this.f39162d;
            if (i11 == 12) {
                e(gVar);
            } else if (i11 == 7) {
                h(gVar);
            } else if (i11 == 10) {
                l(gVar);
            } else {
                k(gVar);
            }
            gVar.c(this.f39171o);
            E(gVar);
        }
        a();
        if (z10) {
            u();
        }
    }

    public final void t(g gVar) throws IOException {
        ByteOrder byteOrderV = v(gVar);
        this.f39165g = byteOrderV;
        gVar.c = byteOrderV;
        int unsignedShort = gVar.readUnsignedShort();
        int i3 = this.f39162d;
        if (i3 != 7 && i3 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i10 = gVar.readInt();
        if (i10 < 8) {
            throw new IOException(B.b(i10, "Invalid first Ifd offset: "));
        }
        int i11 = i10 - 8;
        if (i11 > 0) {
            gVar.a(i11);
        }
    }

    public final void u() {
        int i3 = 0;
        while (true) {
            HashMap[] mapArr = this.f39163e;
            if (i3 >= mapArr.length) {
                return;
            }
            StringBuilder sbP = c.p(i3, "The size of tag group[", "]: ");
            sbP.append(mapArr[i3].size());
            Log.d("ExifInterface", sbP.toString());
            for (Map.Entry entry : mapArr[i3].entrySet()) {
                d dVar = (d) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + dVar.toString() + ", tagValue: '" + dVar.i(this.f39165g) + "'");
            }
            i3++;
        }
    }

    public final void w(int i3, byte[] bArr) throws IOException {
        g gVar = new g(bArr);
        t(gVar);
        x(gVar, i3);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:114:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x021d  */
    /* JADX WARN: Code duplicated, block: B:126:0x025b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0263  */
    /* JADX WARN: Code duplicated, block: B:131:0x0284  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02be  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:174:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:74:0x0131  */
    /* JADX WARN: Code duplicated, block: B:76:0x0137  */
    /* JADX WARN: Code duplicated, block: B:79:0x0143  */
    /* JADX WARN: Code duplicated, block: B:81:0x014d  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0153  */
    /* JADX WARN: Code duplicated, block: B:85:0x0156  */
    /* JADX WARN: Code duplicated, block: B:89:0x019a  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ce  */
    /* JADX WARN: Instruction removed from duplicated block: B:128:0x0263, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x01ad, please report this as an issue */
    public final void x(g gVar, int i3) throws IOException {
        HashMap[] mapArr;
        long j;
        long j2;
        boolean z10;
        int i10;
        long j3;
        Integer num;
        HashSet hashSet;
        long j9;
        String str;
        String str2;
        int unsignedShort;
        long j10;
        String strI;
        int i11;
        int i12 = gVar.f39110b;
        int i13 = gVar.f39112e;
        Integer numValueOf = Integer.valueOf(i12);
        HashSet hashSet2 = this.f39164f;
        hashSet2.add(numValueOf);
        short s10 = gVar.readShort();
        String str3 = "ExifInterface";
        boolean z11 = f39155t;
        if (z11) {
            B.i(s10, "numberOfDirectoryEntry: ", "ExifInterface");
        }
        if (s10 <= 0) {
            return;
        }
        short s11 = 0;
        while (true) {
            mapArr = this.f39163e;
            if (s11 >= s10) {
                break;
            }
            int unsignedShort2 = gVar.readUnsignedShort();
            int unsignedShort3 = gVar.readUnsignedShort();
            int i14 = gVar.readInt();
            long j11 = ((long) gVar.f39110b) + 4;
            short s12 = s10;
            e eVar = (e) f39145X[i3].get(Integer.valueOf(unsignedShort2));
            if (z11) {
                Log.d(str3, String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i3), Integer.valueOf(unsignedShort2), eVar != null ? eVar.f39119b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i14)));
            }
            if (eVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = f39141S;
                    if (unsignedShort3 < iArr.length) {
                        int i15 = eVar.c;
                        if (i15 == 7 || unsignedShort3 == 7 || i15 == unsignedShort3 || (i10 = eVar.f39120d) == unsignedShort3 || (((i15 == 4 || i10 == 4) && unsignedShort3 == 3) || (((i15 == 9 || i10 == 9) && unsignedShort3 == 8) || ((i15 == 12 || i10 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i15;
                            }
                            j = j11;
                            j2 = ((long) i14) * ((long) iArr[unsignedShort3]);
                            if (j2 < 0 || j2 > 2147483647L) {
                                if (z11 != 0) {
                                    B.i(i14, "Skip the tag entry since the number of components is invalid: ", str3);
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        } else if (z11 != 0) {
                            Log.d(str3, "Skip the tag entry since data format (" + f39140R[unsignedShort3] + ") is unexpected for tag: " + eVar.f39119b);
                        }
                    }
                    if (z10) {
                        j3 = j;
                        if (j2 > 4) {
                            i11 = gVar.readInt();
                            if (z11 != 0) {
                                B.i(i11, "seek to data offset: ", str3);
                            }
                            if (this.f39162d == 7) {
                                if ("MakerNote".equals(eVar.f39119b)) {
                                    this.f39172p = i11;
                                } else if (i3 != 6 && "ThumbnailImage".equals(eVar.f39119b)) {
                                    this.f39173q = i11;
                                    this.f39174r = i14;
                                    d dVarE = d.e(6, this.f39165g);
                                    d dVarB = d.b(this.f39173q, this.f39165g);
                                    d dVarB2 = d.b(this.f39174r, this.f39165g);
                                    mapArr[4].put("Compression", dVarE);
                                    mapArr[4].put("JPEGInterchangeFormat", dVarB);
                                    mapArr[4].put("JPEGInterchangeFormatLength", dVarB2);
                                }
                            }
                            gVar.c(i11);
                        } else {
                            j3 = j3;
                            eVar = eVar;
                        }
                        num = (Integer) f39148a0.get(Integer.valueOf(unsignedShort2));
                        if (z11 != 0) {
                            Log.d(str3, "nextIfdType: " + num + " byteCount: " + j2);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j10 = ((long) gVar.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = gVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = gVar.readInt();
                                } else {
                                    j10 = -1;
                                }
                                if (z11 != 0) {
                                    Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j10), eVar.f39119b));
                                }
                                if (j10 > 0 || (i13 != -1 && j10 >= i13)) {
                                    hashSet = hashSet2;
                                    if (z11 != 0) {
                                        strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                                        if (i13 != -1) {
                                            strI = strI + " (total length: " + i13 + ")";
                                        }
                                        Log.d(str3, strI);
                                    }
                                } else {
                                    hashSet = hashSet2;
                                    if (!hashSet.contains(Integer.valueOf((int) j10))) {
                                        gVar.c(j10);
                                        x(gVar, num.intValue());
                                    } else if (z11 != 0) {
                                        Log.d(str3, "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j10 + ")");
                                    }
                                }
                                gVar.c(j3);
                                str = str3;
                            } else {
                                unsignedShort = gVar.readUnsignedShort();
                            }
                            j10 = unsignedShort;
                            if (z11 != 0) {
                                Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j10), eVar.f39119b));
                            }
                            if (j10 > 0) {
                                hashSet = hashSet2;
                                if (z11 != 0) {
                                    strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i13 != -1) {
                                        strI = strI + " (total length: " + i13 + ")";
                                    }
                                    Log.d(str3, strI);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z11 != 0) {
                                    strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i13 != -1) {
                                        strI = strI + " (total length: " + i13 + ")";
                                    }
                                    Log.d(str3, strI);
                                }
                            }
                            gVar.c(j3);
                            str = str3;
                        } else {
                            hashSet = hashSet2;
                            j9 = j3;
                            int i16 = gVar.f39110b + this.f39171o;
                            byte[] bArr = new byte[(int) j2];
                            gVar.readFully(bArr);
                            str = str3;
                            d dVar = new d(i16, unsignedShort3, i14, bArr);
                            HashMap map = mapArr[i3];
                            str2 = eVar.f39119b;
                            map.put(str2, dVar);
                            if ("DNGVersion".equals(str2)) {
                                this.f39162d = 3;
                            }
                            if (((!"Make".equals(str2) || "Model".equals(str2)) && dVar.i(this.f39165g).contains("PENTAX")) || ("Compression".equals(str2) && dVar.h(this.f39165g) == 65535)) {
                                this.f39162d = 8;
                            }
                            if (gVar.f39110b != j9) {
                                gVar.c(j9);
                            }
                        }
                    } else {
                        gVar.c(j);
                        str = str3;
                        hashSet = hashSet2;
                    }
                    s11 = (short) (s11 + 1);
                    str3 = str;
                    hashSet2 = hashSet;
                    s10 = s12;
                    z11 = z11;
                }
                j = j11;
                if (z11 != 0) {
                    B.i(unsignedShort3, "Skip the tag entry since data format is invalid: ", str3);
                }
                j2 = 0;
                z10 = false;
                if (z10) {
                    gVar.c(j);
                    str = str3;
                    hashSet = hashSet2;
                } else {
                    j3 = j;
                    if (j2 > 4) {
                        i11 = gVar.readInt();
                        if (z11 != 0) {
                            B.i(i11, "seek to data offset: ", str3);
                        }
                        if (this.f39162d == 7) {
                            if ("MakerNote".equals(eVar.f39119b)) {
                                this.f39172p = i11;
                            } else if (i3 != 6) {
                            }
                        }
                        gVar.c(i11);
                    } else {
                        j3 = j3;
                        eVar = eVar;
                    }
                    num = (Integer) f39148a0.get(Integer.valueOf(unsignedShort2));
                    if (z11 != 0) {
                        Log.d(str3, "nextIfdType: " + num + " byteCount: " + j2);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j10 = ((long) gVar.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = gVar.readInt();
                            } else {
                                unsignedShort = gVar.readShort();
                            }
                            if (z11 != 0) {
                                Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j10), eVar.f39119b));
                            }
                            if (j10 > 0) {
                                hashSet = hashSet2;
                                if (z11 != 0) {
                                    strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i13 != -1) {
                                        strI = strI + " (total length: " + i13 + ")";
                                    }
                                    Log.d(str3, strI);
                                }
                            } else {
                                hashSet = hashSet2;
                                if (z11 != 0) {
                                    strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                                    if (i13 != -1) {
                                        strI = strI + " (total length: " + i13 + ")";
                                    }
                                    Log.d(str3, strI);
                                }
                            }
                            gVar.c(j3);
                            str = str3;
                        } else {
                            unsignedShort = gVar.readUnsignedShort();
                        }
                        j10 = unsignedShort;
                        if (z11 != 0) {
                            Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j10), eVar.f39119b));
                        }
                        if (j10 > 0) {
                            hashSet = hashSet2;
                            if (z11 != 0) {
                                strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strI = strI + " (total length: " + i13 + ")";
                                }
                                Log.d(str3, strI);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z11 != 0) {
                                strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strI = strI + " (total length: " + i13 + ")";
                                }
                                Log.d(str3, strI);
                            }
                        }
                        gVar.c(j3);
                        str = str3;
                    } else {
                        hashSet = hashSet2;
                        j9 = j3;
                        int i17 = gVar.f39110b + this.f39171o;
                        byte[] bArr2 = new byte[(int) j2];
                        gVar.readFully(bArr2);
                        str = str3;
                        d dVar2 = new d(i17, unsignedShort3, i14, bArr2);
                        HashMap map2 = mapArr[i3];
                        str2 = eVar.f39119b;
                        map2.put(str2, dVar2);
                        if ("DNGVersion".equals(str2)) {
                            this.f39162d = 3;
                        }
                        if (!"Make".equals(str2)) {
                        }
                        this.f39162d = 8;
                        if (gVar.f39110b != j9) {
                            gVar.c(j9);
                        }
                    }
                }
                s11 = (short) (s11 + 1);
                str3 = str;
                hashSet2 = hashSet;
                s10 = s12;
                z11 = z11;
            } else if (z11) {
                B.i(unsignedShort2, "Skip the tag entry since tag number is not defined: ", str3);
            }
            j = j11;
            j2 = 0;
            z10 = false;
            if (z10) {
                gVar.c(j);
                str = str3;
                hashSet = hashSet2;
            } else {
                j3 = j;
                if (j2 > 4) {
                    i11 = gVar.readInt();
                    if (z11 != 0) {
                        B.i(i11, "seek to data offset: ", str3);
                    }
                    if (this.f39162d == 7) {
                        if ("MakerNote".equals(eVar.f39119b)) {
                            this.f39172p = i11;
                        } else if (i3 != 6) {
                        }
                    }
                    gVar.c(i11);
                } else {
                    j3 = j3;
                    eVar = eVar;
                }
                num = (Integer) f39148a0.get(Integer.valueOf(unsignedShort2));
                if (z11 != 0) {
                    Log.d(str3, "nextIfdType: " + num + " byteCount: " + j2);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j10 = ((long) gVar.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = gVar.readInt();
                        } else {
                            unsignedShort = gVar.readShort();
                        }
                        if (z11 != 0) {
                            Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j10), eVar.f39119b));
                        }
                        if (j10 > 0) {
                            hashSet = hashSet2;
                            if (z11 != 0) {
                                strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strI = strI + " (total length: " + i13 + ")";
                                }
                                Log.d(str3, strI);
                            }
                        } else {
                            hashSet = hashSet2;
                            if (z11 != 0) {
                                strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                                if (i13 != -1) {
                                    strI = strI + " (total length: " + i13 + ")";
                                }
                                Log.d(str3, strI);
                            }
                        }
                        gVar.c(j3);
                        str = str3;
                    } else {
                        unsignedShort = gVar.readUnsignedShort();
                    }
                    j10 = unsignedShort;
                    if (z11 != 0) {
                        Log.d(str3, String.format("Offset: %d, tagName: %s", Long.valueOf(j10), eVar.f39119b));
                    }
                    if (j10 > 0) {
                        hashSet = hashSet2;
                        if (z11 != 0) {
                            strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                            if (i13 != -1) {
                                strI = strI + " (total length: " + i13 + ")";
                            }
                            Log.d(str3, strI);
                        }
                    } else {
                        hashSet = hashSet2;
                        if (z11 != 0) {
                            strI = o.i(j10, "Skip jump into the IFD since its offset is invalid: ");
                            if (i13 != -1) {
                                strI = strI + " (total length: " + i13 + ")";
                            }
                            Log.d(str3, strI);
                        }
                    }
                    gVar.c(j3);
                    str = str3;
                } else {
                    hashSet = hashSet2;
                    j9 = j3;
                    int i18 = gVar.f39110b + this.f39171o;
                    byte[] bArr3 = new byte[(int) j2];
                    gVar.readFully(bArr3);
                    str = str3;
                    d dVar3 = new d(i18, unsignedShort3, i14, bArr3);
                    HashMap map3 = mapArr[i3];
                    str2 = eVar.f39119b;
                    map3.put(str2, dVar3);
                    if ("DNGVersion".equals(str2)) {
                        this.f39162d = 3;
                    }
                    if (!"Make".equals(str2)) {
                    }
                    this.f39162d = 8;
                    if (gVar.f39110b != j9) {
                        gVar.c(j9);
                    }
                }
            }
            s11 = (short) (s11 + 1);
            str3 = str;
            hashSet2 = hashSet;
            s10 = s12;
            z11 = z11;
        }
        HashSet hashSet3 = hashSet2;
        String str4 = str3;
        boolean z12 = z11;
        int i19 = gVar.readInt();
        if (z12) {
            Log.d(str4, String.format("nextIfdOffset: %d", Integer.valueOf(i19)));
        }
        long j12 = i19;
        if (j12 <= 0) {
            if (z12) {
                B.i(i19, "Stop reading file since a wrong offset may cause an infinite loop: ", str4);
            }
        } else {
            if (hashSet3.contains(Integer.valueOf(i19))) {
                if (z12) {
                    B.i(i19, "Stop reading file since re-reading an IFD may cause an infinite loop: ", str4);
                    return;
                }
                return;
            }
            gVar.c(j12);
            if (mapArr[4].isEmpty()) {
                x(gVar, 4);
            } else if (mapArr[5].isEmpty()) {
                x(gVar, 5);
            }
        }
    }

    public final void y(String str) {
        for (int i3 = 0; i3 < V.length; i3++) {
            this.f39163e[i3].remove(str);
        }
    }

    public final void z(int i3, String str, String str2) {
        HashMap[] mapArr = this.f39163e;
        if (mapArr[i3].isEmpty() || mapArr[i3].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i3];
        map.put(str2, map.get(str));
        mapArr[i3].remove(str);
    }

    public h(FileDescriptor fileDescriptor) throws Throwable {
        boolean z10;
        FileInputStream fileInputStream;
        Throwable th;
        e[][] eVarArr = V;
        this.f39163e = new HashMap[eVarArr.length];
        this.f39164f = new HashSet(eVarArr.length);
        this.f39165g = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            this.c = null;
            this.f39160a = null;
            if (q(fileDescriptor)) {
                this.f39161b = fileDescriptor;
                try {
                    fileDescriptor = i.b(fileDescriptor);
                    z10 = true;
                } catch (Exception e10) {
                    throw new IOException("Failed to duplicate file descriptor", e10);
                }
            } else {
                this.f39161b = null;
                z10 = false;
            }
            try {
                fileInputStream = new FileInputStream(fileDescriptor);
                try {
                    s(fileInputStream);
                    a.k(fileInputStream);
                    if (z10) {
                        a.j(fileDescriptor);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    a.k(fileInputStream);
                    if (z10) {
                        a.j(fileDescriptor);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                fileInputStream = null;
                th = th3;
            }
        } else {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0041  */
    public h(InputStream inputStream) {
        e[][] eVarArr = V;
        this.f39163e = new HashMap[eVarArr.length];
        this.f39164f = new HashSet(eVarArr.length);
        this.f39165g = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.f39160a = null;
            if (inputStream instanceof AssetManager.AssetInputStream) {
                this.c = (AssetManager.AssetInputStream) inputStream;
                this.f39161b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (q(fileInputStream.getFD())) {
                    this.c = null;
                    this.f39161b = fileInputStream.getFD();
                } else {
                    this.c = null;
                    this.f39161b = null;
                }
            } else {
                this.c = null;
                this.f39161b = null;
            }
            s(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }
}
