package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d73 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f5625a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5626b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5627c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5628d;

    public d73(yi4 yi4Var, ef5 ef5Var, ef5 ef5Var2) {
        this.f5625a = (byte) 2;
        this.f5628d = ef5Var;
        this.f5626b = yi4Var;
        this.f5627c = ef5Var2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:9:0x002e  */
    @Override // androidx.compose.p002ui.input.pointer.PointerInputEventHandler
    public final Object invoke(rt6 rt6Var, nn1 nn1Var) throws Throwable {
        be3 be3Var;
        u71 u71Var;
        fk6 fk6Var;
        byte b = this.f5625a;
        dc9 dc9Var = dc9.f5870a;
        ap1 ap1Var = ap1.f1423i;
        Object obj = this.f5626b;
        Object obj2 = this.f5628d;
        Object obj3 = this.f5627c;
        switch (b) {
            case 0:
                return z14.m12816o(rt6Var, new c73((se7) obj, (eh6) obj3, (ef5) obj2, null), nn1Var);
            case 1:
                u71 u71Var2 = (u71) obj3;
                vd3 vd3Var = (vd3) obj;
                if (nn1Var instanceof be3) {
                    be3Var = (be3) nn1Var;
                    int i = be3Var.f2553n;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        be3Var.f2553n = i - Integer.MIN_VALUE;
                    } else {
                        be3Var = new be3(this, nn1Var);
                    }
                } else {
                    be3Var = new be3(this, nn1Var);
                }
                Object obj4 = be3Var.f2551l;
                int i2 = be3Var.f2553n;
                try {
                    if (i2 == 0) {
                        yy4.m12769w(obj4);
                        gc2 gc2Var = new gc2(vd3Var, (e42) obj2, u71Var2, null, (byte) 1);
                        u71Var = u71Var2;
                        try {
                            be3Var.f2553n = 1;
                            if (z14.m12816o(rt6Var, gc2Var, be3Var) == ap1Var) {
                                return ap1Var;
                            }
                        } catch (Throwable th) {
                            th = th;
                            vd3Var.m11000a();
                            u71Var.mo3253d(dc9Var);
                            throw th;
                        }
                    } else {
                        if (i2 != 1) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj4);
                        u71Var = u71Var2;
                    }
                    vd3Var.m11000a();
                    u71Var.mo3253d(dc9Var);
                    return dc9Var;
                } catch (Throwable th2) {
                    th = th2;
                    u71Var = u71Var2;
                }
                break;
            default:
                ef5 ef5Var = (ef5) obj3;
                if (nn1Var instanceof fk6) {
                    fk6Var = (fk6) nn1Var;
                    int i3 = fk6Var.f9541n;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        fk6Var.f9541n = i3 - Integer.MIN_VALUE;
                    } else {
                        fk6Var = new fk6(this, nn1Var);
                    }
                } else {
                    fk6Var = new fk6(this, nn1Var);
                }
                Object obj5 = fk6Var.f9539l;
                int i4 = fk6Var.f9541n;
                try {
                    if (i4 == 0) {
                        yy4.m12769w(obj5);
                        ek6 ek6Var = new ek6((ef5) obj2, (yi4) obj, ef5Var, null);
                        fk6Var.f9541n = 1;
                        if (z14.m12816o(rt6Var, ek6Var, fk6Var) == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (i4 != 1) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj5);
                    }
                    ef5Var.setValue(null);
                    return dc9Var;
                } catch (Throwable th3) {
                    ef5Var.setValue(null);
                    throw th3;
                }
        }
    }

    public /* synthetic */ d73(Object obj, Object obj2, Object obj3, byte b) {
        this.f5625a = b;
        this.f5626b = obj;
        this.f5627c = obj2;
        this.f5628d = obj3;
    }
}
