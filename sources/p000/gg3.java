package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gg3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11044i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f11045j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f11046k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f11047l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f11048m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f11049n;

    public /* synthetic */ gg3(bh1 bh1Var, rx6 rx6Var, ob5 ob5Var, boolean z, w73 w73Var) {
        this.f11044i = (byte) 4;
        this.f11046k = bh1Var;
        this.f11047l = rx6Var;
        this.f11048m = ob5Var;
        this.f11045j = z;
        this.f11049n = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        int iM3459g;
        int iM3459g2;
        byte b = this.f11044i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f11049n;
        Object obj4 = this.f11048m;
        Object obj5 = this.f11047l;
        Object obj6 = this.f11046k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                kg3.m6286i((List) obj6, (yi4) obj5, (String) obj4, (String) obj3, this.f11045j, (k93) obj, i15.m4828F(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                rk4.m9310a((sk4) obj6, this.f11045j, (w73) obj5, (y73) obj4, (w73) obj3, (k93) obj, i15.m4828F(28033));
                break;
            case 2:
                ((Integer) obj2).getClass();
                mk6.m7211b((ok6) obj6, (y73) obj5, (w73) obj4, (ob5) obj3, this.f11045j, (k93) obj, i15.m4828F(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                hq6.m4693y((String) obj4, (y73) obj6, (w73) obj5, (ob5) obj3, this.f11045j, (k93) obj, i15.m4828F(1));
                break;
            case 4:
                bh1 bh1Var = (bh1) obj6;
                rx6 rx6Var = (rx6) obj5;
                ob5 ob5Var = (ob5) obj4;
                w73 w73Var = (w73) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    fx6 fx6Var = rx6Var.f31286b;
                    Boolean boolValueOf = Boolean.valueOf(this.f11045j);
                    int i = fx6.f10192e;
                    bh1Var.mo1172s(fx6Var, ob5Var, boolValueOf, w73Var, k93Var, 0);
                }
                break;
            default:
                bk7 bk7Var = (bk7) obj6;
                pv8 pv8Var = (pv8) obj5;
                ce3 ce3Var = (ce3) obj4;
                bk7 bk7Var2 = (bk7) obj3;
                bk7Var.f2804i = nq5.m7695g(bk7Var.f2804i, ((nq5) obj2).f24231a);
                uw8 uw8Var = pv8Var.f27966b;
                p79 p79Var = pv8Var.f27965a;
                sw8 sw8VarM10814c = uw8Var.m10814c();
                if (sw8VarM10814c != null) {
                    fd5 fd5Var = sw8VarM10814c.f32983b;
                    pv8Var.m8536A(ce3Var, nq5.m7695g(bk7Var2.f2804i, bk7Var.f2804i));
                    boolean z = this.f11045j;
                    if (z) {
                        iM3459g = fd5Var.m3459g(pv8Var.m8549n());
                        long j = p79Var.m8327d().f37528l;
                        int i2 = dx8.f6869c;
                        iM3459g2 = (int) (j & 4294967295L);
                    } else {
                        long j2 = p79Var.m8327d().f37528l;
                        int i3 = dx8.f6869c;
                        iM3459g = (int) (j2 >> 32);
                        iM3459g2 = fd5Var.m3459g(pv8Var.m8549n());
                    }
                    int i4 = iM3459g;
                    int i5 = iM3459g2;
                    long j3 = p79Var.m8327d().f37528l;
                    long jM8537B = pv8Var.m8537B(p79Var.m8327d(), i4, i5, z, fv7.f10098c0, false, false, new ne3(9));
                    if (dx8.m2611d(j3) || !dx8.m2611d(jM8537B)) {
                        p79Var.m8331j(jM8537B);
                    }
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ gg3(sk4 sk4Var, boolean z, w73 w73Var, y73 y73Var, w73 w73Var2, int i) {
        this.f11044i = (byte) 1;
        this.f11046k = sk4Var;
        this.f11045j = z;
        this.f11047l = w73Var;
        this.f11048m = y73Var;
        this.f11049n = w73Var2;
    }

    public /* synthetic */ gg3(bk7 bk7Var, pv8 pv8Var, ce3 ce3Var, bk7 bk7Var2, boolean z) {
        this.f11044i = (byte) 5;
        this.f11046k = bk7Var;
        this.f11047l = pv8Var;
        this.f11048m = ce3Var;
        this.f11049n = bk7Var2;
        this.f11045j = z;
    }

    public /* synthetic */ gg3(Object obj, Object obj2, Object obj3, Object obj4, boolean z, int i, byte b) {
        this.f11044i = b;
        this.f11046k = obj;
        this.f11047l = obj2;
        this.f11048m = obj3;
        this.f11049n = obj4;
        this.f11045j = z;
    }

    public /* synthetic */ gg3(String str, y73 y73Var, w73 w73Var, ob5 ob5Var, boolean z, int i) {
        this.f11044i = (byte) 3;
        this.f11048m = str;
        this.f11046k = y73Var;
        this.f11047l = w73Var;
        this.f11049n = ob5Var;
        this.f11045j = z;
    }
}
