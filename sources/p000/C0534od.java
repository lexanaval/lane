package p000;

/* JADX INFO: renamed from: od */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0534od implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25226i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y73 f25227j;

    public /* synthetic */ C0534od(y73 y73Var, byte b) {
        this.f25226i = b;
        this.f25227j = y73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f25226i;
        y73 y73Var = this.f25227j;
        switch (b) {
            case 0:
                g80 g80Var = (g80) obj;
                g80Var.getClass();
                y73Var.mo37c(g80Var.f10690a);
                return dc9.f5870a;
            case 1:
                C0568pa c0568pa = (C0568pa) obj;
                c0568pa.getClass();
                y73Var.mo37c(c0568pa.f26978a);
                return dc9.f5870a;
            case 2:
                C0568pa c0568pa2 = (C0568pa) obj;
                c0568pa2.getClass();
                y73Var.mo37c(c0568pa2.f26978a);
                return dc9.f5870a;
            case 3:
                ((e80) obj).getClass();
                y73Var.mo37c(null);
                return dc9.f5870a;
            case 4:
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4.m7188S(mi4Var, "overview-heading", e65.f7197j, 2);
                mi4.m7188S(mi4Var, "overview-introduction", e65.f7198k, 2);
                mi4.m7188S(mi4Var, "topics", new bh1(1972553468, true, new im0(y73Var, (byte) 1)), 2);
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ve4 ve4Var = (ve4) obj;
                y73Var.mo37c(ve4Var);
                ve4Var.m11009a();
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str = (String) obj;
                str.getClass();
                y73Var.mo37c(nl8.m7637J0(1000, str));
                return dc9.f5870a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                String str2 = (String) obj;
                str2.getClass();
                y73Var.mo37c(nl8.m7637J0(180, str2));
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                m89 m89Var = (m89) obj;
                if (m89Var instanceof z93) {
                    return Boolean.valueOf(((Boolean) y73Var.mo37c(((z93) m89Var).f43038w)).booleanValue());
                }
                fr2.m3619r("Node is not a GestureNode instance");
                return null;
            case 9:
                C0568pa c0568pa3 = (C0568pa) obj;
                c0568pa3.getClass();
                if (y73Var != null) {
                    y73Var.mo37c(c0568pa3);
                }
                return dc9.f5870a;
            case 10:
                String str3 = (String) obj;
                str3.getClass();
                y73Var.mo37c(nl8.m7637J0(25, str3));
                return dc9.f5870a;
            case 11:
                g80 g80Var2 = (g80) obj;
                g80Var2.getClass();
                y73Var.mo37c(g80Var2.f10690a);
                return dc9.f5870a;
            case 12:
                C0568pa c0568pa4 = (C0568pa) obj;
                c0568pa4.getClass();
                y73Var.mo37c(c0568pa4.f26978a);
                return dc9.f5870a;
            case 13:
                ((x92) obj).getClass();
                y73Var.mo37c(Boolean.TRUE);
                return new tw6(y73Var, (byte) 0);
            case 14:
                ((x92) obj).getClass();
                return new tw6(y73Var, (byte) 1);
            case 15:
                ((x92) obj).getClass();
                y73Var.mo37c(Boolean.TRUE);
                return new tw6(y73Var, (byte) 2);
            case 16:
                C0568pa c0568pa5 = (C0568pa) obj;
                c0568pa5.getClass();
                y73Var.mo37c(new fb4(c0568pa5.f26979b, c0568pa5.f26978a, c0568pa5.f26981d, c0568pa5.f26980c));
                return dc9.f5870a;
            case 17:
                nd8 nd8Var = (nd8) y73Var.mo37c((rd8) obj);
                synchronized (sd8.f32154c) {
                    sd8.f32155d = sd8.f32155d.m9254h(nd8Var.mo2857g());
                }
                return nd8Var;
            case 18:
                eb2 eb2Var = (eb2) obj;
                eb2Var.getClass();
                za4 za4Var = eb2Var.f7414d;
                if (za4Var != null) {
                    y73Var.mo37c(za4Var.f43073b);
                }
                return dc9.f5870a;
            case 19:
                Long l = (Long) obj;
                l.getClass();
                return y73Var.mo37c(l);
            default:
                uz2 uz2Var = (uz2) obj;
                uz2Var.getClass();
                y73Var.mo37c(Boolean.valueOf(uz2Var.m10836b()));
                return dc9.f5870a;
        }
    }
}
