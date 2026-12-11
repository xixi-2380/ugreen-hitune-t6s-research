package com.quick.qt.analytics.pro;

import com.realsil.sdk.bbpro.params.Mmi;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class bn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cj f24152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cw f24153b;

    public bn() {
        this(new cd.a());
    }

    private ce j(byte[] bArr, br brVar, br... brVarArr) throws bq {
        this.f24153b.a(bArr);
        int length = brVarArr.length + 1;
        br[] brVarArr2 = new br[length];
        int i3 = 0;
        brVarArr2[0] = brVar;
        int i10 = 0;
        while (i10 < brVarArr.length) {
            int i11 = i10 + 1;
            brVarArr2[i11] = brVarArr[i10];
            i10 = i11;
        }
        this.f24152a.j();
        ce ceVarL = null;
        while (i3 < length) {
            ceVarL = this.f24152a.l();
            if (ceVarL.f24216b == 0 || ceVarL.c > brVarArr2[i3].a()) {
                return null;
            }
            if (ceVarL.c != brVarArr2[i3].a()) {
                cm.a(this.f24152a, ceVarL.f24216b);
                this.f24152a.m();
            } else {
                i3++;
                if (i3 < length) {
                    this.f24152a.j();
                }
            }
        }
        return ceVarL;
    }

    public void a(bk bkVar, byte[] bArr) throws bq {
        try {
            this.f24153b.a(bArr);
            bkVar.read(this.f24152a);
        } finally {
            this.f24153b.e();
            this.f24152a.B();
        }
    }

    public Byte b(byte[] bArr, br brVar, br... brVarArr) throws bq {
        return (Byte) a((byte) 3, bArr, brVar, brVarArr);
    }

    public Double c(byte[] bArr, br brVar, br... brVarArr) throws bq {
        return (Double) a((byte) 4, bArr, brVar, brVarArr);
    }

    public Short d(byte[] bArr, br brVar, br... brVarArr) throws bq {
        return (Short) a((byte) 6, bArr, brVar, brVarArr);
    }

    public Integer e(byte[] bArr, br brVar, br... brVarArr) throws bq {
        return (Integer) a((byte) 8, bArr, brVar, brVarArr);
    }

    public Long f(byte[] bArr, br brVar, br... brVarArr) throws bq {
        return (Long) a((byte) 10, bArr, brVar, brVarArr);
    }

    public String g(byte[] bArr, br brVar, br... brVarArr) throws bq {
        return (String) a((byte) 11, bArr, brVar, brVarArr);
    }

    public ByteBuffer h(byte[] bArr, br brVar, br... brVarArr) throws bq {
        return (ByteBuffer) a(Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, bArr, brVar, brVarArr);
    }

    public Short i(byte[] bArr, br brVar, br... brVarArr) throws bq {
        try {
            try {
                if (j(bArr, brVar, brVarArr) == null) {
                    this.f24153b.e();
                    this.f24152a.B();
                    return null;
                }
                this.f24152a.j();
                Short shValueOf = Short.valueOf(this.f24152a.l().c);
                this.f24153b.e();
                this.f24152a.B();
                return shValueOf;
            } catch (Exception e10) {
                throw new bq(e10);
            }
        } catch (Throwable th) {
            this.f24153b.e();
            this.f24152a.B();
            throw th;
        }
    }

    public bn(cl clVar) {
        cw cwVar = new cw();
        this.f24153b = cwVar;
        this.f24152a = clVar.a(cwVar);
    }

    public void a(bk bkVar, String str, String str2) throws bq {
        try {
            try {
                a(bkVar, str.getBytes(str2));
                this.f24152a.B();
            } catch (UnsupportedEncodingException unused) {
                throw new bq("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } catch (Throwable th) {
            this.f24152a.B();
            throw th;
        }
    }

    public void a(bk bkVar, byte[] bArr, br brVar, br... brVarArr) throws bq {
        try {
            try {
                if (j(bArr, brVar, brVarArr) != null) {
                    bkVar.read(this.f24152a);
                }
                this.f24153b.e();
                this.f24152a.B();
            } catch (Exception e10) {
                throw new bq(e10);
            }
        } catch (Throwable th) {
            this.f24153b.e();
            this.f24152a.B();
            throw th;
        }
    }

    public Boolean a(byte[] bArr, br brVar, br... brVarArr) throws bq {
        return (Boolean) a((byte) 2, bArr, brVar, brVarArr);
    }

    private Object a(byte b10, byte[] bArr, br brVar, br... brVarArr) throws bq {
        try {
            try {
                ce ceVarJ = j(bArr, brVar, brVarArr);
                if (ceVarJ != null) {
                    if (b10 != 2) {
                        if (b10 != 3) {
                            if (b10 != 4) {
                                if (b10 != 6) {
                                    if (b10 != 8) {
                                        if (b10 != 100) {
                                            if (b10 != 10) {
                                                if (b10 == 11 && ceVarJ.f24216b == 11) {
                                                    String strZ = this.f24152a.z();
                                                    this.f24153b.e();
                                                    this.f24152a.B();
                                                    return strZ;
                                                }
                                            } else if (ceVarJ.f24216b == 10) {
                                                Long lValueOf = Long.valueOf(this.f24152a.x());
                                                this.f24153b.e();
                                                this.f24152a.B();
                                                return lValueOf;
                                            }
                                        } else if (ceVarJ.f24216b == 11) {
                                            ByteBuffer byteBufferA = this.f24152a.A();
                                            this.f24153b.e();
                                            this.f24152a.B();
                                            return byteBufferA;
                                        }
                                    } else if (ceVarJ.f24216b == 8) {
                                        Integer numValueOf = Integer.valueOf(this.f24152a.w());
                                        this.f24153b.e();
                                        this.f24152a.B();
                                        return numValueOf;
                                    }
                                } else if (ceVarJ.f24216b == 6) {
                                    Short shValueOf = Short.valueOf(this.f24152a.v());
                                    this.f24153b.e();
                                    this.f24152a.B();
                                    return shValueOf;
                                }
                            } else if (ceVarJ.f24216b == 4) {
                                Double dValueOf = Double.valueOf(this.f24152a.y());
                                this.f24153b.e();
                                this.f24152a.B();
                                return dValueOf;
                            }
                        } else if (ceVarJ.f24216b == 3) {
                            Byte bValueOf = Byte.valueOf(this.f24152a.u());
                            this.f24153b.e();
                            this.f24152a.B();
                            return bValueOf;
                        }
                    } else if (ceVarJ.f24216b == 2) {
                        Boolean boolValueOf = Boolean.valueOf(this.f24152a.t());
                        this.f24153b.e();
                        this.f24152a.B();
                        return boolValueOf;
                    }
                }
                this.f24153b.e();
                this.f24152a.B();
                return null;
            } catch (Exception e10) {
                throw new bq(e10);
            }
        } catch (Throwable th) {
            this.f24153b.e();
            this.f24152a.B();
            throw th;
        }
    }

    public void a(bk bkVar, String str) throws bq {
        a(bkVar, str.getBytes());
    }
}
