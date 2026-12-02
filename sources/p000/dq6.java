package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dq6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f6514m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f6515n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f6516o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f6517p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ fs6 f6518q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ w73 f6519r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ jg8 f6520s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq6(boolean z, boolean z2, boolean z3, boolean z4, fs6 fs6Var, w73 w73Var, jg8 jg8Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f6514m = z;
        this.f6515n = z2;
        this.f6516o = z3;
        this.f6517p = z4;
        this.f6518q = fs6Var;
        this.f6519r = w73Var;
        this.f6520s = jg8Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        dq6 dq6Var = (dq6) mo6u((nn1) obj2, (zo1) obj);
        dc9 dc9Var = dc9.f5870a;
        dq6Var.mo7w(dc9Var);
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new dq6(this.f6514m, this.f6515n, this.f6516o, this.f6517p, this.f6518q, this.f6519r, this.f6520s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        yy4.m12769w(obj);
        float f = hq6.f13223c;
        if (((Boolean) this.f6520s.getValue()).booleanValue() && this.f6514m && !this.f6515n && !this.f6516o && !this.f6517p) {
            fs6 fs6Var = this.f6518q;
            if (!fs6Var.f9932j && !fs6Var.f9927e) {
                this.f6519r.mo240b();
            }
        }
        return dc9.f5870a;
    }
}
