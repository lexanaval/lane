package p000;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v44 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36527i;

    public /* synthetic */ v44(C0249gn c0249gn) {
        this.f36527i = (byte) 13;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        switch (this.f36527i) {
            case 0:
                return new h00(ci8.f4373a, (byte) 0);
            case 1:
                return b64.f2174b;
            case 2:
                return s54.f31617b;
            case 3:
                return p54.f26843b;
            case 4:
                return w54.f38234b;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return i44.f13742b;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                throw new IllegalStateException("should not be used in favor of LocalKoinScopeContext");
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                throw new IllegalStateException("should not be used in favor of getKoin()");
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                dc1 dc1Var = fv7.f10085P;
                if (dc1Var != null) {
                    return new uh1((qx7) ((s58) dc1Var.f5825k).f31638m, new v44((byte) 10));
                }
                fr2.m3619r("KoinApplication has not been started");
                return null;
            case 9:
                dc1 dc1Var2 = fv7.f10085P;
                if (dc1Var2 != null) {
                    return new uh1(dc1Var2, new v44((byte) 11));
                }
                fr2.m3619r("KoinApplication has not been started");
                return null;
            case 10:
                dc1 dc1Var3 = fv7.f10085P;
                if (dc1Var3 != null) {
                    return (qx7) ((s58) dc1Var3.f5825k).f31638m;
                }
                fr2.m3619r("KoinApplication has not been started");
                return null;
            case 11:
                dc1 dc1Var4 = fv7.f10085P;
                if (dc1Var4 != null) {
                    return dc1Var4;
                }
                fr2.m3619r("KoinApplication has not been started");
                return null;
            case 12:
                return Boolean.valueOf(e72.m2825s(2026));
            case 13:
                return C0249gn.m4162e();
            case 14:
                return ov6.m8182j(c04.f3512a);
            case 15:
                return ov6.m8182j(c04.f3512a);
            case 16:
                ym3.f42059a.getClass();
                pm3 pm3Var = new pm3();
                fr5 fr5Var = new fr5();
                fr5Var.f9855a = new wl5((byte) 23);
                fr5Var.f9856b = (byte) 10;
                pm3Var.f27498d.mo37c(fr5Var);
                return new fa4(new km3(new ir5(fr5Var), pm3Var));
            case 17:
                return new h00(hl8.f12990a, (byte) 0);
            case 18:
                return new h00(hl8.f12990a, (byte) 0);
            case 19:
                return new h00(hl8.f12990a, (byte) 0);
            case 20:
                return new h00(ml7.f22419a, (byte) 0);
            case 21:
                return new h00(C0494na.f23465a, (byte) 0);
            case 22:
                return new h00(hl8.f12990a, (byte) 0);
            case 23:
                return new h00(hl8.f12990a, (byte) 0);
            case 24:
                return new h00(h39.f12127a, (byte) 0);
            case 25:
                return new h00(ua4.f35339a, (byte) 0);
            case 26:
                return new h00(pl7.f27481a, (byte) 0);
            case 27:
                return new h00(ua4.f35339a, (byte) 0);
            case 28:
                return new h00(bd4.f2505a, (byte) 0);
            default:
                return new fz7("com.skiy.lane.data.model.LaneHistoryItem", fk7.m3566a(wb4.class), new p91[]{fk7.m3566a(ob4.class), fk7.m3566a(rb4.class), fk7.m3566a(vb4.class)}, new a74[]{mb4.f21151a, pb4.f27075a, tb4.f33642a}, new Annotation[0]);
        }
    }

    public /* synthetic */ v44(byte b) {
        this.f36527i = b;
    }
}
