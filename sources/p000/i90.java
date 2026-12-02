package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i90 {

    /* JADX INFO: renamed from: a */
    public final String f14087a;

    /* JADX INFO: renamed from: b */
    public final n99 f14088b;

    public i90(String str, n99 n99Var) {
        this.f14087a = str;
        this.f14088b = n99Var;
        if (nl8.m7654p0(str)) {
            fr2.m3618q("Name can't be blank");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i90)) {
            return false;
        }
        i90 i90Var = (i90) obj;
        return this.f14087a.equals(i90Var.f14087a) && this.f14088b.equals(i90Var.f14088b);
    }

    public final int hashCode() {
        return this.f14088b.hashCode() + (this.f14087a.hashCode() * 31);
    }

    public final String toString() {
        return "AttributeKey: ".concat(this.f14087a);
    }
}
