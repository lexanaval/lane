package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tp4 {

    /* JADX INFO: renamed from: a */
    public final long f34485a;

    /* JADX INFO: renamed from: b */
    public final String f34486b;

    public tp4(long j, String str) {
        this.f34485a = j;
        this.f34486b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tp4)) {
            return false;
        }
        tp4 tp4Var = (tp4) obj;
        return this.f34485a == tp4Var.f34485a && this.f34486b.equals(tp4Var.f34486b);
    }

    public final int hashCode() {
        return this.f34486b.hashCode() + (Long.hashCode(this.f34485a) * 31);
    }

    public final String toString() {
        return "ListenDeliveryDeadline(remainingMs=" + this.f34485a + ", expiryCode=" + this.f34486b + ")";
    }
}
