package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: vr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0808vr extends qa4 implements y73 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f37468j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f37469k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0808vr(Object obj, byte b) {
        super(1);
        this.f37468j = b;
        this.f37469k = obj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f37468j;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f37469k;
        switch (b) {
            case 0:
                return Boolean.valueOf(z14.m12812k(obj, obj2));
            case 1:
                k36 k36Var = (k36) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    k36Var.m6007f((l36) arrayList.get(i), 0, 0, 0.0f);
                }
                return dc9Var;
            case 2:
                C0439lt c0439lt = (C0439lt) obj;
                float f = c0439lt.f20350b;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = c0439lt.f20351c;
                if (f2 < -0.5f) {
                    f2 = -0.5f;
                }
                if (f2 > 0.5f) {
                    f2 = 0.5f;
                }
                float f3 = c0439lt.f20352d;
                float f4 = f3 >= -0.5f ? f3 : -0.5f;
                float f5 = f4 <= 0.5f ? f4 : 0.5f;
                float f6 = c0439lt.f20349a;
                float f7 = f6 >= 0.0f ? f6 : 0.0f;
                return new bc1(bc1.m1004b(jo7.m5798e(f, f2, f5, f7 <= 1.0f ? f7 : 1.0f, sc1.f32100x), (qc1) obj2));
            case 3:
                return Boolean.valueOf(!z14.m12812k(obj, ((b89) obj2).f2277d.getValue()));
            case 4:
                ((ar7) obj).m562c(((Number) ((y79) obj2).f41490r.getValue()).floatValue());
                return dc9Var;
            default:
                md2 md2Var = (md2) obj;
                dd3 dd3Var = (dd3) obj2;
                C0951zm c0951zm = dd3Var.f5900l;
                if (dd3Var.f5902n && dd3Var.f5887A && c0951zm != null) {
                    oa1 oa1VarMo194y0 = md2Var.mo194y0();
                    long jM7889E = oa1VarMo194y0.m7889E();
                    oa1VarMo194y0.m7923v().mo9341i();
                    try {
                        ((ct7) oa1VarMo194y0.f25076j).m2113c(c0951zm, 1);
                        dd3Var.m2337d(md2Var);
                    } finally {
                        ov6.m8194v(oa1VarMo194y0, jM7889E);
                    }
                } else {
                    dd3Var.m2337d(md2Var);
                }
                return dc9Var;
        }
    }
}
