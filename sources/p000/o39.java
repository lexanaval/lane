package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class o39 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f24797m;

    /* JADX INFO: renamed from: n */
    public boolean f24798n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ r39 f24799o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ s39 f24800p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o39(r39 r39Var, s39 s39Var, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f24797m = b;
        this.f24799o = r39Var;
        this.f24800p = s39Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f24797m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((o39) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f24797m;
        s39 s39Var = this.f24800p;
        r39 r39Var = this.f24799o;
        switch (b) {
            case 0:
                return new o39(r39Var, s39Var, nn1Var, (byte) 0);
            case 1:
                return new o39(r39Var, s39Var, nn1Var, (byte) 1);
            default:
                return new o39(r39Var, s39Var, nn1Var, (byte) 2);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f24797m;
        s39 s39Var = this.f24800p;
        r39 r39Var = this.f24799o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f24798n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                d54 d54Var = r39Var.f29923a;
                String str = s39Var.f31527b;
                this.f24798n = true;
                Object objMo5o = d54Var.mo5o(str, this);
                return objMo5o == ap1Var ? ap1Var : objMo5o;
            case 1:
                boolean z2 = this.f24798n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                d54 d54Var2 = r39Var.f29923a;
                String str2 = s39Var.f31527b;
                this.f24798n = true;
                Object objMo5o2 = d54Var2.mo5o(str2, this);
                return objMo5o2 == ap1Var ? ap1Var : objMo5o2;
            default:
                boolean z3 = this.f24798n;
                if (z3) {
                    if (z3) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                d54 d54Var3 = r39Var.f29923a;
                String str3 = s39Var.f31527b;
                this.f24798n = true;
                Object objMo5o3 = d54Var3.mo5o(str3, this);
                return objMo5o3 == ap1Var ? ap1Var : objMo5o3;
        }
    }
}
