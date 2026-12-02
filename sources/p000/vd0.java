package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vd0 implements fx2, v83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36873i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f36874j;

    public /* synthetic */ vd0(Object obj, byte b) {
        this.f36873i = b;
        this.f36874j = obj;
    }

    @Override // p000.v83
    /* JADX INFO: renamed from: a */
    public final i83 mo2293a() {
        byte b = this.f36873i;
        Object obj = this.f36874j;
        switch (b) {
            case 0:
                return new C0567p9(2, (bc0) obj, bc0.class, "showAuthorizationError", "showAuthorizationError(Ljava/lang/String;)V", 4);
            case 1:
                return new C0567p9(2, (qn0) obj, qn0.class, "updateIdentity", "updateIdentity(Lcom/skiy/lane/presence/PresenceAuthIdentity;)V", 4);
            case 2:
                return new C0567p9(2, (eh6) obj, eh6.class, "reconcile", "reconcile(Lcom/skiy/lane/player/PlaybackState;)V", 4);
            case 3:
                return new C0567p9(2, (ek3) obj, ek3.class, "syncIdentity", "syncIdentity(Lcom/skiy/lane/presence/PresenceAuthIdentity;)V", 4);
            default:
                return new x83(2, (y73) obj, C0863x8.class, "suspendConversion0", "suspendConversion0(Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f36873i) {
            case 0:
                if ((obj instanceof fx2) && (obj instanceof v83)) {
                    return mo2293a().equals(((v83) obj).mo2293a());
                }
                return false;
            case 1:
                if ((obj instanceof fx2) && (obj instanceof v83)) {
                    return mo2293a().equals(((v83) obj).mo2293a());
                }
                return false;
            case 2:
                if ((obj instanceof fx2) && (obj instanceof v83)) {
                    return mo2293a().equals(((v83) obj).mo2293a());
                }
                return false;
            case 3:
                if ((obj instanceof fx2) && (obj instanceof v83)) {
                    return mo2293a().equals(((v83) obj).mo2293a());
                }
                return false;
            default:
                if ((obj instanceof fx2) && (obj instanceof v83)) {
                    return mo2293a().equals(((v83) obj).mo2293a());
                }
                return false;
        }
    }

    public final int hashCode() {
        switch (this.f36873i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return mo2293a().hashCode();
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        byte b = this.f36873i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f36874j;
        switch (b) {
            case 0:
                String str = (String) obj;
                bc0 bc0Var = (bc0) obj2;
                mg8 mg8Var = (mg8) bc0Var.f2446h;
                str.getClass();
                if (!bc0Var.f2440b && !z14.m12812k(mg8Var.getValue(), au4.f1688a)) {
                    mg8Var.m7181m(null, new xt4(str));
                }
                break;
            case 1:
                ((qn0) obj2).m8799p((t07) obj);
                break;
            case 2:
                sa6 sa6Var = (sa6) obj;
                eh6 eh6Var = (eh6) obj2;
                eh6Var.getClass();
                ky5 ky5Var = eh6Var.f7697b;
                sa6Var.getClass();
                dh6 dh6VarM2900d = eh6Var.m2900d();
                if (dh6VarM2900d != null) {
                    if (!s85.m9674u(dh6VarM2900d.f6166b, sa6Var)) {
                        ky5Var.setValue(null);
                        eh6Var.f7698c.setValue(null);
                    } else if (!dh6VarM2900d.f6168d && dh6VarM2900d.m2406a(sa6Var.f32012f)) {
                        ky5Var.setValue(dh6.m2405b(dh6VarM2900d, 0L, 0L, sa6Var.f32012f, true, 31));
                    }
                }
                break;
            case 3:
                ((ek3) obj2).m2977o((t07) obj);
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((y73) obj2).mo37c(bool);
                break;
        }
        return dc9Var;
    }
}
