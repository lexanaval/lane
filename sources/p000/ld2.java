package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ld2 extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f19594j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f19595k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f19596l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ld2(Object obj, Object obj2, byte b) {
        super(1);
        this.f19594j = b;
        this.f19595k = obj;
        this.f19596l = obj2;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f19594j;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f19595k;
        Object obj3 = this.f19596l;
        switch (b) {
            case 0:
                md2 md2Var = (md2) obj;
                md2 md2Var2 = (md2) obj2;
                e42 e42VarM7927z = md2Var.mo194y0().m7927z();
                ce4 ce4VarM7886B = md2Var.mo194y0().m7886B();
                x61 x61VarM7923v = md2Var.mo194y0().m7923v();
                long jM7889E = md2Var.mo194y0().m7889E();
                dd3 dd3Var = (dd3) md2Var.mo194y0().f25077k;
                y73 y73Var = (y73) obj3;
                e42 e42VarM7927z2 = md2Var2.mo194y0().m7927z();
                ce4 ce4VarM7886B2 = md2Var2.mo194y0().m7886B();
                x61 x61VarM7923v2 = md2Var2.mo194y0().m7923v();
                long jM7889E2 = md2Var2.mo194y0().m7889E();
                dd3 dd3Var2 = (dd3) md2Var2.mo194y0().f25077k;
                oa1 oa1VarMo194y0 = md2Var2.mo194y0();
                oa1VarMo194y0.m7905W(e42VarM7927z);
                oa1VarMo194y0.m7906X(ce4VarM7886B);
                oa1VarMo194y0.m7904V(x61VarM7923v);
                oa1VarMo194y0.m7907Y(jM7889E);
                oa1VarMo194y0.f25077k = dd3Var;
                x61VarM7923v.mo9341i();
                try {
                    y73Var.mo37c(md2Var2);
                    return dc9Var;
                } finally {
                    x61VarM7923v.mo9349q();
                    oa1 oa1VarMo194y1 = md2Var2.mo194y0();
                    oa1VarMo194y1.m7905W(e42VarM7927z2);
                    oa1VarMo194y1.m7906X(ce4VarM7886B2);
                    oa1VarMo194y1.m7904V(x61VarM7923v2);
                    oa1VarMo194y1.m7907Y(jM7889E2);
                    oa1VarMo194y1.f25077k = dd3Var2;
                }
            default:
                ((k36) obj).m6007f((l36) obj2, 0, 0, ((gr9) obj3).f11695w);
                return dc9Var;
        }
    }
}
