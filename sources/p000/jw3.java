package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jw3 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f16847a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f16848b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f16849c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f16850d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f16851e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f16852f;

    public jw3(float f, ef5 ef5Var, ef5 ef5Var2, ef5 ef5Var3, gy5 gy5Var) {
        this.f16849c = ef5Var;
        this.f16852f = gy5Var;
        this.f16848b = f;
        this.f16850d = ef5Var2;
        this.f16851e = ef5Var3;
    }

    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) {
        byte b = this.f16847a;
        Object obj = this.f16852f;
        Object obj2 = this.f16851e;
        Object obj3 = this.f16850d;
        Object obj4 = this.f16849c;
        switch (b) {
            case 0:
                final ef5 ef5Var = (ef5) obj4;
                final gy5 gy5Var = (gy5) obj;
                sa3 sa3Var = new sa3(ef5Var, gy5Var, (byte) 12);
                final ef5 ef5Var2 = (ef5) obj3;
                final ef5 ef5Var3 = (ef5) obj2;
                final float f = this.f16848b;
                Object objM12816o = z14.m12816o(rt6Var, new jc2(sa3Var, new iw3((Object) ef5Var2, (Object) gy5Var, (byte) 0), new w73() { // from class: hw3
                    @Override // p000.w73
                    /* JADX INFO: renamed from: b */
                    public final Object mo240b() {
                        boolean zBooleanValue = ((Boolean) ef5Var2.getValue()).booleanValue();
                        gy5 gy5Var2 = gy5Var;
                        if (zBooleanValue && gy5Var2.m4324h() <= (-f)) {
                            ((w73) ef5Var3.getValue()).mo240b();
                        }
                        ef5Var.setValue(Boolean.FALSE);
                        gy5Var2.m4325i(0.0f);
                        return dc9.f5870a;
                    }
                }, new nt3(ef5Var, gy5Var, (byte) 4), (nn1) null, (byte) 1), nn1Var);
                return objM12816o != ap1.f1423i ? dc9.f5870a : objM12816o;
            default:
                return z14.m12816o(rt6Var, new uc6(new rg2((byte) 25), (se7) obj4, (y73) obj3, this.f16848b, (tc6) obj2, (y73) obj, null), nn1Var);
        }
    }

    public jw3(se7 se7Var, y73 y73Var, float f, tc6 tc6Var, y73 y73Var2) {
        this.f16849c = se7Var;
        this.f16850d = y73Var;
        this.f16848b = f;
        this.f16851e = tc6Var;
        this.f16852f = y73Var2;
    }
}
