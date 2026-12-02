package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k30 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17211i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ef5 f17212j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ef5 f17213k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ yi4 f17214l;

    public /* synthetic */ k30(yi4 yi4Var, ef5 ef5Var, ef5 ef5Var2) {
        this.f17214l = yi4Var;
        this.f17212j = ef5Var;
        this.f17213k = ef5Var2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f17211i;
        dc9 dc9Var = dc9.f5870a;
        yi4 yi4Var = this.f17214l;
        ef5 ef5Var = this.f17213k;
        ef5 ef5Var2 = this.f17212j;
        switch (b) {
            case 0:
                r30 r30Var = (r30) obj;
                r30Var.getClass();
                if (((r30) ef5Var2.getValue()) != r30Var) {
                    d65 d65Var = yi4.f41911y;
                    yi4Var.m12648l(0, 0);
                }
                ef5Var2.setValue(r30Var);
                ef5Var.setValue(Boolean.FALSE);
                break;
            default:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21764l5, new Object[0]));
                Float f = (Float) ef5Var2.getValue();
                m38.m7096n(o38Var, new da7(f != null ? f.floatValue() : ((iq6) ((w73) ef5Var.getValue()).mo240b()).f15039g, new fb1(0.0f, 1.0f), 0));
                m38.m7095m(o38Var, new eg6((Object) yi4Var, (Object) ef5Var, (byte) 6));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ k30(ef5 ef5Var, ef5 ef5Var2, yi4 yi4Var) {
        this.f17212j = ef5Var;
        this.f17213k = ef5Var2;
        this.f17214l = yi4Var;
    }
}
