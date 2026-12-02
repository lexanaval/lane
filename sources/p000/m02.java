package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m02 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public zj7 f20627m;

    /* JADX INFO: renamed from: n */
    public C0255gt f20628n;

    /* JADX INFO: renamed from: o */
    public boolean f20629o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f20630p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ n02 f20631q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ iy7 f20632r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m02(float f, n02 n02Var, iy7 iy7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f20630p = f;
        this.f20631q = n02Var;
        this.f20632r = iy7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((m02) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new m02(this.f20630p, this.f20631q, this.f20632r, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        float f;
        zj7 zj7Var;
        C0255gt c0255gt;
        boolean z = this.f20629o;
        if (!z) {
            yy4.m12769w(obj);
            f = this.f20630p;
            if (Math.abs(f) > 1.0f) {
                zj7 zj7Var2 = new zj7();
                zj7Var2.f43474i = f;
                zj7 zj7Var3 = new zj7();
                C0255gt c0255gtM11848a = C0860x5.m11848a(0.0f, f, 28);
                try {
                    n02 n02Var = this.f20631q;
                    kz1 kz1Var = n02Var.f23073a;
                    C0643ra c0643ra = new C0643ra(zj7Var3, this.f20632r, zj7Var2, n02Var);
                    this.f20627m = zj7Var2;
                    this.f20628n = c0255gtM11848a;
                    this.f20629o = true;
                    Object objM2033p = cp4.m2033p(c0255gtM11848a, kz1Var, false, c0643ra, this);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM2033p == ap1Var) {
                        return ap1Var;
                    }
                    zj7Var = zj7Var2;
                    f = zj7Var.f43474i;
                } catch (CancellationException unused) {
                    zj7Var = zj7Var2;
                    c0255gt = c0255gtM11848a;
                    zj7Var.f43474i = ((Number) c0255gt.m4292a()).floatValue();
                }
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c0255gt = this.f20628n;
            zj7Var = this.f20627m;
            try {
                yy4.m12769w(obj);
            } catch (CancellationException unused2) {
                zj7Var.f43474i = ((Number) c0255gt.m4292a()).floatValue();
            }
            f = zj7Var.f43474i;
        }
        return new Float(f);
    }
}
