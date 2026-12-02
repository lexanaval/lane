package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ht5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f13305m = 0;

    /* JADX INFO: renamed from: n */
    public boolean f13306n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f13307o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ it5 f13308p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht5(it5 it5Var, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f13308p = it5Var;
        this.f13307o = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f13305m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ht5) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f13305m;
        it5 it5Var = this.f13308p;
        String str = this.f13307o;
        switch (b) {
            case 0:
                return new ht5(it5Var, str, nn1Var);
            default:
                return new ht5(str, it5Var, nn1Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f13305m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        String str = this.f13307o;
        it5 it5Var = this.f13308p;
        switch (b) {
            case 0:
                mg8 mg8Var = it5Var.f15160C;
                boolean z = this.f13306n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                mg8Var.m7181m(null, Boolean.TRUE);
                ig9 ig9Var = it5Var.f15165b;
                this.f13306n = true;
                obj = ig9Var.m5085j(1, 50, this, str);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                qq7 qq7Var = (qq7) obj;
                if (qq7Var instanceof pq7) {
                    mg8 mg8Var2 = it5Var.f15185v;
                    kx5 kx5Var = (kx5) ((pq7) qq7Var).f27693a;
                    mg8Var2.m7180l(kx5Var.f18780a);
                    if (str == null) {
                        it5Var.f15187x.m7180l(kx5Var.f18780a);
                    }
                } else if (!(qq7Var instanceof nq7)) {
                    fr2.m3615n();
                    return null;
                }
                mg8Var.m7181m(null, Boolean.FALSE);
                return dc9Var;
            default:
                boolean z2 = this.f13306n;
                if (!z2) {
                    yy4.m12769w(obj);
                    if (nl8.m7654p0(str)) {
                        it5Var.m5274t(null);
                        return dc9Var;
                    }
                    this.f13306n = true;
                    if (C0860x5.m11865s(500L, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                it5Var.m5274t(str);
                return dc9Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht5(String str, it5 it5Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f13307o = str;
        this.f13308p = it5Var;
    }
}
