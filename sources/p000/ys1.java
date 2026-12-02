package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ys1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f42293m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ zs1 f42294n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ b45 f42295o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ uj7 f42296p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f42297q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ float f42298r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f42299s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ float f42300t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys1(zs1 zs1Var, b45 b45Var, uj7 uj7Var, long j, float f, long j2, float f2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f42294n = zs1Var;
        this.f42295o = b45Var;
        this.f42296p = uj7Var;
        this.f42297q = j;
        this.f42298r = f;
        this.f42299s = j2;
        this.f42300t = f2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((ys1) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new ys1(this.f42294n, this.f42295o, this.f42296p, this.f42297q, this.f42298r, this.f42299s, this.f42300t, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte[] bArr;
        boolean z = this.f42293m;
        b45 b45Var = this.f42295o;
        zs1 zs1Var = this.f42294n;
        try {
            if (!z) {
                yy4.m12769w(obj);
                so1 so1Var = zs1Var.f43844d;
                xs1 xs1Var = new xs1(zs1Var, b45Var, this.f42296p, this.f42297q, this.f42298r, this.f42299s, this.f42300t, null);
                this.f42293m = true;
                obj = e65.m2782O(so1Var, xs1Var, this);
                ap1 ap1Var = ap1.f1423i;
                if (obj == ap1Var) {
                    return ap1Var;
                }
            } else {
                if (!z) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
            }
            bArr = (byte[]) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            bArr = null;
        }
        Object value = zs1Var.f43845e.f32186i.getValue();
        dc9 dc9Var = dc9.f5870a;
        if (value != b45Var) {
            return dc9Var;
        }
        mg8 mg8Var = zs1Var.f43850j;
        Boolean bool = Boolean.FALSE;
        mg8Var.getClass();
        mg8Var.m7181m(null, bool);
        if (bArr != null && bArr.length != 0) {
            boolean z2 = b45Var.f2061c;
            zs1Var.f43842b.m4264a(new b45(z2 ? "image/gif" : "image/jpeg", z2, bArr));
            return dc9Var;
        }
        mg8 mg8Var2 = zs1Var.f43852l;
        Boolean bool2 = Boolean.TRUE;
        mg8Var2.getClass();
        mg8Var2.m7181m(null, bool2);
        return dc9Var;
    }
}
