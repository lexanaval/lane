package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ow4 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26382i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ uz4 f26383j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ rh7 f26384k;

    public /* synthetic */ ow4(uz4 uz4Var, rh7 rh7Var, byte b) {
        this.f26382i = b;
        this.f26383j = uz4Var;
        this.f26384k = rh7Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f26382i;
        dc9 dc9Var = dc9.f5870a;
        uz4 uz4Var = this.f26383j;
        switch (b) {
            case 0:
                List list = (List) obj;
                int iIntValue = ((Integer) obj2).intValue();
                String str = (String) obj3;
                list.getClass();
                uz4Var.m10843t();
                l86.m6593H(uz4Var.f36312d, list, iIntValue, str, str != null ? new k96(str) : null, null, null, this.f26384k, null, 1520);
                break;
            default:
                List list2 = (List) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                String str2 = (String) obj3;
                list2.getClass();
                str2.getClass();
                uz4Var.m10843t();
                l86.m6593H(uz4Var.f36312d, list2, iIntValue2, null, new n96(str2), new C0563p5(EnumC0309i9.f14083o, str2), null, this.f26384k, null, 1460);
                break;
        }
        return dc9Var;
    }
}
