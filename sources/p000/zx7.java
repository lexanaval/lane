package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zx7 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f44060m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f44061n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f44062o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ tf8 f44063p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ zj7 f44064q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx7(float f, tf8 tf8Var, zj7 zj7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f44062o = f;
        this.f44063p = tf8Var;
        this.f44064q = zj7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((zx7) mo6u((nn1) obj2, (iy7) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        zx7 zx7Var = new zx7(this.f44062o, this.f44063p, this.f44064q, nn1Var);
        zx7Var.f44061n = obj;
        return zx7Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f44060m;
        if (!z) {
            yy4.m12769w(obj);
            iw3 iw3Var = new iw3((Object) this.f44064q, this.f44061n, (byte) 25);
            this.f44060m = true;
            Object objM2032o = cp4.m2032o(0.0f, this.f44062o, this.f44063p, iw3Var, this, 4);
            ap1 ap1Var = ap1.f1423i;
            if (objM2032o == ap1Var) {
                return ap1Var;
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
