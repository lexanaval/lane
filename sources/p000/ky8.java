package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ky8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f18846m;

    /* JADX INFO: renamed from: n */
    public boolean f18847n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ my8 f18848o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f18849p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ky8(my8 my8Var, float f, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f18846m = b;
        this.f18848o = my8Var;
        this.f18849p = f;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f18846m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ky8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f18846m;
        float f = this.f18849p;
        my8 my8Var = this.f18848o;
        switch (b) {
            case 0:
                return new ky8(my8Var, f, nn1Var, (byte) 0);
            default:
                return new ky8(my8Var, f, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM8474b;
        Object objM8474b2;
        byte b = this.f18846m;
        dc9 dc9Var = dc9.f5870a;
        float f = this.f18849p;
        ap1 ap1Var = ap1.f1423i;
        my8 my8Var = this.f18848o;
        switch (b) {
            case 0:
                boolean z = this.f18847n;
                if (!z) {
                    yy4.m12769w(obj);
                    C0585pr c0585pr = my8Var.f23012B;
                    if (c0585pr == null) {
                        return dc9Var;
                    }
                    Float f2 = new Float(f);
                    InterfaceC0181et interfaceC0181et = my8Var.f23018z ? mp8.f22609f : my8Var.f23017y;
                    this.f18847n = true;
                    objM8474b = C0585pr.m8474b(c0585pr, f2, interfaceC0181et, null, null, this, 12);
                    if (objM8474b == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM8474b = obj;
                }
                return dc9Var;
            default:
                boolean z2 = this.f18847n;
                if (!z2) {
                    yy4.m12769w(obj);
                    C0585pr c0585pr2 = my8Var.f23011A;
                    if (c0585pr2 == null) {
                        return dc9Var;
                    }
                    Float f3 = new Float(f);
                    InterfaceC0181et interfaceC0181et2 = my8Var.f23018z ? mp8.f22609f : my8Var.f23017y;
                    this.f18847n = true;
                    objM8474b2 = C0585pr.m8474b(c0585pr2, f3, interfaceC0181et2, null, null, this, 12);
                    if (objM8474b2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM8474b2 = obj;
                }
                return dc9Var;
        }
    }
}
