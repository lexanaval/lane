package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ux6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f36257m;

    /* JADX INFO: renamed from: n */
    public boolean f36258n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ vx6 f36259o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ sx6 f36260p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ux6(vx6 vx6Var, sx6 sx6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f36257m = b;
        this.f36259o = vx6Var;
        this.f36260p = sx6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36257m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ux6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f36257m;
        sx6 sx6Var = this.f36260p;
        vx6 vx6Var = this.f36259o;
        switch (b) {
            case 0:
                return new ux6(vx6Var, sx6Var, nn1Var, (byte) 0);
            default:
                return new ux6(vx6Var, sx6Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        Object objM9501P;
        Object value;
        Object objM9501P2;
        Object value2;
        rx6 rx6Var;
        byte b = this.f36257m;
        sx6 sx6Var = this.f36260p;
        qo1 qo1Var = this.f27540j;
        ap1 ap1Var = ap1.f1423i;
        vx6 vx6Var = this.f36259o;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = null;
        switch (b) {
            case 0:
                boolean z = this.f36258n;
                if (!z) {
                    yy4.m12769w(obj);
                    C0177ep c0177ep = new C0177ep(vx6Var, sx6Var, nn1Var, (byte) 14);
                    this.f36258n = true;
                    objM9501P = s05.m9501P(4500L, c0177ep, this);
                    if (objM9501P == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM9501P = obj;
                }
                a07 a07Var = (a07) objM9501P;
                if (a07Var == null) {
                    a07Var = new a07(0, null, 15);
                }
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (vx6Var.m11152t(sx6Var)) {
                    mg8 mg8Var = vx6Var.f37791j;
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, rx6.m9442a((rx6) value, a07Var, null, null, 6)));
                }
                return dc9Var;
            default:
                boolean z2 = this.f36258n;
                if (!z2) {
                    yy4.m12769w(obj);
                    tx6 tx6Var = new tx6(vx6Var, null, (byte) 1);
                    this.f36258n = true;
                    objM9501P2 = s05.m9501P(6000L, tx6Var, this);
                    if (objM9501P2 == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                    objM9501P2 = obj;
                }
                qq7 qq7Var = (qq7) objM9501P2;
                qo1Var.getClass();
                b04.m782t(qo1Var);
                if (vx6Var.m11152t(sx6Var)) {
                    pq7 pq7Var = qq7Var instanceof pq7 ? (pq7) qq7Var : null;
                    Map map = pq7Var != null ? (Map) pq7Var.f27693a : null;
                    if (map == null) {
                        map = xn2.f40641i;
                    }
                    Map map2 = map;
                    mg8 mg8Var2 = vx6Var.f37791j;
                    do {
                        value2 = mg8Var2.getValue();
                        rx6Var = (rx6) value2;
                    } while (!mg8Var2.m7179k(value2, rx6.m9442a(rx6Var, null, null, dy6.m2624a(rx6Var.f31287c, wx6.m11713a((cp7) map2.get("gif/simpson")), wx6.m11713a((cp7) map2.get("gif/wtf")), wx6.m11713a((cp7) map2.get("gif/nyan-cat")), null, 8), 3)));
                }
                return dc9Var;
        }
    }
}
