package Y3;

import C4.w;
import android.util.Log;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f6115a = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", HttpHeaders.Names.TRAILER, "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f6116b = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static p111i4.e a(int i3, w wVar) {
        int iF = wVar.f();
        if (wVar.f() == 1684108385) {
            wVar.B(8);
            String strN = wVar.n(iF - 16);
            return new p111i4.e("und", strN, strN);
        }
        String strValueOf = String.valueOf(O3.a.a(i3));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse comment attribute: ".concat(strValueOf) : new String("Failed to parse comment attribute: "));
        return null;
    }

    public static p111i4.a b(w wVar) {
        String str;
        int iF = wVar.f();
        if (wVar.f() != 1684108385) {
            Log.w("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iF2 = wVar.f() & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND;
        if (iF2 == 13) {
            str = "image/jpeg";
        } else {
            str = iF2 == 14 ? "image/png" : null;
        }
        if (str == null) {
            androidx.media3.common.d.t(41, iF2, "Unrecognized cover art flags: ", "MetadataUtil");
            return null;
        }
        wVar.B(4);
        int i3 = iF - 16;
        byte[] bArr = new byte[i3];
        wVar.e(0, i3, bArr);
        return new p111i4.a(str, null, 3, bArr);
    }

    public static p111i4.m c(int i3, w wVar, String str) {
        int iF = wVar.f();
        if (wVar.f() == 1684108385 && iF >= 22) {
            wVar.B(10);
            int iV = wVar.v();
            if (iV > 0) {
                StringBuilder sb2 = new StringBuilder(11);
                sb2.append(iV);
                String string = sb2.toString();
                int iV2 = wVar.v();
                if (iV2 > 0) {
                    String strValueOf = String.valueOf(string);
                    StringBuilder sb3 = new StringBuilder(strValueOf.length() + 12);
                    sb3.append(strValueOf);
                    sb3.append("/");
                    sb3.append(iV2);
                    string = sb3.toString();
                }
                return new p111i4.m(str, null, string);
            }
        }
        String strValueOf2 = String.valueOf(O3.a.a(i3));
        Log.w("MetadataUtil", strValueOf2.length() != 0 ? "Failed to parse index/count attribute: ".concat(strValueOf2) : new String("Failed to parse index/count attribute: "));
        return null;
    }

    public static n d(byte[] bArr) {
        w wVar = new w(bArr, 0, (byte) 0);
        if (wVar.f647d >= 32) {
            wVar.A(0);
            if (wVar.f() == wVar.b() + 4 && wVar.f() == 1886614376) {
                int iJ = O3.a.j(wVar.f());
                if (iJ > 1) {
                    androidx.media3.common.d.t(37, iJ, "Unsupported pssh version: ", "PsshAtomUtil");
                    return null;
                }
                UUID uuid = new UUID(wVar.l(), wVar.l());
                if (iJ == 1) {
                    wVar.B(wVar.t() * 16);
                }
                int iT = wVar.t();
                if (iT == wVar.b()) {
                    byte[] bArr2 = new byte[iT];
                    wVar.e(0, iT, bArr2);
                    return new n(uuid, iJ, bArr2);
                }
            }
        }
        return null;
    }

    public static p111i4.m e(int i3, w wVar, String str) {
        int iF = wVar.f();
        if (wVar.f() == 1684108385) {
            wVar.B(8);
            return new p111i4.m(str, null, wVar.n(iF - 16));
        }
        String strValueOf = String.valueOf(O3.a.a(i3));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse text attribute: ".concat(strValueOf) : new String("Failed to parse text attribute: "));
        return null;
    }

    public static p111i4.i f(int i3, String str, w wVar, boolean z10, boolean z11) {
        int iG = g(wVar);
        if (z11) {
            iG = Math.min(1, iG);
        }
        if (iG >= 0) {
            return z10 ? new p111i4.m(str, null, Integer.toString(iG)) : new p111i4.e("und", str, Integer.toString(iG));
        }
        String strValueOf = String.valueOf(O3.a.a(i3));
        Log.w("MetadataUtil", strValueOf.length() != 0 ? "Failed to parse uint8 attribute: ".concat(strValueOf) : new String("Failed to parse uint8 attribute: "));
        return null;
    }

    public static int g(w wVar) {
        wVar.B(4);
        if (wVar.f() == 1684108385) {
            wVar.B(8);
            return wVar.q();
        }
        Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }

    public static boolean h(R3.k kVar, boolean z10, boolean z11) {
        boolean z12;
        int i3;
        long length = kVar.getLength();
        long j = -1;
        int i10 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j2 = 4096;
        if (i10 != 0 && length <= 4096) {
            j2 = length;
        }
        int i11 = (int) j2;
        w wVar = new w(64);
        int i12 = 0;
        int i13 = 0;
        boolean z13 = false;
        while (true) {
            if (i13 < i11) {
                wVar.x(8);
                if (kVar.d(wVar.f646b, i12, 8, true)) {
                    long jR = wVar.r();
                    int iF = wVar.f();
                    if (jR == 1) {
                        kVar.a(8, 8, wVar.f646b);
                        wVar.z(16);
                        i3 = 16;
                        jR = wVar.l();
                    } else {
                        if (jR == 0) {
                            long length2 = kVar.getLength();
                            if (length2 != j) {
                                jR = (length2 - kVar.i()) + ((long) 8);
                            }
                        }
                        i3 = 8;
                    }
                    long j3 = i3;
                    if (jR < j3) {
                        return false;
                    }
                    int i14 = i13 + i3;
                    if (iF == 1836019574) {
                        i11 += (int) jR;
                        if (i10 != 0 && i11 > length) {
                            i11 = (int) length;
                        }
                        i13 = i14;
                    } else {
                        if (iF == 1836019558 || iF == 1836475768) {
                            z12 = true;
                            return z13 && z10 == z12;
                        }
                        int i15 = i10;
                        if ((((long) i14) + jR) - j3 < i11) {
                            int i16 = (int) (jR - j3);
                            i13 = i14 + i16;
                            if (iF == 1718909296) {
                                if (i16 < 8) {
                                    return false;
                                }
                                wVar.x(i16);
                                kVar.a(0, i16, wVar.f646b);
                                int i17 = i16 / 4;
                                for (int i18 = 0; i18 < i17; i18++) {
                                    if (i18 != 1) {
                                        int iF2 = wVar.f();
                                        if ((iF2 >>> 8) != 3368816 && (iF2 != 1751476579 || !z11)) {
                                            int i19 = 0;
                                            while (true) {
                                                if (i19 >= 29) {
                                                    continue;
                                                } else if (f6116b[i19] != iF2) {
                                                    i19++;
                                                }
                                            }
                                        }
                                        z13 = true;
                                        break;
                                    }
                                    wVar.B(4);
                                }
                                if (!z13) {
                                    return false;
                                }
                            } else if (i16 != 0) {
                                kVar.j(i16);
                            }
                            i10 = i15;
                        }
                    }
                    j = -1;
                    i12 = 0;
                }
            }
            z12 = false;
            if (z13) {
                return false;
            }
        }
    }
}
