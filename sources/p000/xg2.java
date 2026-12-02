package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xg2 {
    public static final wg2 Companion = new wg2();

    /* JADX INFO: renamed from: a */
    public final int f40270a;

    /* JADX INFO: renamed from: b */
    public final Long f40271b;

    /* JADX INFO: renamed from: c */
    public final Long f40272c;

    public /* synthetic */ xg2(int i, int i2, Long l, Long l2) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, vg2.f37016a.mo24e());
            throw null;
        }
        this.f40270a = i2;
        if ((i & 2) == 0) {
            this.f40271b = null;
        } else {
            this.f40271b = l;
        }
        if ((i & 4) == 0) {
            this.f40272c = null;
        } else {
            this.f40272c = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xg2)) {
            return false;
        }
        xg2 xg2Var = (xg2) obj;
        return this.f40270a == xg2Var.f40270a && z14.m12812k(this.f40271b, xg2Var.f40271b) && z14.m12812k(this.f40272c, xg2Var.f40272c);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f40270a) * 31;
        Long l = this.f40271b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f40272c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "EchoMonthSummary(month=" + this.f40270a + ", plays=" + this.f40271b + ", estimatedListeningSeconds=" + this.f40272c + ")";
    }
}
