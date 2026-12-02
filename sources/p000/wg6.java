package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wg6 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ List f38705i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Map f38706j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f38707k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ String f38708l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ e42 f38709m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ mm7 f38710n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ y73 f38711o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ boolean f38712p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ ud7 f38713q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ y73 f38714r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ ef5 f38715s;

    public wg6(List list, Map map, String str, String str2, e42 e42Var, mm7 mm7Var, y73 y73Var, boolean z, ud7 ud7Var, y73 y73Var2, ef5 ef5Var) {
        this.f38705i = list;
        this.f38706j = map;
        this.f38707k = str;
        this.f38708l = str2;
        this.f38709m = e42Var;
        this.f38710n = mm7Var;
        this.f38711o = y73Var;
        this.f38712p = z;
        this.f38713q = ud7Var;
        this.f38714r = y73Var2;
        this.f38715s = ef5Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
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
            String str = (String) this.f38705i.get(iIntValue);
            k93Var.m6065c0(1209125179);
            bg6 bg6Var = (bg6) this.f38706j.get(str);
            boolean zM12812k = z14.m12812k(this.f38707k, str);
            boolean zM12812k2 = z14.m12812k(this.f38708l, str);
            float f = 1.0f;
            jg8 jg8VarM8873b = AbstractC0622qr.m8873b(zM12812k ? 1.0f : 0.0f, null, "queue_item_lift", k93Var, 3072, 22);
            float fMo859r0 = this.f38709m.mo859r0(10.0f);
            mm7 mm7Var = this.f38710n;
            boolean zM6070f = k93Var.m6070f(mm7Var);
            y73 y73Var = this.f38711o;
            boolean zM6070f2 = zM6070f | k93Var.m6070f(y73Var) | k93Var.m6070f(str);
            Object objM6051Q = k93Var.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (zM6070f2 || objM6051Q == c0769up) {
                objM6051Q = new C0754ua(mm7Var, y73Var, str, (byte) 5);
                k93Var.m6083l0(objM6051Q);
            }
            w73 w73Var = (w73) objM6051Q;
            tf8 tf8VarM11775L = (!this.f38712p || zM12812k) ? null : x11.m11775L(1.0f, 400.0f, null, 4);
            pg4Var.getClass();
            ob5 ob5VarM8419a = pg4.m8419a(lb5.f19503i, null, tf8VarM11775L, null);
            if (!zM12812k && !zM12812k2) {
                f = 0.0f;
            }
            ob5 ob5VarM2017X = cp4.m2017X(ob5VarM8419a, f);
            boolean zM6070f3 = k93Var.m6070f(mm7Var) | k93Var.m6070f(str) | k93Var.m6070f(jg8VarM8873b) | k93Var.m6064c(fMo859r0);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q2 == c0769up) {
                objM6051Q2 = new tg6(mm7Var, str, jg8VarM8873b, fMo859r0);
                k93Var.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM12788B = z14.m12788B(ob5VarM2017X, (y73) objM6051Q2);
            boolean zM6070f4 = k93Var.m6070f(jg8VarM8873b);
            Object objM6051Q3 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q3 == c0769up) {
                objM6051Q3 = new ug6(jg8VarM8873b, (byte) 0);
                k93Var.m6083l0(objM6051Q3);
            }
            qu4.m8949e(t59.f33410j, str, w73Var, ld0.m6764q(ob5VarM12788B, (y73) objM6051Q3), e72.m2831y(832771941, new q40(bg6Var, str, iIntValue, mm7Var, this.f38713q, this.f38714r, this.f38715s), k93Var), k93Var, 24582);
            k93Var.m6090p(false);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }
}
