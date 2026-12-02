package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yf2 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f41798i;

    public /* synthetic */ yf2(byte b) {
        this.f41798i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f41798i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                return tc5.m10169l("uniform float4 node", iIntValue, "; uniform float4 color", iIntValue, ";");
            case 2:
                int iIntValue2 = ((Integer) obj).intValue();
                return tc5.m10171n(tc5.m10178u("total += sampleNode(p,node", iIntValue2, ",color", iIntValue2, ",sin(phase*.36+"), iIntValue2, ".));");
            case 3:
                ((o38) obj).getClass();
                return dc9Var;
            case 4:
                v86 v86Var = (v86) obj;
                v86Var.getClass();
                return v86Var.f36753b;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Long l = (Long) obj;
                l.longValue();
                return l;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7084b(o38Var);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m571n(-4.0f);
                ar7Var.m573r(1.33f);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((o38) obj).getClass();
                return dc9Var;
            case 9:
                ((o38) obj).getClass();
                return dc9Var;
            case 10:
                ((o38) obj).getClass();
                return dc9Var;
            case 11:
                wj2 wj2Var = (wj2) obj;
                wj2Var.getClass();
                return wv8.m11686e("track:", wj2Var.f38836a);
            case 12:
                ((wj2) obj).getClass();
                return "echo-track";
            case 13:
                xf2 xf2Var = (xf2) obj;
                xf2Var.getClass();
                return wv8.m11686e("discovery:", xf2Var.f40225a);
            case 14:
                ((xf2) obj).getClass();
                return "echo-discovery";
            case 15:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7084b(o38Var2);
                return dc9Var;
            case 16:
                ((o38) obj).getClass();
                return dc9Var;
            case 17:
                ((o38) obj).getClass();
                return dc9Var;
            case 18:
                ((o38) obj).getClass();
                return dc9Var;
            case 19:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7084b(o38Var3);
                return dc9Var;
            case 20:
                ((o38) obj).getClass();
                return dc9Var;
            case 21:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7089g(o38Var4, jd4.m5641b(mc4.f21333I9, new Object[0]));
                return dc9Var;
            case 22:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7093k(o38Var5, 0);
                return dc9Var;
            case 23:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7089g(o38Var6, jd4.m5641b(mc4.f21234C0, new Object[0]));
                return dc9Var;
            case 24:
                ((o38) obj).getClass();
                return dc9Var;
            case 25:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7084b(o38Var7);
                return dc9Var;
            case 26:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7089g(o38Var8, jd4.m5641b(mc4.f21378L9, new Object[0]));
                return dc9Var;
            case 27:
                return dc9Var;
            case 28:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7093k(o38Var9, 0);
                return dc9Var;
            default:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7084b(o38Var10);
                return dc9Var;
        }
    }
}
