package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gc0 {

    /* JADX INFO: renamed from: a */
    public final String f10838a;

    /* JADX INFO: renamed from: b */
    public final qq7 f10839b;

    public gc0(String str, qq7 qq7Var) {
        qq7Var.getClass();
        this.f10838a = str;
        this.f10839b = qq7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gc0)) {
            return false;
        }
        gc0 gc0Var = (gc0) obj;
        return z14.m12812k(this.f10838a, gc0Var.f10838a) && z14.m12812k(this.f10839b, gc0Var.f10839b);
    }

    public final int hashCode() {
        String str = this.f10838a;
        return this.f10839b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "RefreshOutcome(sessionKey=" + this.f10838a + ", result=" + this.f10839b + ")";
    }
}
