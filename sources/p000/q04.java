package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class q04 implements Iterable, s64 {

    /* JADX INFO: renamed from: i */
    public final int f28185i;

    /* JADX INFO: renamed from: j */
    public final int f28186j;

    /* JADX INFO: renamed from: k */
    public final int f28187k;

    public q04(int i, int i2, int i3) {
        if (i3 == 0) {
            fr2.m3618q("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            fr2.m3618q("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.f28185i = i;
        this.f28186j = xo4.m12280o(i, i2, i3);
        this.f28187k = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q04)) {
            return false;
        }
        if (isEmpty() && ((q04) obj).isEmpty()) {
            return true;
        }
        q04 q04Var = (q04) obj;
        return this.f28185i == q04Var.f28185i && this.f28186j == q04Var.f28186j && this.f28187k == q04Var.f28187k;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f28185i * 31) + this.f28186j) * 31) + this.f28187k;
    }

    public boolean isEmpty() {
        int i = this.f28186j;
        int i2 = this.f28187k;
        int i3 = this.f28185i;
        if (i2 > 0) {
            return i3 > i;
        }
        return i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new r04(this.f28185i, this.f28186j, this.f28187k);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.f28186j;
        int i2 = this.f28187k;
        int i3 = this.f28185i;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
