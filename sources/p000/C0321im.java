package p000;

/* JADX INFO: renamed from: im */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0321im implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14750i = 0;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f14751j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ jf5 f14752k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ef5 f14753l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ jy7 f14754m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ k78 f14755n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f14756o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f14757p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ wy0 f14758q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ bh1 f14759r;

    public /* synthetic */ C0321im(ob5 ob5Var, jf5 jf5Var, ef5 ef5Var, jy7 jy7Var, k78 k78Var, long j, float f, wy0 wy0Var, bh1 bh1Var) {
        this.f14751j = ob5Var;
        this.f14752k = jf5Var;
        this.f14753l = ef5Var;
        this.f14754m = jy7Var;
        this.f14755n = k78Var;
        this.f14756o = j;
        this.f14757p = f;
        this.f14758q = wy0Var;
        this.f14759r = bh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f14750i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    e95.m2868a(this.f14751j, this.f14752k, this.f14753l, this.f14754m, this.f14755n, this.f14756o, this.f14757p, this.f14758q, this.f14759r, k93Var, 384);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                e95.m2868a(this.f14751j, this.f14752k, this.f14753l, this.f14754m, this.f14755n, this.f14756o, this.f14757p, this.f14758q, this.f14759r, (k93) obj, i15.m4828F(385));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0321im(ob5 ob5Var, jf5 jf5Var, ef5 ef5Var, jy7 jy7Var, k78 k78Var, long j, float f, wy0 wy0Var, bh1 bh1Var, int i) {
        this.f14751j = ob5Var;
        this.f14752k = jf5Var;
        this.f14753l = ef5Var;
        this.f14754m = jy7Var;
        this.f14755n = k78Var;
        this.f14756o = j;
        this.f14757p = f;
        this.f14758q = wy0Var;
        this.f14759r = bh1Var;
    }
}
