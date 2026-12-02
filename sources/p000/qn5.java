package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qn5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f29075m;

    /* JADX INFO: renamed from: n */
    public l54 f29076n;

    /* JADX INFO: renamed from: o */
    public boolean f29077o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f29078p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ rn5 f29079q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qn5(rn5 rn5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f29075m = b;
        this.f29079q = rn5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f29075m;
        dc9 dc9Var = dc9.f5870a;
        v02 v02Var = (v02) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((qn5) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f29075m;
        rn5 rn5Var = this.f29079q;
        switch (b) {
            case 0:
                qn5 qn5Var = new qn5(rn5Var, nn1Var, (byte) 0);
                qn5Var.f29078p = obj;
                return qn5Var;
            default:
                qn5 qn5Var2 = new qn5(rn5Var, nn1Var, (byte) 1);
                qn5Var2.f29078p = obj;
                return qn5Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        l54 l54Var;
        l54 l54Var2;
        byte b = this.f29075m;
        rn5 rn5Var = this.f29079q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                v02 v02Var = (v02) this.f29078p;
                boolean z = this.f29077o;
                if (z) {
                    if (z) {
                        l54Var = this.f29076n;
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54 l54Var3 = rn5Var.f30825e;
                this.f29078p = null;
                this.f29076n = l54Var3;
                this.f29077o = true;
                Object objM6230j = kf2.m6230j(v02Var, z81.f43002a, this);
                if (objM6230j == ap1Var) {
                    return ap1Var;
                }
                obj = objM6230j;
                l54Var = l54Var3;
                l54Var.getClass();
                Long l = new Long(((nn5) l54Var.m2762b(nn5.Companion.serializer(), (String) obj)).f24092a);
                if (l.longValue() >= 0) {
                    return l;
                }
                px7.m8574k("Invalid notification read count");
                return null;
            default:
                v02 v02Var2 = (v02) this.f29078p;
                boolean z2 = this.f29077o;
                if (z2) {
                    if (z2) {
                        l54Var2 = this.f29076n;
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54 l54Var4 = rn5Var.f30825e;
                this.f29078p = null;
                this.f29076n = l54Var4;
                this.f29077o = true;
                Object objM6230j2 = kf2.m6230j(v02Var2, z81.f43002a, this);
                if (objM6230j2 == ap1Var) {
                    return ap1Var;
                }
                obj = objM6230j2;
                l54Var2 = l54Var4;
                l54Var2.getClass();
                Long l2 = new Long(((qc9) l54Var2.m2762b(qc9.Companion.serializer(), (String) obj)).f28630a);
                if (l2.longValue() >= 0) {
                    return l2;
                }
                px7.m8574k("Invalid unread notification count");
                return null;
        }
    }
}
