package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t04 {

    /* JADX INFO: renamed from: e */
    public static final t04 f33179e = new t04(0, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    public final int f33180a;

    /* JADX INFO: renamed from: b */
    public final int f33181b;

    /* JADX INFO: renamed from: c */
    public final int f33182c;

    /* JADX INFO: renamed from: d */
    public final int f33183d;

    public t04(int i, int i2, int i3, int i4) {
        this.f33180a = i;
        this.f33181b = i2;
        this.f33182c = i3;
        this.f33183d = i4;
    }

    /* JADX INFO: renamed from: a */
    public final long m9989a() {
        return (((long) ((m9992d() / 2) + this.f33180a)) << 32) | (((long) ((m9990b() / 2) + this.f33181b)) & 4294967295L);
    }

    /* JADX INFO: renamed from: b */
    public final int m9990b() {
        return this.f33183d - this.f33181b;
    }

    /* JADX INFO: renamed from: c */
    public final long m9991c() {
        return (((long) this.f33180a) << 32) | (((long) this.f33181b) & 4294967295L);
    }

    /* JADX INFO: renamed from: d */
    public final int m9992d() {
        return this.f33182c - this.f33180a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t04)) {
            return false;
        }
        t04 t04Var = (t04) obj;
        return this.f33180a == t04Var.f33180a && this.f33181b == t04Var.f33181b && this.f33182c == t04Var.f33182c && this.f33183d == t04Var.f33183d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f33183d) + tc5.m10160c(this.f33182c, tc5.m10160c(this.f33181b, Integer.hashCode(this.f33180a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM10178u = tc5.m10178u("IntRect.fromLTRB(", this.f33180a, ", ", this.f33181b, ", ");
        sbM10178u.append(this.f33182c);
        sbM10178u.append(", ");
        sbM10178u.append(this.f33183d);
        sbM10178u.append(")");
        return sbM10178u.toString();
    }
}
