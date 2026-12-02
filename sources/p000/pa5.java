package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pa5 {

    /* JADX INFO: renamed from: h */
    public static pa5 f27002h;

    /* JADX INFO: renamed from: a */
    public final ce4 f27003a;

    /* JADX INFO: renamed from: b */
    public final lx8 f27004b;

    /* JADX INFO: renamed from: c */
    public final h42 f27005c;

    /* JADX INFO: renamed from: d */
    public final j03 f27006d;

    /* JADX INFO: renamed from: e */
    public final lx8 f27007e;

    /* JADX INFO: renamed from: f */
    public float f27008f = Float.NaN;

    /* JADX INFO: renamed from: g */
    public float f27009g = Float.NaN;

    public pa5(ce4 ce4Var, lx8 lx8Var, h42 h42Var, j03 j03Var) {
        this.f27003a = ce4Var;
        this.f27004b = lx8Var;
        this.f27005c = h42Var;
        this.f27006d = j03Var;
        this.f27007e = tt4.m10371F(lx8Var, ce4Var);
    }

    /* JADX INFO: renamed from: a */
    public final long m8342a(int i, long j) {
        int iM7604i;
        float f = this.f27009g;
        float f2 = this.f27008f;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = qa5.f28561a;
            lx8 lx8Var = this.f27007e;
            wn2 wn2Var = wn2.f38991i;
            j03 j03Var = this.f27006d;
            h42 h42Var = this.f27005c;
            C0692sm c0692sm = new C0692sm(new C0840wm(str, lx8Var, wn2Var, wn2Var, j03Var, h42Var, false), 1, 1, ol1.m8072b(0, 0, 0, 0, 15));
            float f3 = new C0692sm(new C0840wm(qa5.f28562b, lx8Var, wn2Var, wn2Var, this.f27006d, h42Var, true), 2, 1, ol1.m8072b(0, 0, 0, 0, 15)).f32534f;
            float f4 = c0692sm.f32534f;
            float f5 = f3 - f4;
            this.f27009g = f4;
            this.f27008f = f5;
            f2 = f5;
            f = f4;
        }
        if (i != 1) {
            int iRound = Math.round((f2 * (i - 1)) + f);
            iM7604i = iRound >= 0 ? iRound : 0;
            int iM7602g = nl1.m7602g(j);
            if (iM7604i > iM7602g) {
                iM7604i = iM7602g;
            }
        } else {
            iM7604i = nl1.m7604i(j);
        }
        return ol1.m8071a(nl1.m7605j(j), nl1.m7603h(j), iM7604i, nl1.m7602g(j));
    }
}
