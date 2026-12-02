package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fc0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9180i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ id0 f9181j;

    public /* synthetic */ fc0(id0 id0Var, byte b) {
        this.f9180i = b;
        this.f9181j = id0Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f9180i;
        boolean z = false;
        id0 id0Var = this.f9181j;
        switch (b) {
            case 0:
                id0Var.f14325s.mo11013g(null);
                return dc9.f5870a;
            case 1:
                String str = (String) obj;
                str.getClass();
                return (pk7) id0Var.f14330x.m2762b(pk7.Companion.serializer(), str);
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                return (vk7) id0Var.f14330x.m2762b(vk7.Companion.serializer(), str2);
            case 3:
                u62 u62Var = (u62) obj;
                u62Var.getClass();
                return Boolean.valueOf(z14.m12812k(e72.m2817k(id0Var), u62Var));
            case 4:
                t07 t07Var = (t07) obj;
                t07Var.getClass();
                if (!id0Var.f14301A && z14.m12812k(id0Var.f14322p.f32186i.getValue(), t07Var)) {
                }
                return Boolean.valueOf(z);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                sm6 sm6Var = (sm6) obj;
                sm6Var.getClass();
                if (z14.m12812k(id0Var.m5004m(), sm6Var.f32567b) && id0Var.m5005n() == sm6Var.f32568c) {
                }
                return Boolean.valueOf(z);
            default:
                t07 t07Var2 = (t07) obj;
                t07Var2.getClass();
                if (!id0Var.f14301A && z14.m12812k(id0Var.f14322p.f32186i.getValue(), t07Var2)) {
                }
                return Boolean.valueOf(z);
        }
        z = true;
        return Boolean.valueOf(z);
    }
}
