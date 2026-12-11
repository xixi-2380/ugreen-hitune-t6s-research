package okio;

import D0.c;
import androidx.appcompat.widget.d1;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.realsil.sdk.bbpro.params.Mmi;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0011\u001a'\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0001H\u0080\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0080\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0013\u001a\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u0016\u001a\u00020\u0011*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a;\u0010\u0019\u001a\u00020\u0011*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0017\u001a;\u0010\u001a\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a;\u0010\u001c\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001b\u001a;\u0010\u001d\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0010H\u0080\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\"\u0014\u0010 \u001a\u00020\u00188\u0000X\u0080T¢\u0006\u0006\n\u0004\b \u0010!\"\u0014\u0010\"\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b\"\u0010#\"\u0014\u0010$\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b$\u0010#\"\u0014\u0010%\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b%\u0010#\"\u0014\u0010&\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b&\u0010#\"\u0014\u0010'\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b'\u0010#\"\u0014\u0010(\u001a\u00020\u00018\u0000X\u0080T¢\u0006\u0006\n\u0004\b(\u0010#\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"", "", "beginIndex", "endIndex", "", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "(Ljava/lang/String;II)J", "utf8Size", "codePoint", "", "isIsoControl", "(I)Z", "", "byte", "isUtf8Continuation", "(B)Z", "Lkotlin/Function1;", "Lkotlin/m;", "yield", "processUtf8Bytes", "(Ljava/lang/String;IILkotlin/jvm/functions/Function1;)V", "", "processUtf8CodePoints", "([BIILkotlin/jvm/functions/Function1;)V", "", "processUtf16Chars", "process2Utf8Bytes", "([BIILkotlin/jvm/functions/Function1;)I", "process3Utf8Bytes", "process4Utf8Bytes", "REPLACEMENT_BYTE", "B", "REPLACEMENT_CHARACTER", "C", "REPLACEMENT_CODE_POINT", "I", "HIGH_SURROGATE_HEADER", "LOG_SURROGATE_HEADER", "MASK_2BYTES", "MASK_3BYTES", "MASK_4BYTES", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i3) {
        if (i3 < 0 || i3 >= 32) {
            return 127 <= i3 && i3 < 160;
        }
        return true;
    }

    public static final boolean isUtf8Continuation(byte b10) {
        return (b10 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128;
    }

    public static final int process2Utf8Bytes(byte[] bArr, int i3, int i10, Function1 yield) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        h.g(bArr, "<this>");
        h.g(yield, "yield");
        int i11 = i3 + 1;
        if (i10 <= i11) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b10 = bArr[i3];
        byte b11 = bArr[i11];
        if ((b11 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        int i12 = (b11 ^ 3968) ^ (b10 << 6);
        if (i12 < 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        yield.invoke(Integer.valueOf(i12));
        return 2;
    }

    public static final int process3Utf8Bytes(byte[] bArr, int i3, int i10, Function1 yield) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        h.g(bArr, "<this>");
        h.g(yield, "yield");
        int i11 = i3 + 2;
        if (i10 <= i11) {
            yield.invoke(numValueOf);
            int i12 = i3 + 1;
            return (i10 <= i12 || (bArr[i12] & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) ? 1 : 2;
        }
        byte b10 = bArr[i3];
        byte b11 = bArr[i3 + 1];
        if ((b11 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b12 = bArr[i11];
        if ((b12 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        int i13 = ((b12 ^ (-123008)) ^ (b11 << 6)) ^ (b10 << 12);
        if (i13 < 2048) {
            yield.invoke(numValueOf);
            return 3;
        }
        if (55296 > i13 || i13 >= 57344) {
            yield.invoke(Integer.valueOf(i13));
            return 3;
        }
        yield.invoke(numValueOf);
        return 3;
    }

    public static final int process4Utf8Bytes(byte[] bArr, int i3, int i10, Function1 yield) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        h.g(bArr, "<this>");
        h.g(yield, "yield");
        int i11 = i3 + 3;
        if (i10 <= i11) {
            yield.invoke(numValueOf);
            int i12 = i3 + 1;
            if (i10 <= i12 || (bArr[i12] & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
                return 1;
            }
            int i13 = i3 + 2;
            return (i10 <= i13 || (bArr[i13] & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) ? 2 : 3;
        }
        byte b10 = bArr[i3];
        byte b11 = bArr[i3 + 1];
        if ((b11 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
            yield.invoke(numValueOf);
            return 1;
        }
        byte b12 = bArr[i3 + 2];
        if ((b12 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
            yield.invoke(numValueOf);
            return 2;
        }
        byte b13 = bArr[i11];
        if ((b13 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
            yield.invoke(numValueOf);
            return 3;
        }
        int i14 = (((b13 ^ 3678080) ^ (b12 << 6)) ^ (b11 << 12)) ^ (b10 << 18);
        if (i14 > 1114111) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (55296 <= i14 && i14 < 57344) {
            yield.invoke(numValueOf);
            return 4;
        }
        if (i14 < 65536) {
            yield.invoke(numValueOf);
            return 4;
        }
        yield.invoke(Integer.valueOf(i14));
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    public static final void processUtf16Chars(byte[] bArr, int i3, int i10, Function1 yield) {
        Character chValueOf = Character.valueOf(REPLACEMENT_CHARACTER);
        h.g(bArr, "<this>");
        h.g(yield, "yield");
        while (i3 < i10) {
            byte b10 = bArr[i3];
            if (b10 >= 0) {
                yield.invoke(Character.valueOf((char) b10));
                i3++;
                while (i3 < i10) {
                    byte b11 = bArr[i3];
                    if (b11 < 0) {
                        break;
                    }
                    i3++;
                    yield.invoke(Character.valueOf((char) b11));
                }
            } else {
                int i11 = 2;
                if ((b10 >> 5) == -2) {
                    int i12 = i3 + 1;
                    if (i10 > i12) {
                        byte b12 = bArr[i12];
                        if ((b12 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                            int i13 = (b10 << 6) ^ (b12 ^ 3968);
                            yield.invoke(Character.valueOf(i13 < 128 ? (char) REPLACEMENT_CODE_POINT : (char) i13));
                        }
                        i3 += i11;
                    }
                    yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                    i11 = 1;
                    i3 += i11;
                } else if ((b10 >> 4) == -2) {
                    int i14 = i3 + 2;
                    if (i10 <= i14) {
                        yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                        int i15 = i3 + 1;
                        if (i10 <= i15 || (bArr[i15] & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
                            i11 = 1;
                        }
                    } else {
                        byte b13 = bArr[i3 + 1];
                        if ((b13 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                            byte b14 = bArr[i14];
                            if ((b14 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                                int i16 = (b10 << 12) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                                yield.invoke(Character.valueOf((i16 >= 2048 && (55296 > i16 || i16 >= 57344)) ? (char) i16 : (char) REPLACEMENT_CODE_POINT));
                                i11 = 3;
                            } else {
                                yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            }
                        } else {
                            yield.invoke(Character.valueOf((char) REPLACEMENT_CODE_POINT));
                            i11 = 1;
                        }
                    }
                    i3 += i11;
                } else if ((b10 >> 3) == -2) {
                    int i17 = i3 + 3;
                    if (i10 <= i17) {
                        yield.invoke(chValueOf);
                        int i18 = i3 + 1;
                        if (i10 <= i18 || (bArr[i18] & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
                            i11 = 1;
                        } else {
                            int i19 = i3 + 2;
                            if (i10 > i19 && (bArr[i19] & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                                i11 = 3;
                            }
                        }
                    } else {
                        byte b15 = bArr[i3 + 1];
                        if ((b15 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                            byte b16 = bArr[i3 + 2];
                            if ((b16 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                                byte b17 = bArr[i17];
                                if ((b17 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                                    int i20 = (b10 << 18) ^ (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << 12));
                                    if (i20 <= 1114111 && ((55296 > i20 || i20 >= 57344) && i20 >= 65536 && i20 != 65533)) {
                                        yield.invoke(Character.valueOf((char) ((i20 >>> 10) + HIGH_SURROGATE_HEADER)));
                                        yield.invoke(Character.valueOf((char) ((i20 & 1023) + LOG_SURROGATE_HEADER)));
                                    } else {
                                        yield.invoke(chValueOf);
                                    }
                                    i11 = 4;
                                } else {
                                    yield.invoke(chValueOf);
                                    i11 = 3;
                                }
                            } else {
                                yield.invoke(chValueOf);
                            }
                        } else {
                            yield.invoke(chValueOf);
                            i11 = 1;
                        }
                    }
                    i3 += i11;
                } else {
                    yield.invoke(chValueOf);
                    i3++;
                }
            }
        }
    }

    public static final void processUtf8Bytes(String str, int i3, int i10, Function1 yield) {
        int i11;
        char cCharAt;
        h.g(str, "<this>");
        h.g(yield, "yield");
        while (i3 < i10) {
            char cCharAt2 = str.charAt(i3);
            if (h.i(cCharAt2, 128) < 0) {
                yield.invoke(Byte.valueOf((byte) cCharAt2));
                i3++;
                while (i3 < i10 && h.i(str.charAt(i3), 128) < 0) {
                    yield.invoke(Byte.valueOf((byte) str.charAt(i3)));
                    i3++;
                }
            } else {
                if (h.i(cCharAt2, 2048) < 0) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | 192)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 > cCharAt2 || cCharAt2 >= 57344) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    yield.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (h.i(cCharAt2, 56319) > 0 || i10 <= (i11 = i3 + 1) || 56320 > (cCharAt = str.charAt(i11)) || cCharAt >= 57344) {
                    yield.invoke(Byte.valueOf(REPLACEMENT_BYTE));
                } else {
                    int iCharAt = (str.charAt(i11) + (cCharAt2 << '\n')) - 56613888;
                    yield.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | 240)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                    i3 += 2;
                }
                i3++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    public static final void processUtf8CodePoints(byte[] bArr, int i3, int i10, Function1 yield) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        h.g(bArr, "<this>");
        h.g(yield, "yield");
        while (i3 < i10) {
            byte b10 = bArr[i3];
            if (b10 >= 0) {
                yield.invoke(Integer.valueOf(b10));
                i3++;
                while (i3 < i10) {
                    byte b11 = bArr[i3];
                    if (b11 < 0) {
                        break;
                    }
                    i3++;
                    yield.invoke(Integer.valueOf(b11));
                }
            } else {
                int i11 = 2;
                if ((b10 >> 5) == -2) {
                    int i12 = i3 + 1;
                    if (i10 > i12) {
                        byte b12 = bArr[i12];
                        if ((b12 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                            int i13 = (b10 << 6) ^ (b12 ^ 3968);
                            if (i13 < 128) {
                                yield.invoke(numValueOf);
                            } else {
                                yield.invoke(Integer.valueOf(i13));
                            }
                        }
                        i3 += i11;
                    }
                    yield.invoke(numValueOf);
                    i11 = 1;
                    i3 += i11;
                } else if ((b10 >> 4) == -2) {
                    int i14 = i3 + 2;
                    if (i10 <= i14) {
                        yield.invoke(numValueOf);
                        int i15 = i3 + 1;
                        if (i10 <= i15 || (bArr[i15] & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
                            i11 = 1;
                        }
                    } else {
                        byte b13 = bArr[i3 + 1];
                        if ((b13 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                            byte b14 = bArr[i14];
                            if ((b14 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                                int i16 = (b10 << 12) ^ ((b14 ^ (-123008)) ^ (b13 << 6));
                                if (i16 >= 2048 && (55296 > i16 || i16 >= 57344)) {
                                    yield.invoke(Integer.valueOf(i16));
                                } else {
                                    yield.invoke(numValueOf);
                                }
                                i11 = 3;
                            } else {
                                yield.invoke(numValueOf);
                            }
                        } else {
                            yield.invoke(numValueOf);
                            i11 = 1;
                        }
                    }
                    i3 += i11;
                } else if ((b10 >> 3) == -2) {
                    int i17 = i3 + 3;
                    if (i10 <= i17) {
                        yield.invoke(numValueOf);
                        int i18 = i3 + 1;
                        if (i10 <= i18 || (bArr[i18] & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) != 128) {
                            i11 = 1;
                        } else {
                            int i19 = i3 + 2;
                            if (i10 > i19 && (bArr[i19] & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                                i11 = 3;
                            }
                        }
                    } else {
                        byte b15 = bArr[i3 + 1];
                        if ((b15 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                            byte b16 = bArr[i3 + 2];
                            if ((b16 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                                byte b17 = bArr[i17];
                                if ((b17 & Mmi.AU_MMI_SD_PLAYBACK_SWITCH) == 128) {
                                    int i20 = (b10 << 18) ^ (((b17 ^ 3678080) ^ (b16 << 6)) ^ (b15 << 12));
                                    if (i20 <= 1114111 && ((55296 > i20 || i20 >= 57344) && i20 >= 65536)) {
                                        yield.invoke(Integer.valueOf(i20));
                                    } else {
                                        yield.invoke(numValueOf);
                                    }
                                    i11 = 4;
                                } else {
                                    yield.invoke(numValueOf);
                                    i11 = 3;
                                }
                            } else {
                                yield.invoke(numValueOf);
                            }
                        } else {
                            yield.invoke(numValueOf);
                            i11 = 1;
                        }
                    }
                    i3 += i11;
                } else {
                    yield.invoke(numValueOf);
                    i3++;
                }
            }
        }
    }

    public static final long size(String str) {
        h.g(str, "<this>");
        return size$default(str, 0, 0, 3, null);
    }

    public static /* synthetic */ long size$default(String str, int i3, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i3 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = str.length();
        }
        return size(str, i3, i10);
    }

    public static final long size(String str, int i3) {
        h.g(str, "<this>");
        return size$default(str, i3, 0, 2, null);
    }

    public static final long size(String str, int i3, int i10) {
        int i11;
        h.g(str, "<this>");
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "beginIndex < 0: ").toString());
        }
        if (i10 >= i3) {
            if (i10 > str.length()) {
                StringBuilder sbP = c.p(i10, "endIndex > string.length: ", " > ");
                sbP.append(str.length());
                throw new IllegalArgumentException(sbP.toString().toString());
            }
            long j = 0;
            while (i3 < i10) {
                char cCharAt = str.charAt(i3);
                if (cCharAt < 128) {
                    j++;
                } else {
                    if (cCharAt < 2048) {
                        i11 = 2;
                    } else if (cCharAt < 55296 || cCharAt > 57343) {
                        i11 = 3;
                    } else {
                        int i12 = i3 + 1;
                        char cCharAt2 = i12 < i10 ? str.charAt(i12) : (char) 0;
                        if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                            j++;
                            i3 = i12;
                        } else {
                            j += (long) 4;
                            i3 += 2;
                        }
                    }
                    j += (long) i11;
                }
                i3++;
            }
            return j;
        }
        throw new IllegalArgumentException(d1.k(i10, i3, "endIndex < beginIndex: ", " < ").toString());
    }
}
