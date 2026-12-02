package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class to9 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f34463m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f34464n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ op9 f34465o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f34466p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean f34467q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ w73 f34468r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to9(boolean z, op9 op9Var, String str, boolean z2, w73 w73Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f34464n = z;
        this.f34465o = op9Var;
        this.f34466p = str;
        this.f34467q = z2;
        this.f34468r = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((to9) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new to9(this.f34464n, this.f34465o, this.f34466p, this.f34467q, this.f34468r, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        boolean z = this.f34463m;
        if (!z) {
            yy4.m12769w(obj);
            op9 op9Var = this.f34465o;
            if (this.f34464n == (((kp9) op9Var.f26055h.f32186i.getValue()).f18441b != null)) {
                this.f34463m = true;
                obj = op9Var.m8117z(this.f34466p, this.f34467q, this);
                ap1 ap1Var = ap1.f1423i;
                if (obj == ap1Var) {
                    return ap1Var;
                }
            }
            return dc9.f5870a;
        }
        if (!z) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        if (((Boolean) obj).booleanValue()) {
            this.f34468r.mo240b();
        }
        return dc9.f5870a;
    }
}
