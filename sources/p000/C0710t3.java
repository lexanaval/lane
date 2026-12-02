package p000;

/* JADX INFO: renamed from: t3 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0710t3 implements nn4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f33293a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f33294b;

    public /* synthetic */ C0710t3(sn4 sn4Var, Object obj, byte b) {
        this.f33293a = b;
        this.f33294b = obj;
    }

    @Override // p000.nn4
    /* JADX INFO: renamed from: a */
    public final void mo1584a() {
        byte b = this.f33293a;
        Object obj = this.f33294b;
        switch (b) {
            case 0:
                ((C0120d4) obj).m2219u(false);
                break;
            case 1:
                ((x52) obj).m11875t(false);
                break;
            case 2:
                ((nj3) obj).m7589v(false);
                break;
            case 3:
                ((ad7) obj).m254f(false);
                break;
            case 4:
                ((el2) obj).m3000z();
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                r78 r78Var = (r78) obj;
                if (!r78Var.f30102e && r78Var.f30101d) {
                    r78Var.f30101d = false;
                    r78Var.m9205b();
                    break;
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                c69 c69Var = (c69) obj;
                if (!c69Var.f3781e && c69Var.f3780d) {
                    c69Var.f3780d = false;
                    c69Var.m1597b();
                    break;
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                s69 s69Var = (s69) obj;
                if (!s69Var.f31708h && s69Var.f31707g) {
                    s69Var.f31707g = false;
                    s69Var.m9642b();
                    break;
                }
                break;
            default:
                ((xf8) obj).mo895i(null);
                break;
        }
    }
}
