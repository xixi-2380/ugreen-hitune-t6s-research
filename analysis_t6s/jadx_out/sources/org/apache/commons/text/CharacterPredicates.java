package org.apache.commons.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public enum CharacterPredicates {
    LETTERS { // from class: org.apache.commons.text.CharacterPredicates.1
        @Override // org.apache.commons.text.CharacterPredicates
        public boolean test(int i3) {
            return Character.isLetter(i3);
        }
    },
    DIGITS { // from class: org.apache.commons.text.CharacterPredicates.2
        @Override // org.apache.commons.text.CharacterPredicates
        public boolean test(int i3) {
            return Character.isDigit(i3);
        }
    },
    ARABIC_NUMERALS { // from class: org.apache.commons.text.CharacterPredicates.3
        @Override // org.apache.commons.text.CharacterPredicates
        public boolean test(int i3) {
            return i3 >= 48 && i3 <= 57;
        }
    },
    ASCII_LOWERCASE_LETTERS { // from class: org.apache.commons.text.CharacterPredicates.4
        @Override // org.apache.commons.text.CharacterPredicates
        public boolean test(int i3) {
            return i3 >= 97 && i3 <= 122;
        }
    },
    ASCII_UPPERCASE_LETTERS { // from class: org.apache.commons.text.CharacterPredicates.5
        @Override // org.apache.commons.text.CharacterPredicates
        public boolean test(int i3) {
            return i3 >= 65 && i3 <= 90;
        }
    },
    ASCII_LETTERS { // from class: org.apache.commons.text.CharacterPredicates.6
        @Override // org.apache.commons.text.CharacterPredicates
        public boolean test(int i3) {
            return CharacterPredicates.ASCII_LOWERCASE_LETTERS.test(i3) || CharacterPredicates.ASCII_UPPERCASE_LETTERS.test(i3);
        }
    },
    ASCII_ALPHA_NUMERALS { // from class: org.apache.commons.text.CharacterPredicates.7
        @Override // org.apache.commons.text.CharacterPredicates
        public boolean test(int i3) {
            return CharacterPredicates.ASCII_LOWERCASE_LETTERS.test(i3) || CharacterPredicates.ASCII_UPPERCASE_LETTERS.test(i3) || CharacterPredicates.ARABIC_NUMERALS.test(i3);
        }
    };

    public abstract /* synthetic */ boolean test(int i3);
}
