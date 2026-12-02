package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class n61 {
    public static final m61 Companion = new m61();

    /* JADX INFO: renamed from: a */
    public final long f23322a;

    /* JADX INFO: renamed from: b */
    public final String f23323b;

    public /* synthetic */ n61(long j, int i, String str) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, l61.f19197a.mo24e());
            throw null;
        }
        this.f23322a = j;
        this.f23323b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n61)) {
            return false;
        }
        n61 n61Var = (n61) obj;
        return this.f23322a == n61Var.f23322a && z14.m12812k(this.f23323b, n61Var.f23323b);
    }

    public final int hashCode() {
        return this.f23323b.hashCode() + (Long.hashCode(this.f23322a) * 31);
    }

    public final String toString() {
        return "CancelPremiumRenewalRequest(expectedRevision=" + this.f23322a + ", requestId=" + this.f23323b + ")";
    }

    public n61(long j, String str) {
        this.f23322a = j;
        this.f23323b = str;
    }
}
