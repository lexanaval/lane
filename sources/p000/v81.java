package p000;

import java.text.CharacterIterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v81 implements CharacterIterator {

    /* JADX INFO: renamed from: i */
    public final CharSequence f36744i;

    /* JADX INFO: renamed from: j */
    public final int f36745j;

    /* JADX INFO: renamed from: k */
    public int f36746k = 0;

    public v81(CharSequence charSequence, int i) {
        this.f36744i = charSequence;
        this.f36745j = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.f36746k;
        if (i == this.f36745j) {
            return (char) 65535;
        }
        return this.f36744i.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f36746k = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f36745j;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f36746k;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.f36745j;
        if (i == 0) {
            this.f36746k = i;
            return (char) 65535;
        }
        int i2 = i - 1;
        this.f36746k = i2;
        return this.f36744i.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.f36746k + 1;
        this.f36746k = i;
        int i2 = this.f36745j;
        if (i < i2) {
            return this.f36744i.charAt(i);
        }
        this.f36746k = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.f36746k;
        if (i <= 0) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.f36746k = i2;
        return this.f36744i.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.f36745j || i < 0) {
            fr2.m3618q("invalid position");
            return (char) 0;
        }
        this.f36746k = i;
        return current();
    }
}
