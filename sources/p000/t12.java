package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t12 {

    /* JADX INFO: renamed from: a */
    public final String f33219a;

    /* JADX INFO: renamed from: b */
    public final String f33220b;

    /* JADX INFO: renamed from: c */
    public final p51 f33221c;

    public t12(String str, String str2, p51 p51Var) {
        str.getClass();
        str2.getClass();
        p51Var.getClass();
        this.f33219a = str;
        this.f33220b = str2;
        this.f33221c = p51Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t12)) {
            return false;
        }
        t12 t12Var = (t12) obj;
        return z14.m12812k(this.f33219a, t12Var.f33219a) && z14.m12812k(this.f33220b, t12Var.f33220b) && z14.m12812k(this.f33221c, t12Var.f33221c);
    }

    public final int hashCode() {
        return this.f33221c.hashCode() + wv8.m11684c(this.f33219a.hashCode() * 31, this.f33220b, 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("MemorySnapshot(ownerKey=", this.f33219a, ", variantKey=", this.f33220b, ", snapshot=");
        sbM7228p.append(this.f33221c);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
