package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ot0 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f26195m = 2;

    /* JADX INFO: renamed from: n */
    public boolean f26196n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f26197o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f26198p;

    /* JADX INFO: renamed from: q */
    public Object f26199q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f26200r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f26201s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot0(zs6 zs6Var, int i, ArrayList arrayList, zz1 zz1Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f26199q = zs6Var;
        this.f26198p = i;
        this.f26200r = arrayList;
        this.f26201s = zz1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f26195m;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return ((ot0) mo6u((nn1) obj2, (v02) obj)).mo7w(dc9Var);
            case 1:
                return ((ot0) mo6u((nn1) obj2, (fo7) obj)).mo7w(dc9Var);
            default:
                return ((ot0) mo6u((nn1) obj2, (String) obj)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f26195m;
        Object obj2 = this.f26200r;
        Object obj3 = this.f26201s;
        switch (b) {
            case 0:
                ot0 ot0Var = new ot0((zt0) obj2, this.f26198p, (String) obj3, nn1Var);
                ot0Var.f26197o = obj;
                return ot0Var;
            case 1:
                ot0 ot0Var2 = new ot0((zs6) this.f26199q, this.f26198p, (ArrayList) obj2, (zz1) obj3, nn1Var);
                ot0Var2.f26197o = obj;
                return ot0Var2;
            default:
                ot0 ot0Var3 = new ot0((a29) this.f26199q, (String) obj3, this.f26198p, (String) obj2, nn1Var);
                ot0Var3.f26197o = obj;
                return ot0Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        l54 l54Var;
        Object objM6230j;
        byte b = this.f26195m;
        Object obj2 = this.f26200r;
        Object obj3 = this.f26201s;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                v02 v02Var = (v02) this.f26197o;
                boolean z = this.f26196n;
                if (z) {
                    if (z) {
                        l54 l54Var2 = (l54) this.f26199q;
                        yy4.m12769w(obj);
                        l54Var = l54Var2;
                        objM6230j = obj;
                    } else {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                yy4.m12769w(obj);
                l54Var = ((zt0) obj2).f43879e;
                this.f26197o = null;
                this.f26199q = l54Var;
                this.f26196n = true;
                objM6230j = kf2.m6230j(v02Var, z81.f43002a, this);
                if (objM6230j == ap1Var) {
                    return ap1Var;
                }
                l54Var.getClass();
                Object objM2762b = l54Var.m2762b(or0.Companion.serializer(), (String) objM6230j);
                String str = (String) obj3;
                or0 or0Var = (or0) objM2762b;
                int i = or0Var.f26096b;
                String str2 = or0Var.f26097c;
                List<lr0> list = or0Var.f26095a;
                if (i < list.size() || list.size() > this.f26198p) {
                    fr2.m3618q("Failed requirement.");
                } else if (!list.isEmpty()) {
                    for (lr0 lr0Var : list) {
                        if (nl8.m7654p0(lr0Var.f20255a) || nl8.m7654p0(lr0Var.f20257c) || lr0Var.f20258d <= 0) {
                            fr2.m3618q("Failed requirement.");
                        }
                    }
                    if (str2 != null) {
                        return objM2762b;
                    }
                    if (nl8.m7654p0(str2) && !str2.equals(str) && !list.isEmpty()) {
                        return objM2762b;
                    }
                    fr2.m3618q("Failed requirement.");
                } else {
                    if (str2 != null) {
                        return objM2762b;
                    }
                    if (nl8.m7654p0(str2)) {
                    }
                    fr2.m3618q("Failed requirement.");
                }
                return null;
            case 1:
                fo7 fo7Var = (fo7) this.f26197o;
                boolean z2 = this.f26196n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f26197o = null;
                this.f26196n = true;
                Object objM6112A = ka5.m6112A((zs6) this.f26199q, this.f26198p, (ArrayList) obj2, (zz1) obj3, fo7Var, this);
                return objM6112A == ap1Var ? ap1Var : objM6112A;
            default:
                String str3 = (String) this.f26197o;
                boolean z3 = this.f26196n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                this.f26197o = null;
                this.f26196n = true;
                Object objM10507b0 = ((a29) this.f26199q).f86a.m10507b0((String) obj3, this.f26198p, 20, he1.f12604j, (String) obj2, str3, this);
                return objM10507b0 == ap1Var ? ap1Var : objM10507b0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot0(zt0 zt0Var, int i, String str, nn1 nn1Var) {
        super(2, nn1Var);
        this.f26200r = zt0Var;
        this.f26198p = i;
        this.f26201s = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot0(a29 a29Var, String str, int i, String str2, nn1 nn1Var) {
        super(2, nn1Var);
        this.f26199q = a29Var;
        this.f26201s = str;
        this.f26198p = i;
        this.f26200r = str2;
    }
}
