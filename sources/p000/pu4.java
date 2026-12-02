package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pu4 implements Iterable, s64 {

    /* JADX INFO: renamed from: i */
    public final long f27888i;

    /* JADX INFO: renamed from: j */
    public final long f27889j;

    public pu4(long j, long j2) {
        this.f27888i = j;
        if (j < j2) {
            j2 -= 0 < 0 ? 1L : 0L;
        }
        this.f27889j = j2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pu4)) {
            return false;
        }
        if (isEmpty() && ((pu4) obj).isEmpty()) {
            return true;
        }
        pu4 pu4Var = (pu4) obj;
        return this.f27888i == pu4Var.f27888i && this.f27889j == pu4Var.f27889j;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return Long.hashCode(this.f27889j) + (Long.hashCode(this.f27888i) * 31);
    }

    public final boolean isEmpty() {
        return this.f27888i > this.f27889j;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ou4(this.f27888i, this.f27889j);
    }

    public final String toString() {
        return this.f27888i + ".." + this.f27889j;
    }
}
