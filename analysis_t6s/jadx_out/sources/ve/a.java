package ve;

import C4.w;
import Cd.g;
import Cd.i;
import Cd.k;
import Id.AbstractC0230b;
import Pd.c;
import Zd.j;
import Zd.m;
import android.bluetooth.BluetoothClass;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.appcompat.widget.d1;
import com.aliyun.alink.dm.api.DMErrorCode;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.android.exoplayer2.ParserException;
import com.realsil.sdk.dfu.DfuException;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.core.model.personalization.PersonalizationLevelsItem;
import io.mimi.sdk.profile.results.mt.PersonalizationResultsWithLevelsBottomDialogFragment;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.math.BigInteger;
import java.security.spec.ECParameterSpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.jvm.internal.h;
import kotlin.reflect.InterfaceC1944d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC1962c;
import kotlin.reflect.jvm.internal.impl.load.java.e;
import kotlin.reflect.jvm.internal.impl.storage.l;
import kotlin.reflect.y;
import org.bouncycastle.jcajce.provider.asymmetric.util.d;
import org.bouncycastle.pqc.crypto.xmss.BDS;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;
import org.bouncycastle.pqc.crypto.xmss.n;
import org.bouncycastle.pqc.crypto.xmss.p;
import org.bouncycastle.pqc.crypto.xmss.q;
import org.joda.time.DateTimeZone;
import org.joda.time.PeriodType;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.C2163b;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.C1922q;
import p130jd.P;
import p130jd.r;
import p167n.B;
import ze.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f38001b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38002a;

    public /* synthetic */ a(int i3) {
        this.f38002a = i3;
    }

    public static final InterfaceC1944d A(Annotation annotation) {
        h.g(annotation, "<this>");
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        h.f(clsAnnotationType, "annotationType(...)");
        return F(clsAnnotationType);
    }

    public static g B(ECParameterSpec eCParameterSpec, boolean z10) {
        if (!(eCParameterSpec instanceof c)) {
            if (eCParameterSpec == null) {
                return new g();
            }
            Qd.h hVarA = d.a(eCParameterSpec.getCurve());
            return new g(new i(hVarA, new k(d.c(hVarA, eCParameterSpec.getGenerator()), z10), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()));
        }
        String str = ((c) eCParameterSpec).f4114a;
        C1922q c1922qS = G2.a.s(str);
        if (c1922qS == null) {
            c1922qS = new C1922q(str);
        }
        return new g(c1922qS);
    }

    public static final Class C(InterfaceC1944d interfaceC1944d) {
        h.g(interfaceC1944d, "<this>");
        Class clsA = ((kotlin.jvm.internal.c) interfaceC1944d).a();
        h.e(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsA;
    }

    public static final Class D(InterfaceC1944d interfaceC1944d) {
        h.g(interfaceC1944d, "<this>");
        Class clsA = ((kotlin.jvm.internal.c) interfaceC1944d).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals(TmpConstant.TYPE_VALUE_DOUBLE) ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class E(InterfaceC1944d interfaceC1944d) {
        h.g(interfaceC1944d, "<this>");
        Class clsA = ((kotlin.jvm.internal.c) interfaceC1944d).a();
        if (clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final InterfaceC1944d F(Class cls) {
        h.g(cls, "<this>");
        return kotlin.jvm.internal.k.f33897a.b(cls);
    }

    public static final Object G(l lVar, y p3) {
        h.g(lVar, "<this>");
        h.g(p3, "p");
        return lVar.invoke();
    }

    public static boolean H(InterfaceC1962c callableMemberDescriptor) {
        h.g(callableMemberDescriptor, "callableMemberDescriptor");
        if (!e.f34170d.contains(callableMemberDescriptor.getName())) {
            return false;
        }
        if (s.x0(kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c.c(callableMemberDescriptor), e.c) && callableMemberDescriptor.N().isEmpty()) {
            return true;
        }
        if (!p152lc.i.y(callableMemberDescriptor)) {
            return false;
        }
        Collection collectionH = callableMemberDescriptor.h();
        h.f(collectionH, "getOverriddenDescriptors(...)");
        Collection<InterfaceC1962c> collection = collectionH;
        if (collection.isEmpty()) {
            return false;
        }
        for (InterfaceC1962c interfaceC1962c : collection) {
            h.d(interfaceC1962c);
            if (H(interfaceC1962c)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean I(CharSequence charSequence) {
        int iCharCount = 0;
        while (iCharCount < charSequence.length()) {
            int iCodePointAt = Character.codePointAt(charSequence, iCharCount);
            if (19968 <= iCodePointAt && iCodePointAt < 40960) {
                return true;
            }
            if (13312 <= iCodePointAt && iCodePointAt < 19904) {
                return true;
            }
            if (131072 <= iCodePointAt && iCodePointAt < 173792) {
                return true;
            }
            if (173824 <= iCodePointAt && iCodePointAt < 177984) {
                return true;
            }
            if (177984 <= iCodePointAt && iCodePointAt < 178208) {
                return true;
            }
            if (178208 <= iCodePointAt && iCodePointAt < 183984) {
                return true;
            }
            if (63744 <= iCodePointAt && iCodePointAt < 64256) {
                return true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return false;
    }

    public static PersonalizationResultsWithLevelsBottomDialogFragment J(List personalizationLevels) {
        h.g(personalizationLevels, "personalizationLevels");
        PersonalizationResultsWithLevelsBottomDialogFragment personalizationResultsWithLevelsBottomDialogFragment = new PersonalizationResultsWithLevelsBottomDialogFragment();
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList(u.h0(personalizationLevels));
        Iterator it = personalizationLevels.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((PersonalizationLevelsItem) it.next()).getNonPersonalized()));
        }
        Pair pair = new Pair("extra_personalization_levels_non_personalized", s.c1(arrayList));
        ArrayList arrayList2 = new ArrayList(u.h0(personalizationLevels));
        Iterator it2 = personalizationLevels.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Float.valueOf(((PersonalizationLevelsItem) it2.next()).getPersonalized()));
        }
        Pair pair2 = new Pair("extra_personalization_levels_personalized", s.c1(arrayList2));
        ArrayList arrayList3 = new ArrayList(u.h0(personalizationLevels));
        Iterator it3 = personalizationLevels.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Float.valueOf(((PersonalizationLevelsItem) it3.next()).getOptimal()));
        }
        bundle.putBundle("extra_personalization_levels", com.bumptech.glide.c.d(pair, pair2, new Pair("extra_personalization_levels_optimal", s.c1(arrayList3))));
        personalizationResultsWithLevelsBottomDialogFragment.setArguments(bundle);
        return personalizationResultsWithLevelsBottomDialogFragment;
    }

    public static final float K(float f10, float f11, float f12) {
        return (f12 * f11) + ((1 - f12) * f10);
    }

    public static final int L(int i3, float f10, int i10) {
        return p078fc.b.W(((double) (i10 - i3)) * ((double) f10)) + i3;
    }

    public static final androidx.compose.ui.modifier.i M(Pair pair) {
        androidx.compose.ui.modifier.h hVar = (androidx.compose.ui.modifier.h) pair.getFirst();
        androidx.compose.ui.modifier.i iVar = new androidx.compose.ui.modifier.i(hVar);
        androidx.compose.ui.modifier.h hVar2 = (androidx.compose.ui.modifier.h) pair.getFirst();
        Object second = pair.getSecond();
        if (hVar2 != hVar) {
            throw new IllegalStateException("Check failed.");
        }
        iVar.f11542f.setValue(second);
        return iVar;
    }

    public static long P(w wVar, int i3, int i10) {
        wVar.A(i3);
        if (wVar.b() < 5) {
            return -9223372036854775807L;
        }
        int iF = wVar.f();
        if ((8388608 & iF) != 0 || ((2096896 & iF) >> 8) != i10 || (iF & 32) == 0 || wVar.q() < 7 || wVar.b() < 7 || (wVar.q() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        wVar.e(0, 6, bArr);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static final int Q(Integer num) {
        if (num == null) {
            return 503;
        }
        if (num.intValue() == -1) {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return 503;
    }

    public static int R(float f10) {
        return (int) (f10 + (f10 < CropImageView.DEFAULT_ASPECT_RATIO ? -0.5f : 0.5f));
    }

    public static Set S(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        h.f(setSingleton, "singleton(...)");
        return setSingleton;
    }

    public static int T(int i3, int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalArgumentException(d1.k(i10, i3, "[RNScreens] Invalid detentCount/index combination ", " / "));
                }
                if (i3 == -1) {
                    return 5;
                }
                if (i3 == 0) {
                    return 4;
                }
                if (i3 == 1) {
                    return 6;
                }
                if (i3 != 2) {
                    throw new IllegalArgumentException(d1.k(i10, i3, "[RNScreens] Invalid detentCount/index combination ", " / "));
                }
            } else {
                if (i3 == -1) {
                    return 5;
                }
                if (i3 == 0) {
                    return 4;
                }
                if (i3 != 1) {
                    throw new IllegalArgumentException(d1.k(i10, i3, "[RNScreens] Invalid detentCount/index combination ", " / "));
                }
            }
        } else {
            if (i3 == -1) {
                return 5;
            }
            if (i3 != 0) {
                throw new IllegalArgumentException(d1.k(i10, i3, "[RNScreens] Invalid detentCount/index combination ", " / "));
            }
        }
        return 3;
    }

    public static int U(int[] iArr) {
        int i3 = 0;
        for (int i10 : iArr) {
            i3 += i10;
        }
        return i3;
    }

    public static final long k(int i3, int i10) {
        long j = (((long) i10) & 4294967295L) | (((long) i3) << 32);
        int i11 = T.i.c;
        return j;
    }

    public static boolean l(Context context) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasCapability(12) || !networkCapabilities.hasCapability(16)) ? false : true;
    }

    public static int m(int i3, int i10, int i11) {
        int i12 = i10 & ((i3 >>> i11) ^ i3);
        return i3 ^ (i12 ^ (i12 << i11));
    }

    public static long n(int i3, long j, long j2) {
        long j3 = j2 & ((j >>> i3) ^ j);
        return (j3 ^ (j3 << i3)) ^ j;
    }

    public static Object o(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static void p(String str, boolean z10) throws ParserException {
        if (!z10) {
            throw ParserException.createForMalformedContainer(str, null);
        }
    }

    public static final void q(int i3, int i10) {
        if (i3 < 0 || i3 >= i10) {
            throw new IndexOutOfBoundsException(d1.k(i3, i10, "index: ", ", size: "));
        }
    }

    public static final void r(int i3, int i10) {
        if (i3 < 0 || i3 > i10) {
            throw new IndexOutOfBoundsException(d1.k(i3, i10, "index: ", ", size: "));
        }
    }

    public static final void s(int i3, int i10, int i11) {
        if (i3 < 0 || i10 > i11) {
            StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "fromIndex: ", ", toIndex: ", ", size: ");
            sbL.append(i11);
            throw new IndexOutOfBoundsException(sbL.toString());
        }
        if (i3 > i10) {
            throw new IllegalArgumentException(d1.k(i3, i10, "fromIndex: ", " > toIndex: "));
        }
    }

    public static long t(long j) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(-65L) + Long.numberOfLeadingZeros(64L) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * 64;
        }
        p289y3.a.l(iNumberOfLeadingZeros >= 64, "checkedMultiply", j, 64L);
        long j2 = j * 64;
        p289y3.a.l(j == 0 || j2 / j == 64, "checkedMultiply", j, 64L);
        return j2;
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v33, types: [byte[], java.io.Serializable] */
    public static AbstractC0230b u(ud.c cVar) throws IOException {
        int i3;
        Bd.a aVar = cVar.f37871b;
        C1922q c1922q = aVar.f490a;
        C1922q c1922q2 = p153ld.a.f35770d;
        String str = c1922q.f33691a;
        String str2 = c1922q2.f33691a;
        if (str.length() > str2.length() && str.charAt(str2.length()) == '.' && str.startsWith(str2)) {
            r rVarS = r.s(cVar.i());
            int iIntValue = ((Integer) p106he.c.f30852i.get(aVar.f490a)).intValue();
            byte[] bArr = rVarS.f33694a;
            p053de.a aVar2 = new p053de.a(true);
            int length = bArr.length;
            if (iIntValue == 5) {
                i3 = 5224;
            } else {
                if (iIntValue != 6) {
                    throw new IllegalArgumentException(B.b(iIntValue, "unknown security category: "));
                }
                i3 = 12392;
            }
            if (length != i3) {
                throw new IllegalArgumentException("invalid key size for security category");
            }
            aVar2.f30140b = iIntValue;
            aVar2.c = org.bouncycastle.util.d.b(bArr);
            return aVar2;
        }
        if (c1922q.o(p153ld.a.f35768a)) {
            return new p091ge.a(p106he.c.f(Zd.h.h(aVar.f491b)), r.s(cVar.i()).f33694a);
        }
        if (c1922q.o(p153ld.a.f35773g)) {
            byte[] bArr2 = r.s(cVar.i()).f33694a;
            int length2 = bArr2.length / 2;
            short[] sArr = new short[length2];
            for (int i10 = 0; i10 != length2; i10++) {
                int i11 = i10 * 2;
                sArr[i10] = (short) (((bArr2[i11 + 1] & 255) << 8) | (bArr2[i11] & 255));
            }
            return new p038ce.a(sArr);
        }
        if (c1922q.o(ud.b.f37865F1)) {
            byte[] bArr3 = r.s(cVar.i()).f33694a;
            P p3 = cVar.f37873e;
            if (org.bouncycastle.util.d.a(0, bArr3) != 1) {
                if (p3 == null) {
                    return org.bouncycastle.pqc.crypto.lms.b.a(org.bouncycastle.util.d.g(4, bArr3.length, bArr3));
                }
                byte[] bArrV = p3.v();
                org.bouncycastle.pqc.crypto.lms.b bVarA = org.bouncycastle.pqc.crypto.lms.b.a(org.bouncycastle.util.d.g(4, bArr3.length, bArr3));
                org.bouncycastle.pqc.crypto.lms.c.a(bArrV);
                bVarA.getClass();
                return bVarA;
            }
            if (p3 == null) {
                return org.bouncycastle.pqc.crypto.lms.h.e(org.bouncycastle.util.d.g(4, bArr3.length, bArr3));
            }
            byte[] bArrV2 = p3.v();
            byte[] bArrG = org.bouncycastle.util.d.g(4, bArr3.length, bArr3);
            byte[] bArrG2 = org.bouncycastle.util.d.g(4, bArrV2.length, bArrV2);
            org.bouncycastle.pqc.crypto.lms.h hVarE = org.bouncycastle.pqc.crypto.lms.h.e(bArrG);
            hVarE.k = org.bouncycastle.pqc.crypto.lms.i.a(bArrG2);
            return hVarE;
        }
        if (c1922q.o(p153ld.a.f35769b)) {
            Zd.i iVarH = Zd.i.h(aVar.f491b);
            C1922q c1922q3 = iVarH.c.f490a;
            AbstractC1924t abstractC1924tI = cVar.i();
            m mVar = abstractC1924tI != null ? new m(AbstractC1927w.u(abstractC1924tI)) : null;
            try {
                I8.b bVar = new I8.b(new p(iVarH.f6875b, p106he.c.b(c1922q3)));
                int i12 = mVar.f6889b;
                byte[] bArr4 = mVar.f6894h;
                bVar.f2724a = i12;
                bVar.f2726d = com.bumptech.glide.d.n(org.bouncycastle.util.d.b(mVar.c));
                bVar.f2727e = com.bumptech.glide.d.n(org.bouncycastle.util.d.b(mVar.f6890d));
                bVar.f2728f = com.bumptech.glide.d.n(org.bouncycastle.util.d.b(mVar.f6891e));
                bVar.f2729g = com.bumptech.glide.d.n(org.bouncycastle.util.d.b(mVar.f6892f));
                if (mVar.f6888a != 0) {
                    bVar.f2725b = mVar.f6893g;
                }
                if (org.bouncycastle.util.d.b(bArr4) != null) {
                    bVar.f2730h = ((BDS) com.bumptech.glide.d.w(org.bouncycastle.util.d.b(bArr4), BDS.class)).withWOTSDigest(c1922q3);
                }
                return new q(bVar);
            } catch (ClassNotFoundException e10) {
                throw new IOException("ClassNotFoundException processing BDS state: " + e10.getMessage());
            }
        }
        if (!c1922q.o(Zd.e.f6857g)) {
            if (!c1922q.o(Zd.e.c)) {
                throw new RuntimeException("algorithm identifier in private key not recognised");
            }
            Zd.a aVarH = Zd.a.h(cVar.i());
            int i13 = aVarH.f6836a;
            byte[] bArr5 = aVarH.c;
            return new p025be.b(i13, aVarH.f6837b, new re.b(bArr5), new re.e(new re.b(bArr5), aVarH.f6838d), new re.d(aVarH.f6839e), p106he.c.c(aVarH.f6840f.f490a));
        }
        j jVarH = j.h(aVar.f491b);
        C1922q c1922q4 = jVarH.f6878d.f490a;
        try {
            AbstractC1924t abstractC1924tI2 = cVar.i();
            Zd.k kVar = abstractC1924tI2 != null ? new Zd.k(AbstractC1927w.u(abstractC1924tI2)) : null;
            org.bouncycastle.pqc.crypto.xmss.m mVar2 = new org.bouncycastle.pqc.crypto.xmss.m(new org.bouncycastle.pqc.crypto.xmss.l(jVarH.f6877b, jVarH.c, p106he.c.b(c1922q4)));
            long j = kVar.f6880b;
            byte[] bArr6 = kVar.f6885h;
            mVar2.f36652b = j;
            mVar2.f36653d = com.bumptech.glide.d.n(org.bouncycastle.util.d.b(kVar.f6881d));
            mVar2.f36654e = com.bumptech.glide.d.n(org.bouncycastle.util.d.b(kVar.f6882e));
            mVar2.f36655f = com.bumptech.glide.d.n(org.bouncycastle.util.d.b(kVar.f6883f));
            mVar2.f36656g = com.bumptech.glide.d.n(org.bouncycastle.util.d.b(kVar.f6884g));
            if (kVar.f6879a != 0) {
                mVar2.c = kVar.c;
            }
            if (org.bouncycastle.util.d.b(bArr6) != null) {
                mVar2.a(((BDSStateMap) com.bumptech.glide.d.w(org.bouncycastle.util.d.b(bArr6), BDSStateMap.class)).withWOTSDigest(c1922q4));
            }
            return new n(mVar2);
        } catch (ClassNotFoundException e11) {
            throw new IOException("ClassNotFoundException processing BDS state: " + e11.getMessage());
        }
    }

    public static float v(float f10, float f11, float f12, float f13) {
        double d10 = f10 - f12;
        double d11 = f11 - f13;
        return (float) Math.sqrt((d11 * d11) + (d10 * d10));
    }

    public static float w(int i3, int i10, int i11, int i12) {
        double d10 = i3 - i11;
        double d11 = i10 - i12;
        return (float) Math.sqrt((d11 * d11) + (d10 * d10));
    }

    public static boolean x(BluetoothClass bluetoothClass, int i3) {
        if (i3 == 1) {
            int deviceClass = bluetoothClass.getDeviceClass();
            if (deviceClass != 1044 && deviceClass != 1048 && deviceClass != 1056 && deviceClass != 1064) {
                return false;
            }
        } else if (i3 == 6) {
            int deviceClass2 = bluetoothClass.getDeviceClass();
            if (deviceClass2 != 1060 && deviceClass2 != 1064 && deviceClass2 != 1068) {
                return false;
            }
        } else if (i3 == 0) {
            int deviceClass3 = bluetoothClass.getDeviceClass();
            if (deviceClass3 != 1028 && deviceClass3 != 1032 && deviceClass3 != 1056) {
                return false;
            }
        } else if (i3 == 2) {
            switch (bluetoothClass.getDeviceClass()) {
                case 256:
                case 260:
                case 264:
                case DfuException.ERROR_SEND_COMMAND_REACH_MAX_RETRY_TIMES /* 268 */:
                case DfuException.ERROR_READ_PATCH_INFO_ERROR /* 272 */:
                case DfuException.ERROR_REQUEST_MTU_NO_CALLBACK /* 276 */:
                case DfuException.ERROR_ENTER_OTA_MODE_FAILED /* 280 */:
                case 512:
                case 516:
                case 520:
                case 524:
                case DMErrorCode.ERROR_API_CLIENT_SEND_FAIL /* 528 */:
                case 532:
                    break;
                default:
                    return false;
            }
        } else if (i3 == 3) {
            if ((bluetoothClass.getDeviceClass() & 1280) != 1280) {
                return false;
            }
        } else if ((i3 != 4 && i3 != 5) || (bluetoothClass.getDeviceClass() & 768) != 768) {
            return false;
        }
        return true;
    }

    public static final int y(int i3, Object obj) {
        return (i3 * 31) + (obj != null ? obj.hashCode() : 0);
    }

    public static G7.w z(MotionEvent motionEvent) {
        double dAtan;
        double dAtan2 = 1.5707963267948966d;
        double axisValue = 1.5707963267948966d - ((double) motionEvent.getAxisValue(25));
        double pressure = motionEvent.getPressure(0);
        double orientation = (((double) motionEvent.getOrientation(0)) + 1.5707963267948966d) % 6.283185307179586d;
        if (orientation != 0.0d && Math.signum(orientation) != Math.signum(6.283185307179586d)) {
            orientation += 6.283185307179586d;
        }
        double d10 = orientation;
        if (axisValue < 1.0E-9d) {
            double d11 = (d10 < 1.0E-9d || Math.abs(d10 - 6.283185307179586d) < 1.0E-9d) ? 1.5707963267948966d : 0.0d;
            double d12 = d10 - 1.5707963267948966d;
            double d13 = Math.abs(d12) < 1.0E-9d ? 1.5707963267948966d : 0.0d;
            double d14 = d10 - 3.141592653589793d;
            dAtan = -1.5707963267948966d;
            if (Math.abs(d14) < 1.0E-9d) {
                d11 = -1.5707963267948966d;
            }
            double d15 = d10 - 4.71238898038469d;
            if (Math.abs(d15) < 1.0E-9d) {
                d13 = -1.5707963267948966d;
            }
            if (d10 > 1.0E-9d && Math.abs(d12) < 1.0E-9d) {
                d13 = 1.5707963267948966d;
                d11 = 1.5707963267948966d;
            }
            if (Math.abs(d12) > 1.0E-9d && Math.abs(d14) < 1.0E-9d) {
                d13 = 1.5707963267948966d;
                d11 = -1.5707963267948966d;
            }
            if (Math.abs(d14) > 1.0E-9d && Math.abs(d15) < 1.0E-9d) {
                d13 = -1.5707963267948966d;
                d11 = -1.5707963267948966d;
            }
            if (Math.abs(d15) <= 1.0E-9d || Math.abs(d10 - 6.283185307179586d) >= 1.0E-9d) {
                dAtan = d13;
                dAtan2 = d11;
            }
        } else {
            double dTan = Math.tan(axisValue);
            dAtan2 = Math.atan(Math.cos(d10) / dTan);
            dAtan = Math.atan(Math.sin(d10) / dTan);
        }
        Pair pair = new Pair(Double.valueOf(Math.rint(dAtan2 * 57.29577951308232d)), Double.valueOf(Math.rint(dAtan * 57.29577951308232d)));
        return new G7.w(((Number) pair.getFirst()).doubleValue(), ((Number) pair.getSecond()).doubleValue(), axisValue, d10, pressure);
    }

    public abstract void N(p270w6.d dVar);

    public abstract void O(int i3);

    public org.joda.time.a a(Object obj, org.joda.time.a aVar) {
        Map map = org.joda.time.c.f36703a;
        return aVar == null ? ISOChronology.getInstance() : aVar;
    }

    public org.joda.time.a b(Object obj, DateTimeZone dateTimeZone) {
        return ISOChronology.getInstance(dateTimeZone);
    }

    public PeriodType e(Object obj) {
        return PeriodType.standard();
    }

    public long f(Object obj, org.joda.time.a aVar) {
        Map map = org.joda.time.c.f36703a;
        return System.currentTimeMillis();
    }

    public int[] g(ye.e eVar, Object obj, org.joda.time.a aVar, C2163b c2163b) {
        return j(eVar, obj, aVar);
    }

    public int[] j(ye.e eVar, Object obj, org.joda.time.a aVar) {
        return aVar.get(eVar, f(obj, aVar));
    }

    public String toString() {
        switch (this.f38002a) {
            case 26:
                return d1.p(h() == null ? TmpConstant.GROUP_ROLE_UNKNOWN : h().getName(), "]", new StringBuilder("Converter["));
            default:
                return super.toString();
        }
    }
}
