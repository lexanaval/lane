package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a51 {

    /* JADX INFO: renamed from: a */
    public final rw8 f165a;

    public a51(rw8 rw8Var) {
        this.f165a = rw8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a51)) {
            return false;
        }
        rw8 rw8Var = this.f165a;
        C0699st c0699st = rw8Var.f31251a;
        rw8 rw8Var2 = ((a51) obj).f165a;
        return z14.m12812k(c0699st, rw8Var2.f31251a) && rw8Var.f31252b.m7015d(rw8Var2.f31252b) && z14.m12812k(rw8Var.f31253c, rw8Var2.f31253c) && rw8Var.f31254d == rw8Var2.f31254d && rw8Var.f31255e == rw8Var2.f31255e && rw8Var.f31256f == rw8Var2.f31256f && z14.m12812k(rw8Var.f31257g, rw8Var2.f31257g) && rw8Var.f31258h == rw8Var2.f31258h && rw8Var.f31259i == rw8Var2.f31259i && nl1.m7597b(rw8Var.f31260j, rw8Var2.f31260j);
    }

    public final int hashCode() {
        rw8 rw8Var = this.f165a;
        int iHashCode = rw8Var.f31251a.hashCode() * 31;
        lx8 lx8Var = rw8Var.f31252b;
        ff8 ff8Var = lx8Var.f20533a;
        long j = ff8Var.f9317b;
        sx8[] sx8VarArr = rx8.f31289b;
        int iHashCode2 = Long.hashCode(j) * 31;
        p13 p13Var = ff8Var.f9318c;
        int i = (iHashCode2 + (p13Var != null ? p13Var.f26607i : 0)) * 31;
        j13 j13Var = ff8Var.f9319d;
        int iHashCode3 = (i + (j13Var != null ? Integer.hashCode(j13Var.f15492a) : 0)) * 31;
        k13 k13Var = ff8Var.f9320e;
        int iHashCode4 = (iHashCode3 + (k13Var != null ? Integer.hashCode(k13Var.f17131a) : 0)) * 31;
        k03 k03Var = ff8Var.f9321f;
        int iHashCode5 = (iHashCode4 + (k03Var != null ? k03Var.hashCode() : 0)) * 31;
        String str = ff8Var.f9322g;
        int iM10161d = tc5.m10161d((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, ff8Var.f9323h);
        kv0 kv0Var = ff8Var.f9324i;
        int iHashCode6 = (iM10161d + (kv0Var != null ? Float.hashCode(kv0Var.f18612a) : 0)) * 31;
        ew8 ew8Var = ff8Var.f9325j;
        int iHashCode7 = (iHashCode6 + (ew8Var != null ? ew8Var.hashCode() : 0)) * 31;
        bt4 bt4Var = ff8Var.f9326k;
        int iHashCode8 = (iHashCode7 + (bt4Var != null ? bt4Var.f3228i.hashCode() : 0)) * 31;
        long j2 = ff8Var.f9327l;
        int i2 = bc1.f2456j;
        int iM10161d2 = tc5.m10161d(iHashCode8, 31, j2);
        c56 c56Var = ff8Var.f9330o;
        int iHashCode9 = (lx8Var.f20534b.hashCode() + ((iM10161d2 + (c56Var != null ? c56Var.hashCode() : 0)) * 31)) * 31;
        j56 j56Var = lx8Var.f20535c;
        return Long.hashCode(rw8Var.f31260j) + ((rw8Var.f31259i.hashCode() + ((rw8Var.f31258h.hashCode() + ((rw8Var.f31257g.hashCode() + tc5.m10160c(rw8Var.f31256f, wv8.m11683b((wv8.m11682a((iHashCode9 + (j56Var != null ? j56Var.hashCode() : 0) + iHashCode) * 31, 31, rw8Var.f31253c) + rw8Var.f31254d) * 31, 31, rw8Var.f31255e), 31)) * 31)) * 31)) * 31);
    }
}
