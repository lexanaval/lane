package com.skiy.lane;

import android.app.Application;
import p000.C0045b4;
import p000.C0049b8;
import p000.C0066bp;
import p000.C0082c5;
import p000.C0092cf;
import p000.C0133dh;
import p000.C0194f5;
import p000.C0197f8;
import p000.C0331ix;
import p000.C0381k8;
import p000.C0408kz;
import p000.C0483n;
import p000.C0552ov;
import p000.C0715t8;
import p000.C0933z4;
import p000.b0a;
import p000.b84;
import p000.c82;
import p000.cl8;
import p000.cp1;
import p000.dc1;
import p000.e65;
import p000.fk7;
import p000.fv7;
import p000.hh5;
import p000.j05;
import p000.jc7;
import p000.k94;
import p000.l72;
import p000.lb0;
import p000.m94;
import p000.mg8;
import p000.mi3;
import p000.nn1;
import p000.qo1;
import p000.qx7;
import p000.r00;
import p000.r46;
import p000.ri0;
import p000.s58;
import p000.t37;
import p000.tn2;
import p000.tw3;
import p000.ub5;
import p000.uc7;
import p000.xf8;
import p000.z51;
import p000.zo1;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class LaneApp extends Application {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f4863j = 0;

    /* JADX INFO: renamed from: i */
    public C0066bp f4864i;

    @Override // android.app.Application
    public final void onCreate() {
        b84 b84Var;
        Object value;
        super.onCreate();
        mi3 mi3Var = new mi3((Object) this, (byte) 15);
        cl8 cl8Var = m94.f21063a;
        synchronized (fv7.f10084O) {
            b84Var = new b84();
            if (fv7.f10085P != null) {
                throw new ri0("A Koin Application has already been started");
            }
            dc1 dc1Var = b84Var.f2259a;
            fv7.f10085P = dc1Var;
            dc1Var.f5823i = new t37();
            mi3Var.mo37c(b84Var);
            b84Var.m932a(r00.m9104o0(new ub5[]{m94.f21068f, m94.f21069g, m94.f21070h, r46.f29992a}));
            b84Var.f2259a.m2315l();
        }
        dc1 dc1Var2 = b84Var.f2259a;
        nn1 nn1Var = null;
        zo1 zo1Var = (zo1) ((qx7) ((s58) dc1Var2.f5825k).f31638m).m9028e(fk7.m3566a(zo1.class), null, m94.f21063a);
        C0408kz c0408kz = (C0408kz) ((qx7) ((s58) b84Var.f2259a.f5825k).f31638m).m9028e(fk7.m3566a(C0408kz.class), null, null);
        byte b = 2;
        byte b2 = 1;
        if (c0408kz.f18855f == null) {
            xf8 xf8VarM2776G = e65.m2776G(c0408kz.f18850a, null, cp1.f4895j, new C0045b4(c0408kz, nn1Var, b), 1);
            c0408kz.f18855f = xf8VarM2776G;
            xf8VarM2776G.start();
        }
        e65.m2776G(zo1Var, null, null, new C0045b4((lb0) ((qx7) ((s58) b84Var.f2259a.f5825k).f31638m).m9028e(fk7.m3566a(lb0.class), null, null), nn1Var, (byte) 25), 3);
        e65.m2776G(zo1Var, null, null, new k94(b84Var, nn1Var, (byte) 0), 3);
        e65.m2776G(zo1Var, null, null, new k94(b84Var, nn1Var, b2), 3);
        C0715t8 c0715t8 = (C0715t8) ((qx7) ((s58) b84Var.f2259a.f5825k).f31638m).m9028e(fk7.m3566a(C0715t8.class), null, null);
        xf8 xf8Var = c0715t8.f33516q;
        if (xf8Var == null || !xf8Var.mo892g()) {
            C0197f8 c0197f8 = c0715t8.f33521v;
            c0197f8.getClass();
            xf8 xf8Var2 = c0197f8.f8963m;
            if (xf8Var2 == null || !xf8Var2.mo892g()) {
                c0197f8.f8963m = e65.m2776G(zo1Var, null, null, new C0049b8(c0197f8, null), 3);
            }
            C0194f5 c0194f5 = c0715t8.f33522w;
            c0194f5.getClass();
            if (!c0194f5.m3306d()) {
                c0194f5.f8829l = e65.m2776G(zo1Var, null, null, new C0933z4(c0194f5, null), 3);
            }
            c0715t8.f33516q = e65.m2776G(zo1Var, null, null, new C0381k8(c0715t8, nn1Var, b2), 3);
        }
        C0133dh c0133dh = (C0133dh) ((qx7) ((s58) b84Var.f2259a.f5825k).f31638m).m9028e(fk7.m3566a(C0133dh.class), null, null);
        mg8 mg8Var = c0133dh.f6152b;
        while (true) {
            z51 z51Var = (z51) mg8Var.getValue();
            b0a b0aVar = z51Var.f42917a;
            if (b0aVar != null && !((xf8) b0aVar.f1944i).m887b0() && !((xf8) b0aVar.f1944i).isCancelled()) {
                ((xf8) b0aVar.f1944i).start();
                break;
            }
            Object obj = new Object();
            long j = z51Var.f42918b + 1;
            xf8 xf8VarM2776G2 = e65.m2776G(zo1Var, null, cp1.f4895j, new C0082c5((Object) c0133dh, obj, j, (nn1) null, (byte) 4), 1);
            b0a b0aVar2 = new b0a(xf8VarM2776G2);
            if (mg8Var.m7179k(z51Var, new z51(b0aVar2, j))) {
                c0133dh.f6151a.m7914j(j, obj);
                if (b0aVar != null) {
                    ((xf8) b0aVar.f1944i).mo895i(null);
                }
                xf8VarM2776G2.mo878S(new C0483n(c0133dh, b0aVar2, (byte) 18));
                xf8VarM2776G2.start();
                break;
            }
            xf8VarM2776G2.mo895i(null);
        }
        c82 c82Var = (c82) ((qx7) ((s58) b84Var.f2259a.f5825k).f31638m).m9028e(fk7.m3566a(c82.class), null, null);
        xf8 xf8Var3 = c82Var.f3864t;
        if (xf8Var3 == null || !xf8Var3.mo892g()) {
            qo1 qo1Var = c82Var.f3852h;
            if (qo1Var == null) {
                qo1Var = tn2.f34412i;
            }
            c82Var.f3864t = e65.m2776G(zo1Var, qo1Var, null, new l72(c82Var, nn1Var, (byte) 2), 2);
        }
        hh5 hh5Var = (hh5) ((qx7) ((s58) b84Var.f2259a.f5825k).f31638m).m9028e(fk7.m3566a(hh5.class), null, null);
        xf8 xf8Var4 = hh5Var.f12809d;
        if (xf8Var4 == null || !xf8Var4.mo892g()) {
            hh5Var.f12809d = e65.m2776G(zo1Var, null, null, new C0092cf(hh5Var, nn1Var, (byte) 13), 3);
        }
        if (((C0331ix) ((qx7) ((s58) b84Var.f2259a.f5825k).f31638m).m9028e(fk7.m3566a(C0331ix.class), null, null)).f15326b) {
            e65.m2776G(zo1Var, null, null, new tw3(c0133dh, (C0552ov) ((qx7) ((s58) b84Var.f2259a.f5825k).f31638m).m9028e(fk7.m3566a(C0552ov.class), null, null), nn1Var, (byte) 7), 3);
        }
        C0066bp c0066bp = new C0066bp(this);
        this.f4864i = c0066bp;
        uc7 uc7Var = uc7.f35427a;
        j05 j05Var = uc7.f35428b;
        j05Var.getClass();
        mg8 mg8Var2 = (mg8) j05Var.f15462j;
        do {
            value = mg8Var2.getValue();
        } while (!mg8Var2.m7179k(value, jc7.m5560a((jc7) value, c0066bp, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, null, 0L, 65534)));
    }
}
