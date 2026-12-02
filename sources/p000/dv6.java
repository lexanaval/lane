package p000;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dv6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f6748m;

    /* JADX INFO: renamed from: n */
    public boolean f6749n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f6750o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ m83 f6751p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dv6(m83 m83Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f6748m = b;
        this.f6751p = m83Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f6748m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((dv6) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
            case 1:
                return ((dv6) mo6u((nn1) obj2, (te5) obj)).mo7w(dc9Var);
            default:
                return ((dv6) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f6748m;
        m83 m83Var = this.f6751p;
        switch (b) {
            case 0:
                dv6 dv6Var = new dv6(m83Var, nn1Var, (byte) 0);
                dv6Var.f6750o = obj;
                return dv6Var;
            case 1:
                dv6 dv6Var2 = new dv6(m83Var, nn1Var, (byte) 1);
                dv6Var2.f6750o = obj;
                return dv6Var2;
            default:
                dv6 dv6Var3 = new dv6(m83Var, nn1Var, (byte) 2);
                dv6Var3.f6750o = obj;
                return dv6Var3;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f6748m;
        m83 m83Var = this.f6751p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f6749n;
                if (!z) {
                    yy4.m12769w(obj);
                    te5 te5Var = (te5) this.f6750o;
                    this.f6749n = true;
                    obj = m83Var.mo5o(te5Var, this);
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
                te5 te5Var2 = (te5) obj;
                te5Var2.getClass();
                ((AtomicBoolean) te5Var2.f33859b.f16407j).set(true);
                return te5Var2;
            case 1:
                boolean z2 = this.f6749n;
                if (!z2) {
                    yy4.m12769w(obj);
                    te5 te5Var3 = new te5(new LinkedHashMap(((te5) this.f6750o).m10257a()), false);
                    this.f6750o = te5Var3;
                    this.f6749n = true;
                    return m83Var.mo5o(te5Var3, this) == ap1Var ? ap1Var : te5Var3;
                }
                if (!z2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                te5 te5Var4 = (te5) this.f6750o;
                yy4.m12769w(obj);
                return te5Var4;
            default:
                boolean z3 = this.f6749n;
                if (!z3) {
                    yy4.m12769w(obj);
                    zo1 zo1Var = (zo1) this.f6750o;
                    this.f6749n = true;
                    if (m83Var.mo5o(zo1Var, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9.f5870a;
        }
    }
}
