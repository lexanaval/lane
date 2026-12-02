package p000;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class us0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36066m;

    /* JADX INFO: renamed from: n */
    public l54 f36067n;

    /* JADX INFO: renamed from: o */
    public boolean f36068o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f36069p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ zt0 f36070q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ String f36071r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ us0(byte b, zt0 zt0Var, nn1 nn1Var, String str) {
        super(2, nn1Var);
        this.f36066m = b;
        this.f36070q = zt0Var;
        this.f36071r = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36066m;
        dc9 dc9Var = dc9.f5870a;
        v02 v02Var = (v02) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((us0) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f36066m;
        String str = this.f36071r;
        zt0 zt0Var = this.f36070q;
        switch (b) {
            case 0:
                us0 us0Var = new us0((byte) 0, zt0Var, nn1Var, str);
                us0Var.f36069p = obj;
                return us0Var;
            case 1:
                us0 us0Var2 = new us0((byte) 1, zt0Var, nn1Var, str);
                us0Var2.f36069p = obj;
                return us0Var2;
            case 2:
                us0 us0Var3 = new us0((byte) 2, zt0Var, nn1Var, str);
                us0Var3.f36069p = obj;
                return us0Var3;
            default:
                us0 us0Var4 = new us0((byte) 3, zt0Var, nn1Var, str);
                us0Var4.f36069p = obj;
                return us0Var4;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        l54 l54Var;
        l54 l54Var2;
        l54 l54Var3;
        l54 l54Var4;
        byte b = this.f36066m;
        String str = this.f36071r;
        zt0 zt0Var = this.f36070q;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                v02 v02Var = (v02) this.f36069p;
                boolean z = this.f36068o;
                if (z) {
                    if (z) {
                        l54Var = this.f36067n;
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54 l54Var5 = zt0Var.f43879e;
                this.f36069p = null;
                this.f36067n = l54Var5;
                this.f36068o = true;
                Object objM6230j = kf2.m6230j(v02Var, z81.f43002a, this);
                if (objM6230j == ap1Var) {
                    return ap1Var;
                }
                obj = objM6230j;
                l54Var = l54Var5;
                l54Var.getClass();
                Object objM2762b = l54Var.m2762b(rj0.Companion.serializer(), (String) obj);
                rj0 rj0Var = (rj0) objM2762b;
                if (z14.m12812k(rj0Var.f30627a, str) && rj0Var.f30628b > 0) {
                    return objM2762b;
                }
                fr2.m3618q("Badge award acknowledgement identity mismatch");
                return null;
            case 1:
                v02 v02Var2 = (v02) this.f36069p;
                boolean z2 = this.f36068o;
                if (z2) {
                    if (z2) {
                        l54Var2 = this.f36067n;
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54 l54Var6 = zt0Var.f43879e;
                this.f36069p = null;
                this.f36067n = l54Var6;
                this.f36068o = true;
                Object objM6230j2 = kf2.m6230j(v02Var2, z81.f43002a, this);
                if (objM6230j2 == ap1Var) {
                    return ap1Var;
                }
                obj = objM6230j2;
                l54Var2 = l54Var6;
                l54Var2.getClass();
                Object objM2762b2 = l54Var2.m2762b(kl0.Companion.serializer(), (String) obj);
                kl0 kl0Var = (kl0) objM2762b2;
                if (!z14.m12812k(kl0Var.f18227a, str)) {
                    fr2.m3618q("Badge catalog collection identity mismatch");
                    return null;
                }
                xk7 xk7Var = zt0.f43874x;
                zt0Var.getClass();
                zt0.m13126r(kl0Var);
                return objM2762b2;
            case 2:
                v02 v02Var3 = (v02) this.f36069p;
                boolean z3 = this.f36068o;
                if (z3) {
                    if (z3) {
                        l54Var3 = this.f36067n;
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54 l54Var7 = zt0Var.f43879e;
                this.f36069p = null;
                this.f36067n = l54Var7;
                this.f36068o = true;
                Object objM6230j3 = kf2.m6230j(v02Var3, z81.f43002a, this);
                if (objM6230j3 == ap1Var) {
                    return ap1Var;
                }
                obj = objM6230j3;
                l54Var3 = l54Var7;
                l54Var3.getClass();
                Object objM2762b3 = l54Var3.m2762b(yn0.Companion.serializer(), (String) obj);
                yn0 yn0Var = (yn0) objM2762b3;
                if (str == null) {
                    return objM2762b3;
                }
                List list = yn0Var.f42088a;
                if (list != null && list.isEmpty()) {
                    return objM2762b3;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!z14.m12812k(((yp0) it.next()).f42175a.f37399g, str)) {
                        fr2.m3618q("Badge collection owner identity mismatch");
                        return null;
                    }
                }
                return objM2762b3;
            default:
                v02 v02Var4 = (v02) this.f36069p;
                boolean z4 = this.f36068o;
                if (z4) {
                    if (z4) {
                        l54Var4 = this.f36067n;
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54 l54Var8 = zt0Var.f43879e;
                this.f36069p = null;
                this.f36067n = l54Var8;
                this.f36068o = true;
                Object objM6230j4 = kf2.m6230j(v02Var4, z81.f43002a, this);
                if (objM6230j4 == ap1Var) {
                    return ap1Var;
                }
                obj = objM6230j4;
                l54Var4 = l54Var8;
                l54Var4.getClass();
                Object objM2762b4 = l54Var4.m2762b(lo0.Companion.serializer(), (String) obj);
                if (z14.m12812k(((lo0) objM2762b4).f20106a, str)) {
                    return objM2762b4;
                }
                fr2.m3618q("Badge catalog drop identity mismatch");
                return null;
        }
    }
}
