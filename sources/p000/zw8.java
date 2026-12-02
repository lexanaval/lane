package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zw8 {

    /* JADX INFO: renamed from: a */
    public final j03 f44034a;

    /* JADX INFO: renamed from: b */
    public final e42 f44035b;

    /* JADX INFO: renamed from: c */
    public final ce4 f44036c;

    /* JADX INFO: renamed from: d */
    public final j05 f44037d;

    public zw8(j03 j03Var, e42 e42Var, ce4 ce4Var, int i) {
        this.f44034a = j03Var;
        this.f44035b = e42Var;
        this.f44036c = ce4Var;
        this.f44037d = i > 0 ? new j05(i) : null;
    }

    /* JADX INFO: renamed from: a */
    public static sw8 m13149a(zw8 zw8Var, String str, lx8 lx8Var, long j, ce4 ce4Var, h42 h42Var, int i) {
        boolean z = true;
        if ((i & 8) == 0) {
            z = false;
        }
        int i2 = (i & 16) != 0 ? Integer.MAX_VALUE : 1;
        long jM8072b = (i & 32) != 0 ? ol1.m8072b(0, 0, 0, 0, 15) : j;
        ce4 ce4Var2 = (i & 64) != 0 ? zw8Var.f44036c : ce4Var;
        e42 e42Var = (i & 128) != 0 ? zw8Var.f44035b : h42Var;
        j03 j03Var = zw8Var.f44034a;
        zw8Var.getClass();
        return m13150b(zw8Var, new C0699st(str), lx8Var, 1, z, i2, jM8072b, ce4Var2, e42Var, j03Var, 32);
    }

    /* JADX INFO: renamed from: b */
    public static sw8 m13150b(zw8 zw8Var, C0699st c0699st, lx8 lx8Var, int i, boolean z, int i2, long j, ce4 ce4Var, e42 e42Var, j03 j03Var, int i3) {
        sw8 sw8Var;
        int i4 = 1;
        int i5 = (i3 & 4) != 0 ? 1 : i;
        boolean z2 = (i3 & 8) != 0 ? true : z;
        int iM7603h = Integer.MAX_VALUE;
        int i6 = (i3 & 16) != 0 ? Integer.MAX_VALUE : i2;
        long jM8072b = (i3 & 64) != 0 ? ol1.m8072b(0, 0, 0, 0, 15) : j;
        ce4 ce4Var2 = (i3 & 128) != 0 ? zw8Var.f44036c : ce4Var;
        e42 e42Var2 = (i3 & 256) != 0 ? zw8Var.f44035b : e42Var;
        j03 j03Var2 = (i3 & 512) != 0 ? zw8Var.f44034a : j03Var;
        j05 j05Var = zw8Var.f44037d;
        wn2 wn2Var = wn2.f38991i;
        rw8 rw8Var = new rw8(c0699st, lx8Var, wn2Var, i6, z2, i5, e42Var2, ce4Var2, j03Var2, jM8072b);
        sw8 sw8Var2 = null;
        if (j05Var != null) {
            a51 a51Var = new a51(rw8Var);
            fv4 fv4Var = (fv4) j05Var.f15462j;
            if (fv4Var != null) {
                sw8Var = (sw8) fv4Var.m3681c(a51Var);
            } else if (z14.m12812k((a51) j05Var.f15463k, a51Var)) {
                sw8Var = (sw8) j05Var.f15464l;
            }
            if (sw8Var != null && !sw8Var.f32983b.f9231a.m2319p()) {
                sw8Var2 = sw8Var;
            }
        }
        if (sw8Var2 != null) {
            fd5 fd5Var = sw8Var2.f32983b;
            return new sw8(rw8Var, fd5Var, ol1.m8074d(jM8072b, (((long) ((int) Math.ceil(fd5Var.f9234d))) << 32) | (((long) ((int) Math.ceil(fd5Var.f9235e))) & 4294967295L)));
        }
        dc1 dc1Var = new dc1(c0699st, tt4.m10371F(lx8Var, ce4Var2), wn2Var, e42Var2, j03Var2, z2);
        int iM7605j = nl1.m7605j(jM8072b);
        if ((z2 || i5 == 2 || i5 == 4 || i5 == 5) && nl1.m7599d(jM8072b)) {
            iM7603h = nl1.m7603h(jM8072b);
        }
        int iM7752k = iM7603h;
        if (z2 || (i5 != 2 && i5 != 4 && i5 != 5)) {
            i4 = i6;
        }
        if (iM7605j != iM7752k) {
            iM7752k = nv4.m7752k((int) Math.ceil(dc1Var.m2321r()), iM7605j, iM7752k);
        }
        fd5 fd5Var2 = new fd5(dc1Var, e65.m2771B(0, iM7752k, 0, nl1.m7602g(jM8072b)), i4, i5);
        sw8 sw8Var3 = new sw8(rw8Var, fd5Var2, ol1.m8074d(jM8072b, (((long) ((int) Math.ceil(fd5Var2.f9234d))) << 32) | (((long) ((int) Math.ceil(fd5Var2.f9235e))) & 4294967295L)));
        if (j05Var != null) {
            fv4 fv4Var2 = (fv4) j05Var.f15462j;
            if (fv4Var2 != null) {
                fv4Var2.m3682d(new a51(rw8Var), sw8Var3);
                return sw8Var3;
            }
            j05Var.f15463k = new a51(rw8Var);
            j05Var.f15464l = sw8Var3;
        }
        return sw8Var3;
    }
}
