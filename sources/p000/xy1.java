package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48(with = py8.class)
public final class xy1 extends yy1 {
    public static final wy1 Companion = new wy1();

    /* JADX INFO: renamed from: d */
    public final long f41052d;

    /* JADX INFO: renamed from: e */
    public final String f41053e;

    /* JADX INFO: renamed from: f */
    public final long f41054f;

    public xy1(long j) {
        this.f41052d = j;
        if (j <= 0) {
            fr2.m3611j(ml1.m7222j(j, "Unit duration must be positive, but was ", " ns."));
            throw null;
        }
        if (j % 3600000000000L == 0) {
            this.f41053e = "HOUR";
            this.f41054f = j / 3600000000000L;
            return;
        }
        if (j % 60000000000L == 0) {
            this.f41053e = "MINUTE";
            this.f41054f = j / 60000000000L;
            return;
        }
        if (j % 1000000000 == 0) {
            this.f41053e = "SECOND";
            this.f41054f = j / 1000000000;
        } else if (j % 1000000 == 0) {
            this.f41053e = "MILLISECOND";
            this.f41054f = j / 1000000;
        } else if (j % 1000 == 0) {
            this.f41053e = "MICROSECOND";
            this.f41054f = j / 1000;
        } else {
            this.f41053e = "NANOSECOND";
            this.f41054f = j;
        }
    }

    /* JADX INFO: renamed from: b */
    public final xy1 m12348b(int i) {
        return new xy1(Math.multiplyExact(this.f41052d, i));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xy1) {
            return this.f41052d == ((xy1) obj).f41052d;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f41052d;
        return ((int) j) ^ ((int) (j >> 32));
    }

    public final String toString() {
        String str = this.f41053e;
        str.getClass();
        long j = this.f41054f;
        if (j == 1) {
            return str;
        }
        return j + '-' + str;
    }
}
