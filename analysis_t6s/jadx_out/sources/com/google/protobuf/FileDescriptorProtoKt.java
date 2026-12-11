package com.google.protobuf;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import com.google.protobuf.kotlin.ProtoDslMarker;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/google/protobuf/FileDescriptorProtoKt;", "", "()V", "Dsl", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FileDescriptorProtoKt {
    public static final FileDescriptorProtoKt INSTANCE = new FileDescriptorProtoKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u009a\u00012\u00020\u0001:\u0010\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001\u009e\u0001\u009f\u0001 \u0001¡\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0087\n¢\u0006\u0004\b\u001f\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0012H\u0087\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011H\u0007¢\u0006\u0004\b\"\u0010%J'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'0\u00112\u0006\u0010\u0014\u001a\u00020 H\u0007¢\u0006\u0004\b(\u0010)J(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'0\u00112\u0006\u0010\u0014\u001a\u00020 H\u0087\n¢\u0006\u0004\b*\u0010)J-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020 0\u001aH\u0007¢\u0006\u0004\b+\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020 0\u001aH\u0087\n¢\u0006\u0004\b,\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'0\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020 H\u0087\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'0\u0011H\u0007¢\u0006\u0004\b/\u0010%J'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002000\u00112\u0006\u0010\u0014\u001a\u00020 H\u0007¢\u0006\u0004\b1\u0010)J(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002000\u00112\u0006\u0010\u0014\u001a\u00020 H\u0087\n¢\u0006\u0004\b2\u0010)J-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002000\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020 0\u001aH\u0007¢\u0006\u0004\b3\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002000\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020 0\u001aH\u0087\n¢\u0006\u0004\b4\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002000\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020 H\u0087\u0002¢\u0006\u0004\b5\u0010.J\u001f\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002000\u0011H\u0007¢\u0006\u0004\b6\u0010%J'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u00112\u0006\u0010\u0014\u001a\u000207H\u0007¢\u0006\u0004\b9\u0010:J(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u00112\u0006\u0010\u0014\u001a\u000207H\u0087\n¢\u0006\u0004\b;\u0010:J-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002070\u001aH\u0007¢\u0006\u0004\b<\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002070\u001aH\u0087\n¢\u0006\u0004\b=\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u000207H\u0087\u0002¢\u0006\u0004\b>\u0010?J\u001f\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u0011H\u0007¢\u0006\u0004\b@\u0010%J'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B0\u00112\u0006\u0010\u0014\u001a\u00020AH\u0007¢\u0006\u0004\bC\u0010DJ(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B0\u00112\u0006\u0010\u0014\u001a\u00020AH\u0087\n¢\u0006\u0004\bE\u0010DJ-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020A0\u001aH\u0007¢\u0006\u0004\bF\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020A0\u001aH\u0087\n¢\u0006\u0004\bG\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B0\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020AH\u0087\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B0\u0011H\u0007¢\u0006\u0004\bJ\u0010%J'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0\u00112\u0006\u0010\u0014\u001a\u00020KH\u0007¢\u0006\u0004\bM\u0010NJ(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0\u00112\u0006\u0010\u0014\u001a\u00020KH\u0087\n¢\u0006\u0004\bO\u0010NJ-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020K0\u001aH\u0007¢\u0006\u0004\bP\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020K0\u001aH\u0087\n¢\u0006\u0004\bQ\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020KH\u0087\u0002¢\u0006\u0004\bR\u0010SJ\u001f\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0\u0011H\u0007¢\u0006\u0004\bT\u0010%J'\u0010\u0017\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V0\u00112\u0006\u0010\u0014\u001a\u00020UH\u0007¢\u0006\u0004\bW\u0010XJ(\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V0\u00112\u0006\u0010\u0014\u001a\u00020UH\u0087\n¢\u0006\u0004\bY\u0010XJ-\u0010\u001e\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020U0\u001aH\u0007¢\u0006\u0004\bZ\u0010\u001dJ.\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020U0\u001aH\u0087\n¢\u0006\u0004\b[\u0010\u001dJ0\u0010$\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V0\u00112\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020UH\u0087\u0002¢\u0006\u0004\b\\\u0010]J\u001f\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V0\u0011H\u0007¢\u0006\u0004\b^\u0010%J\r\u0010_\u001a\u00020\t¢\u0006\u0004\b_\u0010\u000bJ\r\u0010`\u001a\u00020\f¢\u0006\u0004\b`\u0010\u000eJ\r\u0010a\u001a\u00020\t¢\u0006\u0004\ba\u0010\u000bJ\r\u0010b\u001a\u00020\f¢\u0006\u0004\bb\u0010\u000eJ\r\u0010c\u001a\u00020\t¢\u0006\u0004\bc\u0010\u000bJ\r\u0010d\u001a\u00020\f¢\u0006\u0004\bd\u0010\u000eJ\r\u0010e\u001a\u00020\t¢\u0006\u0004\be\u0010\u000bJ\r\u0010f\u001a\u00020\f¢\u0006\u0004\bf\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010gR$\u0010l\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR$\u0010o\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010i\"\u0004\bn\u0010kR\u001d\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00118F¢\u0006\u0006\u001a\u0004\bp\u0010qR\u001d\u0010t\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020'0\u00118F¢\u0006\u0006\u001a\u0004\bs\u0010qR\u001d\u0010v\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002000\u00118F¢\u0006\u0006\u001a\u0004\bu\u0010qR\u001d\u0010x\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002080\u00118F¢\u0006\u0006\u001a\u0004\bw\u0010qR\u001d\u0010z\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B0\u00118F¢\u0006\u0006\u001a\u0004\by\u0010qR\u001d\u0010|\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0\u00118F¢\u0006\u0006\u001a\u0004\b{\u0010qR\u001d\u0010~\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020V0\u00118F¢\u0006\u0006\u001a\u0004\b}\u0010qR)\u0010\u0084\u0001\u001a\u00020\u007f2\u0006\u0010\u0014\u001a\u00020\u007f8G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u007f*\u00020\u00008F¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R+\u0010\u008d\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u0014\u001a\u00030\u0088\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0088\u0001*\u00020\u00008F¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R'\u0010\u0093\u0001\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0091\u0001\u0010i\"\u0005\b\u0092\u0001\u0010kR+\u0010\u0099\u0001\u001a\u00030\u0094\u00012\u0007\u0010\u0014\u001a\u00030\u0094\u00018G@GX\u0086\u000e¢\u0006\u0010\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001¨\u0006¢\u0001"}, d2 = {"Lcom/google/protobuf/FileDescriptorProtoKt$Dsl;", "", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto$Builder;", "_builder", "<init>", "(Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto$Builder;)V", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto;", "_build", "()Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto;", "Lkotlin/m;", "clearName", "()V", "", "hasName", "()Z", "clearPackage_", "hasPackage_", "Lcom/google/protobuf/kotlin/DslList;", "", "Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$DependencyProxy;", TmpConstant.PROPERTY_VALUE, "addDependency", "(Lcom/google/protobuf/kotlin/DslList;Ljava/lang/String;)V", TmpConstant.GROUP_OP_ADD, "plusAssignDependency", "plusAssign", "", "values", "addAllDependency", "(Lcom/google/protobuf/kotlin/DslList;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllDependency", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "setDependency", "(Lcom/google/protobuf/kotlin/DslList;ILjava/lang/String;)V", TmpConstant.PROPERTY_IDENTIFIER_SET, "(Lcom/google/protobuf/kotlin/DslList;)V", "clear", "Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$PublicDependencyProxy;", "addPublicDependency", "(Lcom/google/protobuf/kotlin/DslList;I)V", "plusAssignPublicDependency", "addAllPublicDependency", "plusAssignAllPublicDependency", "setPublicDependency", "(Lcom/google/protobuf/kotlin/DslList;II)V", "clearPublicDependency", "Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$WeakDependencyProxy;", "addWeakDependency", "plusAssignWeakDependency", "addAllWeakDependency", "plusAssignAllWeakDependency", "setWeakDependency", "clearWeakDependency", "Lcom/google/protobuf/DescriptorProtos$DescriptorProto;", "Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$MessageTypeProxy;", "addMessageType", "(Lcom/google/protobuf/kotlin/DslList;Lcom/google/protobuf/DescriptorProtos$DescriptorProto;)V", "plusAssignMessageType", "addAllMessageType", "plusAssignAllMessageType", "setMessageType", "(Lcom/google/protobuf/kotlin/DslList;ILcom/google/protobuf/DescriptorProtos$DescriptorProto;)V", "clearMessageType", "Lcom/google/protobuf/DescriptorProtos$EnumDescriptorProto;", "Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$EnumTypeProxy;", "addEnumType", "(Lcom/google/protobuf/kotlin/DslList;Lcom/google/protobuf/DescriptorProtos$EnumDescriptorProto;)V", "plusAssignEnumType", "addAllEnumType", "plusAssignAllEnumType", "setEnumType", "(Lcom/google/protobuf/kotlin/DslList;ILcom/google/protobuf/DescriptorProtos$EnumDescriptorProto;)V", "clearEnumType", "Lcom/google/protobuf/DescriptorProtos$ServiceDescriptorProto;", "Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$ServiceProxy;", "addService", "(Lcom/google/protobuf/kotlin/DslList;Lcom/google/protobuf/DescriptorProtos$ServiceDescriptorProto;)V", "plusAssignService", "addAllService", "plusAssignAllService", "setService", "(Lcom/google/protobuf/kotlin/DslList;ILcom/google/protobuf/DescriptorProtos$ServiceDescriptorProto;)V", "clearService", "Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto;", "Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$ExtensionProxy;", "addExtension", "(Lcom/google/protobuf/kotlin/DslList;Lcom/google/protobuf/DescriptorProtos$FieldDescriptorProto;)V", "plusAssignExtension", "addAllExtension", "plusAssignAllExtension", "setExtension", "(Lcom/google/protobuf/kotlin/DslList;ILcom/google/protobuf/DescriptorProtos$FieldDescriptorProto;)V", "clearExtension", "clearOptions", "hasOptions", "clearSourceCodeInfo", "hasSourceCodeInfo", "clearSyntax", "hasSyntax", "clearEdition", "hasEdition", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto$Builder;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "name", "getPackage_", "setPackage_", "package_", "getDependency", "()Lcom/google/protobuf/kotlin/DslList;", "dependency", "getPublicDependency", "publicDependency", "getWeakDependency", "weakDependency", "getMessageType", "messageType", "getEnumType", "enumType", "getService", "service", "getExtension", "extension", "Lcom/google/protobuf/DescriptorProtos$FileOptions;", "getOptions", "()Lcom/google/protobuf/DescriptorProtos$FileOptions;", "setOptions", "(Lcom/google/protobuf/DescriptorProtos$FileOptions;)V", "options", "getOptionsOrNull", "(Lcom/google/protobuf/FileDescriptorProtoKt$Dsl;)Lcom/google/protobuf/DescriptorProtos$FileOptions;", "optionsOrNull", "Lcom/google/protobuf/DescriptorProtos$SourceCodeInfo;", "getSourceCodeInfo", "()Lcom/google/protobuf/DescriptorProtos$SourceCodeInfo;", "setSourceCodeInfo", "(Lcom/google/protobuf/DescriptorProtos$SourceCodeInfo;)V", "sourceCodeInfo", "getSourceCodeInfoOrNull", "(Lcom/google/protobuf/FileDescriptorProtoKt$Dsl;)Lcom/google/protobuf/DescriptorProtos$SourceCodeInfo;", "sourceCodeInfoOrNull", "getSyntax", "setSyntax", "syntax", "Lcom/google/protobuf/DescriptorProtos$Edition;", "getEdition", "()Lcom/google/protobuf/DescriptorProtos$Edition;", "setEdition", "(Lcom/google/protobuf/DescriptorProtos$Edition;)V", "edition", "Companion", "DependencyProxy", "EnumTypeProxy", "ExtensionProxy", "MessageTypeProxy", "PublicDependencyProxy", "ServiceProxy", "WeakDependencyProxy", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final DescriptorProtos.FileDescriptorProto.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$Companion;", "", "()V", "_create", "Lcom/google/protobuf/FileDescriptorProtoKt$Dsl;", "builder", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto$Builder;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(DescriptorProtos.FileDescriptorProto.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$DependencyProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class DependencyProxy extends DslProxy {
            private DependencyProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$EnumTypeProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class EnumTypeProxy extends DslProxy {
            private EnumTypeProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$ExtensionProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class ExtensionProxy extends DslProxy {
            private ExtensionProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$MessageTypeProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class MessageTypeProxy extends DslProxy {
            private MessageTypeProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$PublicDependencyProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class PublicDependencyProxy extends DslProxy {
            private PublicDependencyProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$ServiceProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class ServiceProxy extends DslProxy {
            private ServiceProxy() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/FileDescriptorProtoKt$Dsl$WeakDependencyProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class WeakDependencyProxy extends DslProxy {
            private WeakDependencyProxy() {
            }
        }

        public /* synthetic */ Dsl(DescriptorProtos.FileDescriptorProto.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ DescriptorProtos.FileDescriptorProto _build() {
            DescriptorProtos.FileDescriptorProto fileDescriptorProtoBuild = this._builder.build();
            h.f(fileDescriptorProtoBuild, "build(...)");
            return fileDescriptorProtoBuild;
        }

        public final /* synthetic */ void addAllDependency(DslList dslList, Iterable values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            this._builder.addAllDependency(values);
        }

        public final /* synthetic */ void addAllEnumType(DslList dslList, Iterable values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            this._builder.addAllEnumType(values);
        }

        public final /* synthetic */ void addAllExtension(DslList dslList, Iterable values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            this._builder.addAllExtension(values);
        }

        public final /* synthetic */ void addAllMessageType(DslList dslList, Iterable values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            this._builder.addAllMessageType(values);
        }

        public final /* synthetic */ void addAllPublicDependency(DslList dslList, Iterable values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            this._builder.addAllPublicDependency(values);
        }

        public final /* synthetic */ void addAllService(DslList dslList, Iterable values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            this._builder.addAllService(values);
        }

        public final /* synthetic */ void addAllWeakDependency(DslList dslList, Iterable values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            this._builder.addAllWeakDependency(values);
        }

        public final /* synthetic */ void addDependency(DslList dslList, String value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.addDependency(value);
        }

        public final /* synthetic */ void addEnumType(DslList dslList, DescriptorProtos.EnumDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.addEnumType(value);
        }

        public final /* synthetic */ void addExtension(DslList dslList, DescriptorProtos.FieldDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.addExtension(value);
        }

        public final /* synthetic */ void addMessageType(DslList dslList, DescriptorProtos.DescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.addMessageType(value);
        }

        public final /* synthetic */ void addPublicDependency(DslList dslList, int i3) {
            h.g(dslList, "<this>");
            this._builder.addPublicDependency(i3);
        }

        public final /* synthetic */ void addService(DslList dslList, DescriptorProtos.ServiceDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.addService(value);
        }

        public final /* synthetic */ void addWeakDependency(DslList dslList, int i3) {
            h.g(dslList, "<this>");
            this._builder.addWeakDependency(i3);
        }

        public final void clearEdition() {
            this._builder.clearEdition();
        }

        public final /* synthetic */ void clearEnumType(DslList dslList) {
            h.g(dslList, "<this>");
            this._builder.clearEnumType();
        }

        public final /* synthetic */ void clearExtension(DslList dslList) {
            h.g(dslList, "<this>");
            this._builder.clearExtension();
        }

        public final /* synthetic */ void clearMessageType(DslList dslList) {
            h.g(dslList, "<this>");
            this._builder.clearMessageType();
        }

        public final void clearName() {
            this._builder.clearName();
        }

        public final void clearOptions() {
            this._builder.clearOptions();
        }

        public final void clearPackage_() {
            this._builder.clearPackage();
        }

        public final /* synthetic */ void clearPublicDependency(DslList dslList) {
            h.g(dslList, "<this>");
            this._builder.clearPublicDependency();
        }

        public final /* synthetic */ void clearService(DslList dslList) {
            h.g(dslList, "<this>");
            this._builder.clearService();
        }

        public final void clearSourceCodeInfo() {
            this._builder.clearSourceCodeInfo();
        }

        public final void clearSyntax() {
            this._builder.clearSyntax();
        }

        public final /* synthetic */ void clearWeakDependency(DslList dslList) {
            h.g(dslList, "<this>");
            this._builder.clearWeakDependency();
        }

        public final DslList<String, DependencyProxy> getDependency() {
            List<String> dependencyList = this._builder.getDependencyList();
            h.f(dependencyList, "getDependencyList(...)");
            return new DslList<>(dependencyList);
        }

        public final DescriptorProtos.Edition getEdition() {
            DescriptorProtos.Edition edition = this._builder.getEdition();
            h.f(edition, "getEdition(...)");
            return edition;
        }

        public final /* synthetic */ DslList getEnumType() {
            List<DescriptorProtos.EnumDescriptorProto> enumTypeList = this._builder.getEnumTypeList();
            h.f(enumTypeList, "getEnumTypeList(...)");
            return new DslList(enumTypeList);
        }

        public final /* synthetic */ DslList getExtension() {
            List<DescriptorProtos.FieldDescriptorProto> extensionList = this._builder.getExtensionList();
            h.f(extensionList, "getExtensionList(...)");
            return new DslList(extensionList);
        }

        public final /* synthetic */ DslList getMessageType() {
            List<DescriptorProtos.DescriptorProto> messageTypeList = this._builder.getMessageTypeList();
            h.f(messageTypeList, "getMessageTypeList(...)");
            return new DslList(messageTypeList);
        }

        public final String getName() {
            String name = this._builder.getName();
            h.f(name, "getName(...)");
            return name;
        }

        public final DescriptorProtos.FileOptions getOptions() {
            DescriptorProtos.FileOptions options = this._builder.getOptions();
            h.f(options, "getOptions(...)");
            return options;
        }

        public final DescriptorProtos.FileOptions getOptionsOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return FileDescriptorProtoKtKt.getOptionsOrNull(dsl._builder);
        }

        public final String getPackage_() {
            String str = this._builder.getPackage();
            h.f(str, "getPackage(...)");
            return str;
        }

        public final /* synthetic */ DslList getPublicDependency() {
            List<Integer> publicDependencyList = this._builder.getPublicDependencyList();
            h.f(publicDependencyList, "getPublicDependencyList(...)");
            return new DslList(publicDependencyList);
        }

        public final /* synthetic */ DslList getService() {
            List<DescriptorProtos.ServiceDescriptorProto> serviceList = this._builder.getServiceList();
            h.f(serviceList, "getServiceList(...)");
            return new DslList(serviceList);
        }

        public final DescriptorProtos.SourceCodeInfo getSourceCodeInfo() {
            DescriptorProtos.SourceCodeInfo sourceCodeInfo = this._builder.getSourceCodeInfo();
            h.f(sourceCodeInfo, "getSourceCodeInfo(...)");
            return sourceCodeInfo;
        }

        public final DescriptorProtos.SourceCodeInfo getSourceCodeInfoOrNull(Dsl dsl) {
            h.g(dsl, "<this>");
            return FileDescriptorProtoKtKt.getSourceCodeInfoOrNull(dsl._builder);
        }

        public final String getSyntax() {
            String syntax = this._builder.getSyntax();
            h.f(syntax, "getSyntax(...)");
            return syntax;
        }

        public final /* synthetic */ DslList getWeakDependency() {
            List<Integer> weakDependencyList = this._builder.getWeakDependencyList();
            h.f(weakDependencyList, "getWeakDependencyList(...)");
            return new DslList(weakDependencyList);
        }

        public final boolean hasEdition() {
            return this._builder.hasEdition();
        }

        public final boolean hasName() {
            return this._builder.hasName();
        }

        public final boolean hasOptions() {
            return this._builder.hasOptions();
        }

        public final boolean hasPackage_() {
            return this._builder.hasPackage();
        }

        public final boolean hasSourceCodeInfo() {
            return this._builder.hasSourceCodeInfo();
        }

        public final boolean hasSyntax() {
            return this._builder.hasSyntax();
        }

        public final /* synthetic */ void plusAssignAllDependency(DslList<String, DependencyProxy> dslList, Iterable<String> values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            addAllDependency(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllEnumType(DslList<DescriptorProtos.EnumDescriptorProto, EnumTypeProxy> dslList, Iterable<DescriptorProtos.EnumDescriptorProto> values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            addAllEnumType(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllExtension(DslList<DescriptorProtos.FieldDescriptorProto, ExtensionProxy> dslList, Iterable<DescriptorProtos.FieldDescriptorProto> values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            addAllExtension(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllMessageType(DslList<DescriptorProtos.DescriptorProto, MessageTypeProxy> dslList, Iterable<DescriptorProtos.DescriptorProto> values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            addAllMessageType(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllPublicDependency(DslList<Integer, PublicDependencyProxy> dslList, Iterable<Integer> values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            addAllPublicDependency(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllService(DslList<DescriptorProtos.ServiceDescriptorProto, ServiceProxy> dslList, Iterable<DescriptorProtos.ServiceDescriptorProto> values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            addAllService(dslList, values);
        }

        public final /* synthetic */ void plusAssignAllWeakDependency(DslList<Integer, WeakDependencyProxy> dslList, Iterable<Integer> values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            addAllWeakDependency(dslList, values);
        }

        public final /* synthetic */ void plusAssignDependency(DslList<String, DependencyProxy> dslList, String value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            addDependency(dslList, value);
        }

        public final /* synthetic */ void plusAssignEnumType(DslList<DescriptorProtos.EnumDescriptorProto, EnumTypeProxy> dslList, DescriptorProtos.EnumDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            addEnumType(dslList, value);
        }

        public final /* synthetic */ void plusAssignExtension(DslList<DescriptorProtos.FieldDescriptorProto, ExtensionProxy> dslList, DescriptorProtos.FieldDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            addExtension(dslList, value);
        }

        public final /* synthetic */ void plusAssignMessageType(DslList<DescriptorProtos.DescriptorProto, MessageTypeProxy> dslList, DescriptorProtos.DescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            addMessageType(dslList, value);
        }

        public final /* synthetic */ void plusAssignPublicDependency(DslList<Integer, PublicDependencyProxy> dslList, int i3) {
            h.g(dslList, "<this>");
            addPublicDependency(dslList, i3);
        }

        public final /* synthetic */ void plusAssignService(DslList<DescriptorProtos.ServiceDescriptorProto, ServiceProxy> dslList, DescriptorProtos.ServiceDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            addService(dslList, value);
        }

        public final /* synthetic */ void plusAssignWeakDependency(DslList<Integer, WeakDependencyProxy> dslList, int i3) {
            h.g(dslList, "<this>");
            addWeakDependency(dslList, i3);
        }

        public final /* synthetic */ void setDependency(DslList dslList, int i3, String value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.setDependency(i3, value);
        }

        public final void setEdition(DescriptorProtos.Edition value) {
            h.g(value, "value");
            this._builder.setEdition(value);
        }

        public final /* synthetic */ void setEnumType(DslList dslList, int i3, DescriptorProtos.EnumDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.setEnumType(i3, value);
        }

        public final /* synthetic */ void setExtension(DslList dslList, int i3, DescriptorProtos.FieldDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.setExtension(i3, value);
        }

        public final /* synthetic */ void setMessageType(DslList dslList, int i3, DescriptorProtos.DescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.setMessageType(i3, value);
        }

        public final void setName(String value) {
            h.g(value, "value");
            this._builder.setName(value);
        }

        public final void setOptions(DescriptorProtos.FileOptions value) {
            h.g(value, "value");
            this._builder.setOptions(value);
        }

        public final void setPackage_(String value) {
            h.g(value, "value");
            this._builder.setPackage(value);
        }

        public final /* synthetic */ void setPublicDependency(DslList dslList, int i3, int i10) {
            h.g(dslList, "<this>");
            this._builder.setPublicDependency(i3, i10);
        }

        public final /* synthetic */ void setService(DslList dslList, int i3, DescriptorProtos.ServiceDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.setService(i3, value);
        }

        public final void setSourceCodeInfo(DescriptorProtos.SourceCodeInfo value) {
            h.g(value, "value");
            this._builder.setSourceCodeInfo(value);
        }

        public final void setSyntax(String value) {
            h.g(value, "value");
            this._builder.setSyntax(value);
        }

        public final /* synthetic */ void setWeakDependency(DslList dslList, int i3, int i10) {
            h.g(dslList, "<this>");
            this._builder.setWeakDependency(i3, i10);
        }

        private Dsl(DescriptorProtos.FileDescriptorProto.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ void setDependency(DslList dslList) {
            h.g(dslList, "<this>");
            this._builder.clearDependency();
        }
    }

    private FileDescriptorProtoKt() {
    }
}
