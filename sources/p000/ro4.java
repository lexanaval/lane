package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ro4 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final CharSequence f30878i;

    /* JADX INFO: renamed from: j */
    public byte f30879j;

    /* JADX INFO: renamed from: k */
    public int f30880k;

    /* JADX INFO: renamed from: l */
    public int f30881l;

    /* JADX INFO: renamed from: m */
    public int f30882m;

    public ro4(CharSequence charSequence) {
        this.f30878i = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        byte b = this.f30879j;
        if (b != 0) {
            return b == 1;
        }
        if (this.f30882m < 0) {
            this.f30879j = (byte) 2;
            return false;
        }
        CharSequence charSequence = this.f30878i;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.f30880k; i3 < length2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i3 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i3;
                this.f30879j = (byte) 1;
                this.f30882m = i;
                this.f30881l = length;
                return true;
            }
        }
        i = -1;
        this.f30879j = (byte) 1;
        this.f30882m = i;
        this.f30881l = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            bf2.m1136e();
            return null;
        }
        this.f30879j = (byte) 0;
        int i = this.f30881l;
        int i2 = this.f30880k;
        this.f30880k = this.f30882m + i;
        return this.f30878i.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
