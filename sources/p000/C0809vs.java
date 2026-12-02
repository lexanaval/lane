package p000;

/* JADX INFO: renamed from: vs */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0809vs extends qa4 implements n83 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f37494j = 1;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f37495k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f37496l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0809vs(InterfaceC0883xs interfaceC0883xs, tp2 tp2Var) {
        super(3);
        ks2 ks2Var = ks2.f18529b;
        this.f37495k = interfaceC0883xs;
        this.f37496l = tp2Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        long j;
        byte b = this.f37494j;
        Object obj4 = this.f37496l;
        Object obj5 = this.f37495k;
        switch (b) {
            case 0:
                u15 u15Var = (u15) obj;
                l36 l36VarMo30s = ((o15) obj2).mo30s(((nl1) obj3).f24018a);
                if (!u15Var.mo1151o0() || ((Boolean) ((y73) obj5).mo37c(((b89) obj4).f2277d.getValue())).booleanValue()) {
                    j = (((long) l36VarMo30s.f19043i) << 32) | (((long) l36VarMo30s.f19044j) & 4294967295L);
                } else {
                    j = 0;
                }
                return u15Var.mo7507T((int) (j >> 32), (int) (j & 4294967295L), xn2.f40641i, new C0772us(l36VarMo30s, (byte) 0));
            default:
                k93 k93Var = (k93) obj2;
                ((Number) obj3).intValue();
                k93Var.m6065c0(1840112047);
                ob5 ob5VarMo6714D = ((ob5) obj).mo6714D(op2.m8097b(((InterfaceC0883xs) obj5).mo2450a(), (tp2) obj4, ks2.f18529b, null, "animateEnterExit", k93Var, 0, 28));
                k93Var.m6090p(false);
                return ob5VarMo6714D;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0809vs(y73 y73Var, b89 b89Var) {
        super(3);
        this.f37495k = y73Var;
        this.f37496l = b89Var;
    }
}
