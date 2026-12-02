package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class t73 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f33471m;

    /* JADX INFO: renamed from: n */
    public boolean f33472n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ u73 f33473o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f33474p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t73(u73 u73Var, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f33471m = b;
        this.f33473o = u73Var;
        this.f33474p = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f33471m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((t73) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f33471m;
        String str = this.f33474p;
        u73 u73Var = this.f33473o;
        switch (b) {
            case 0:
                return new t73(u73Var, str, nn1Var, (byte) 0);
            default:
                return new t73(u73Var, str, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f33471m;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        u73 u73Var = this.f33473o;
        String str = this.f33474p;
        switch (b) {
            case 0:
                boolean z = this.f33472n;
                if (!z) {
                    yy4.m12769w(obj);
                    r69 r69Var = u73Var.f35231c;
                    this.f33472n = true;
                    if (r69Var.f30067a.m8663c(str, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                j39 j39Var = ((i73) u73Var.f35238j.f32186i.getValue()).f13937a;
                if (!z14.m12812k(j39Var != null ? j39Var.f15651a : null, str)) {
                    return dc9Var;
                }
                u73Var.f35235g.m11908h();
                return dc9Var;
            default:
                boolean z2 = this.f33472n;
                if (!z2) {
                    yy4.m12769w(obj);
                    r69 r69Var2 = u73Var.f35231c;
                    this.f33472n = true;
                    if (r69Var2.f30067a.m8663c(str, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                j39 j39Var2 = ((i73) u73Var.f35238j.f32186i.getValue()).f13937a;
                if (!z14.m12812k(j39Var2 != null ? j39Var2.f15651a : null, str)) {
                    return dc9Var;
                }
                u73Var.f35235g.m11908h();
                return dc9Var;
        }
    }
}
