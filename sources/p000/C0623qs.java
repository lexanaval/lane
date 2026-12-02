package p000;

import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: qs */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0623qs implements sz1 {

    /* JADX INFO: renamed from: a */
    public final jr3 f29277a;

    /* JADX INFO: renamed from: b */
    public final yu5 f29278b;

    /* JADX INFO: renamed from: c */
    public final boolean f29279c;

    public C0623qs(jr3 jr3Var, yu5 yu5Var, boolean z) {
        this.f29277a = jr3Var;
        this.f29278b = yu5Var;
        this.f29279c = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.sz1
    /* JADX INFO: renamed from: a */
    public final Object mo8341a(nn1 nn1Var) {
        C0512ns c0512ns;
        xj7 xj7Var;
        Object objM11841J;
        xj7 xj7Var2;
        if (nn1Var instanceof C0512ns) {
            c0512ns = (C0512ns) nn1Var;
            int i = c0512ns.f24288o;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0512ns.f24288o = i - Integer.MIN_VALUE;
            } else {
                c0512ns = new C0512ns(this, (pn1) nn1Var);
            }
        } else {
            c0512ns = new C0512ns(this, (pn1) nn1Var);
        }
        Object obj = c0512ns.f24286m;
        int i2 = c0512ns.f24288o;
        Object obj2 = ap1.f1423i;
        if (i2 == 0) {
            yy4.m12769w(obj);
            xj7Var = new xj7();
            C0058bh c0058bh = new C0058bh(this, xj7Var, (byte) 7);
            c0512ns.f24285l = xj7Var;
            c0512ns.f24288o = 1;
            objM11841J = C0860x5.m11841J(c0058bh, c0512ns);
            if (objM11841J != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            xj7 xj7Var3 = c0512ns.f24285l;
            yy4.m12769w(obj);
            objM11841J = obj;
            xj7Var = xj7Var3;
        } else {
            if (i2 != 2) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xj7Var2 = c0512ns.f24285l;
            yy4.m12769w(obj);
        }
        return new mz1(ld0.m6759l((Drawable) obj), xj7Var2.f40405i);
        c0512ns.f24285l = xj7Var;
        c0512ns.f24288o = 2;
        Object objM8925b = m8925b((Drawable) objM11841J, c0512ns);
        if (objM8925b != obj2) {
            xj7 xj7Var4 = xj7Var;
            obj = objM8925b;
            xj7Var2 = xj7Var4;
            return new mz1(ld0.m6759l((Drawable) obj), xj7Var2.f40405i);
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m8925b(Drawable drawable, pn1 pn1Var) {
        C0586ps c0586ps;
        if (pn1Var instanceof C0586ps) {
            c0586ps = (C0586ps) pn1Var;
            int i = c0586ps.f27754o;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0586ps.f27754o = i - Integer.MIN_VALUE;
            } else {
                c0586ps = new C0586ps(this, pn1Var);
            }
        } else {
            c0586ps = new C0586ps(this, pn1Var);
        }
        Object obj = c0586ps.f27752m;
        int i2 = c0586ps.f27754o;
        yu5 yu5Var = this.f29278b;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (!AbstractC0560p2.m8285u(drawable)) {
                return drawable;
            }
            C0826w8 c0826w8 = vv6.f37675w;
            if (((Number) C0863x8.m11933H(yu5Var, c0826w8)).intValue() != -2) {
                AbstractC0560p2.m8268d(drawable).setRepeatCount(((Number) C0863x8.m11933H(yu5Var, c0826w8)).intValue());
            }
            w73 w73Var = (w73) C0863x8.m11933H(yu5Var, vv6.f37677y);
            w73 w73Var2 = (w73) C0863x8.m11933H(yu5Var, vv6.f37678z);
            if (w73Var != null || w73Var2 != null) {
                f22 f22Var = p92.f26968a;
                ge3 ge3Var = sv4.f32931a.f10964n;
                C0872xh c0872xh = new C0872xh(drawable, w73Var, w73Var2, null, (byte) 2);
                c0586ps.f27751l = drawable;
                c0586ps.f27754o = 1;
                Object objM2782O = e65.m2782O(ge3Var, c0872xh, c0586ps);
                ap1 ap1Var = ap1.f1423i;
                if (objM2782O == ap1Var) {
                    return ap1Var;
                }
                drawable = drawable;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            drawable = c0586ps.f27751l;
            yy4.m12769w(obj);
        }
        return new fx7(drawable, yu5Var.f42369c);
    }
}
