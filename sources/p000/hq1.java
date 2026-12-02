package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class hq1 {
    public static final gq1 Companion = new gq1();

    /* JADX INFO: renamed from: a */
    public final String f13193a;

    public /* synthetic */ hq1(int i, String str) {
        if (1 == (i & 1)) {
            this.f13193a = str;
        } else {
            s85.m9651F(i, 1, fq1.f9797a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hq1) && z14.m12812k(this.f13193a, ((hq1) obj).f13193a);
    }

    public final int hashCode() {
        return this.f13193a.hashCode();
    }

    public final String toString() {
        return ml1.m7224l("CreatePremiumPaymentSessionRequest(plan=", this.f13193a, ")");
    }

    public hq1(String str) {
        str.getClass();
        this.f13193a = str;
    }
}
