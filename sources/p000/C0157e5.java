package p000;

/* JADX INFO: renamed from: e5 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0157e5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f7121m = 1;

    /* JADX INFO: renamed from: n */
    public boolean f7122n;

    /* JADX INFO: renamed from: o */
    public long f7123o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ long f7124p;

    /* JADX INFO: renamed from: q */
    public Object f7125q;

    /* JADX INFO: renamed from: r */
    public Object f7126r;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f7127s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ Object f7128t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ Object f7129u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0157e5(e42 e42Var, ce4 ce4Var, long j, long j2, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, nn1 nn1Var) {
        super(2, nn1Var);
        this.f7125q = e42Var;
        this.f7126r = ce4Var;
        this.f7123o = j;
        this.f7124p = j2;
        this.f7127s = ef5Var;
        this.f7128t = ef5Var2;
        this.f7129u = ef5Var3;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f7121m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((C0157e5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            case 1:
                return ((C0157e5) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
            default:
                return ((C0157e5) mo6u((nn1) obj2, (xy7) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f7121m;
        Object obj2 = this.f7129u;
        Object obj3 = this.f7128t;
        switch (b) {
            case 0:
                C0157e5 c0157e5 = new C0157e5((C0194f5) obj3, this.f7123o, (C0859x4) obj2, this.f7124p, nn1Var);
                c0157e5.f7127s = obj;
                return c0157e5;
            case 1:
                return new C0157e5((e42) this.f7125q, (ce4) this.f7126r, this.f7123o, this.f7124p, (ef5) this.f7127s, (ef5) obj3, (ef5) obj2, nn1Var);
            default:
                C0157e5 c0157e6 = new C0157e5((zy7) obj3, (bk7) obj2, this.f7124p, nn1Var);
                c0157e6.f7127s = obj;
                return c0157e6;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v4, types: [b44] */
    /* JADX WARN: Type inference failed for: r1v5, types: [b44] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [b44] */
    /* JADX WARN: Type inference failed for: r2v5, types: [b44] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        ?? r2;
        ?? r3;
        ?? r4;
        ?? r1;
        ?? r5;
        ?? r6;
        zy7 zy7Var;
        bk7 bk7Var;
        Object objMo4721a;
        zy7 zy7Var2;
        long j;
        byte b = this.f7121m;
        byte b2 = 0;
        int i = 2;
        long j2 = this.f7124p;
        Object obj2 = dc9.f5870a;
        Object obj3 = this.f7129u;
        Object obj4 = this.f7128t;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                C0859x4 c0859x4 = (C0859x4) obj3;
                C0194f5 c0194f5 = (C0194f5) obj4;
                zo1 zo1Var = (zo1) this.f7127s;
                boolean z = this.f7122n;
                nn1 nn1Var = null;
                if (z) {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z22 z22Var = (z22) this.f7126r;
                    z22 z22Var2 = (z22) this.f7125q;
                    try {
                        yy4.m12769w(obj);
                        r5 = 0;
                        r6 = z22Var;
                        r3 = z22Var2;
                        r3.mo895i(r5);
                        r6.mo895i(r5);
                        return obj2;
                    } catch (Throwable th) {
                        th = th;
                        r4 = 0;
                        r1 = z22Var;
                        r2 = z22Var2;
                        r2.mo895i(r4);
                        r1.mo895i(r4);
                        throw th;
                    }
                }
                yy4.m12769w(obj);
                if (((Number) ((mg8) c0194f5.f8828k).getValue()).longValue() != this.f7123o || !z14.m12812k(((C0673s3) c0194f5.f8819b).mo240b(), c0859x4.f39689a) || !c0194f5.m3306d()) {
                    return obj2;
                }
                nn1 nn1Var2 = null;
                z22 z22VarM2788l = e65.m2788l(zo1Var, null, null, new C0121d5(c0194f5, this.f7124p, nn1Var, (byte) 0), 3);
                z22 z22VarM2788l2 = e65.m2788l(zo1Var, null, null, new C0082c5((Object) c0194f5, this.f7123o, (Object) c0859x4, (nn1) null, (byte) 0), 3);
                try {
                    qo1 qo1Var = this.f27540j;
                    qo1Var.getClass();
                    f28 f28Var = new f28(qo1Var);
                    f28Var.m3292h(z22VarM2788l.m879T(), new C0006a5(i, nn1Var2, b2));
                    f28Var.m3292h(z22VarM2788l2.m879T(), new C0006a5(i, nn1Var2, (byte) 1));
                    this.f7127s = null;
                    this.f7125q = z22VarM2788l;
                    this.f7126r = z22VarM2788l2;
                    this.f7122n = true;
                    if (f28.m3285d(f28Var, this) == ap1Var) {
                        return ap1Var;
                    }
                    r3 = z22VarM2788l;
                    r6 = z22VarM2788l2;
                    r5 = nn1Var2;
                    r3.mo895i(r5);
                    r6.mo895i(r5);
                    return obj2;
                } catch (Throwable th2) {
                    th = th2;
                    r2 = z22VarM2788l;
                    r1 = z22VarM2788l2;
                    r4 = nn1Var2;
                    r2.mo895i(r4);
                    r1.mo895i(r4);
                    throw th;
                }
            case 1:
                ef5 ef5Var = (ef5) obj4;
                boolean z2 = this.f7122n;
                try {
                    if (!z2) {
                        yy4.m12769w(obj);
                        h80 h80Var = (h80) ((ef5) this.f7127s).getValue();
                        if (!(h80Var instanceof g80)) {
                            if (!nl8.m7654p0((String) ((ef5) obj3).getValue())) {
                                return obj2;
                            }
                            ef5Var.setValue(zl5.m13005E(new bc1(this.f7123o), new bc1(j2)));
                            return obj2;
                        }
                        lx5 lx5Var = ((g80) h80Var).f10690a;
                        long jMo713i = lx5Var.mo713i();
                        if (jMo713i == 9205357640488583168L) {
                            return obj2;
                        }
                        int i2 = (int) (jMo713i >> 32);
                        if (Float.intBitsToFloat(i2) <= 0.0f) {
                            return obj2;
                        }
                        int i3 = (int) (4294967295L & jMo713i);
                        if (Float.intBitsToFloat(i3) <= 0.0f) {
                            return obj2;
                        }
                        C0765ul c0765ulM13025d = zl5.m13025d((int) Float.intBitsToFloat(i2), (int) Float.intBitsToFloat(i3), 0, 28);
                        C0725ti c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
                        a71 a71Var = new a71();
                        z61 z61Var = a71Var.f300i;
                        e42 e42Var = (e42) this.f7125q;
                        ce4 ce4Var = (ce4) this.f7126r;
                        e42 e42Var2 = z61Var.f42957a;
                        ce4 ce4Var2 = z61Var.f42958b;
                        x61 x61Var = z61Var.f42959c;
                        long j3 = z61Var.f42960d;
                        z61Var.f42957a = e42Var;
                        z61Var.f42958b = ce4Var;
                        z61Var.f42959c = c0725tiM10713a;
                        z61Var.f42960d = jMo713i;
                        c0725tiM10713a.mo9341i();
                        lx5.m7000h(lx5Var, a71Var, jMo713i, null, 6);
                        c0725tiM10713a.mo9349q();
                        z61Var.f42957a = e42Var2;
                        z61Var.f42958b = ce4Var2;
                        z61Var.f42959c = x61Var;
                        z61Var.f42960d = j3;
                        f22 f22Var = p92.f26968a;
                        C0046b5 c0046b5 = new C0046b5(c0765ulM13025d, this.f7123o, this.f7124p, ef5Var, (nn1) null);
                        this.f7122n = true;
                        if (e65.m2782O(f22Var, c0046b5, this) == ap1Var) {
                            obj2 = ap1Var;
                        }
                    } else {
                        if (!z2) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    e.printStackTrace();
                    return obj2;
                }
            default:
                boolean z3 = this.f7122n;
                bv5 bv5Var = bv5.f3295j;
                if (!z3) {
                    yy4.m12769w(obj);
                    zy7Var = (zy7) obj4;
                    C0463mg c0463mg = new C0463mg(zy7Var, (xy7) this.f7127s, (byte) 1);
                    bk7Var = (bk7) obj3;
                    qw2 qw2Var = zy7Var.f44108c;
                    long j4 = bk7Var.f2804i;
                    float fM13170e = zy7Var.m13170e(zy7Var.f44109d == bv5Var ? wi9.m11535b(j2) : wi9.m11536c(j2));
                    this.f7127s = zy7Var;
                    this.f7125q = zy7Var;
                    this.f7126r = bk7Var;
                    this.f7123o = j4;
                    this.f7122n = true;
                    objMo4721a = qw2Var.mo4721a(c0463mg, fM13170e, this);
                    if (objMo4721a == ap1Var) {
                        return ap1Var;
                    }
                    zy7Var2 = zy7Var;
                    j = j4;
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j = this.f7123o;
                    bk7Var = (bk7) this.f7126r;
                    zy7Var2 = (zy7) this.f7125q;
                    zy7 zy7Var3 = (zy7) this.f7127s;
                    yy4.m12769w(obj);
                    zy7Var = zy7Var3;
                    objMo4721a = obj;
                }
                float fM13170e2 = zy7Var.m13170e(((Number) objMo4721a).floatValue());
                bk7Var.f2804i = zy7Var2.f44109d == bv5Var ? wi9.m11534a(j, fM13170e2, 0.0f, 2) : wi9.m11534a(j, 0.0f, fM13170e2, 1);
                return obj2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0157e5(C0194f5 c0194f5, long j, C0859x4 c0859x4, long j2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f7128t = c0194f5;
        this.f7123o = j;
        this.f7129u = c0859x4;
        this.f7124p = j2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0157e5(zy7 zy7Var, bk7 bk7Var, long j, nn1 nn1Var) {
        super(2, nn1Var);
        this.f7128t = zy7Var;
        this.f7129u = bk7Var;
        this.f7124p = j;
    }
}
