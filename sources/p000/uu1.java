package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uu1 {

    /* JADX INFO: renamed from: a */
    public Context f36134a;

    public /* synthetic */ uu1(Context context) {
        this.f36134a = context;
    }

    /* JADX INFO: renamed from: a */
    public final vu1 m10805a() {
        Context context = this.f36134a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        vu1 vu1Var = new vu1();
        vu1Var.f37580i = ma2.m7121a(C0860x5.f39744j);
        ct7 ct7Var = new ct7(context, (byte) 11);
        vu1Var.f37581j = ct7Var;
        vu1Var.f37582k = ma2.m7121a(new d65(ct7Var, new rg2(ct7Var, (byte) 5), (byte) 17));
        ct7 ct7Var2 = vu1Var.f37581j;
        vu1Var.f37583l = new nr2(ct7Var2, (byte) 1);
        hb7 hb7VarM7121a = ma2.m7121a(new dz3(vu1Var.f37583l, ma2.m7121a(new nr2(ct7Var2, (byte) 0)), (byte) 24));
        vu1Var.f37584m = hb7VarM7121a;
        kj7 kj7Var = new kj7((byte) 2);
        ct7 ct7Var3 = vu1Var.f37581j;
        j05 j05Var = new j05(ct7Var3, hb7VarM7121a, kj7Var, (byte) 14);
        hb7 hb7Var = vu1Var.f37580i;
        hb7 hb7Var2 = vu1Var.f37582k;
        dc1 dc1Var = new dc1();
        dc1Var.f5823i = hb7Var;
        dc1Var.f5824j = hb7Var2;
        dc1Var.f5825k = j05Var;
        dc1Var.f5826l = hb7VarM7121a;
        dc1Var.f5827m = hb7VarM7121a;
        vu1Var.f37585n = ma2.m7121a(new j05(dc1Var, new xg1(ct7Var3, hb7Var2, hb7VarM7121a, j05Var, hb7Var, hb7VarM7121a, hb7VarM7121a), new s58(hb7Var, hb7VarM7121a, j05Var, hb7VarM7121a, (byte) 26), (byte) 22));
        return vu1Var;
    }
}
