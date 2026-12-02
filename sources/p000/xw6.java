package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xw6 {
    public static final ww6 Companion = new ww6();

    /* JADX INFO: renamed from: a */
    public final long f40990a;

    /* JADX INFO: renamed from: b */
    public final long f40991b;

    /* JADX INFO: renamed from: c */
    public final long f40992c;

    public /* synthetic */ xw6(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, vw6.f37712a.mo24e());
            throw null;
        }
        this.f40990a = j;
        if ((i & 2) == 0) {
            this.f40991b = 0L;
        } else {
            this.f40991b = j2;
        }
        if ((i & 4) == 0) {
            this.f40992c = 0L;
        } else {
            this.f40992c = j3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xw6)) {
            return false;
        }
        xw6 xw6Var = (xw6) obj;
        return this.f40990a == xw6Var.f40990a && this.f40991b == xw6Var.f40991b && this.f40992c == xw6Var.f40992c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f40992c) + tc5.m10161d(Long.hashCode(this.f40990a) * 31, 31, this.f40991b);
    }

    public final String toString() {
        StringBuilder sbM10176s = tc5.m10176s(this.f40990a, "PremiumActivationRecord(confirmedExpiresAt=", ", celebratedExpiresAt=");
        sbM10176s.append(this.f40991b);
        sbM10176s.append(", pendingExpiresAt=");
        sbM10176s.append(this.f40992c);
        sbM10176s.append(")");
        return sbM10176s.toString();
    }

    public xw6(long j, long j2, long j3) {
        this.f40990a = j;
        this.f40991b = j2;
        this.f40992c = j3;
    }

    public /* synthetic */ xw6(long j) {
        this(j, 0L, 0L);
    }
}
