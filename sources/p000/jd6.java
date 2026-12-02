package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jd6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f16075m;

    /* JADX INFO: renamed from: n */
    public boolean f16076n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ md6 f16077o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jd6(md6 md6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f16075m = b;
        this.f16077o = md6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f16075m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((jd6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
            default:
                return ((jd6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f16075m;
        md6 md6Var = this.f16077o;
        switch (b) {
            case 0:
                return new jd6(md6Var, nn1Var, (byte) 0);
            default:
                return new jd6(md6Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f16075m;
        md6 md6Var = this.f16077o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f16076n;
                if (z) {
                    if (z) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = md6Var.f22076c;
                id6 id6Var = new id6(md6Var, (byte) 0);
                this.f16076n = true;
                se7Var.mo418a(id6Var, this);
                return ap1Var;
            default:
                boolean z2 = this.f16076n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return dc9.f5870a;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                qe7 qe7Var = md6Var.f22077d;
                id6 id6Var2 = new id6(md6Var, (byte) 1);
                this.f16076n = true;
                qe7Var.mo418a(id6Var2, this);
                return ap1Var;
        }
    }
}
