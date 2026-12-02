package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k77 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17398i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ id0 f17399j;

    public /* synthetic */ k77(id0 id0Var, byte b) {
        this.f17398i = b;
        this.f17399j = id0Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        byte b = this.f17398i;
        id0 id0Var = this.f17399j;
        switch (b) {
            case 0:
                return Long.valueOf(id0Var.m5005n());
            case 1:
                return id0Var.m5004m();
            case 2:
                return Long.valueOf(id0Var.m5005n());
            case 3:
                return (t07) id0Var.f14322p.f32186i.getValue();
            case 4:
                return Long.valueOf(id0Var.m5005n());
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return id0Var.m5004m();
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return Long.valueOf(id0Var.m5005n());
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = (String) id0Var.f14320n.f32186i.getValue();
                return str == null ? id0Var.m5003l() : str;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return id0Var.m5004m();
            case 9:
                return Long.valueOf(id0Var.m5005n());
            case 10:
                return id0Var.m5004m();
            case 11:
                return Long.valueOf(id0Var.m5005n());
            case 12:
                return id0Var.m5004m();
            case 13:
                return Long.valueOf(id0Var.m5005n());
            case 14:
                String str2 = (String) id0Var.f14320n.f32186i.getValue();
                return str2 == null ? id0Var.m5003l() : str2;
            case 15:
                return id0Var.m5004m();
            default:
                return Long.valueOf(id0Var.m5005n());
        }
    }
}
