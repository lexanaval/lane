package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class af1 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f682m;

    /* JADX INFO: renamed from: n */
    public ef5 f683n;

    /* JADX INFO: renamed from: o */
    public boolean f684o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ ef5 f685p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ e42 f686q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ ce4 f687r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f688s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ af1(ef5 ef5Var, e42 e42Var, ce4 ce4Var, ef5 ef5Var2, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f682m = b;
        this.f685p = ef5Var;
        this.f686q = e42Var;
        this.f687r = ce4Var;
        this.f688s = ef5Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f682m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((af1) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f682m) {
            case 0:
                return new af1(this.f685p, this.f686q, this.f687r, this.f688s, nn1Var, (byte) 0);
            default:
                return new af1(this.f685p, this.f686q, this.f687r, this.f688s, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f682m;
        dc9 dc9Var = dc9.f5870a;
        ce4 ce4Var = this.f687r;
        e42 e42Var = this.f686q;
        ef5 ef5Var = this.f685p;
        ef5 ef5Var2 = this.f688s;
        ap1 ap1Var = ap1.f1423i;
        bc1 bc1Var = null;
        switch (b) {
            case 0:
                boolean z = this.f684o;
                try {
                    if (!z) {
                        yy4.m12769w(obj);
                        lx5 lx5Var = (lx5) ef5Var.getValue();
                        if (lx5Var != null) {
                            this.f683n = ef5Var2;
                            this.f684o = true;
                            obj = AbstractC0021ak.m346o(AbstractC0021ak.m325C(lx5Var, e42Var, ce4Var, 48), this);
                            if (obj == ap1Var) {
                                return ap1Var;
                            }
                        }
                        ef5Var2.setValue(bc1Var);
                        return dc9Var;
                    }
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ef5Var2 = this.f683n;
                    yy4.m12769w(obj);
                    bc1Var = (bc1) obj;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                }
                ef5Var2.setValue(bc1Var);
                return dc9Var;
            default:
                boolean z2 = this.f684o;
                if (!z2) {
                    yy4.m12769w(obj);
                    float f = hq6.f13223c;
                    lx5 lx5Var2 = (lx5) ef5Var.getValue();
                    if (lx5Var2 != null) {
                        this.f683n = ef5Var2;
                        this.f684o = true;
                        obj = e65.m2800y(lx5Var2, e42Var, ce4Var, pq3.f27673i, this);
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                    }
                    float f2 = hq6.f13223c;
                    ef5Var2.setValue(bc1Var);
                    return dc9Var;
                }
                if (!z2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ef5Var2 = this.f683n;
                yy4.m12769w(obj);
                bc1Var = (bc1) obj;
                float f3 = hq6.f13223c;
                ef5Var2.setValue(bc1Var);
                return dc9Var;
        }
    }
}
