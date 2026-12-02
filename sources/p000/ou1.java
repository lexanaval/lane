package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ou1 {

    /* JADX INFO: renamed from: a */
    public final qd7 f26273a;

    /* JADX INFO: renamed from: b */
    public final boolean f26274b;

    public ou1(qd7 qd7Var, boolean z) {
        this.f26273a = qd7Var;
        this.f26274b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ou1) {
            ou1 ou1Var = (ou1) obj;
            if (ou1Var.f26273a.equals(this.f26273a) && ou1Var.f26274b == this.f26274b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f26273a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f26274b).hashCode();
    }
}
