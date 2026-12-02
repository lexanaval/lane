package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v11 {

    /* JADX INFO: renamed from: a */
    public final zo1 f36384a;

    /* JADX INFO: renamed from: b */
    public final u11 f36385b;

    /* JADX INFO: renamed from: c */
    public final C0056bf f36386c;

    /* JADX INFO: renamed from: d */
    public final C0850ww f36387d;

    /* JADX INFO: renamed from: e */
    public final String f36388e;

    /* JADX INFO: renamed from: f */
    public final List f36389f;

    /* JADX INFO: renamed from: g */
    public final ox5 f36390g;

    /* JADX INFO: renamed from: h */
    public final mg8 f36391h;

    /* JADX INFO: renamed from: i */
    public final se7 f36392i;

    /* JADX INFO: renamed from: j */
    public p34 f36393j;

    /* JADX INFO: renamed from: k */
    public boolean f36394k;

    public v11(zo1 zo1Var, List list, u11 u11Var, C0056bf c0056bf, C0850ww c0850ww, String str) {
        zo1Var.getClass();
        this.f36384a = zo1Var;
        this.f36385b = u11Var;
        this.f36386c = c0056bf;
        this.f36387d = c0850ww;
        this.f36388e = str;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!nl8.m7654p0((String) obj)) {
                arrayList.add(obj);
            }
        }
        this.f36389f = xb1.m12040T0(xb1.m12044X0(arrayList));
        this.f36390g = (ox5) this.f36387d.mo240b();
        mg8 mg8VarM51e = a25.m51e(new w11(1023, null));
        this.f36391h = mg8VarM51e;
        this.f36392i = ni0.m7572t(mg8VarM51e);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10866a() {
        ox5 ox5Var = this.f36390g;
        if (ox5Var.f26456i != null && ox5Var.equals(this.f36387d.mo240b())) {
            return true;
        }
        m10867b();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m10867b() {
        p34 p34Var = this.f36393j;
        if (p34Var != null) {
            p34Var.mo895i(null);
        }
        this.f36393j = null;
        this.f36391h.m7181m(null, new w11(239, sk5.f32500i));
    }

    /* JADX INFO: renamed from: c */
    public final void m10868c() {
        Object value;
        if (this.f36394k) {
            return;
        }
        p34 p34Var = this.f36393j;
        if ((p34Var == null || !p34Var.mo892g()) && m10866a()) {
            boolean zIsEmpty = this.f36389f.isEmpty();
            mg8 mg8Var = this.f36391h;
            if (zIsEmpty) {
                mg8Var.m7181m(null, new w11(495, new pk5(400, "No selected tracks", null, null, 12)));
                return;
            }
            do {
                value = mg8Var.getValue();
            } while (!mg8Var.m7179k(value, w11.m11231a((w11) value, null, null, null, null, true, false, false, false, null, 495)));
            ck7 ck7Var = new ck7();
            xf8 xf8VarM2776G = e65.m2776G(this.f36384a, null, cp1.f4895j, new C0520o(this, ck7Var, null, (byte) 21), 1);
            ck7Var.f4584i = xf8VarM2776G;
            this.f36393j = xf8VarM2776G;
            xf8VarM2776G.start();
        }
    }
}
