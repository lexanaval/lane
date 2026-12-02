package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class an0 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1085i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f1086j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f1087k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f1088l;

    public /* synthetic */ an0(kz2 kz2Var, y73 y73Var, boolean z) {
        this.f1085i = (byte) 0;
        this.f1087k = kz2Var;
        this.f1088l = y73Var;
        this.f1086j = z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        boolean z;
        switch (this.f1085i) {
            case 0:
                kz2 kz2Var = (kz2) this.f1087k;
                y73 y73Var = (y73) this.f1088l;
                boolean z2 = this.f1086j;
                kz2.m6429a(kz2Var);
                y73Var.mo37c(Boolean.valueOf(!z2));
                return dc9.f5870a;
            case 1:
                boolean z3 = this.f1086j;
                ep3 ep3Var = (ep3) this.f1087k;
                String str = (String) this.f1088l;
                if (z3) {
                    j45 j45Var = (j45) ep3Var.f8166j;
                    synchronized (((kj7) j45Var.f15695f)) {
                    }
                }
                return dc9.f5870a;
            case 2:
                boolean z4 = this.f1086j;
                br4 br4Var = (br4) this.f1087k;
                ef5 ef5Var = (ef5) this.f1088l;
                ef5Var.setValue(z4 ? xb1.m12071v0((List) ef5Var.getValue(), br4Var.m1311a()) : xb1.m12074y0((List) ef5Var.getValue(), br4Var.m1311a()));
                return dc9.f5870a;
            case 3:
                return new c98(this.f1086j, (w73) this.f1087k, d98.f5742i, (y73) this.f1088l);
            case 4:
                boolean z5 = this.f1086j;
                List list = (List) this.f1087k;
                yi4 yi4Var = (yi4) this.f1088l;
                if (z5 && !list.isEmpty()) {
                    si4 si4Var = (si4) xb1.m12068s0(yi4Var.m12646j().f30566l);
                    z = (si4Var != null ? si4Var.f32344a : -1) >= list.size() + (-3);
                }
                return Boolean.valueOf(z);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.f1086j;
                d69 d69Var = (d69) this.f1087k;
                ef5 ef5Var2 = (ef5) this.f1088l;
                if (z6) {
                    ef5Var2.setValue(d69Var);
                }
                return dc9.f5870a;
            default:
                boolean z7 = this.f1086j;
                op9 op9Var = (op9) this.f1087k;
                ef5 ef5Var3 = (ef5) this.f1088l;
                if (z7) {
                    op9Var.m8114w();
                    ef5Var3.setValue(Boolean.TRUE);
                }
                return dc9.f5870a;
        }
    }

    public /* synthetic */ an0(boolean z, w73 w73Var, w73 w73Var2, y73 y73Var) {
        this.f1085i = (byte) 3;
        this.f1086j = z;
        this.f1087k = w73Var;
        this.f1088l = y73Var;
    }

    public /* synthetic */ an0(boolean z, Object obj, Object obj2, byte b) {
        this.f1085i = b;
        this.f1086j = z;
        this.f1087k = obj;
        this.f1088l = obj2;
    }
}
