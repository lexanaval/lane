package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tn0 extends zo8 implements p83 {

    /* JADX INFO: renamed from: m */
    public byte f34406m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ String f34407n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Boolean f34408o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ fu0 f34409p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ String f34410q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ zt0 f34411r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn0(zt0 zt0Var, nn1 nn1Var) {
        super(5, nn1Var);
        this.f34411r = zt0Var;
    }

    @Override // p000.p83
    /* JADX INFO: renamed from: p */
    public final Object mo359p(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        tn0 tn0Var = new tn0(this.f34411r, (nn1) obj5);
        tn0Var.f34407n = (String) obj;
        tn0Var.f34408o = (Boolean) obj2;
        tn0Var.f34409p = (fu0) obj3;
        tn0Var.f34410q = (String) obj4;
        return tn0Var.mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        String str = this.f34407n;
        Boolean bool = this.f34408o;
        fu0 fu0Var = this.f34409p;
        String str2 = this.f34410q;
        byte b = this.f34406m;
        if (b != 0) {
            if (b == 1) {
                yy4.m12769w(obj);
                return (qq7) obj;
            }
            if (b == 2) {
                yy4.m12769w(obj);
                return (qq7) obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        zt0 zt0Var = this.f34411r;
        ap1 ap1Var = ap1.f1423i;
        if (str != null && fu0Var == null && str2 == null) {
            this.f34407n = null;
            this.f34408o = null;
            this.f34409p = null;
            this.f34410q = null;
            this.f34406m = (byte) 1;
            Object objM13139s = zt0Var.m13139s(new bt0(zt0Var, str, null), this);
            if (objM13139s != ap1Var) {
                obj = objM13139s;
                return (qq7) obj;
            }
        } else {
            this.f34407n = null;
            this.f34408o = null;
            this.f34409p = null;
            this.f34410q = null;
            this.f34406m = (byte) 2;
            Object objM13121d = zt0.m13121d(zt0Var, str, bool, fu0Var, str2, 0, this, 16);
            if (objM13121d != ap1Var) {
                obj = objM13121d;
                return (qq7) obj;
            }
        }
        return ap1Var;
    }
}
