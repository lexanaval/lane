package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vh8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f37104m;

    /* JADX INFO: renamed from: n */
    public boolean f37105n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ xh8 f37106o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ uh8 f37107p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f37108q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vh8(xh8 xh8Var, uh8 uh8Var, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f37104m = b;
        this.f37106o = xh8Var;
        this.f37107p = uh8Var;
        this.f37108q = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37104m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((vh8) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f37104m) {
            case 0:
                return new vh8(this.f37106o, this.f37107p, this.f37108q, nn1Var, (byte) 0);
            default:
                return new vh8(this.f37106o, this.f37107p, this.f37108q, nn1Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003d -> B:17:0x003f). Please report as a decompilation issue!!! */
    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        boolean zBooleanValue;
        Object value;
        Object objMo37c;
        xf8 xf8Var;
        xf8 xf8Var2;
        xf8 xf8Var3;
        byte b = this.f37104m;
        ap1 ap1Var = ap1.f1423i;
        xh8 xh8Var = this.f37106o;
        uh8 uh8Var = this.f37107p;
        qo1 qo1Var = this.f27540j;
        long j = this.f37108q;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                boolean z = this.f37105n;
                try {
                    if (!z) {
                        yy4.m12769w(obj);
                        if (xh8Var.m12166a(uh8Var, j)) {
                            C0934z5 c0934z5 = xh8Var.f40322e;
                            this.f37105n = true;
                            objMo37c = c0934z5.mo37c(this);
                            if (objMo37c == ap1Var) {
                                return ap1Var;
                            }
                        }
                        return dc9Var;
                    }
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objMo37c = obj;
                    zBooleanValue = ((Boolean) objMo37c).booleanValue();
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    zBooleanValue = false;
                }
                boolean z2 = zBooleanValue;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (xh8Var.m12166a(uh8Var, j)) {
                    mg8 mg8Var = xh8Var.f40325h;
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, yh8.m12639a((yh8) value, false, z2, null, null, false, null, null, 125)));
                }
                return dc9Var;
            default:
                ko3 ko3Var = ko3.f18367w;
                boolean z3 = this.f37105n;
                if (!z3) {
                    yy4.m12769w(obj);
                    if (xh8Var.f40337t) {
                    }
                    xf8Var = xh8Var.f40333p;
                    qo1Var.getClass();
                    if (xf8Var == qo1Var.mo89O(ko3Var)) {
                        xh8Var.f40333p = null;
                    }
                    return dc9Var;
                }
                if (!z3) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                try {
                    yy4.m12769w(obj);
                    if (xh8Var.f40337t || !xh8Var.m12166a(uh8Var, j)) {
                        xf8Var2 = xh8Var.f40333p;
                        qo1Var.getClass();
                        if (xf8Var2 == qo1Var.mo89O(ko3Var)) {
                            xh8Var.f40333p = null;
                        }
                    } else {
                        if (!((yh8) xh8Var.f40325h.getValue()).f41892e && ((xf8Var3 = xh8Var.f40330m) == null || !xf8Var3.mo892g())) {
                            xh8Var.m12174j(uh8Var, true);
                        }
                        if (xh8Var.f40337t || !xh8Var.m12166a(uh8Var, j)) {
                            xf8Var = xh8Var.f40333p;
                            qo1Var.getClass();
                            if (xf8Var == qo1Var.mo89O(ko3Var)) {
                                xh8Var.f40333p = null;
                            }
                        } else {
                            this.f37105n = true;
                            if (C0860x5.m11865s(1000L, this) == ap1Var) {
                                return ap1Var;
                            }
                            if (xh8Var.f40337t) {
                            }
                            xf8Var2 = xh8Var.f40333p;
                            qo1Var.getClass();
                            if (xf8Var2 == qo1Var.mo89O(ko3Var)) {
                                xh8Var.f40333p = null;
                            }
                        }
                    }
                    return dc9Var;
                } catch (Throwable th) {
                    xf8 xf8Var4 = xh8Var.f40333p;
                    qo1Var.getClass();
                    if (xf8Var4 == qo1Var.mo89O(ko3Var)) {
                        xh8Var.f40333p = null;
                    }
                    throw th;
                }
        }
    }
}
