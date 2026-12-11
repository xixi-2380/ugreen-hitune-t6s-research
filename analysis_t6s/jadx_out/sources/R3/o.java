package R3;

import C4.G;
import android.util.Log;
import com.google.android.exoplayer2.C1154x;
import com.google.android.exoplayer2.C1155y;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4473b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4475e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4476f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4477g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4478h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4479i;
    public final long j;
    public final A3.a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p044d4.c f4480l;

    public o(byte[] bArr, int i3) {
        C4.v vVar = new C4.v(bArr, bArr.length);
        vVar.n(i3 * 8);
        this.f4472a = vVar.h(16);
        this.f4473b = vVar.h(16);
        this.c = vVar.h(24);
        this.f4474d = vVar.h(24);
        int iH = vVar.h(20);
        this.f4475e = iH;
        this.f4476f = e(iH);
        this.f4477g = vVar.h(3) + 1;
        int iH2 = vVar.h(5) + 1;
        this.f4478h = iH2;
        this.f4479i = b(iH2);
        int iH3 = vVar.h(4);
        int iH4 = vVar.h(32);
        int i10 = G.f575a;
        this.j = ((((long) iH3) & 4294967295L) << 32) | (((long) iH4) & 4294967295L);
        this.k = null;
        this.f4480l = null;
    }

    public static p044d4.c a(List list, List list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < list.size(); i3++) {
            String str = (String) list.get(i3);
            int i10 = G.f575a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                Log.w("FlacStreamMetadata", str.length() != 0 ? "Failed to parse Vorbis comment: ".concat(str) : new String("Failed to parse Vorbis comment: "));
            } else {
                arrayList.add(new p084g4.b(strArrSplit[0], strArrSplit[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new p044d4.c(arrayList);
    }

    public static int b(int i3) {
        if (i3 == 8) {
            return 1;
        }
        if (i3 == 12) {
            return 2;
        }
        if (i3 == 16) {
            return 4;
        }
        if (i3 != 20) {
            return i3 != 24 ? -1 : 6;
        }
        return 5;
    }

    public static int e(int i3) {
        switch (i3) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case ErrorCode.ERROR_TTS_INVALID_PARA /* 24000 */:
                return 7;
            case 32000:
                return 8;
            case com.realsil.sdk.bbpro.equalizer.e.FS_441K /* 44100 */:
                return 9;
            case com.realsil.sdk.bbpro.equalizer.e.FS_48K /* 48000 */:
                return 10;
            case 88200:
                return 1;
            case com.realsil.sdk.bbpro.equalizer.e.FS_96K /* 96000 */:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long c() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.f4475e);
    }

    public final C1155y d(byte[] bArr, p044d4.c cVar) {
        bArr[4] = -128;
        int i3 = this.f4474d;
        if (i3 <= 0) {
            i3 = -1;
        }
        p044d4.c cVar2 = this.f4480l;
        if (cVar2 != null) {
            cVar = cVar == null ? cVar2 : cVar2.a(cVar.f30001a);
        }
        C1154x c1154x = new C1154x();
        c1154x.k = "audio/flac";
        c1154x.f20942l = i3;
        c1154x.x = this.f4477g;
        c1154x.f20953y = this.f4475e;
        c1154x.f20943m = Collections.singletonList(bArr);
        c1154x.f20941i = cVar;
        return new C1155y(c1154x);
    }

    public o(int i3, int i10, int i11, int i12, int i13, int i14, int i15, long j, A3.a aVar, p044d4.c cVar) {
        this.f4472a = i3;
        this.f4473b = i10;
        this.c = i11;
        this.f4474d = i12;
        this.f4475e = i13;
        this.f4476f = e(i13);
        this.f4477g = i14;
        this.f4478h = i15;
        this.f4479i = b(i15);
        this.j = j;
        this.k = aVar;
        this.f4480l = cVar;
    }
}
