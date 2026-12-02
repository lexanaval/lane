package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ws0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f39186m;

    /* JADX INFO: renamed from: n */
    public l54 f39187n;

    /* JADX INFO: renamed from: o */
    public boolean f39188o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object f39189p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ zt0 f39190q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ws0(zt0 zt0Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f39186m = b;
        this.f39190q = zt0Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f39186m;
        dc9 dc9Var = dc9.f5870a;
        v02 v02Var = (v02) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ws0) mo6u(nn1Var, v02Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f39186m;
        zt0 zt0Var = this.f39190q;
        switch (b) {
            case 0:
                ws0 ws0Var = new ws0(zt0Var, nn1Var, (byte) 0);
                ws0Var.f39189p = obj;
                return ws0Var;
            default:
                ws0 ws0Var2 = new ws0(zt0Var, nn1Var, (byte) 1);
                ws0Var2.f39189p = obj;
                return ws0Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        l54 l54Var;
        l54 l54Var2;
        byte b = this.f39186m;
        ap1 ap1Var = ap1.f1423i;
        zt0 zt0Var = this.f39190q;
        switch (b) {
            case 0:
                v02 v02Var = (v02) this.f39189p;
                boolean z = this.f39188o;
                if (z) {
                    if (z) {
                        l54Var = this.f39187n;
                        yy4.m12769w(obj);
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54 l54Var3 = zt0Var.f43879e;
                this.f39189p = null;
                this.f39187n = l54Var3;
                this.f39188o = true;
                Object objM6230j = kf2.m6230j(v02Var, z81.f43002a, this);
                if (objM6230j == ap1Var) {
                    return ap1Var;
                }
                obj = objM6230j;
                l54Var = l54Var3;
                l54Var.getClass();
                Object objM2762b = l54Var.m2762b(jk0.Companion.serializer(), (String) obj);
                jk0 jk0Var = (jk0) objM2762b;
                for (oj0 oj0Var : jk0Var.f16342a) {
                    xk7 xk7Var = zt0.f43874x;
                    String str = oj0Var.f25515a;
                    yp0 yp0Var = oj0Var.f25517c;
                    if (!xk7Var.m12222d(str) || oj0Var.f25516b <= 0) {
                        fr2.m3618q("Invalid badge award");
                    } else {
                        vp0 vp0Var = yp0Var.f42175a;
                        oo0 oo0Var = yp0Var.f42176b;
                        vp0 vp0Var2 = yp0Var.f42175a;
                        if (nl8.m7654p0(vp0Var.f37393a) || !z14.m12812k(vp0Var2.f37394b, oo0Var.f25973a) || !z14.m12812k(vp0Var2.f37402j, oo0Var.f25982j)) {
                            fr2.m3618q("Badge award identity mismatch");
                        }
                    }
                    return null;
                }
                String str2 = jk0Var.f16343b;
                if (str2 == null || !nl8.m7654p0(str2)) {
                    return objM2762b;
                }
                fr2.m3618q("Invalid badge award cursor");
                return null;
            default:
                v02 v02Var2 = (v02) this.f39189p;
                boolean z2 = this.f39188o;
                if (!z2) {
                    yy4.m12769w(obj);
                    l54 l54Var4 = zt0Var.f43879e;
                    this.f39189p = null;
                    this.f39187n = l54Var4;
                    this.f39188o = true;
                    Object objM6230j2 = kf2.m6230j(v02Var2, z81.f43002a, this);
                    if (objM6230j2 == ap1Var) {
                        return ap1Var;
                    }
                    obj = objM6230j2;
                    l54Var2 = l54Var4;
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l54Var2 = this.f39187n;
                    yy4.m12769w(obj);
                }
                l54Var2.getClass();
                Object objM2762b2 = l54Var2.m2762b(ql0.Companion.serializer(), (String) obj);
                Iterator it = ((ql0) objM2762b2).f28932a.iterator();
                while (it.hasNext()) {
                    zt0.m13126r((kl0) it.next());
                }
                return objM2762b2;
        }
    }
}
