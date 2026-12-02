package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j42 implements e42 {

    /* JADX INFO: renamed from: i */
    public final float f15677i;

    /* JADX INFO: renamed from: j */
    public final float f15678j;

    /* JADX INFO: renamed from: k */
    public final g13 f15679k;

    public j42(float f, float f2, g13 g13Var) {
        this.f15677i = f;
        this.f15678j = f2;
        this.f15679k = g13Var;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: G */
    public final float mo848G(long j) {
        if (sx8.m9962a(rx8.m9445b(j), 4294967296L)) {
            return this.f15679k.mo3898b(rx8.m9446c(j));
        }
        fr2.m3619r("Only Sp can convert to Px");
        return 0.0f;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        return this.f15677i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j42)) {
            return false;
        }
        j42 j42Var = (j42) obj;
        return Float.compare(this.f15677i, j42Var.f15677i) == 0 && Float.compare(this.f15678j, j42Var.f15678j) == 0 && this.f15679k.equals(j42Var.f15679k);
    }

    public final int hashCode() {
        return this.f15679k.hashCode() + ml1.m7213a(this.f15678j, Float.hashCode(this.f15677i) * 31, 31);
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        return this.f15678j;
    }

    public final String toString() {
        StringBuilder sbM7227o = ml1.m7227o("DensityWithConverter(density=", this.f15677i, ", fontScale=", this.f15678j, ", converter=");
        sbM7227o.append(this.f15679k);
        sbM7227o.append(")");
        return sbM7227o.toString();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: v */
    public final long mo860v(float f) {
        return qu4.m8963s(this.f15679k.mo3897a(f), 4294967296L);
    }
}
