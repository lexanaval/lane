package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class rj0 {
    public static final qj0 Companion = new qj0();

    /* JADX INFO: renamed from: a */
    public final String f30627a;

    /* JADX INFO: renamed from: b */
    public final long f30628b;

    public /* synthetic */ rj0(long j, int i, String str) {
        if (3 != (i & 3)) {
            s85.m9651F(i, 3, pj0.f27366a.mo24e());
            throw null;
        }
        this.f30627a = str;
        this.f30628b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj0)) {
            return false;
        }
        rj0 rj0Var = (rj0) obj;
        return z14.m12812k(this.f30627a, rj0Var.f30627a) && this.f30628b == rj0Var.f30628b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f30628b) + (this.f30627a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f30628b, "BadgeAwardAcknowledgement(awardId=", this.f30627a, ", acknowledgedAt=");
        sbM10177t.append(")");
        return sbM10177t.toString();
    }
}
