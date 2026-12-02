package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t72 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f33467m;

    /* JADX INFO: renamed from: n */
    public boolean f33468n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ c82 f33469o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ u62 f33470p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t72(c82 c82Var, u62 u62Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f33467m = b;
        this.f33469o = c82Var;
        this.f33470p = u62Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f33467m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((t72) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f33467m;
        u62 u62Var = this.f33470p;
        c82 c82Var = this.f33469o;
        switch (b) {
            case 0:
                return new t72(c82Var, u62Var, nn1Var, (byte) 0);
            default:
                return new t72(c82Var, u62Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f33467m;
        u62 u62Var = this.f33470p;
        c82 c82Var = this.f33469o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f33468n;
                dc9 dc9Var = dc9.f5870a;
                if (!z) {
                    yy4.m12769w(obj);
                    z44 z44Var = c82Var.f3845a;
                    String str = u62Var.f35179a;
                    List list = c82Var.f3868x;
                    this.f33468n = true;
                    Object objM2782O = e65.m2782O(z44Var.f42844b, new x42((Object) list, (Object) z44Var, (Object) str, (nn1) null, (byte) 12), this);
                    if (objM2782O != ap1Var) {
                        objM2782O = dc9Var;
                    }
                    if (objM2782O == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                return dc9Var;
            default:
                boolean z2 = this.f33468n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                in3 in3Var = c82Var.f3846b;
                this.f33468n = true;
                Object objM5224b = in3Var.m5224b(u62Var, this);
                return objM5224b == ap1Var ? ap1Var : objM5224b;
        }
    }
}
