package com.google.protobuf;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import com.google.protobuf.kotlin.ExtensionList;
import com.google.protobuf.kotlin.ProtoDslMarker;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/google/protobuf/FileDescriptorSetKt;", "", "()V", "Dsl", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FileDescriptorSetKt {
    public static final FileDescriptorSetKt INSTANCE = new FileDescriptorSetKt();

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0002?@B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ.\u0010$\u001a\u00028\u0000\"\b\b\u0000\u0010!*\u00020\u00012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\"H\u0086\u0002¢\u0006\u0004\b$\u0010%J@\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060(\"\b\b\u0000\u0010&*\u00020\u00012\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000'0\"H\u0087\u0002¢\u0006\u0004\b)\u0010*J\"\u0010,\u001a\u00020+2\u0010\u0010#\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\"H\u0086\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010 \u001a\u00020\r2\u0010\u0010#\u001a\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\"¢\u0006\u0004\b \u0010.J3\u0010/\u001a\u00020\r\"\b\b\u0000\u0010!*\u00020\u00012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\"2\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b/\u00100J<\u0010\u001d\u001a\u00020\r\"\u000e\b\u0000\u0010!*\b\u0012\u0004\u0012\u00028\u0000012\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\"2\u0006\u0010\f\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b\u001d\u00102J,\u0010\u001d\u001a\u00020\r2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002030\"2\u0006\u0010\f\u001a\u000203H\u0086\n¢\u0006\u0004\b\u001d\u00104J6\u0010\u001d\u001a\u00020\r\"\b\b\u0000\u0010!*\u0002052\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\"2\u0006\u0010\f\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b\u001d\u00106J/\u0010\u0010\u001a\u00020\r\"\b\b\u0000\u0010&*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060(2\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u00107J2\u0010\u0012\u001a\u00020\r\"\b\b\u0000\u0010&*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060(2\u0006\u0010\f\u001a\u00028\u0000H\u0086\n¢\u0006\u0004\b\u0012\u00107J5\u0010\u0017\u001a\u00020\r\"\b\b\u0000\u0010&*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060(2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0017\u00108J8\u0010\u0012\u001a\u00020\r\"\b\b\u0000\u0010&*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060(2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0086\n¢\u0006\u0004\b\u0012\u00108J:\u0010\u001d\u001a\u00020\r\"\b\b\u0000\u0010&*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060(2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u001d\u00109J\u001e\u0010 \u001a\u00020\r*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00060(H\u0086\b¢\u0006\u0004\b \u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u001d\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006A"}, d2 = {"Lcom/google/protobuf/FileDescriptorSetKt$Dsl;", "", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorSet$Builder;", "_builder", "<init>", "(Lcom/google/protobuf/DescriptorProtos$FileDescriptorSet$Builder;)V", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorSet;", "_build", "()Lcom/google/protobuf/DescriptorProtos$FileDescriptorSet;", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto;", "Lcom/google/protobuf/FileDescriptorSetKt$Dsl$FileProxy;", TmpConstant.PROPERTY_VALUE, "Lkotlin/m;", "addFile", "(Lcom/google/protobuf/kotlin/DslList;Lcom/google/protobuf/DescriptorProtos$FileDescriptorProto;)V", TmpConstant.GROUP_OP_ADD, "plusAssignFile", "plusAssign", "", "values", "addAllFile", "(Lcom/google/protobuf/kotlin/DslList;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllFile", "", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "setFile", "(Lcom/google/protobuf/kotlin/DslList;ILcom/google/protobuf/DescriptorProtos$FileDescriptorProto;)V", TmpConstant.PROPERTY_IDENTIFIER_SET, "clearFile", "(Lcom/google/protobuf/kotlin/DslList;)V", "clear", "T", "Lcom/google/protobuf/ExtensionLite;", "extension", TmpConstant.PROPERTY_IDENTIFIER_GET, "(Lcom/google/protobuf/ExtensionLite;)Ljava/lang/Object;", "E", "", "Lcom/google/protobuf/kotlin/ExtensionList;", "-getRepeatedExtension", "(Lcom/google/protobuf/ExtensionLite;)Lcom/google/protobuf/kotlin/ExtensionList;", "", "contains", "(Lcom/google/protobuf/ExtensionLite;)Z", "(Lcom/google/protobuf/ExtensionLite;)V", "setExtension", "(Lcom/google/protobuf/ExtensionLite;Ljava/lang/Object;)V", "", "(Lcom/google/protobuf/ExtensionLite;Ljava/lang/Comparable;)V", "Lcom/google/protobuf/ByteString;", "(Lcom/google/protobuf/ExtensionLite;Lcom/google/protobuf/ByteString;)V", "Lcom/google/protobuf/MessageLite;", "(Lcom/google/protobuf/ExtensionLite;Lcom/google/protobuf/MessageLite;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;Ljava/lang/Object;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;Ljava/lang/Iterable;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;ILjava/lang/Object;)V", "(Lcom/google/protobuf/kotlin/ExtensionList;)V", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorSet$Builder;", "getFile", "()Lcom/google/protobuf/kotlin/DslList;", "file", "Companion", "FileProxy", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @ProtoDslMarker
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final DescriptorProtos.FileDescriptorSet.Builder _builder;

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/google/protobuf/FileDescriptorSetKt$Dsl$Companion;", "", "()V", "_create", "Lcom/google/protobuf/FileDescriptorSetKt$Dsl;", "builder", "Lcom/google/protobuf/DescriptorProtos$FileDescriptorSet$Builder;", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(DescriptorProtos.FileDescriptorSet.Builder builder) {
                h.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/google/protobuf/FileDescriptorSetKt$Dsl$FileProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "java_kotlin-lite-well_known_protos_kotlin_lite"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class FileProxy extends DslProxy {
            private FileProxy() {
            }
        }

        public /* synthetic */ Dsl(DescriptorProtos.FileDescriptorSet.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: renamed from: -getRepeatedExtension, reason: not valid java name */
        public final /* synthetic */ ExtensionList m446getRepeatedExtension(ExtensionLite extension) {
            h.g(extension, "extension");
            Object extension2 = this._builder.getExtension(extension);
            h.f(extension2, "getExtension(...)");
            return new ExtensionList(extension, (List) extension2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final /* synthetic */ DescriptorProtos.FileDescriptorSet _build() {
            MessageType messagetypeBuild = this._builder.build();
            h.f(messagetypeBuild, "build(...)");
            return (DescriptorProtos.FileDescriptorSet) messagetypeBuild;
        }

        public final /* synthetic */ void add(ExtensionList extensionList, Object value) {
            h.g(extensionList, "<this>");
            h.g(value, "value");
            this._builder.addExtension(extensionList.getExtension(), value);
        }

        public final /* synthetic */ void addAll(ExtensionList extensionList, Iterable values) {
            h.g(extensionList, "<this>");
            h.g(values, "values");
            Iterator it = values.iterator();
            while (it.hasNext()) {
                add(extensionList, it.next());
            }
        }

        public final /* synthetic */ void addAllFile(DslList dslList, Iterable values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            this._builder.addAllFile(values);
        }

        public final /* synthetic */ void addFile(DslList dslList, DescriptorProtos.FileDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.addFile(value);
        }

        public final /* synthetic */ void clear(ExtensionLite extension) {
            h.g(extension, "extension");
            this._builder.clearExtension(extension);
        }

        public final /* synthetic */ void clearFile(DslList dslList) {
            h.g(dslList, "<this>");
            this._builder.clearFile();
        }

        public final /* synthetic */ boolean contains(ExtensionLite extension) {
            h.g(extension, "extension");
            return this._builder.hasExtension(extension);
        }

        public final /* synthetic */ Object get(ExtensionLite extension) {
            h.g(extension, "extension");
            if (extension.isRepeated()) {
                Object obj = get(extension);
                h.e(obj, "null cannot be cast to non-null type T of com.google.protobuf.FileDescriptorSetKt.Dsl.get");
                return obj;
            }
            Object extension2 = this._builder.getExtension(extension);
            h.d(extension2);
            return extension2;
        }

        public final /* synthetic */ DslList getFile() {
            List<DescriptorProtos.FileDescriptorProto> fileList = this._builder.getFileList();
            h.f(fileList, "getFileList(...)");
            return new DslList(fileList);
        }

        public final /* synthetic */ <E> void plusAssign(ExtensionList<E, DescriptorProtos.FileDescriptorSet> extensionList, E value) {
            h.g(extensionList, "<this>");
            h.g(value, "value");
            add(extensionList, value);
        }

        public final /* synthetic */ void plusAssignAllFile(DslList<DescriptorProtos.FileDescriptorProto, FileProxy> dslList, Iterable<DescriptorProtos.FileDescriptorProto> values) {
            h.g(dslList, "<this>");
            h.g(values, "values");
            addAllFile(dslList, values);
        }

        public final /* synthetic */ void plusAssignFile(DslList<DescriptorProtos.FileDescriptorProto, FileProxy> dslList, DescriptorProtos.FileDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            addFile(dslList, value);
        }

        public final /* synthetic */ <T extends Comparable<? super T>> void set(ExtensionLite<DescriptorProtos.FileDescriptorSet, T> extension, T value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final /* synthetic */ void setExtension(ExtensionLite extension, Object value) {
            h.g(extension, "extension");
            h.g(value, "value");
            this._builder.setExtension(extension, value);
        }

        public final /* synthetic */ void setFile(DslList dslList, int i3, DescriptorProtos.FileDescriptorProto value) {
            h.g(dslList, "<this>");
            h.g(value, "value");
            this._builder.setFile(i3, value);
        }

        private Dsl(DescriptorProtos.FileDescriptorSet.Builder builder) {
            this._builder = builder;
        }

        public final /* synthetic */ void clear(ExtensionList<?, DescriptorProtos.FileDescriptorSet> extensionList) {
            h.g(extensionList, "<this>");
            clear(extensionList.getExtension());
        }

        public final /* synthetic */ <E> void plusAssign(ExtensionList<E, DescriptorProtos.FileDescriptorSet> extensionList, Iterable<? extends E> values) {
            h.g(extensionList, "<this>");
            h.g(values, "values");
            addAll(extensionList, values);
        }

        public final /* synthetic */ void set(ExtensionLite<DescriptorProtos.FileDescriptorSet, ByteString> extension, ByteString value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final /* synthetic */ <T extends MessageLite> void set(ExtensionLite<DescriptorProtos.FileDescriptorSet, T> extension, T value) {
            h.g(extension, "extension");
            h.g(value, "value");
            setExtension(extension, value);
        }

        public final /* synthetic */ void set(ExtensionList extensionList, int i3, Object value) {
            h.g(extensionList, "<this>");
            h.g(value, "value");
            this._builder.setExtension(extensionList.getExtension(), i3, value);
        }
    }

    private FileDescriptorSetKt() {
    }
}
