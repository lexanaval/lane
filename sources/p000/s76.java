package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s76 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public boolean f31736m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ String f31737n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long f31738o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ck7 f31739p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ l86 f31740q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ long f31741r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f31742s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ String f31743t;

    /* JADX INFO: renamed from: u */
    public final /* synthetic */ String f31744u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s76(ck7 ck7Var, l86 l86Var, long j, String str, String str2, String str3, nn1 nn1Var) {
        super(3, nn1Var);
        this.f31739p = ck7Var;
        this.f31740q = l86Var;
        this.f31741r = j;
        this.f31742s = str;
        this.f31743t = str2;
        this.f31744u = str3;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj2).longValue();
        String str = this.f31743t;
        String str2 = this.f31744u;
        s76 s76Var = new s76(this.f31739p, this.f31740q, this.f31741r, this.f31742s, str, str2, (nn1) obj3);
        s76Var.f31737n = (String) obj;
        s76Var.f31738o = jLongValue;
        return s76Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Long l;
        String str = this.f31737n;
        long j = this.f31738o;
        boolean z = this.f31736m;
        if (!z) {
            yy4.m12769w(obj);
            qo1 qo1Var = this.f27540j;
            qo1Var.getClass();
            b04.m782t(qo1Var);
            v76.m10972y(this.f31740q, this.f31741r, this.f31742s, this.f31743t);
            ck7 ck7Var = this.f31739p;
            if (!z14.m12812k(((r26) ck7Var.f4584i).f29809e, str) || (l = ((r26) ck7Var.f4584i).f29810f) == null || l.longValue() != j) {
                ck7Var.f4584i = r26.m9143a((r26) ck7Var.f4584i, null, null, null, null, str, new Long(j), 0L, null, false, null, null, 0, 0L, 0L, false, null, false, null, 262095);
                this.f31737n = null;
                this.f31738o = j;
                this.f31736m = true;
                Object objM10971D = v76.m10971D(this.f31744u, this.f31740q, this.f31739p, this.f31741r, this.f31742s, this.f31743t, this);
                ap1 ap1Var = ap1.f1423i;
                if (objM10971D == ap1Var) {
                    return ap1Var;
                }
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        return dc9.f5870a;
    }
}
