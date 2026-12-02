package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u60 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f35172m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ y60 f35173n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ long f35174o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ List f35175p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ int f35176q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f35177r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ fb4 f35178s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u60(y60 y60Var, long j, List list, int i, String str, fb4 fb4Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f35173n = y60Var;
        this.f35174o = j;
        this.f35175p = list;
        this.f35176q = i;
        this.f35177r = str;
        this.f35178s = fb4Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((u60) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new u60(this.f35173n, this.f35174o, this.f35175p, this.f35176q, this.f35177r, this.f35178s, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean z = this.f35172m;
        if (!z) {
            yy4.m12769w(obj);
            long j = this.f35174o;
            y60 y60Var = this.f35173n;
            if (y60Var.m12450v(j)) {
                f11 f11Var = y60Var.f41401i;
                g10 g10Var = new g10(this.f35176q, this.f35177r, this.f35175p, this.f35178s.f9161l);
                this.f35172m = true;
                Object objMo3251b = f11Var.mo3251b(this, g10Var);
                ap1 ap1Var = ap1.f1423i;
                if (objMo3251b == ap1Var) {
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
