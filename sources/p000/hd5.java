package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hd5 implements e42 {

    /* JADX INFO: renamed from: i */
    public sw8 f12572i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ id5 f12573j;

    public hd5(id5 id5Var) {
        this.f12573j = id5Var;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: S0 */
    public final float mo851S0(long j) {
        if (!rx8.m9447d(j)) {
            return mo184b() * mo848G(j);
        }
        id5 id5Var = this.f12573j;
        if (rx8.m9447d(id5Var.f14385l.f20533a.f9317b)) {
            fr2.m3619r("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is Em\nDeclare the composable's style.fontSize with Sp units instead.");
            return 0.0f;
        }
        if (rx8.m9444a(id5Var.f14385l.f20533a.f9317b, rx8.f31290c)) {
            fr2.m3619r("InternalAutoSize -> toPx(): Cannot convert Em to Px when style.fontSize is not set. Please specify a font size.");
            return 0.0f;
        }
        return rx8.m9446c(j) * mo851S0(id5Var.f14385l.f20533a.f9317b);
    }

    /* JADX INFO: renamed from: a */
    public final sw8 m4474a(long j, long j2) {
        long jM5032h;
        id5 id5Var = this.f12573j;
        lx8 lx8Var = id5Var.f14385l;
        long jM5646a = rx8.m9447d(j2) ? jd5.m5646a(id5Var.f14385l.f20533a.f9317b, j2) : j2;
        if (!rx8.m9444a(jM5646a, id5Var.f14385l.f20533a.f9317b)) {
            id5Var.m5030f(lx8.m7011a(id5Var.f14385l, 0L, jM5646a, null, null, 0L, 0L, null, 16777213));
        }
        if (id5Var.f14379f > 1) {
            ce4 ce4Var = id5Var.f14387n;
            ce4Var.getClass();
            jM5032h = id5Var.m5032h(j, ce4Var);
        } else {
            jM5032h = j;
        }
        ce4 ce4Var2 = id5Var.f14387n;
        ce4Var2.getClass();
        fd5 fd5VarM5026b = id5Var.m5026b(jM5032h, ce4Var2);
        ce4 ce4Var3 = id5Var.f14387n;
        ce4Var3.getClass();
        sw8 sw8VarM5031g = id5Var.m5031g(ce4Var3, jM5032h, fd5VarM5026b);
        this.f12572i = sw8VarM5031g;
        id5Var.m5030f(lx8Var);
        return sw8VarM5031g;
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: b */
    public final float mo184b() {
        e42 e42Var = this.f12573j.f14384k;
        e42Var.getClass();
        return e42Var.mo184b();
    }

    @Override // p000.e42
    /* JADX INFO: renamed from: k0 */
    public final float mo188k0() {
        e42 e42Var = this.f12573j.f14384k;
        e42Var.getClass();
        return e42Var.mo188k0();
    }
}
