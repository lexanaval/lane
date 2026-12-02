package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kn7 {

    /* JADX INFO: renamed from: a */
    public final qg2 f18322a;

    /* JADX INFO: renamed from: b */
    public final qq7 f18323b;

    public kn7(qg2 qg2Var, qq7 qq7Var) {
        qg2Var.getClass();
        this.f18322a = qg2Var;
        this.f18323b = qq7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kn7)) {
            return false;
        }
        kn7 kn7Var = (kn7) obj;
        return this.f18322a == kn7Var.f18322a && this.f18323b.equals(kn7Var.f18323b);
    }

    public final int hashCode() {
        return this.f18323b.hashCode() + (this.f18322a.hashCode() * 31);
    }

    public final String toString() {
        return "ReportOutcome(step=" + this.f18322a + ", result=" + this.f18323b + ")";
    }
}
