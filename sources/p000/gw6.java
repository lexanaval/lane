package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class gw6 extends r48 {
    public static final fw6 Companion = new fw6();

    /* JADX INFO: renamed from: a */
    public final long f11883a;

    /* JADX INFO: renamed from: b */
    public final boolean f11884b;

    public gw6(int i, long j, boolean z) {
        if (1 != (i & 1)) {
            s85.m9651F(i, 1, ew6.f8502a.mo24e());
            throw null;
        }
        this.f11883a = j;
        if ((i & 2) == 0) {
            this.f11884b = true;
        } else {
            this.f11884b = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gw6)) {
            return false;
        }
        gw6 gw6Var = (gw6) obj;
        return this.f11883a == gw6Var.f11883a && this.f11884b == gw6Var.f11884b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f11884b) + (Long.hashCode(this.f11883a) * 31);
    }

    public final String toString() {
        return "PremiumActivatedEvent(expirationDate=" + this.f11883a + ", isPremium=" + this.f11884b + ")";
    }
}
