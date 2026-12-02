package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g84 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f10696i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ id0 f10697j;

    public /* synthetic */ g84(id0 id0Var, byte b) {
        this.f10696i = b;
        this.f10697j = id0Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f10696i;
        id0 id0Var = this.f10697j;
        switch (b) {
            case 0:
                return Long.valueOf(id0Var.m5005n());
            case 1:
                Object value = id0Var.f14322p.f32186i.getValue();
                return (t07) (id0Var.f14301A ? null : value);
            case 2:
                return (String) id0Var.f14320n.f32186i.getValue();
            case 3:
                String strM5004m = id0Var.m5004m();
                if (strM5004m != null) {
                    return AbstractC0454m7.m7106a(strM5004m);
                }
                return null;
            case 4:
                return (String) id0Var.f14320n.f32186i.getValue();
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return Long.valueOf(id0Var.m5005n());
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                Object value2 = id0Var.f14322p.f32186i.getValue();
                return (t07) (id0Var.f14301A ? null : value2);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return Long.valueOf(id0Var.m5005n());
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return id0Var.m5004m();
            case 9:
                return Long.valueOf(id0Var.m5005n());
            case 10:
                String str = (String) id0Var.f14320n.f32186i.getValue();
                return str == null ? id0Var.m5003l() : str;
            case 11:
                t07 t07Var = (t07) id0Var.f14322p.f32186i.getValue();
                if (t07Var == null || id0Var.f14301A) {
                    return null;
                }
                return t07Var;
            case 12:
                return id0Var.m5004m();
            case 13:
                return Long.valueOf(id0Var.m5005n());
            case 14:
                String strM5004m2 = id0Var.m5004m();
                if (strM5004m2 == null || id0Var.f14301A) {
                    return null;
                }
                return strM5004m2;
            case 15:
                return Long.valueOf(id0Var.m5005n());
            case 16:
                return (t07) id0Var.f14322p.f32186i.getValue();
            case 17:
                String str2 = (String) id0Var.f14320n.f32186i.getValue();
                return str2 == null ? id0Var.m5003l() : str2;
            case 18:
                return id0Var.m5004m();
            case 19:
                return Long.valueOf(id0Var.m5005n());
            case 20:
                return id0Var.m5004m();
            case 21:
                return Long.valueOf(id0Var.m5005n());
            case 22:
                return id0Var.m5004m();
            case 23:
                return Long.valueOf(id0Var.m5005n());
            case 24:
                return id0Var.m5004m();
            case 25:
                return Long.valueOf(id0Var.m5005n());
            case 26:
                return id0Var.m5004m();
            case 27:
                return Long.valueOf(id0Var.m5005n());
            case 28:
                String str3 = (String) id0Var.f14320n.f32186i.getValue();
                return str3 == null ? id0Var.m5003l() : str3;
            default:
                return id0Var.m5004m();
        }
    }
}
