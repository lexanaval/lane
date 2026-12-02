package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class if0 {

    /* JADX INFO: renamed from: a */
    public final da5 f14459a;

    /* JADX INFO: renamed from: b */
    public final ag0 f14460b;

    public if0(da5 da5Var, ag0 ag0Var) {
        this.f14459a = da5Var;
        this.f14460b = ag0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof if0) {
            if0 if0Var = (if0) obj;
            if (this.f14459a != if0Var.f14459a) {
                return false;
            }
            Object obj2 = u37.f35054i;
            if (obj2.equals(obj2) && this.f14460b.equals(if0Var.f14460b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((1000003 * 1000003) ^ this.f14459a.hashCode()) * 1000003) ^ u37.f35054i.hashCode()) * 1000003) ^ this.f14460b.hashCode()) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f14459a + ", priority=" + u37.f35054i + ", productData=" + this.f14460b + ", eventContext=null}";
    }
}
