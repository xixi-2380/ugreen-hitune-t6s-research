package com.quick.qt.commonsdk.statistics.proto;

import androidx.appcompat.widget.d1;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.bh;
import com.quick.qt.analytics.pro.bk;
import com.quick.qt.analytics.pro.bq;
import com.quick.qt.analytics.pro.br;
import com.quick.qt.analytics.pro.bw;
import com.quick.qt.analytics.pro.bx;
import com.quick.qt.analytics.pro.cb;
import com.quick.qt.analytics.pro.cd;
import com.quick.qt.analytics.pro.ce;
import com.quick.qt.analytics.pro.cj;
import com.quick.qt.analytics.pro.ck;
import com.quick.qt.analytics.pro.cm;
import com.quick.qt.analytics.pro.co;
import com.quick.qt.analytics.pro.cp;
import com.quick.qt.analytics.pro.cr;
import com.quick.qt.analytics.pro.cs;
import com.quick.qt.analytics.pro.ct;
import com.quick.qt.analytics.pro.cu;
import com.quick.qt.analytics.pro.cv;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class Response implements bk<Response, e>, Serializable, Cloneable {
    private static final int __RESP_CODE_ISSET_ID = 0;
    public static final Map<e, bw> metaDataMap;
    private static final Map<Class<? extends cr>, cs> schemes;
    private static final long serialVersionUID = -4549277923241195391L;
    private byte __isset_bitfield;
    public com.quick.qt.commonsdk.statistics.proto.d imprint;
    public String msg;
    private e[] optionals;
    public int resp_code;
    private static final co STRUCT_DESC = new co("Response");
    private static final ce RESP_CODE_FIELD_DESC = new ce("resp_code", (byte) 8, 1);
    private static final ce MSG_FIELD_DESC = new ce("msg", (byte) 11, 2);
    private static final ce IMPRINT_FIELD_DESC = new ce(az.f24043X, (byte) 12, 3);

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a extends ct<Response> {
        private a() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cj cjVar, Response response) throws bq {
            cjVar.j();
            while (true) {
                ce ceVarL = cjVar.l();
                byte b10 = ceVarL.f24216b;
                if (b10 == 0) {
                    break;
                }
                short s10 = ceVarL.c;
                if (s10 != 1) {
                    if (s10 != 2) {
                        if (s10 != 3) {
                            cm.a(cjVar, b10);
                        } else if (b10 == 12) {
                            com.quick.qt.commonsdk.statistics.proto.d dVar = new com.quick.qt.commonsdk.statistics.proto.d();
                            response.imprint = dVar;
                            dVar.read(cjVar);
                            response.setImprintIsSet(true);
                        } else {
                            cm.a(cjVar, b10);
                        }
                    } else if (b10 == 11) {
                        response.msg = cjVar.z();
                        response.setMsgIsSet(true);
                    } else {
                        cm.a(cjVar, b10);
                    }
                } else if (b10 == 8) {
                    response.resp_code = cjVar.w();
                    response.setResp_codeIsSet(true);
                } else {
                    cm.a(cjVar, b10);
                }
                cjVar.m();
            }
            cjVar.k();
            if (response.isSetResp_code()) {
                response.validate();
            } else {
                throw new ck("Required field 'resp_code' was not found in serialized data! Struct: " + toString());
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cj cjVar, Response response) throws bq {
            response.validate();
            cjVar.a(Response.STRUCT_DESC);
            cjVar.a(Response.RESP_CODE_FIELD_DESC);
            cjVar.a(response.resp_code);
            cjVar.c();
            if (response.msg != null && response.isSetMsg()) {
                cjVar.a(Response.MSG_FIELD_DESC);
                cjVar.a(response.msg);
                cjVar.c();
            }
            if (response.imprint != null && response.isSetImprint()) {
                cjVar.a(Response.IMPRINT_FIELD_DESC);
                response.imprint.write(cjVar);
                cjVar.c();
            }
            cjVar.d();
            cjVar.b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class b implements cs {
        private b() {
        }

        @Override // com.quick.qt.analytics.pro.cs
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class c extends cu<Response> {
        private c() {
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void a(cj cjVar, Response response) throws bq {
            cp cpVar = (cp) cjVar;
            cpVar.a(response.resp_code);
            BitSet bitSet = new BitSet();
            if (response.isSetMsg()) {
                bitSet.set(0);
            }
            if (response.isSetImprint()) {
                bitSet.set(1);
            }
            cpVar.a(bitSet, 2);
            if (response.isSetMsg()) {
                cpVar.a(response.msg);
            }
            if (response.isSetImprint()) {
                response.imprint.write(cpVar);
            }
        }

        @Override // com.quick.qt.analytics.pro.cr
        public void b(cj cjVar, Response response) throws bq {
            cp cpVar = (cp) cjVar;
            response.resp_code = cpVar.w();
            response.setResp_codeIsSet(true);
            BitSet bitSetB = cpVar.b(2);
            if (bitSetB.get(0)) {
                response.msg = cpVar.z();
                response.setMsgIsSet(true);
            }
            if (bitSetB.get(1)) {
                com.quick.qt.commonsdk.statistics.proto.d dVar = new com.quick.qt.commonsdk.statistics.proto.d();
                response.imprint = dVar;
                dVar.read(cpVar);
                response.setImprintIsSet(true);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class d implements cs {
        private d() {
        }

        @Override // com.quick.qt.analytics.pro.cs
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        schemes = map;
        map.put(ct.class, new b());
        map.put(cu.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.RESP_CODE, new bw("resp_code", (byte) 1, new bx((byte) 8)));
        enumMap.put(e.MSG, new bw("msg", (byte) 2, new bx((byte) 11)));
        enumMap.put(e.IMPRINT, new bw(az.f24043X, (byte) 2, new cb((byte) 12, com.quick.qt.commonsdk.statistics.proto.d.class)));
        Map<e, bw> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        metaDataMap = mapUnmodifiableMap;
        bw.a(Response.class, mapUnmodifiableMap);
    }

    public Response() {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new e[]{e.MSG, e.IMPRINT};
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.__isset_bitfield = (byte) 0;
            read(new cd(new cv(objectInputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new cd(new cv(objectOutputStream)));
        } catch (bq e10) {
            throw new IOException(e10.getMessage());
        }
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void clear() {
        setResp_codeIsSet(false);
        this.resp_code = 0;
        this.msg = null;
        this.imprint = null;
    }

    public com.quick.qt.commonsdk.statistics.proto.d getImprint() {
        return this.imprint;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResp_code() {
        return this.resp_code;
    }

    public boolean isSetImprint() {
        return this.imprint != null;
    }

    public boolean isSetMsg() {
        return this.msg != null;
    }

    public boolean isSetResp_code() {
        return bh.a(this.__isset_bitfield, 0);
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void read(cj cjVar) throws bq {
        schemes.get(cjVar.D()).b().b(cjVar, this);
    }

    public Response setImprint(com.quick.qt.commonsdk.statistics.proto.d dVar) {
        this.imprint = dVar;
        return this;
    }

    public void setImprintIsSet(boolean z10) {
        if (z10) {
            return;
        }
        this.imprint = null;
    }

    public Response setMsg(String str) {
        this.msg = str;
        return this;
    }

    public void setMsgIsSet(boolean z10) {
        if (z10) {
            return;
        }
        this.msg = null;
    }

    public Response setResp_code(int i3) {
        this.resp_code = i3;
        setResp_codeIsSet(true);
        return this;
    }

    public void setResp_codeIsSet(boolean z10) {
        this.__isset_bitfield = bh.a(this.__isset_bitfield, 0, z10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Response(resp_code:");
        sb2.append(this.resp_code);
        if (isSetMsg()) {
            sb2.append(", ");
            sb2.append("msg:");
            String str = this.msg;
            if (str == null) {
                sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
            } else {
                sb2.append(str);
            }
        }
        if (isSetImprint()) {
            sb2.append(", ");
            sb2.append("imprint:");
            com.quick.qt.commonsdk.statistics.proto.d dVar = this.imprint;
            if (dVar == null) {
                sb2.append(TmpConstant.GROUP_ROLE_UNKNOWN);
            } else {
                sb2.append(dVar);
            }
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unsetImprint() {
        this.imprint = null;
    }

    public void unsetMsg() {
        this.msg = null;
    }

    public void unsetResp_code() {
        this.__isset_bitfield = bh.b(this.__isset_bitfield, 0);
    }

    public void validate() throws bq {
        com.quick.qt.commonsdk.statistics.proto.d dVar = this.imprint;
        if (dVar != null) {
            dVar.l();
        }
    }

    @Override // com.quick.qt.analytics.pro.bk
    public void write(cj cjVar) throws bq {
        schemes.get(cjVar.D()).b().a(cjVar, this);
    }

    @Override // com.quick.qt.analytics.pro.bk
    public Response deepCopy() {
        return new Response(this);
    }

    @Override // com.quick.qt.analytics.pro.bk
    public e fieldForId(int i3) {
        return e.a(i3);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public enum e implements br {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, az.f24043X);


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Map<String, e> f24944d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final short f24946e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f24947f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f24944d.put(eVar.b(), eVar);
            }
        }

        e(short s10, String str) {
            this.f24946e = s10;
            this.f24947f = str;
        }

        public static e a(int i3) {
            if (i3 == 1) {
                return RESP_CODE;
            }
            if (i3 == 2) {
                return MSG;
            }
            if (i3 != 3) {
                return null;
            }
            return IMPRINT;
        }

        public static e b(int i3) {
            e eVarA = a(i3);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException(d1.m(i3, "Field ", " doesn't exist!"));
        }

        public static e a(String str) {
            return f24944d.get(str);
        }

        @Override // com.quick.qt.analytics.pro.br
        public short a() {
            return this.f24946e;
        }

        @Override // com.quick.qt.analytics.pro.br
        public String b() {
            return this.f24947f;
        }
    }

    public Response(int i3) {
        this();
        this.resp_code = i3;
        setResp_codeIsSet(true);
    }

    public Response(Response response) {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new e[]{e.MSG, e.IMPRINT};
        this.__isset_bitfield = response.__isset_bitfield;
        this.resp_code = response.resp_code;
        if (response.isSetMsg()) {
            this.msg = response.msg;
        }
        if (response.isSetImprint()) {
            this.imprint = new com.quick.qt.commonsdk.statistics.proto.d(response.imprint);
        }
    }
}
