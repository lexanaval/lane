package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t81 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final int f33525i;

    /* JADX INFO: renamed from: j */
    public boolean f33526j;

    /* JADX INFO: renamed from: k */
    public int f33527k;

    public t81(char c, char c2) {
        this.f33525i = c2;
        boolean z = c <= c2;
        this.f33526j = z;
        this.f33527k = z ? c : c2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f33526j;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f33527k;
        if (i != this.f33525i) {
            this.f33527k = i + 1;
        } else {
            if (!this.f33526j) {
                bf2.m1136e();
                return null;
            }
            this.f33526j = false;
        }
        return Character.valueOf((char) i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
