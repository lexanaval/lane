package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u29 {

    /* JADX INFO: renamed from: a */
    public final b45 f35028a;

    /* JADX INFO: renamed from: b */
    public final String f35029b;

    public u29(b45 b45Var, String str) {
        b45Var.getClass();
        str.getClass();
        this.f35028a = b45Var;
        this.f35029b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u29)) {
            return false;
        }
        u29 u29Var = (u29) obj;
        return z14.m12812k(this.f35028a, u29Var.f35028a) && z14.m12812k(this.f35029b, u29Var.f35029b);
    }

    public final int hashCode() {
        return this.f35029b.hashCode() + (this.f35028a.hashCode() * 31);
    }

    public final String toString() {
        return "ConfirmedAttachment(media=" + this.f35028a + ", url=" + this.f35029b + ")";
    }
}
