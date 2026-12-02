package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: a6 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0007a6 extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f220m;

    /* JADX INFO: renamed from: n */
    public boolean f221n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f222o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f223p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0007a6(String str, p12 p12Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f220m = (byte) 12;
        this.f223p = str;
        this.f222o = p12Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f220m;
        dc9 dc9Var = dc9.f5870a;
        nn1 nn1Var = (nn1) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
            case 26:
                break;
            case 27:
                break;
            case 28:
                break;
        }
        return ((C0007a6) mo38t(nn1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        byte b = this.f220m;
        Object obj = this.f223p;
        Object obj2 = this.f222o;
        switch (b) {
            case 0:
                return new C0007a6((C0047b6) obj2, (String) obj, nn1Var, (byte) 0);
            case 1:
                return new C0007a6((C0723tg) obj2, (n83) obj, nn1Var, (byte) 1);
            case 2:
                return new C0007a6((C0178eq) obj2, (vr8) obj, nn1Var, (byte) 2);
            case 3:
                return new C0007a6((C0185ex) obj2, (String) obj, nn1Var, (byte) 3);
            case 4:
                return new C0007a6((cb0) obj2, (mc5) obj, nn1Var, (byte) 4);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                return new C0007a6((wd0) obj2, (C0616ql) obj, nn1Var, (byte) 5);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                return new C0007a6((wd0) obj2, (v84) obj, nn1Var, (byte) 6);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return new C0007a6((ck0) obj2, (String) obj, nn1Var, (byte) 7);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return new C0007a6((ck0) obj2, (oj0) obj, nn1Var, (byte) 8);
            case 9:
                return new C0007a6((ck0) obj2, (ck7) obj, nn1Var, (byte) 9);
            case 10:
                return new C0007a6((sv0) obj2, (rv0) obj, nn1Var, (byte) 10);
            case 11:
                return new C0007a6((cs7) obj2, (y73) obj, nn1Var, (byte) 11);
            case 12:
                return new C0007a6((String) obj, (p12) obj2, nn1Var);
            case 13:
                return new C0007a6((c82) obj2, (String) obj, nn1Var, (byte) 13);
            case 14:
                return new C0007a6((fx2) obj2, (ck7) obj, nn1Var, (byte) 14);
            case 15:
                return new C0007a6((C0206fh) obj2, (C0356jl) obj, nn1Var, (byte) 15);
            case 16:
                return new C0007a6((ad4) obj2, (hd9) obj, nn1Var, (byte) 16);
            case 17:
                return new C0007a6((ad4) obj2, (kd9) obj, nn1Var, (byte) 17);
            case 18:
                return new C0007a6((ql4) obj2, (String) obj, nn1Var, (byte) 18);
            case 19:
                return new C0007a6((dk4) obj2, (um4) obj, nn1Var, (byte) 19);
            case 20:
                return new C0007a6((g66) obj2, (y56) obj, nn1Var, (byte) 20);
            case 21:
                return new C0007a6((m83) obj2, (ep3) obj, nn1Var, (byte) 21);
            case 22:
                return new C0007a6((bj6) obj2, (j39) obj, nn1Var, (byte) 22);
            case 23:
                return new C0007a6((ej6) obj2, (String) obj, nn1Var, (byte) 23);
            case 24:
                return new C0007a6((wo6) obj2, (String) obj, nn1Var, (byte) 24);
            case 25:
                return new C0007a6((ly6) obj2, (iy6) obj, nn1Var, (byte) 25);
            case 26:
                return new C0007a6((m83) obj2, (qz6) obj, nn1Var, (byte) 26);
            case 27:
                return new C0007a6((t17) obj2, (String) obj, nn1Var, (byte) 27);
            case 28:
                return new C0007a6((vr7) obj2, (String) obj, nn1Var, (byte) 28);
            default:
                return new C0007a6((v78) obj2, (String) obj, nn1Var, (byte) 29);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        C0105cq c0105cq;
        byte b = this.f220m;
        Object obj2 = dc9.f5870a;
        Object obj3 = this.f223p;
        Object obj4 = this.f222o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f221n;
                if (z) {
                    if (z) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0047b6 c0047b6 = (C0047b6) obj4;
                this.f221n = true;
                c0047b6.getClass();
                Object objM920c = C0047b6.m920c(c0047b6, (String) obj3, this);
                return objM920c == ap1Var ? ap1Var : objM920c;
            case 1:
                C0723tg c0723tg = (C0723tg) obj4;
                boolean z2 = this.f221n;
                if (!z2) {
                    yy4.m12769w(obj);
                    C0574pg c0574pg = new C0574pg(c0723tg, (byte) 1);
                    C0594q c0594q = new C0594q((n83) obj3, c0723tg, null, (byte) 7);
                    this.f221n = true;
                    if (hz0.m4789w0(c0574pg, c0594q, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z2) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                i02 i02VarM10299c = c0723tg.m10299c();
                gy5 gy5Var = c0723tg.f33908f;
                Object objM4808a = i02VarM10299c.m4808a(gy5Var.m4324h());
                if (objM4808a == null) {
                    return obj2;
                }
                if (Math.abs(gy5Var.m4324h() - c0723tg.m10299c().m4813f(objM4808a)) >= 0.5f || !((Boolean) c0723tg.f33903a.mo37c(objM4808a)).booleanValue()) {
                    return obj2;
                }
                c0723tg.f33906d.setValue(objM4808a);
                c0723tg.f33905c.setValue(objM4808a);
                return obj2;
            case 2:
                C0178eq c0178eq = (C0178eq) obj4;
                he8 he8Var = c0178eq.f8185e;
                View view = c0178eq.f8181a;
                boolean z3 = this.f221n;
                try {
                    if (!z3) {
                        yy4.m12769w(obj);
                        C0141dq c0141dq = new C0141dq();
                        vr8 vr8Var = (vr8) obj3;
                        C0105cq c0105cq2 = new C0105cq(c0141dq, new C0030aq(c0178eq, vr8Var, (byte) 0), new C0030aq(c0178eq, vr8Var, (byte) 1), view);
                        y73 y73Var = c0178eq.f8182b;
                        if (y73Var != null && (c0105cq = (C0105cq) y73Var.mo37c(c0105cq2)) != null) {
                            c0105cq2 = c0105cq;
                        }
                        Looper looperMyLooper = Looper.myLooper();
                        Handler handler = view.getHandler();
                        if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                            RunnableC0065bo runnableC0065bo = c0178eq.f8189i;
                            if (runnableC0065bo == null) {
                                runnableC0065bo = new RunnableC0065bo(c0178eq, c0105cq2, c0141dq, (byte) 1);
                                c0178eq.f8189i = runnableC0065bo;
                            }
                            view.post(runnableC0065bo);
                        } else {
                            ActionMode actionModeStartActionMode = view.startActionMode(new dx2(c0105cq2), 1);
                            if (actionModeStartActionMode == null) {
                                return obj2;
                            }
                            c0178eq.f8188h = actionModeStartActionMode;
                        }
                        this.f221n = true;
                        Object objMo3268s = c0141dq.f6500a.mo3268s(this);
                        if (objMo3268s != ap1Var) {
                            objMo3268s = obj2;
                        }
                        if (objMo3268s == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z3) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    he8Var.m4492a();
                    Looper looperMyLooper2 = Looper.myLooper();
                    Handler handler2 = view.getHandler();
                    if (looperMyLooper2 != (handler2 != null ? handler2.getLooper() : null)) {
                        Runnable runnableC0001a0 = c0178eq.f8190j;
                        if (runnableC0001a0 == null) {
                            runnableC0001a0 = new RunnableC0001a0(c0178eq, (byte) 5);
                            c0178eq.f8190j = runnableC0001a0;
                        }
                        view.post(runnableC0001a0);
                    } else {
                        ActionMode actionMode = c0178eq.f8188h;
                        if (actionMode != null) {
                            actionMode.finish();
                        }
                    }
                    RunnableC0065bo runnableC0065bo2 = c0178eq.f8189i;
                    if (runnableC0065bo2 != null) {
                        view.removeCallbacks(runnableC0065bo2);
                    }
                    c0178eq.f8188h = null;
                    return obj2;
                } catch (Throwable th) {
                    he8Var.m4492a();
                    Looper looperMyLooper3 = Looper.myLooper();
                    Handler handler3 = view.getHandler();
                    if (looperMyLooper3 != (handler3 != null ? handler3.getLooper() : null)) {
                        Runnable runnableC0001a1 = c0178eq.f8190j;
                        if (runnableC0001a1 == null) {
                            runnableC0001a1 = new RunnableC0001a0(c0178eq, (byte) 5);
                            c0178eq.f8190j = runnableC0001a1;
                        }
                        view.post(runnableC0001a1);
                    } else {
                        ActionMode actionMode2 = c0178eq.f8188h;
                        if (actionMode2 != null) {
                            actionMode2.finish();
                        }
                    }
                    RunnableC0065bo runnableC0065bo3 = c0178eq.f8189i;
                    if (runnableC0065bo3 != null) {
                        view.removeCallbacks(runnableC0065bo3);
                    }
                    c0178eq.f8188h = null;
                    throw th;
                }
            case 3:
                boolean z4 = this.f221n;
                if (!z4) {
                    yy4.m12769w(obj);
                    this.f221n = true;
                    Object objM10578z0 = ((C0185ex) obj4).f8515a.m10578z0((String) obj3, this);
                    return objM10578z0 == ap1Var ? ap1Var : objM10578z0;
                }
                if (z4) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.f221n;
                if (z5) {
                    if (z5) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                fa0 fa0Var = ((cb0) obj4).f3998b;
                this.f221n = true;
                fa0Var.getClass();
                Object objM3365f = fa0Var.m3365f(new m41((mc5) obj3, (byte) 21), this);
                return objM3365f == ap1Var ? ap1Var : objM3365f;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.f221n;
                if (!z6) {
                    yy4.m12769w(obj);
                    this.f221n = true;
                    Object objM7982a = ((wd0) obj4).f38573e.m7982a((C0616ql) obj3, this);
                    return objM7982a == ap1Var ? ap1Var : objM7982a;
                }
                if (z6) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                wd0 wd0Var = (wd0) obj4;
                boolean z7 = this.f221n;
                if (z7) {
                    if (z7) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                String string = f95.m3330B().toString();
                wd0Var.f38571c.getClass();
                ((v84) obj3).mo37c("https://t.me/lane_test_music_bot?start=auth".concat(string));
                id0 id0Var = wd0Var.f38570b;
                this.f221n = true;
                Object objM5014y = id0Var.m5014y(string, this);
                return objM5014y == ap1Var ? ap1Var : objM5014y;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                boolean z8 = this.f221n;
                if (!z8) {
                    yy4.m12769w(obj);
                    this.f221n = true;
                    Object objMo5o = ((ck0) obj4).f4522e.mo5o((String) obj3, this);
                    return objMo5o == ap1Var ? ap1Var : objMo5o;
                }
                if (z8) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                boolean z9 = this.f221n;
                if (z9) {
                    if (z9) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                d54 d54Var = ((ck0) obj4).f4523f;
                ij0 ij0Var = ((oj0) obj3).f25517c.f42175a.f37402j;
                this.f221n = true;
                Object objMo5o2 = d54Var.mo5o(ij0Var, this);
                return objMo5o2 == ap1Var ? ap1Var : objMo5o2;
            case 9:
                boolean z10 = this.f221n;
                if (z10) {
                    if (z10) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                sn0 sn0Var = ((ck0) obj4).f4521d;
                Object obj5 = ((ck7) obj3).f4584i;
                this.f221n = true;
                Object objMo5o3 = sn0Var.mo5o(obj5, this);
                return objMo5o3 == ap1Var ? ap1Var : objMo5o3;
            case 10:
                rv0 rv0Var = (rv0) obj3;
                ky5 ky5Var = ((sv0) obj4).f32914c;
                boolean z11 = this.f221n;
                try {
                    if (!z11) {
                        yy4.m12769w(obj);
                        ky5Var.setValue(rv0Var);
                        this.f221n = true;
                        Object objMo3268s2 = rv0Var.f31179b.mo3268s(this);
                        if (objMo3268s2 != ap1Var) {
                            objMo3268s2 = obj2;
                        }
                        if (objMo3268s2 == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z11) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    ky5Var.setValue(null);
                    return obj2;
                } catch (Throwable th2) {
                    ky5Var.setValue(null);
                    throw th2;
                }
            case 11:
                boolean z12 = this.f221n;
                if (z12) {
                    if (z12) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                cs7 cs7Var = (cs7) obj4;
                ru1 ru1Var = new ru1(cs7Var, null, (y73) obj3, (byte) 0);
                this.f221n = true;
                Object objM2108k = cs7Var.m2108k(false, ru1Var, this);
                return objM2108k == ap1Var ? ap1Var : objM2108k;
            case 12:
                boolean z13 = this.f221n;
                if (z13) {
                    if (z13) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                u54 u54VarM1591g = c54.m1591g(e44.f7100d.m2763c(hq1.Companion.serializer(), new hq1((String) obj3)));
                tx9 tx9Var = ((p12) obj4).f26593a;
                this.f221n = true;
                Object objM10535l = tx9Var.m10535l(u54VarM1591g, this);
                return objM10535l == ap1Var ? ap1Var : objM10535l;
            case 13:
                boolean z14 = this.f221n;
                if (z14) {
                    if (z14) {
                        yy4.m12769w(obj);
                        return obj2;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                z44 z44Var = ((c82) obj4).f3845a;
                this.f221n = true;
                Object objM2782O = e65.m2782O(z44Var.f42844b, new tw3(z44Var, (String) obj3, null, (byte) 2), this);
                if (objM2782O != ap1Var) {
                    objM2782O = obj2;
                }
                return objM2782O == ap1Var ? ap1Var : obj2;
            case 14:
                ck7 ck7Var = (ck7) obj3;
                boolean z15 = this.f221n;
                if (!z15) {
                    yy4.m12769w(obj);
                    fx2 fx2Var = (fx2) obj4;
                    jl9 jl9Var = vv6.f37618A;
                    Object obj6 = ck7Var.f4584i;
                    if (obj6 == jl9Var) {
                        obj6 = null;
                    }
                    this.f221n = true;
                    if (fx2Var.mo104j(obj6, this) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (!z15) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj);
                }
                ck7Var.f4584i = null;
                return obj2;
            case 15:
                C0206fh c0206fh = (C0206fh) obj4;
                boolean z16 = this.f221n;
                try {
                    if (z16) {
                        if (z16) {
                            yy4.m12769w(obj);
                        } else {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    yy4.m12769w(obj);
                    eo1 eo1Var = new eo1((C0356jl) obj3, c0206fh, null, (byte) 17);
                    this.f221n = true;
                    obj = s05.m9500O(15000L, eo1Var, this);
                    if (obj == ap1Var) {
                        return ap1Var;
                    }
                    if (obj != null) {
                        return obj;
                    }
                    b85.m951u(c0206fh, "Unable to load font ");
                    return null;
                } catch (Exception e) {
                    throw new IllegalStateException("Unable to load font " + c0206fh, e);
                }
            case 16:
                boolean z17 = this.f221n;
                if (!z17) {
                    yy4.m12769w(obj);
                    this.f221n = true;
                    Object objM10475O1 = ((ad4) obj4).f564a.m10475O1((hd9) obj3, this);
                    return objM10475O1 == ap1Var ? ap1Var : objM10475O1;
                }
                if (z17) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                boolean z18 = this.f221n;
                if (!z18) {
                    yy4.m12769w(obj);
                    this.f221n = true;
                    Object objM10478P1 = ((ad4) obj4).f564a.m10478P1((kd9) obj3, this);
                    return objM10478P1 == ap1Var ? ap1Var : objM10478P1;
                }
                if (z18) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                boolean z19 = this.f221n;
                if (z19) {
                    if (z19) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ql4 ql4Var = (ql4) obj4;
                this.f221n = true;
                ql4Var.getClass();
                Object objM8746a = ql4.m8746a(ql4Var, (String) obj3, this);
                return objM8746a == ap1Var ? ap1Var : objM8746a;
            case 19:
                boolean z20 = this.f221n;
                if (!z20) {
                    yy4.m12769w(obj);
                    this.f221n = true;
                    Object objM2416c = ((dk4) obj4).m2416c((um4) obj3, this);
                    return objM2416c == ap1Var ? ap1Var : objM2416c;
                }
                if (z20) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                boolean z21 = this.f221n;
                if (z21) {
                    if (z21) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                g66 g66Var = (g66) obj4;
                this.f221n = true;
                Object objMo25g = g66Var.f10606f.mo25g(g66Var.f10614n, (y56) obj3, this);
                return objMo25g == ap1Var ? ap1Var : objMo25g;
            case 21:
                boolean z22 = this.f221n;
                try {
                    if (!z22) {
                        yy4.m12769w(obj);
                        Object obj7 = ((ep3) obj3).f8166j;
                        this.f221n = true;
                        if (((m83) obj4).mo5o(obj7, this) == ap1Var) {
                            obj2 = ap1Var;
                        }
                    } else {
                        if (!z22) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    return obj2;
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused) {
                    return obj2;
                }
            case 22:
                boolean z23 = this.f221n;
                if (z23) {
                    if (z23) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                d54 d54Var2 = ((bj6) obj4).f2737a;
                String str = ((j39) obj3).f15651a;
                this.f221n = true;
                Object objMo5o4 = d54Var2.mo5o(str, this);
                return objMo5o4 == ap1Var ? ap1Var : objMo5o4;
            case 23:
                boolean z24 = this.f221n;
                if (z24) {
                    if (z24) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                ej6 ej6Var = (ej6) obj4;
                this.f221n = true;
                ej6Var.getClass();
                Object objM2958a = ej6.m2958a(ej6Var, (String) obj3, this);
                return objM2958a == ap1Var ? ap1Var : objM2958a;
            case 24:
                boolean z25 = this.f221n;
                if (!z25) {
                    yy4.m12769w(obj);
                    this.f221n = true;
                    Object objM10572x0 = ((wo6) obj4).f39053a.m10572x0((String) obj3, this);
                    return objM10572x0 == ap1Var ? ap1Var : objM10572x0;
                }
                if (z25) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 25:
                boolean z26 = this.f221n;
                if (z26) {
                    if (z26) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                kz6 kz6Var = ((ly6) obj4).f20559c;
                String str2 = ((iy6) obj3).f15372a;
                this.f221n = true;
                C0185ex c0185ex = (C0185ex) kz6Var;
                Object objM3203e = c0185ex.m3203e(new C0961zw(str2, c0185ex, (nn1) null, (byte) 0), this);
                return objM3203e == ap1Var ? ap1Var : objM3203e;
            case 26:
                boolean z27 = this.f221n;
                if (!z27) {
                    yy4.m12769w(obj);
                    this.f221n = true;
                    Object objMo5o5 = ((m83) obj4).mo5o((qz6) obj3, this);
                    return objMo5o5 == ap1Var ? ap1Var : objMo5o5;
                }
                if (z27) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 27:
                boolean z28 = this.f221n;
                if (z28) {
                    if (z28) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                i17 i17Var = ((t17) obj4).f33228a;
                String str3 = (String) obj3;
                this.f221n = true;
                ad4 ad4Var = (ad4) i17Var;
                Object objM246b = ad4Var.m246b(new xc4(ad4Var, str3, null, (byte) 2), new sa3(ad4Var, str3, (byte) 20), this);
                return objM246b == ap1Var ? ap1Var : objM246b;
            case 28:
                boolean z29 = this.f221n;
                if (!z29) {
                    yy4.m12769w(obj);
                    this.f221n = true;
                    Object objM11101a = ((vr7) obj4).m11101a((String) obj3, this);
                    return objM11101a == ap1Var ? ap1Var : objM11101a;
                }
                if (z29) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z30 = this.f221n;
                if (!z30) {
                    yy4.m12769w(obj);
                    this.f221n = true;
                    Object objM10551q0 = ((v78) obj4).f36733a.m10551q0((String) obj3, this);
                    return objM10551q0 == ap1Var ? ap1Var : objM10551q0;
                }
                if (z30) {
                    yy4.m12769w(obj);
                    return obj;
                }
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0007a6(Object obj, Object obj2, nn1 nn1Var, byte b) {
        super(1, nn1Var);
        this.f220m = b;
        this.f222o = obj;
        this.f223p = obj2;
    }
}
