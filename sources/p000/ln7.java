package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ln7 {

    /* JADX INFO: renamed from: a */
    public final String f20098a;

    /* JADX INFO: renamed from: b */
    public final boolean f20099b;

    public ln7(String str, boolean z) {
        this.f20098a = str;
        this.f20099b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ln7)) {
            return false;
        }
        ln7 ln7Var = (ln7) obj;
        return z14.m12812k(this.f20098a, ln7Var.f20098a) && this.f20099b == ln7Var.f20099b;
    }

    public final int hashCode() {
        String str = this.f20098a;
        return Boolean.hashCode(this.f20099b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "ReportSignature(trackId=" + this.f20098a + ", isPaused=" + this.f20099b + ")";
    }
}
