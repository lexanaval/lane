package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tm7 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ List f34395i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xm7 f34396j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f34397k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ mm7 f34398l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ e42 f34399m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f34400n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ boolean f34401o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ m83 f34402p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ y73 f34403q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ lh6 f34404r;

    public tm7(List list, xm7 xm7Var, String str, mm7 mm7Var, e42 e42Var, boolean z, boolean z2, m83 m83Var, y73 y73Var, lh6 lh6Var) {
        this.f34395i = list;
        this.f34396j = xm7Var;
        this.f34397k = str;
        this.f34398l = mm7Var;
        this.f34399m = e42Var;
        this.f34400n = z;
        this.f34401o = z2;
        this.f34402p = m83Var;
        this.f34403q = y73Var;
        this.f34404r = lh6Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean zM12812k;
        pg4 pg4Var = (pg4) obj;
        int iIntValue = ((Number) obj2).intValue();
        k93 k93Var = (k93) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (k93Var.m6070f(pg4Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= k93Var.m6066d(iIntValue) ? 32 : 16;
        }
        if (k93Var.m6053T(i & 1, (i & 147) != 146)) {
            int i2 = i & 126;
            String str = (String) this.f34395i.get(iIntValue);
            k93Var.m6065c0(-1082682930);
            xm7 xm7Var = this.f34396j;
            j39 j39Var = (j39) xm7Var.f40613d.get(str);
            String str2 = this.f34397k;
            boolean zM12812k2 = z14.m12812k(str, str2);
            mm7 mm7Var = this.f34398l;
            boolean zM12812k3 = z14.m12812k(str, (String) mm7Var.f22483h.getValue());
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(zM12812k2 ? 1.0f : 0.0f, x11.m11780Q(150, 0, null, 6), "reorderTrackLift", k93Var, 3120, 20);
            float fMo859r0 = this.f34399m.mo859r0(12.0f);
            if (j39Var != null) {
                lh6 lh6Var = this.f34404r;
                zM12812k = z14.m12812k(lh6Var != null ? Boolean.valueOf(lh6Var.m6821a(j39Var)) : null, Boolean.TRUE);
            } else {
                zM12812k = false;
            }
            jk4 jk4Var = xm7Var.f40610a;
            String str3 = jk4Var != null ? jk4Var.f16352b : null;
            if (str3 == null) {
                str3 = "";
            }
            int size = mm7Var.f22482g.m5413s().size();
            boolean z = xm7Var.m12241b() && str2 == null;
            tf8 tf8VarM11775L = zM12812k2 ? null : x11.m11775L(1.0f, 400.0f, null, 4);
            boolean z2 = z;
            k99 k99VarM11780Q = x11.m11780Q(150, 0, null, 6);
            pg4Var.getClass();
            ob5 ob5VarM2017X = cp4.m2017X(pg4.m8419a(lb5.f19503i, null, tf8VarM11775L, k99VarM11780Q), (zM12812k2 || zM12812k3) ? 1.0f : 0.0f);
            boolean zM6070f = k93Var.m6070f(mm7Var) | k93Var.m6070f(str) | k93Var.m6070f(jg8VarM8873b) | k93Var.m6064c(fMo859r0);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f || objM6051Q == c0769up) {
                objM6051Q = new tg6(mm7Var, str, fMo859r0, jg8VarM8873b);
                k93Var.m6083l0(objM6051Q);
            }
            ob5 ob5VarM12788B = z14.m12788B(ob5VarM2017X, (y73) objM6051Q);
            boolean zM6070f2 = k93Var.m6070f(jg8VarM8873b);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new ug6(jg8VarM8873b, (byte) 1);
                k93Var.m6083l0(objM6051Q2);
            }
            um7.m10768d(str, j39Var, zM12812k, str3, iIntValue, size, this.f34400n, this.f34401o, z2, mm7Var, this.f34402p, this.f34403q, ld0.m6764q(ob5VarM12788B, (y73) objM6051Q2), k93Var, (j39.f15649n << 3) | ((i2 << 9) & 57344));
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
