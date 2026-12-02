package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class bq0 {
    public static final aq0 Companion = new aq0();

    /* JADX INFO: renamed from: a */
    public final boolean f3114a;

    /* JADX INFO: renamed from: b */
    public final boolean f3115b;

    /* JADX INFO: renamed from: c */
    public final double f3116c;

    public /* synthetic */ bq0(int i, boolean z, boolean z2, double d) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, zp0.f43702a.mo24e());
            throw null;
        }
        this.f3114a = z;
        this.f3115b = z2;
        this.f3116c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bq0)) {
            return false;
        }
        bq0 bq0Var = (bq0) obj;
        return this.f3114a == bq0Var.f3114a && this.f3115b == bq0Var.f3115b && Double.compare(this.f3116c, bq0Var.f3116c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f3116c) + wv8.m11683b(Boolean.hashCode(this.f3114a) * 31, 31, this.f3115b);
    }

    public final String toString() {
        return "BadgeInteraction(orbit=" + this.f3114a + ", zoom=" + this.f3115b + ", autoRotateDegreesPerSecond=" + this.f3116c + ")";
    }
}
