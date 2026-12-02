package p000;

/* JADX INFO: renamed from: ww */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0850ww implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39353i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ id0 f39354j;

    public /* synthetic */ C0850ww(id0 id0Var, byte b) {
        this.f39353i = b;
        this.f39354j = id0Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f39353i;
        id0 id0Var = this.f39354j;
        switch (b) {
            case 0:
                String strM5004m = id0Var.m5004m();
                if (id0Var.f14301A) {
                    return null;
                }
                return strM5004m;
            case 1:
                return Long.valueOf(id0Var.m5005n());
            case 2:
                return id0Var.m5004m();
            case 3:
                return Long.valueOf(id0Var.m5005n());
            case 4:
                rb0 rb0Var = id0Var.f14331y;
                if (rb0Var != null) {
                    return rb0Var.f30251e;
                }
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                String str = (String) id0Var.f14320n.f32186i.getValue();
                return str == null ? id0Var.m5003l() : str;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new ox5(id0Var.m5004m(), Long.valueOf(id0Var.m5005n()));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return id0Var.m5004m();
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return Long.valueOf(id0Var.m5005n());
            case 9:
                String strM5004m2 = id0Var.m5004m();
                if (id0Var.f14301A) {
                    return null;
                }
                return strM5004m2;
            case 10:
                return Long.valueOf(id0Var.m5005n());
            case 11:
                String strM5004m3 = id0Var.m5004m();
                if (id0Var.f14301A) {
                    return null;
                }
                return strM5004m3;
            case 12:
                return Long.valueOf(id0Var.m5005n());
            case 13:
                String strM5004m4 = id0Var.m5004m();
                if (id0Var.f14301A) {
                    return null;
                }
                return strM5004m4;
            case 14:
                return Long.valueOf(id0Var.m5005n());
            case 15:
                return (t07) id0Var.f14322p.f32186i.getValue();
            case 16:
                return Boolean.valueOf(id0Var.f14301A);
            case 17:
                return id0Var.m5004m();
            case 18:
                return Long.valueOf(id0Var.m5005n());
            case 19:
                return id0Var.m5004m();
            case 20:
                return Long.valueOf(id0Var.m5005n());
            case 21:
                return id0Var.m5004m();
            case 22:
                return Long.valueOf(id0Var.m5005n());
            case 23:
                return id0Var.m5004m();
            case 24:
                return Long.valueOf(id0Var.m5005n());
            case 25:
                return id0Var.m5004m();
            case 26:
                return Long.valueOf(id0Var.m5005n());
            case 27:
                String str2 = (String) id0Var.f14320n.f32186i.getValue();
                return str2 == null ? id0Var.m5003l() : str2;
            case 28:
                return id0Var.m5004m();
            default:
                return Long.valueOf(id0Var.m5005n());
        }
    }
}
