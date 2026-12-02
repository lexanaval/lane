package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f39 extends zo8 implements n83 {

    /* JADX INFO: renamed from: m */
    public boolean f8783m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ String f8784n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ boolean f8785o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ r69 f8786p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f39(r69 r69Var, nn1 nn1Var) {
        super(3, nn1Var);
        this.f8786p = r69Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        f39 f39Var = new f39(this.f8786p, (nn1) obj3);
        f39Var.f8784n = (String) obj;
        f39Var.f8785o = zBooleanValue;
        return f39Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f8784n;
        boolean z = this.f8785o;
        boolean z2 = this.f8783m;
        if (!z2) {
            yy4.m12769w(obj);
            this.f8784n = null;
            this.f8785o = z;
            this.f8783m = true;
            obj = this.f8786p.f30067a.m8662b(str, z, this);
            ap1 ap1Var = ap1.f1423i;
            if (obj == ap1Var) {
                return ap1Var;
            }
        } else {
            if (!z2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(obj);
        }
        qq7 qq7Var = (qq7) obj;
        if (qq7Var instanceof pq7) {
            return new pq7(new Long(((l69) ((pq7) qq7Var).f27693a).f19229b));
        }
        if (qq7Var instanceof nq7) {
            return qq7Var;
        }
        fr2.m3615n();
        return null;
    }
}
