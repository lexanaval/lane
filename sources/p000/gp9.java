package p000;

import org.w3c.dom.Node;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gp9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f11610i;

    public /* synthetic */ gp9(byte b) {
        this.f11610i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f11610i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                wo9 wo9Var = (wo9) obj;
                wo9Var.getClass();
                return wv8.m11686e("wish:", wo9Var.f39084a);
            case 1:
                ((wo9) obj).getClass();
                return "wish";
            case 2:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7084b(o38Var);
                return dc9Var;
            case 3:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7084b(o38Var2);
                return dc9Var;
            case 4:
                nm2 nm2Var = (nm2) obj;
                nm2Var.getClass();
                String nodeName = ((Node) nm2Var.f30433j).getNodeName();
                nodeName.getClass();
                return Boolean.valueOf(nodeName.equals("item"));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((ir9) obj).getClass();
                return Boolean.TRUE;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ho3 ho3Var = (ho3) obj;
                ho3Var.getClass();
                rn3 rn3Var = rn3.f30808b;
                ho3Var.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var.f13108a, "https://beta.laneapi.com/users/me/library");
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ho3 ho3Var2 = (ho3) obj;
                ho3Var2.getClass();
                rn3 rn3Var2 = rn3.f30808b;
                ho3Var2.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var2.f13108a, "https://beta.laneapi.com/user/playlists");
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ho3 ho3Var3 = (ho3) obj;
                ho3Var3.getClass();
                rn3 rn3Var3 = rn3.f30808b;
                ho3Var3.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var3.f13108a, "https://beta.laneapi.com/users/me");
                return dc9Var;
            case 9:
                ho3 ho3Var4 = (ho3) obj;
                ho3Var4.getClass();
                rn3 rn3Var4 = rn3.f30808b;
                ho3Var4.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var4.f13108a, "https://beta.laneapi.com/payment/pricing");
                return dc9Var;
            case 10:
                ho3 ho3Var5 = (ho3) obj;
                ho3Var5.getClass();
                rn3 rn3Var5 = rn3.f30808b;
                ho3Var5.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var5.f13108a, "https://beta.laneapi.com/config");
                return dc9Var;
            default:
                ho3 ho3Var6 = (ho3) obj;
                ho3Var6.getClass();
                rn3 rn3Var6 = rn3.f30808b;
                ho3Var6.f13109b = iz1.m5339G("GET");
                db9.m2295b(ho3Var6.f13108a, "https://beta.laneapi.com/user/search/history");
                return dc9Var;
        }
    }

    public /* synthetic */ gp9(tx9 tx9Var, byte b) {
        this.f11610i = b;
    }
}
