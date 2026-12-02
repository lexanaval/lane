package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kp2 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f18402j = 0;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ g88 f18403k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f18404l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f18405m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f18406n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp2(g88 g88Var, t79 t79Var, t79 t79Var2, t79 t79Var3) {
        super(1);
        this.f18403k = g88Var;
        this.f18404l = t79Var;
        this.f18405m = t79Var2;
        this.f18406n = t79Var3;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f18402j;
        Object obj2 = this.f18405m;
        Object obj3 = this.f18404l;
        g88 g88Var = this.f18403k;
        Object obj4 = this.f18406n;
        switch (b) {
            case 0:
                ar7 ar7Var = (ar7) obj;
                t79 t79Var = (t79) obj3;
                float fFloatValue = t79Var != null ? ((Number) t79Var.getValue()).floatValue() : 1.0f;
                ek3 ek3Var = g88Var.f10714c;
                gy5 gy5Var = (gy5) ek3Var.f7872e;
                float fM4324h = fFloatValue * ((g88Var.m3971b() && ((Boolean) ((ky5) ek3Var.f7870c).getValue()).booleanValue()) ? ((gy5) ek3Var.f7869b).m4324h() : 1.0f);
                if (g88Var.m3971b()) {
                    g88Var.f10717f = fM4324h;
                }
                ar7Var.m562c(fM4324h);
                t79 t79Var2 = (t79) obj2;
                float fFloatValue2 = t79Var2 != null ? ((Number) t79Var2.getValue()).floatValue() : 1.0f;
                boolean z = g88Var.m3971b() && ((Boolean) ((ky5) ek3Var.f7871d).getValue()).booleanValue();
                float fM4324h2 = fFloatValue2 * (z ? gy5Var.m4324h() : 1.0f);
                if (g88Var.m3971b()) {
                    g88Var.f10718g = fM4324h2;
                    if (z) {
                        gy5Var.m4324h();
                        yi9 yi9Var = g88Var.f10721j;
                        if (yi9Var == null) {
                            yi9Var = new yi9(false);
                            g88Var.f10721j = yi9Var;
                        }
                        db7 db7Var = d32.f5424a;
                        yi9Var.m12650a(fM4324h2, re2.m9258d(yy8.m12773a(g88Var.f10715d)));
                    }
                }
                ar7Var.m572q(fM4324h2);
                ar7Var.m573r(fM4324h2);
                t79 t79Var3 = (t79) obj4;
                long j = t79Var3 != null ? ((j79) t79Var3.getValue()).f15877a : j79.f15875b;
                if (g88Var.m3971b() && ((Boolean) ((ky5) ek3Var.f7873f).getValue()).booleanValue()) {
                    j = ((j79) ((ky5) ek3Var.f7868a).getValue()).f15877a;
                }
                if (g88Var.m3971b()) {
                    g88Var.f10719h = j;
                }
                ar7Var.m577z(j);
                return dc9.f5870a;
            default:
                ks2 ks2Var = (ks2) obj4;
                int iOrdinal = ((ep2) obj).ordinal();
                j79 j79Var = null;
                if (iOrdinal == 0) {
                    ex7 ex7Var = ((tp2) obj2).f34483a.f372d;
                    if (ex7Var != null) {
                        j79Var = new j79(ex7Var.f8574b);
                    } else {
                        ex7 ex7Var2 = ks2Var.f18531a.f372d;
                        if (ex7Var2 != null) {
                            j79Var = new j79(ex7Var2.f8574b);
                        }
                    }
                } else if (iOrdinal == 1) {
                    j79Var = (j79) obj3;
                } else {
                    if (iOrdinal != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    ex7 ex7Var3 = ks2Var.f18531a.f372d;
                    j79Var = new j79(ex7Var3 != null ? ex7Var3.f8574b : g88Var.f10719h);
                }
                return new j79(j79Var != null ? j79Var.f15877a : j79.f15875b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp2(j79 j79Var, tp2 tp2Var, ks2 ks2Var, g88 g88Var) {
        super(1);
        this.f18404l = j79Var;
        this.f18405m = tp2Var;
        this.f18406n = ks2Var;
        this.f18403k = g88Var;
    }
}
