package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q39 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f28308m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ r39 f28309n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ j39 f28310o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q39(r39 r39Var, j39 j39Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f28308m = b;
        this.f28309n = r39Var;
        this.f28310o = j39Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28308m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((q39) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((q39) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((q39) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f28308m;
        j39 j39Var = this.f28310o;
        r39 r39Var = this.f28309n;
        switch (b) {
            case 0:
                return new q39(r39Var, j39Var, nn1Var, (byte) 0);
            case 1:
                return new q39(r39Var, j39Var, nn1Var, (byte) 1);
            default:
                return new q39(r39Var, j39Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f28308m;
        j39 j39Var = this.f28310o;
        r39 r39Var = this.f28309n;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                s39 s39VarM9194h = r39Var.m9194h(j39Var);
                if (s39VarM9194h != null) {
                    r39Var.m9197k(s39VarM9194h);
                }
                break;
            case 1:
                yy4.m12769w(obj);
                r39 r39Var2 = this.f28309n;
                LinkedHashMap linkedHashMap = r39Var2.f29940r;
                j39 j39Var2 = this.f28310o;
                s39 s39VarM9194h2 = r39Var2.m9194h(j39Var2);
                if (s39VarM9194h2 != null) {
                    l39 l39Var = (l39) linkedHashMap.get(s39VarM9194h2);
                    if (l39Var == null) {
                        r39Var2.m9198l(s39VarM9194h2, true, new ou8(r39Var2, j39Var2, s39VarM9194h2, null, (byte) 1));
                    } else if (!l39Var.f19098b) {
                        linkedHashMap.remove(s39VarM9194h2);
                        l39Var.f19099c.mo895i(null);
                        r39Var2.m9198l(s39VarM9194h2, true, new ou8(r39Var2, j39Var2, s39VarM9194h2, null, (byte) 1));
                    }
                }
                break;
            default:
                yy4.m12769w(obj);
                if (r39Var != null) {
                    e65.m2776G(r39Var.f29934l, null, null, new q39(r39Var, j39Var, null, (byte) 0), 3);
                }
                break;
        }
        return dc9Var;
    }
}
