package com.google.common.hash;

import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
enum Hashing$ChecksumType implements l {
    CRC_32("Hashing.crc32()") { // from class: com.google.common.hash.Hashing$ChecksumType.1
        @Override // com.google.common.hash.Hashing$ChecksumType, com.google.common.base.C
        public Checksum get() {
            return new CRC32();
        }
    },
    ADLER_32("Hashing.adler32()") { // from class: com.google.common.hash.Hashing$ChecksumType.2
        @Override // com.google.common.hash.Hashing$ChecksumType, com.google.common.base.C
        public Checksum get() {
            return new Adler32();
        }
    };

    public final h hashFunction;

    @Override // com.google.common.base.C
    public abstract /* synthetic */ Object get();

    Hashing$ChecksumType(String str) {
        this.hashFunction = new ChecksumHashFunction(this, 32, str);
    }
}
