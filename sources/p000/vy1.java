package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = yb5.class)
public final class vy1 extends ry1 {
    public static final uy1 Companion = new uy1();

    /* JADX INFO: renamed from: d */
    public final int f37809d;

    public vy1(int i) {
        this.f37809d = i;
        if (i > 0) {
            return;
        }
        fr2.m3611j(tc5.m10168k(i, "Unit duration must be positive, but was ", " months."));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vy1) {
            return this.f37809d == ((vy1) obj).f37809d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f37809d ^ 131072;
    }

    public final String toString() {
        int i = this.f37809d;
        if (i % 1200 == 0) {
            return yy1.m12746a(i / 1200, "CENTURY");
        }
        if (i % 12 == 0) {
            return yy1.m12746a(i / 12, "YEAR");
        }
        return i % 3 == 0 ? yy1.m12746a(i / 3, "QUARTER") : yy1.m12746a(i, "MONTH");
    }
}
