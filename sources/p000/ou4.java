package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ou4 implements Iterator, s64 {

    /* JADX INFO: renamed from: i */
    public final long f26284i;

    /* JADX INFO: renamed from: j */
    public boolean f26285j;

    /* JADX INFO: renamed from: k */
    public long f26286k;

    public ou4(long j, long j2) {
        this.f26284i = j2;
        boolean z = j <= j2;
        this.f26285j = z;
        this.f26286k = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f26285j;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.f26286k;
        if (j != this.f26284i) {
            this.f26286k = 1 + j;
        } else {
            if (!this.f26285j) {
                bf2.m1136e();
                return null;
            }
            this.f26285j = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
