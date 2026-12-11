package com.google.zxing.aztec.decoder;

import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.zxing.FormatException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import com.quick.qt.analytics.pro.az;
import com.ugreen.unisdk.h6magic.utlis.f;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import p208q5.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f22123b = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};
    public static final String[] c = {"CTRL_PS", " ", az.av, "b", az.aF, LinkFormat.DOMAIN, "e", "f", "g", LinkFormat.HOST, az.aC, "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", az.aH, az.aG, az.aE, "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f22124d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f22125e = {"FLG(n)", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", MqttTopic.MULTI_LEVEL_WILDCARD, "$", "%", "&", "'", "(", ")", WebSocketServerHandshaker.SUB_PROTOCOL_WILDCARD, MqttTopic.SINGLE_LEVEL_WILDCARD, ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f22126f = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f22127g = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p135k5.a f22128a;

    public static int b(boolean[] zArr, int i3, int i10) {
        int i11 = 0;
        for (int i12 = i3; i12 < i3 + i10; i12++) {
            i11 <<= 1;
            if (zArr[i12]) {
                i11 |= 1;
            }
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x017d  */
    /* JADX WARN: Code duplicated, block: B:77:0x017f  */
    public final c a(p135k5.a aVar) throws FormatException {
        int i3;
        int i10;
        p232s5.a aVar2;
        String str;
        char c10;
        char c11;
        boolean z10;
        this.f22128a = aVar;
        p208q5.b bVar = aVar.f33762a;
        boolean z11 = aVar.c;
        int i11 = aVar.f33765e;
        int i12 = (i11 * 4) + (z11 ? 11 : 14);
        int[] iArr = new int[i12];
        int i13 = ((i11 * 16) + (z11 ? 88 : 112)) * i11;
        boolean[] zArr = new boolean[i13];
        int i14 = 2;
        int i15 = 1;
        if (z11) {
            for (int i16 = 0; i16 < i12; i16++) {
                iArr[i16] = i16;
            }
        } else {
            int i17 = i12 / 2;
            int i18 = ((((i17 - 1) / 15) * 2) + (i12 + 1)) / 2;
            for (int i19 = 0; i19 < i17; i19++) {
                int i20 = (i19 / 15) + i19;
                iArr[(i17 - i19) - 1] = (i18 - i20) - 1;
                iArr[i17 + i19] = i20 + i18 + 1;
            }
        }
        int i21 = 0;
        int i22 = 0;
        while (true) {
            i3 = 12;
            i10 = 4;
            if (i21 >= i11) {
                break;
            }
            int i23 = ((i11 - i21) * 4) + (z11 ? 9 : 12);
            int i24 = i21 * 2;
            int i25 = (i12 - 1) - i24;
            int i26 = 0;
            while (i26 < i23) {
                int i27 = i26 * 2;
                int i28 = 0;
                while (i28 < i14) {
                    int i29 = i24 + i28;
                    int i30 = i15;
                    int i31 = i24 + i26;
                    zArr[i22 + i27 + i28] = bVar.c(iArr[i29], iArr[i31]);
                    int i32 = i25 - i28;
                    zArr[(i23 * 2) + i22 + i27 + i28] = bVar.c(iArr[i31], iArr[i32]);
                    int i33 = i25 - i26;
                    zArr[(i23 * 4) + i22 + i27 + i28] = bVar.c(iArr[i32], iArr[i33]);
                    zArr[(i23 * 6) + i22 + i27 + i28] = bVar.c(iArr[i33], iArr[i29]);
                    i28++;
                    i15 = i30;
                    i11 = i11;
                    i14 = 2;
                }
                i26++;
                i14 = 2;
            }
            i22 += i23 * 8;
            i21++;
            i14 = 2;
        }
        int i34 = i15;
        p135k5.a aVar3 = this.f22128a;
        int i35 = aVar3.f33765e;
        int i36 = 8;
        if (i35 <= 2) {
            aVar2 = p232s5.a.j;
            i3 = 6;
        } else if (i35 <= 8) {
            aVar2 = p232s5.a.f37597n;
            i3 = 8;
        } else if (i35 <= 22) {
            aVar2 = p232s5.a.f37594i;
            i3 = 10;
        } else {
            aVar2 = p232s5.a.f37593h;
        }
        int i37 = aVar3.f33764d;
        int i38 = i13 / i3;
        if (i38 < i37) {
            throw FormatException.getFormatInstance();
        }
        int i39 = i13 % i3;
        int[] iArr2 = new int[i38];
        int i40 = 0;
        while (i40 < i38) {
            iArr2[i40] = b(zArr, i39, i3);
            i40++;
            i39 += i3;
        }
        try {
            f fVar = new f(aVar2, 20);
            int i41 = i38 - i37;
            int iG = fVar.g(i41, iArr2);
            int i42 = i34 << i3;
            int i43 = i42 - 1;
            int i44 = 0;
            int i45 = 0;
            while (i44 < i37) {
                int i46 = iArr2[i44];
                if (i46 == 0 || i46 == i43) {
                    throw FormatException.getFormatInstance();
                }
                if (i46 == i34 || i46 == i42 - 2) {
                    i45++;
                }
                i44++;
                i34 = 1;
            }
            int i47 = (i37 * i3) - i45;
            boolean[] zArr2 = new boolean[i47];
            int i48 = 0;
            int i49 = 0;
            while (i48 < i37) {
                int i50 = iArr2[i48];
                if (i50 != 1) {
                    int i51 = 1;
                    if (i50 == i42 - 2) {
                        int i52 = (i49 + i3) - 1;
                        if (i50 > 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        Arrays.fill(zArr2, i49, i52, z10);
                        i49 = (i3 - 1) + i49;
                    } else {
                        int i53 = i3 - 1;
                        while (i53 >= 0) {
                            int i54 = i49 + 1;
                            zArr2[i49] = (i50 & (i51 << i53)) != 0;
                            i53--;
                            i49 = i54;
                            i51 = 1;
                        }
                    }
                } else {
                    int i55 = (i49 + i3) - 1;
                    if (i50 > 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    Arrays.fill(zArr2, i49, i55, z10);
                    i49 = (i3 - 1) + i49;
                }
                i48++;
                i10 = i10;
            }
            int i56 = i10;
            int i57 = (i41 * 100) / i38;
            int i58 = (i47 + 7) / 8;
            byte[] bArr = new byte[i58];
            for (int i59 = 0; i59 < i58; i59++) {
                int i60 = i59 * 8;
                int i61 = i47 - i60;
                bArr[i59] = (byte) (i61 >= 8 ? b(zArr2, i60, 8) : b(zArr2, i60, i61) << (8 - i61));
            }
            Decoder$Table decoder$Table = Decoder$Table.UPPER;
            StringBuilder sb2 = new StringBuilder((i47 - 5) / 4);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Charset charset = f22127g;
            int i62 = 0;
            Decoder$Table decoder$Table2 = decoder$Table;
            while (i62 < i47) {
                Decoder$Table decoder$Table3 = Decoder$Table.BINARY;
                if (decoder$Table != decoder$Table3) {
                    Decoder$Table decoder$Table4 = Decoder$Table.DIGIT;
                    int i63 = decoder$Table == decoder$Table4 ? i56 : 5;
                    if (i47 - i62 < i63) {
                        break;
                    }
                    int iB = b(zArr2, i62, i63);
                    i62 += i63;
                    int i64 = a.f22122a[decoder$Table.ordinal()];
                    Decoder$Table decoder$Table5 = decoder$Table;
                    if (i64 == 1) {
                        str = f22123b[iB];
                    } else if (i64 == 2) {
                        str = c[iB];
                    } else if (i64 == 3) {
                        str = f22124d[iB];
                    } else if (i64 == i56) {
                        str = f22125e[iB];
                    } else {
                        if (i64 != 5) {
                            throw new IllegalStateException("Bad table");
                        }
                        str = f22126f[iB];
                    }
                    if (!"FLG(n)".equals(str)) {
                        if (str.startsWith("CTRL_")) {
                            char cCharAt = str.charAt(5);
                            if (cCharAt != 'B') {
                                if (cCharAt == 'D') {
                                    decoder$Table3 = decoder$Table4;
                                } else if (cCharAt == 'P') {
                                    decoder$Table3 = Decoder$Table.PUNCT;
                                } else if (cCharAt != 'L') {
                                    decoder$Table3 = cCharAt != 'M' ? Decoder$Table.UPPER : Decoder$Table.MIXED;
                                } else {
                                    decoder$Table3 = Decoder$Table.LOWER;
                                }
                            }
                            if (str.charAt(6) == 'L') {
                                decoder$Table = decoder$Table3;
                                decoder$Table2 = decoder$Table;
                            } else {
                                decoder$Table = decoder$Table3;
                                decoder$Table2 = decoder$Table5;
                            }
                        } else {
                            byte[] bytes = str.getBytes(StandardCharsets.US_ASCII);
                            byteArrayOutputStream.write(bytes, 0, bytes.length);
                            decoder$Table = decoder$Table2;
                        }
                        i36 = 8;
                        i56 = 4;
                    } else {
                        if (i47 - i62 < 3) {
                            break;
                        }
                        int iB2 = b(zArr2, i62, 3);
                        i62 += 3;
                        try {
                            sb2.append(byteArrayOutputStream.toString(charset.name()));
                            byteArrayOutputStream.reset();
                            if (iB2 == 0) {
                                c10 = 2;
                                c11 = 11;
                                sb2.append((char) 29);
                            } else {
                                if (iB2 == 7) {
                                    throw FormatException.getFormatInstance();
                                }
                                if (i47 - i62 < iB2 * 4) {
                                    c10 = 2;
                                    c11 = 11;
                                } else {
                                    int i65 = 0;
                                    while (true) {
                                        int i66 = iB2 - 1;
                                        if (iB2 <= 0) {
                                            c10 = 2;
                                            c11 = 11;
                                            CharacterSetECI characterSetECIByValue = CharacterSetECI.getCharacterSetECIByValue(i65);
                                            if (characterSetECIByValue == null) {
                                                throw FormatException.getFormatInstance();
                                            }
                                            charset = characterSetECIByValue.getCharset();
                                            break;
                                        }
                                        int iB3 = b(zArr2, i62, 4);
                                        i62 += 4;
                                        if (iB3 < 2 || iB3 > 11) {
                                            throw FormatException.getFormatInstance();
                                        }
                                        i65 = (i65 * 10) + (iB3 - 2);
                                        iB2 = i66;
                                    }
                                }
                            }
                            decoder$Table = decoder$Table2;
                        } catch (UnsupportedEncodingException e10) {
                            throw new IllegalStateException(e10);
                        }
                    }
                    i36 = 8;
                    i56 = 4;
                } else {
                    if (i47 - i62 < 5) {
                        break;
                    }
                    int iB4 = b(zArr2, i62, 5);
                    int i67 = i62 + 5;
                    if (iB4 == 0) {
                        if (i47 - i67 < 11) {
                            break;
                        }
                        iB4 = b(zArr2, i67, 11) + 31;
                        i67 = i62 + 16;
                    }
                    int i68 = 0;
                    while (true) {
                        if (i68 >= iB4) {
                            i62 = i67;
                            break;
                        }
                        if (i47 - i67 < i36) {
                            i62 = i47;
                            break;
                        }
                        byteArrayOutputStream.write((byte) b(zArr2, i67, i36));
                        i67 += 8;
                        i68++;
                    }
                    decoder$Table = decoder$Table2;
                }
            }
            try {
                sb2.append(byteArrayOutputStream.toString(charset.name()));
                c cVar = new c(sb2.toString(), String.format("%d%%", Integer.valueOf(i57)), bArr);
                cVar.f37407e = Integer.valueOf(iG);
                return cVar;
            } catch (UnsupportedEncodingException e11) {
                throw new IllegalStateException(e11);
            }
        } catch (ReedSolomonException e12) {
            throw FormatException.getFormatInstance(e12);
        }
    }
}
