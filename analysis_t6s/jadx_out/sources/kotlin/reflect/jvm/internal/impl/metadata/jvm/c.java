package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l;
import kotlin.reflect.jvm.internal.impl.protobuf.C1999e;
import kotlin.reflect.jvm.internal.impl.protobuf.C2002h;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.UninitializedMessageException;
import kotlin.reflect.jvm.internal.impl.protobuf.x;
import kotlin.reflect.jvm.internal.impl.protobuf.y;
import kotlin.reflect.jvm.internal.impl.protobuf.z;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends AbstractC2006l implements z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34394b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f34396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JvmProtoBuf$StringTableTypes.Record.Operation f34397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f34398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f34399h;

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final x a(C1999e c1999e, C2002h c2002h) throws Throwable {
        JvmProtoBuf$StringTableTypes.Record record = null;
        try {
            try {
                d((JvmProtoBuf$StringTableTypes.Record) JvmProtoBuf$StringTableTypes.Record.PARSER.a(c1999e, c2002h));
                return this;
            } catch (InvalidProtocolBufferException e10) {
                JvmProtoBuf$StringTableTypes.Record record2 = (JvmProtoBuf$StringTableTypes.Record) e10.getUnfinishedMessage();
                try {
                    throw e10;
                } catch (Throwable th) {
                    th = th;
                    record = record2;
                    if (record != null) {
                        d(record);
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            if (record != null) {
                d(record);
            }
            throw th;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.AbstractC2006l
    public final /* bridge */ /* synthetic */ AbstractC2006l b(GeneratedMessageLite generatedMessageLite) {
        d((JvmProtoBuf$StringTableTypes.Record) generatedMessageLite);
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.x
    public final y build() {
        JvmProtoBuf$StringTableTypes.Record recordC = c();
        if (recordC.isInitialized()) {
            return recordC;
        }
        throw new UninitializedMessageException(recordC);
    }

    public final JvmProtoBuf$StringTableTypes.Record c() {
        JvmProtoBuf$StringTableTypes.Record record = new JvmProtoBuf$StringTableTypes.Record(this);
        int i3 = this.f34394b;
        int i10 = (i3 & 1) != 1 ? 0 : 1;
        record.range_ = this.c;
        if ((i3 & 2) == 2) {
            i10 |= 2;
        }
        record.predefinedIndex_ = this.f34395d;
        if ((i3 & 4) == 4) {
            i10 |= 4;
        }
        record.string_ = this.f34396e;
        if ((i3 & 8) == 8) {
            i10 |= 8;
        }
        record.operation_ = this.f34397f;
        if ((this.f34394b & 16) == 16) {
            this.f34398g = Collections.unmodifiableList(this.f34398g);
            this.f34394b &= -17;
        }
        record.substringIndex_ = this.f34398g;
        if ((this.f34394b & 32) == 32) {
            this.f34399h = Collections.unmodifiableList(this.f34399h);
            this.f34394b &= -33;
        }
        record.replaceChar_ = this.f34399h;
        record.bitField0_ = i10;
        return record;
    }

    public final Object clone() {
        c cVar = new c();
        cVar.c = 1;
        cVar.f34396e = "";
        cVar.f34397f = JvmProtoBuf$StringTableTypes.Record.Operation.NONE;
        List list = Collections.EMPTY_LIST;
        cVar.f34398g = list;
        cVar.f34399h = list;
        cVar.d(c());
        return cVar;
    }

    public final void d(JvmProtoBuf$StringTableTypes.Record record) {
        if (record == JvmProtoBuf$StringTableTypes.Record.getDefaultInstance()) {
            return;
        }
        if (record.hasRange()) {
            int range = record.getRange();
            this.f34394b |= 1;
            this.c = range;
        }
        if (record.hasPredefinedIndex()) {
            int predefinedIndex = record.getPredefinedIndex();
            this.f34394b |= 2;
            this.f34395d = predefinedIndex;
        }
        if (record.hasString()) {
            this.f34394b |= 4;
            this.f34396e = record.string_;
        }
        if (record.hasOperation()) {
            JvmProtoBuf$StringTableTypes.Record.Operation operation = record.getOperation();
            operation.getClass();
            this.f34394b |= 8;
            this.f34397f = operation;
        }
        if (!record.substringIndex_.isEmpty()) {
            if (this.f34398g.isEmpty()) {
                this.f34398g = record.substringIndex_;
                this.f34394b &= -17;
            } else {
                if ((this.f34394b & 16) != 16) {
                    this.f34398g = new ArrayList(this.f34398g);
                    this.f34394b |= 16;
                }
                this.f34398g.addAll(record.substringIndex_);
            }
        }
        if (!record.replaceChar_.isEmpty()) {
            if (this.f34399h.isEmpty()) {
                this.f34399h = record.replaceChar_;
                this.f34394b &= -33;
            } else {
                if ((this.f34394b & 32) != 32) {
                    this.f34399h = new ArrayList(this.f34399h);
                    this.f34394b |= 32;
                }
                this.f34399h.addAll(record.replaceChar_);
            }
        }
        this.f34532a = this.f34532a.b(record.unknownFields);
    }
}
