package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class dr1 {
    public static final cr1 Companion = new cr1();

    /* JADX INFO: renamed from: a */
    public final String f6548a;

    /* JADX INFO: renamed from: b */
    public final String f6549b;

    /* JADX INFO: renamed from: c */
    public final long f6550c;

    public /* synthetic */ dr1(long j, int i, String str, String str2) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, br1.f3153a.mo24e());
            throw null;
        }
        this.f6548a = str;
        this.f6549b = str2;
        this.f6550c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr1)) {
            return false;
        }
        dr1 dr1Var = (dr1) obj;
        return z14.m12812k(this.f6548a, dr1Var.f6548a) && z14.m12812k(this.f6549b, dr1Var.f6549b) && this.f6550c == dr1Var.f6550c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6550c) + wv8.m11684c(this.f6548a.hashCode() * 31, this.f6549b, 31);
    }

    public final String toString() {
        return ml1.m7222j(this.f6550c, "CreatedPaymentSession(expiresAt=", ")");
    }
}
