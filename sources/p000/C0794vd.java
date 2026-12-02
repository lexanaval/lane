package p000;

import java.util.Set;

/* JADX INFO: renamed from: vd */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0794vd extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36871m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ bj6 f36872n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0794vd(bj6 bj6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f36871m = b;
        this.f36872n = bj6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36871m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((C0794vd) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 1:
                ((C0794vd) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 2:
                ((C0794vd) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 3:
                ((C0794vd) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            case 4:
                ((C0794vd) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((C0794vd) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f36871m;
        bj6 bj6Var = this.f36872n;
        switch (b) {
            case 0:
                return new C0794vd(bj6Var, nn1Var, (byte) 0);
            case 1:
                return new C0794vd(bj6Var, nn1Var, (byte) 1);
            case 2:
                return new C0794vd(bj6Var, nn1Var, (byte) 2);
            case 3:
                return new C0794vd(bj6Var, nn1Var, (byte) 3);
            case 4:
                return new C0794vd(bj6Var, nn1Var, (byte) 4);
            default:
                return new C0794vd(bj6Var, nn1Var, (byte) 5);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f36871m;
        bj6 bj6Var = this.f36872n;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                bj6Var.m1201k();
                break;
            case 1:
                yy4.m12769w(obj);
                bj6 bj6Var2 = this.f36872n;
                bj6Var2.m1208s();
                mg8 mg8Var = bj6Var2.f2752p;
                if (bj6Var2.m1192a(bj6Var2.f2760x) && bj6Var2.f2735G != null && !((uj6) mg8Var.getValue()).f35794o) {
                    mg8Var.m7181m(null, uj6.m10725a((uj6) mg8Var.getValue(), false, null, null, null, null, false, 0, 0, null, 0L, 0L, 0L, null, true, null, null, 237567));
                    xf8 xf8Var = bj6Var2.f2735G;
                    if (xf8Var != null) {
                        ni6 ni6Var = bj6Var2.f2760x;
                        long j = bj6Var2.f2731C;
                        xf8Var.mo895i(null);
                        e65.m2776G(bj6Var2.f2751o, null, null, new C0572pe(xf8Var, bj6Var2, ni6Var, j, (nn1) null, (byte) 14), 3);
                    }
                }
                break;
            case 2:
                yy4.m12769w(obj);
                if (bj6Var.f2735G == null) {
                    bj6Var.f2729A++;
                    xf8 xf8Var2 = bj6Var.f2733E;
                    if (xf8Var2 != null) {
                        xf8Var2.mo895i(null);
                    }
                }
                mg8 mg8Var2 = bj6Var.f2752p;
                mg8Var2.m7181m(null, uj6.m10725a((uj6) mg8Var2.getValue(), false, null, null, null, null, false, 0, 0, null, 0L, 0L, 0L, null, false, null, null, 262110));
                break;
            case 3:
                yy4.m12769w(obj);
                bj6Var.m1208s();
                bj6Var.f2732D++;
                if (bj6Var.m1192a(bj6Var.f2760x) && bj6Var.f2735G == null) {
                    bj6Var.m1207r();
                }
                break;
            case 4:
                yy4.m12769w(obj);
                bj6Var.m1208s();
                mg8 mg8Var3 = bj6Var.f2752p;
                uj6 uj6Var = (uj6) mg8Var3.getValue();
                if (bj6Var.m1192a(bj6Var.f2760x) && !uj6Var.f35785f && !uj6Var.f35786g) {
                    Set setM1189g = bj6.m1189g(uj6Var, uj6Var.f35795p);
                    if (uj6Var.f35783d.containsAll(setM1189g)) {
                        setM1189g = co2.f4694i;
                    }
                    uj6 uj6VarM10725a = uj6.m10725a(uj6Var, false, null, null, setM1189g, null, false, 0, 0, null, 0L, 0L, 0L, null, false, null, null, 106103);
                    mg8Var3.getClass();
                    mg8Var3.m7181m(null, uj6VarM10725a);
                }
                break;
            default:
                yy4.m12769w(obj);
                bj6Var.m1201k();
                break;
        }
        return dc9Var;
    }
}
