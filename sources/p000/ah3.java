package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ah3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f776m;

    /* JADX INFO: renamed from: n */
    public boolean f777n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ v02 f778o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ah3(v02 v02Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f776m = b;
        this.f778o = v02Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f776m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ah3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f776m;
        v02 v02Var = this.f778o;
        switch (b) {
            case 0:
                return new ah3(v02Var, nn1Var, (byte) 0);
            case 1:
                return new ah3(v02Var, nn1Var, (byte) 1);
            default:
                return new ah3(v02Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        r99 r99VarM3568c;
        r99 r99VarM3568c2;
        r99 r99VarM3568c3;
        byte b = this.f776m;
        v02 v02Var = this.f778o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f777n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                nm3 nm3VarM10857H = v02Var.m10857H();
                p91 p91VarM3566a = fk7.m3566a(oe9.class);
                try {
                    r99VarM3568c = fk7.m3568c(oe9.class);
                } catch (Throwable unused) {
                    r99VarM3568c = null;
                }
                n99 n99Var = new n99(p91VarM3566a, r99VarM3568c);
                this.f777n = true;
                obj = nm3VarM10857H.m7666b(n99Var, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                break;
                if (obj != null) {
                    return (oe9) obj;
                }
                fr2.m3614m("null cannot be cast to non-null type com.skiy.lane.data.model.UserHomeFeed");
                return null;
            case 1:
                boolean z2 = this.f777n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                nm3 nm3VarM10857H2 = v02Var.m10857H();
                p91 p91VarM3566a2 = fk7.m3566a(oe9.class);
                try {
                    r99VarM3568c2 = fk7.m3568c(oe9.class);
                } catch (Throwable unused2) {
                    r99VarM3568c2 = null;
                }
                n99 n99Var2 = new n99(p91VarM3566a2, r99VarM3568c2);
                this.f777n = true;
                obj = nm3VarM10857H2.m7666b(n99Var2, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                break;
                if (obj != null) {
                    return (oe9) obj;
                }
                fr2.m3614m("null cannot be cast to non-null type com.skiy.lane.data.model.UserHomeFeed");
                return null;
            default:
                boolean z3 = this.f777n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                nm3 nm3VarM10857H3 = v02Var.m10857H();
                p91 p91VarM3566a3 = fk7.m3566a(vf7.class);
                try {
                    r99VarM3568c3 = fk7.m3568c(vf7.class);
                } catch (Throwable unused3) {
                    r99VarM3568c3 = null;
                }
                n99 n99Var3 = new n99(p91VarM3566a3, r99VarM3568c3);
                this.f777n = true;
                obj = nm3VarM10857H3.m7666b(n99Var3, this);
                if (obj == ap1Var) {
                    return ap1Var;
                }
                break;
                if (obj != null) {
                    return (vf7) obj;
                }
                fr2.m3614m("null cannot be cast to non-null type com.skiy.lane.data.model.RecentHomeResponse");
                return null;
        }
    }
}
