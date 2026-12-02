package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yy8 implements Comparable {

    /* JADX INFO: renamed from: i */
    public final long f42536i;

    public /* synthetic */ yy8(long j) {
        this.f42536i = j;
    }

    /* JADX INFO: renamed from: a */
    public static long m12773a(long j) {
        return ((j - 1) | 1) == Long.MAX_VALUE ? re2.m9265k(qu4.m8960p(j)) : qu4.m8967w(vb5.m10982b(), j);
    }

    /* JADX INFO: renamed from: b */
    public static final long m12774b(long j, long j2) {
        int i = vb5.f36832b;
        if (((j2 - 1) | 1) != Long.MAX_VALUE) {
            return ((j - 1) | 1) == Long.MAX_VALUE ? qu4.m8960p(j) : qu4.m8967w(j, j2);
        }
        if (j != j2) {
            return re2.m9265k(qu4.m8960p(j2));
        }
        C0769up c0769up = re2.f30351j;
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    public final yy8 m12775c(long j) {
        int i = vb5.f36832b;
        return new yy8(qu4.m8966v(this.f42536i, j));
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        yy8 yy8Var = (yy8) obj;
        yy8Var.getClass();
        return re2.m9257c(m12774b(this.f42536i, yy8Var.f42536i), 0L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yy8) {
            return this.f42536i == ((yy8) obj).f42536i;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f42536i);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.f42536i + ')';
    }
}
