package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b98 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public boolean f2342m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f2343n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ zj7 f2344o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ v88 f2345p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ c98 f2346q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ float f2347r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b98(zj7 zj7Var, v88 v88Var, c98 c98Var, float f, nn1 nn1Var) {
        super(3, nn1Var);
        this.f2344o = zj7Var;
        this.f2345p = v88Var;
        this.f2346q = c98Var;
        this.f2347r = f;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        c98 c98Var = this.f2346q;
        float f = this.f2347r;
        b98 b98Var = new b98(this.f2344o, this.f2345p, c98Var, f, (nn1) obj3);
        b98Var.f2343n = (C0686sg) obj;
        return b98Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        zj7 zj7Var;
        boolean z = this.f2342m;
        if (!z) {
            yy4.m12769w(obj);
            C0463mg c0463mg = new C0463mg(this.f2346q, (C0686sg) this.f2343n, (byte) 2);
            zj7 zj7Var2 = this.f2344o;
            this.f2343n = zj7Var2;
            this.f2342m = true;
            Object objMo4721a = this.f2345p.mo4721a(c0463mg, this.f2347r, this);
            ap1 ap1Var = ap1.f1423i;
            if (objMo4721a == ap1Var) {
                return ap1Var;
            }
            obj = objMo4721a;
            zj7Var = zj7Var2;
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zj7Var = (zj7) this.f2343n;
            yy4.m12769w(obj);
        }
        zj7Var.f43474i = ((Number) obj).floatValue();
        return dc9.f5870a;
    }
}
