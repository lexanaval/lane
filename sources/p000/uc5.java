package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uc5 {

    /* JADX INFO: renamed from: a */
    public final long f35412a;

    /* JADX INFO: renamed from: b */
    public final long f35413b;

    public uc5(long j, long j2) {
        this.f35412a = j;
        this.f35413b = j2;
    }

    /* JADX INFO: renamed from: a */
    public final uc5 m10671a(uc5 uc5Var) {
        return new uc5(nq5.m7695g(this.f35412a, uc5Var.f35412a), Math.max(this.f35413b, uc5Var.f35413b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc5)) {
            return false;
        }
        uc5 uc5Var = (uc5) obj;
        return nq5.m7691c(this.f35412a, uc5Var.f35412a) && this.f35413b == uc5Var.f35413b;
    }

    public final int hashCode() {
        return ((Long.hashCode(this.f35413b) + (Long.hashCode(this.f35412a) * 31)) * 31) + 1237;
    }

    public final String toString() {
        StringBuilder sbM10177t = tc5.m10177t(this.f35413b, "MouseWheelScrollDelta(value=", nq5.m7697i(this.f35412a), ", timeMillis=");
        sbM10177t.append(", shouldApplyImmediately=false)");
        return sbM10177t.toString();
    }
}
