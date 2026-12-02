package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u49 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f35101m;

    /* JADX INFO: renamed from: n */
    public boolean f35102n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ j39 f35103o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f35104p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u49(j39 j39Var, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f35101m = b;
        this.f35103o = j39Var;
        this.f35104p = ef5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f35101m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((u49) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f35101m;
        ef5 ef5Var = this.f35104p;
        j39 j39Var = this.f35103o;
        switch (b) {
            case 0:
                return new u49(j39Var, ef5Var, nn1Var, (byte) 0);
            default:
                return new u49(j39Var, ef5Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f35101m;
        j39 j39Var = this.f35103o;
        ef5 ef5Var = this.f35104p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f35102n;
                if (!z) {
                    yy4.m12769w(obj);
                    m83 m83Var = (m83) ef5Var.getValue();
                    if (m83Var != null) {
                        String str = j39Var.f15651a;
                        this.f35102n = true;
                        Object objMo5o = m83Var.mo5o(str, this);
                        return objMo5o == ap1Var ? ap1Var : objMo5o;
                    }
                    fr2.m3618q("Required value was null.");
                } else {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
            default:
                boolean z2 = this.f35102n;
                if (!z2) {
                    yy4.m12769w(obj);
                    m83 m83Var2 = (m83) ef5Var.getValue();
                    if (m83Var2 != null) {
                        String str2 = j39Var.f15651a;
                        this.f35102n = true;
                        Object objMo5o2 = m83Var2.mo5o(str2, this);
                        return objMo5o2 == ap1Var ? ap1Var : objMo5o2;
                    }
                    fr2.m3618q("Required value was null.");
                } else {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}
