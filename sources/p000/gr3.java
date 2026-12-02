package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gr3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f11677m;

    /* JADX INFO: renamed from: n */
    public boolean f11678n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ Object f11679o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ae2 f11680p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ zz1 f11681q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ e42 f11682r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gr3(ae2 ae2Var, zz1 zz1Var, e42 e42Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f11677m = b;
        this.f11680p = ae2Var;
        this.f11681q = zz1Var;
        this.f11682r = e42Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws Throwable {
        byte b = this.f11677m;
        dc9 dc9Var = dc9.f5870a;
        fo7 fo7Var = (fo7) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((gr3) mo6u(nn1Var, fo7Var)).mo7w(dc9Var);
                return ap1.f1423i;
            default:
                return ((gr3) mo6u(nn1Var, fo7Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f11677m) {
            case 0:
                gr3 gr3Var = new gr3(this.f11680p, this.f11681q, this.f11682r, nn1Var, (byte) 0);
                gr3Var.f11679o = obj;
                return gr3Var;
            default:
                gr3 gr3Var2 = new gr3(this.f11680p, this.f11681q, this.f11682r, nn1Var, (byte) 1);
                gr3Var2.f11679o = obj;
                return gr3Var2;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws Throwable {
        byte b = this.f11677m;
        ae2 ae2Var = this.f11680p;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                fo7 fo7Var = (fo7) this.f11679o;
                boolean z = this.f11678n;
                if (!z) {
                    yy4.m12769w(obj);
                    String str = io7.m5232b(ae2Var, fo7Var).f27603b;
                    this.f11679o = null;
                    this.f11678n = true;
                    obj = hr3.f13251d.m7887C(str, new lt0(new cn3((byte) 7), this.f11681q, str, null, (byte) 2), this);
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
                throw ov6.m8181i(obj);
            default:
                fo7 fo7Var2 = (fo7) this.f11679o;
                boolean z2 = this.f11678n;
                if (!z2) {
                    yy4.m12769w(obj);
                    String str2 = io7.m5232b(ae2Var, fo7Var2).f27603b;
                    e42 e42Var = this.f11682r;
                    this.f11679o = null;
                    this.f11678n = true;
                    obj = hr3.f13251d.m7887C(str2, new lt0(new mi3((Object) e42Var, (byte) 9), this.f11681q, str2, null, (byte) 2), this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                obj.getClass();
                return ((sq3) obj).f32730a;
        }
    }
}
