package p001a0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import com.alibaba.fastjson.asm.Opcodes;
import org.apache.commons.codec.binary.BaseNCodec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final SparseIntArray f7002p0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f7003A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public float f7004B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f7005C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f7006D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f7007E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f7008F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f7009G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f7010H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f7011I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f7012J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f7013K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f7014L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f7015M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public int f7016N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public int f7017O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public int f7018P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f7019Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public int f7020R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f7021S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f7022T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public float f7023U;
    public int V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f7024W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f7025X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f7026Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f7027Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7028a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f7029a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7030b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f7031b0;
    public int c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f7032c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7033d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f7034d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7035e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f7036e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f7037f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f7038f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7039g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f7040g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7041h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f7042h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7043i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int[] f7044i0;
    public int j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public String f7045j0;
    public int k;
    public String k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7046l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f7047l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7048m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f7049m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7050n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f7051n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7052o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f7053o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7054p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7055q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7056r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7057s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7058t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7059u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f7060v;
    public float w;
    public float x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f7061y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f7062z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f7002p0 = sparseIntArray;
        sparseIntArray.append(43, 24);
        sparseIntArray.append(44, 25);
        sparseIntArray.append(46, 28);
        sparseIntArray.append(47, 29);
        sparseIntArray.append(52, 35);
        sparseIntArray.append(51, 34);
        sparseIntArray.append(24, 4);
        sparseIntArray.append(23, 3);
        sparseIntArray.append(19, 1);
        sparseIntArray.append(61, 6);
        sparseIntArray.append(62, 7);
        sparseIntArray.append(31, 17);
        sparseIntArray.append(32, 18);
        sparseIntArray.append(33, 19);
        sparseIntArray.append(15, 90);
        sparseIntArray.append(0, 26);
        sparseIntArray.append(48, 31);
        sparseIntArray.append(49, 32);
        sparseIntArray.append(30, 10);
        sparseIntArray.append(29, 9);
        sparseIntArray.append(66, 13);
        sparseIntArray.append(69, 16);
        sparseIntArray.append(67, 14);
        sparseIntArray.append(64, 11);
        sparseIntArray.append(68, 15);
        sparseIntArray.append(65, 12);
        sparseIntArray.append(55, 38);
        sparseIntArray.append(41, 37);
        sparseIntArray.append(40, 39);
        sparseIntArray.append(54, 40);
        sparseIntArray.append(39, 20);
        sparseIntArray.append(53, 36);
        sparseIntArray.append(28, 5);
        sparseIntArray.append(42, 91);
        sparseIntArray.append(50, 91);
        sparseIntArray.append(45, 91);
        sparseIntArray.append(22, 91);
        sparseIntArray.append(18, 91);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(5, 27);
        sparseIntArray.append(7, 30);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(4, 33);
        sparseIntArray.append(6, 2);
        sparseIntArray.append(1, 22);
        sparseIntArray.append(2, 21);
        sparseIntArray.append(56, 41);
        sparseIntArray.append(34, 42);
        sparseIntArray.append(17, 87);
        sparseIntArray.append(16, 88);
        sparseIntArray.append(71, 76);
        sparseIntArray.append(25, 61);
        sparseIntArray.append(27, 62);
        sparseIntArray.append(26, 63);
        sparseIntArray.append(60, 69);
        sparseIntArray.append(38, 70);
        sparseIntArray.append(12, 71);
        sparseIntArray.append(10, 72);
        sparseIntArray.append(11, 73);
        sparseIntArray.append(13, 74);
        sparseIntArray.append(9, 75);
        sparseIntArray.append(58, 84);
        sparseIntArray.append(59, 86);
        sparseIntArray.append(58, 83);
        sparseIntArray.append(37, 85);
        sparseIntArray.append(56, 87);
        sparseIntArray.append(34, 88);
        sparseIntArray.append(91, 89);
        sparseIntArray.append(15, 90);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f7094f);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            SparseIntArray sparseIntArray = f7002p0;
            int i10 = sparseIntArray.get(index);
            switch (i10) {
                case 1:
                    this.f7054p = n.h(typedArrayObtainStyledAttributes, index, this.f7054p);
                    break;
                case 2:
                    this.f7011I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7011I);
                    break;
                case 3:
                    this.f7052o = n.h(typedArrayObtainStyledAttributes, index, this.f7052o);
                    break;
                case 4:
                    this.f7050n = n.h(typedArrayObtainStyledAttributes, index, this.f7050n);
                    break;
                case 5:
                    this.f7061y = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    this.f7005C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f7005C);
                    break;
                case 7:
                    this.f7006D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f7006D);
                    break;
                case 8:
                    this.f7012J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7012J);
                    break;
                case 9:
                    this.f7060v = n.h(typedArrayObtainStyledAttributes, index, this.f7060v);
                    break;
                case 10:
                    this.f7059u = n.h(typedArrayObtainStyledAttributes, index, this.f7059u);
                    break;
                case 11:
                    this.f7018P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7018P);
                    break;
                case 12:
                    this.f7019Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7019Q);
                    break;
                case 13:
                    this.f7015M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7015M);
                    break;
                case 14:
                    this.f7017O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7017O);
                    break;
                case 15:
                    this.f7020R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7020R);
                    break;
                case 16:
                    this.f7016N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7016N);
                    break;
                case 17:
                    this.f7033d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f7033d);
                    break;
                case 18:
                    this.f7035e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f7035e);
                    break;
                case 19:
                    this.f7037f = typedArrayObtainStyledAttributes.getFloat(index, this.f7037f);
                    break;
                case 20:
                    this.w = typedArrayObtainStyledAttributes.getFloat(index, this.w);
                    break;
                case 21:
                    this.c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.c);
                    break;
                case 22:
                    this.f7030b = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f7030b);
                    break;
                case 23:
                    this.f7008F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7008F);
                    break;
                case 24:
                    this.f7041h = n.h(typedArrayObtainStyledAttributes, index, this.f7041h);
                    break;
                case 25:
                    this.f7043i = n.h(typedArrayObtainStyledAttributes, index, this.f7043i);
                    break;
                case 26:
                    this.f7007E = typedArrayObtainStyledAttributes.getInt(index, this.f7007E);
                    break;
                case 27:
                    this.f7009G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7009G);
                    break;
                case 28:
                    this.j = n.h(typedArrayObtainStyledAttributes, index, this.j);
                    break;
                case 29:
                    this.k = n.h(typedArrayObtainStyledAttributes, index, this.k);
                    break;
                case 30:
                    this.f7013K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7013K);
                    break;
                case 31:
                    this.f7057s = n.h(typedArrayObtainStyledAttributes, index, this.f7057s);
                    break;
                case 32:
                    this.f7058t = n.h(typedArrayObtainStyledAttributes, index, this.f7058t);
                    break;
                case 33:
                    this.f7010H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7010H);
                    break;
                case 34:
                    this.f7048m = n.h(typedArrayObtainStyledAttributes, index, this.f7048m);
                    break;
                case 35:
                    this.f7046l = n.h(typedArrayObtainStyledAttributes, index, this.f7046l);
                    break;
                case 36:
                    this.x = typedArrayObtainStyledAttributes.getFloat(index, this.x);
                    break;
                case 37:
                    this.f7023U = typedArrayObtainStyledAttributes.getFloat(index, this.f7023U);
                    break;
                case 38:
                    this.f7022T = typedArrayObtainStyledAttributes.getFloat(index, this.f7022T);
                    break;
                case 39:
                    this.V = typedArrayObtainStyledAttributes.getInt(index, this.V);
                    break;
                case 40:
                    this.f7024W = typedArrayObtainStyledAttributes.getInt(index, this.f7024W);
                    break;
                case 41:
                    n.i(this, typedArrayObtainStyledAttributes, index, 0);
                    break;
                case 42:
                    n.i(this, typedArrayObtainStyledAttributes, index, 1);
                    break;
                default:
                    switch (i10) {
                        case 61:
                            this.f7062z = n.h(typedArrayObtainStyledAttributes, index, this.f7062z);
                            break;
                        case 62:
                            this.f7003A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7003A);
                            break;
                        case 63:
                            this.f7004B = typedArrayObtainStyledAttributes.getFloat(index, this.f7004B);
                            break;
                        default:
                            switch (i10) {
                                case 69:
                                    this.f7034d0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 70:
                                    this.f7036e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 71:
                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                    break;
                                case 72:
                                    this.f7038f0 = typedArrayObtainStyledAttributes.getInt(index, this.f7038f0);
                                    break;
                                case 73:
                                    this.f7040g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7040g0);
                                    break;
                                case 74:
                                    this.f7045j0 = typedArrayObtainStyledAttributes.getString(index);
                                    break;
                                case 75:
                                    this.f7051n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f7051n0);
                                    break;
                                case BaseNCodec.MIME_CHUNK_SIZE /* 76 */:
                                    this.f7053o0 = typedArrayObtainStyledAttributes.getInt(index, this.f7053o0);
                                    break;
                                case 77:
                                    this.f7055q = n.h(typedArrayObtainStyledAttributes, index, this.f7055q);
                                    break;
                                case 78:
                                    this.f7056r = n.h(typedArrayObtainStyledAttributes, index, this.f7056r);
                                    break;
                                case Opcodes.IASTORE /* 79 */:
                                    this.f7021S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7021S);
                                    break;
                                case 80:
                                    this.f7014L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7014L);
                                    break;
                                case 81:
                                    this.f7025X = typedArrayObtainStyledAttributes.getInt(index, this.f7025X);
                                    break;
                                case 82:
                                    this.f7026Y = typedArrayObtainStyledAttributes.getInt(index, this.f7026Y);
                                    break;
                                case 83:
                                    this.f7029a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7029a0);
                                    break;
                                case 84:
                                    this.f7027Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7027Z);
                                    break;
                                case 85:
                                    this.f7032c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7032c0);
                                    break;
                                case 86:
                                    this.f7031b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f7031b0);
                                    break;
                                case 87:
                                    this.f7047l0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f7047l0);
                                    break;
                                case 88:
                                    this.f7049m0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f7049m0);
                                    break;
                                case Opcodes.DUP /* 89 */:
                                    this.k0 = typedArrayObtainStyledAttributes.getString(index);
                                    break;
                                case 90:
                                    this.f7039g = typedArrayObtainStyledAttributes.getBoolean(index, this.f7039g);
                                    break;
                                case 91:
                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
