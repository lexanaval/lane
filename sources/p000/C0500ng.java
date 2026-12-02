package p000;

/* JADX INFO: renamed from: ng */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0500ng extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public boolean f23766m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f23767n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0537og f23768o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ zj7 f23769p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ float f23770q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0500ng(C0537og c0537og, zj7 zj7Var, float f, nn1 nn1Var) {
        super(3, nn1Var);
        this.f23768o = c0537og;
        this.f23769p = zj7Var;
        this.f23770q = f;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        zj7 zj7Var = this.f23769p;
        float f = this.f23770q;
        C0500ng c0500ng = new C0500ng(this.f23768o, zj7Var, f, (nn1) obj3);
        c0500ng.f23767n = (C0686sg) obj;
        return c0500ng.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        zj7 zj7Var;
        boolean z = this.f23766m;
        if (!z) {
            yy4.m12769w(obj);
            C0686sg c0686sg = (C0686sg) this.f23767n;
            C0537og c0537og = this.f23768o;
            C0463mg c0463mg = new C0463mg(c0537og, c0686sg, (byte) 0);
            qw2 qw2Var = c0537og.f25331T;
            if (qw2Var == null) {
                z14.m12800N("resolvedFlingBehavior");
                throw null;
            }
            zj7 zj7Var2 = this.f23769p;
            this.f23767n = zj7Var2;
            this.f23766m = true;
            obj = qw2Var.mo4721a(c0463mg, this.f23770q, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
            zj7Var = zj7Var2;
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zj7Var = (zj7) this.f23767n;
            yy4.m12769w(obj);
        }
        zj7Var.f43474i = ((Number) obj).floatValue();
        return dc9.f5870a;
    }
}
