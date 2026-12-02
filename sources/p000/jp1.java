package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jp1 {

    /* JADX INFO: renamed from: a */
    public final na4 f16576a;

    /* JADX INFO: renamed from: b */
    public final na4 f16577b;

    /* JADX INFO: renamed from: c */
    public final na4 f16578c;

    public jp1(na4 na4Var, na4 na4Var2, na4 na4Var3) {
        this.f16576a = na4Var;
        this.f16577b = na4Var2;
        this.f16578c = na4Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp1)) {
            return false;
        }
        jp1 jp1Var = (jp1) obj;
        return this.f16576a.equals(jp1Var.f16576a) && this.f16577b.equals(jp1Var.f16577b) && this.f16578c.equals(jp1Var.f16578c);
    }

    public final int hashCode() {
        return this.f16578c.hashCode() + ((this.f16577b.hashCode() + (this.f16576a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CoverLights(material=" + this.f16576a + ", key=" + this.f16577b + ", counter=" + this.f16578c + ")";
    }
}
