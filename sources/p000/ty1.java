package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = bz1.class)
public final class ty1 extends ry1 {
    public static final sy1 Companion = new sy1();

    /* JADX INFO: renamed from: d */
    public final int f34848d;

    public ty1(int i) {
        this.f34848d = i;
        if (i > 0) {
            return;
        }
        fr2.m3611j(tc5.m10168k(i, "Unit duration must be positive, but was ", " days."));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ty1) {
            return this.f34848d == ((ty1) obj).f34848d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34848d ^ 65536;
    }

    public final String toString() {
        int i = this.f34848d;
        return i % 7 == 0 ? yy1.m12746a(i / 7, "WEEK") : yy1.m12746a(i, "DAY");
    }
}
