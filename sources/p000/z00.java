package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class z00 {
    public static final y00 Companion = new y00();

    /* JADX INFO: renamed from: a */
    public final w00 f42558a;

    /* JADX INFO: renamed from: b */
    public final long f42559b;

    static {
        qe9 qe9Var = re9.Companion;
    }

    public /* synthetic */ z00(int i, w00 w00Var, long j) {
        if (2 != (i & 2)) {
            s85.m9651F(i, 2, x00.f39492a.mo24e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f42558a = null;
        } else {
            this.f42558a = w00Var;
        }
        this.f42559b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z00)) {
            return false;
        }
        z00 z00Var = (z00) obj;
        return z14.m12812k(this.f42558a, z00Var.f42558a) && this.f42559b == z00Var.f42559b;
    }

    public final int hashCode() {
        w00 w00Var = this.f42558a;
        return Long.hashCode(this.f42559b) + ((w00Var == null ? 0 : w00Var.hashCode()) * 31);
    }

    public final String toString() {
        return "ArtistCandleStateResponse(candle=" + this.f42558a + ", totalCandles=" + this.f42559b + ")";
    }
}
