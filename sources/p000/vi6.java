package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vi6 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f37135m;

    /* JADX INFO: renamed from: n */
    public boolean f37136n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ bj6 f37137o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ s39 f37138p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vi6(bj6 bj6Var, s39 s39Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f37135m = b;
        this.f37137o = bj6Var;
        this.f37138p = s39Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f37135m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((vi6) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f37135m;
        s39 s39Var = this.f37138p;
        bj6 bj6Var = this.f37137o;
        switch (b) {
            case 0:
                return new vi6(bj6Var, s39Var, nn1Var, (byte) 0);
            default:
                return new vi6(bj6Var, s39Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f37135m;
        s39 s39Var = this.f37138p;
        bj6 bj6Var = this.f37137o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f37136n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                d54 d54Var = bj6Var.f2737a;
                String str = s39Var.f31527b;
                this.f37136n = true;
                Object objMo5o = d54Var.mo5o(str, this);
                return objMo5o == ap1Var ? ap1Var : objMo5o;
            default:
                boolean z2 = this.f37136n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                d54 d54Var2 = bj6Var.f2737a;
                String str2 = s39Var.f31527b;
                this.f37136n = true;
                Object objMo5o2 = d54Var2.mo5o(str2, this);
                return objMo5o2 == ap1Var ? ap1Var : objMo5o2;
        }
    }
}
