package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p50 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26821i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f26822j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f26823k;

    public /* synthetic */ p50(ef5 ef5Var, ef5 ef5Var2, byte b) {
        this.f26821i = b;
        this.f26822j = ef5Var;
        this.f26823k = ef5Var2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f26821i;
        dc9 dc9Var = dc9.f5870a;
        ef5 ef5Var = this.f26823k;
        ef5 ef5Var2 = this.f26822j;
        switch (b) {
            case 0:
                be4 be4Var = (be4) obj;
                be4Var.getClass();
                be4 be4Var2 = (be4) ef5Var.getValue();
                if (be4Var2 != null && be4Var2.mo639g() && be4Var.mo639g()) {
                    ef5Var2.setValue(be4Var2.mo635N(be4Var, false));
                }
                break;
            case 1:
                oh0 oh0Var = (oh0) obj;
                oh0Var.getClass();
                if (!((Boolean) ef5Var2.getValue()).booleanValue() && ((oh0) ef5Var.getValue()) == null) {
                    ef5Var.setValue(oh0Var);
                }
                break;
            case 2:
                ul0 ul0Var = (ul0) obj;
                ul0Var.getClass();
                ef5Var2.setValue(Boolean.FALSE);
                ef5Var.setValue(ul0Var);
                break;
            case 3:
                io0 io0Var = (io0) obj;
                io0Var.getClass();
                if (!((Boolean) ef5Var2.getValue()).booleanValue() && ((io0) ef5Var.getValue()) == null) {
                    ef5Var.setValue(io0Var);
                }
                break;
            case 4:
                String str = (String) obj;
                str.getClass();
                ef5Var2.setValue(null);
                ((y73) ef5Var.getValue()).mo37c(str);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7093k(o38Var, 0);
                m38.m7091i(o38Var, zl5.m13004D(new iu1(new dw3(ef5Var2, ef5Var, (byte) 0), jd4.m5641b(mc4.f21433P4, new Object[0]))));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                g80 g80Var = (g80) obj;
                g80Var.getClass();
                ef5Var2.setValue(Boolean.TRUE);
                ef5Var.setValue(g80Var.f10690a);
                break;
            default:
                ((e80) obj).getClass();
                ef5Var2.setValue(null);
                ef5Var.setValue(wn2.f38991i);
                break;
        }
        return dc9Var;
    }
}
