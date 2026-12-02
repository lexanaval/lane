package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d29 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public long f5400m;

    /* JADX INFO: renamed from: n */
    public long f5401n;

    /* JADX INFO: renamed from: o */
    public boolean f5402o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ td1 f5403p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ byte[] f5404q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ g39 f5405r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f5406s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f5407t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ ef5 f5408u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d29(td1 td1Var, byte[] bArr, g39 g39Var, String str, String str2, ef5 ef5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f5403p = td1Var;
        this.f5404q = bArr;
        this.f5405r = g39Var;
        this.f5406s = str;
        this.f5407t = str2;
        this.f5408u = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((d29) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new d29(this.f5403p, this.f5404q, this.f5405r, this.f5406s, this.f5407t, this.f5408u, nn1Var);
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x00b9: CMP_L (r1 I:int) = (r1v1 ?? I:long), (r10 I:long) (LINE:186), block:B:43:0x00b7 */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        int i;
        long j;
        long j2;
        Object objM2782O;
        g39 g39Var = this.f5405r;
        mg8 mg8Var = g39Var.f10453c;
        boolean z = this.f5402o;
        nn1 nn1Var = null;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f5408u;
        td1 td1Var = this.f5403p;
        try {
            if (!z) {
                yy4.m12769w(obj);
                j = td1Var.f33741c;
                j2 = td1Var.f33742d;
                td1Var.f33743e = false;
                byte[] bArr = this.f5404q;
                if (bArr == null) {
                    if (td1Var.f33740b == j) {
                        gp4.m4235d(ef5Var, false);
                        return dc9Var;
                    }
                } else if (td1Var.f33739a && td1Var.f33740b == j && ((d39) mg8Var.getValue()).f5439C == j2) {
                    gp4.m4235d(ef5Var, true);
                    this.f5400m = j;
                    this.f5401n = j2;
                    this.f5402o = true;
                    objM2782O = e65.m2782O(p92.f26968a, new yk6(bArr, nn1Var, (byte) 13), this);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM2782O == ap1Var) {
                        return ap1Var;
                    }
                } else if (td1Var.f33740b == j) {
                    gp4.m4235d(ef5Var, false);
                }
                return dc9Var;
            }
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = this.f5401n;
            j = this.f5400m;
            yy4.m12769w(obj);
            j2 = j3;
            objM2782O = obj;
            b45 b45Var = (b45) objM2782O;
            if (td1Var.f33739a && td1Var.f33740b == j && z14.m12812k(((d39) mg8Var.getValue()).f5447a, this.f5407t) && ((d39) mg8Var.getValue()).f5439C == j2) {
                if (b45Var != null) {
                    g39Var.m3920t(b45Var);
                } else {
                    String strM5641b = jd4.m5641b(mc4.f21671f3, new Object[0]);
                    strM5641b.getClass();
                    g39Var.f10452b.m1531M(strM5641b);
                }
            }
            if (td1Var.f33740b == j) {
                gp4.m4235d(ef5Var, false);
                return dc9Var;
            }
            return dc9Var;
        } catch (Throwable th) {
            if (td1Var.f33740b == i) {
                gp4.m4235d(ef5Var, false);
            }
            throw th;
        }
    }
}
