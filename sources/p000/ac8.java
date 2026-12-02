package p000;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ac8 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean f528i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ fb1 f529j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f530k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f531l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ y73 f532m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f533n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ float f534o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ w73 f535p;

    /* JADX WARN: Multi-variable type inference failed */
    public ac8(boolean z, fb1 fb1Var, int i, boolean z2, y73 y73Var, boolean z3, float f, w73 w73Var) {
        this.f528i = z;
        this.f529j = fb1Var;
        this.f530k = i;
        this.f531l = z2;
        this.f532m = y73Var;
        this.f533n = z3;
        this.f534o = f;
        this.f535p = w73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        KeyEvent keyEvent = ((k74) obj).f17392a;
        fb1 fb1Var = this.f529j;
        float f = fb1Var.f9142b;
        if (!this.f528i) {
            return Boolean.FALSE;
        }
        int iM2468J = ds7.m2468J(keyEvent);
        boolean z = this.f533n;
        if (iM2468J != 2) {
            if (iM2468J != 1) {
                return Boolean.FALSE;
            }
            w73 w73Var = this.f535p;
            if (z) {
                long jM7295c = mr9.m7295c(keyEvent.getKeyCode());
                if (!i74.m4898a(jM7295c, i74.f13972d) && !i74.m4898a(jM7295c, i74.f13973e) && !i74.m4898a(jM7295c, i74.f13990v) && !i74.m4898a(jM7295c, i74.f13991w) && !i74.m4898a(jM7295c, i74.f13956C) && !i74.m4898a(jM7295c, i74.f13957D)) {
                    return Boolean.FALSE;
                }
                if (w73Var != null) {
                    w73Var.mo240b();
                }
                return Boolean.TRUE;
            }
            long jM7295c2 = mr9.m7295c(keyEvent.getKeyCode());
            if (!i74.m4898a(jM7295c2, i74.f13975g) && !i74.m4898a(jM7295c2, i74.f13974f) && !i74.m4898a(jM7295c2, i74.f13990v) && !i74.m4898a(jM7295c2, i74.f13991w) && !i74.m4898a(jM7295c2, i74.f13956C) && !i74.m4898a(jM7295c2, i74.f13957D)) {
                return Boolean.FALSE;
            }
            if (w73Var != null) {
                w73Var.mo240b();
            }
            return Boolean.TRUE;
        }
        float f2 = fb1Var.f9141a;
        float fAbs = Math.abs(f - f2);
        byte b = this.f530k;
        int i = b > 0 ? b + 1 : 100;
        float f3 = fAbs / i;
        int i2 = this.f531l ? -1 : 1;
        boolean zM4898a = i74.m4898a(mr9.m7295c(keyEvent.getKeyCode()), i74.f13990v);
        y73 y73Var = this.f532m;
        if (zM4898a) {
            y73Var.mo37c(Float.valueOf(f2));
            return Boolean.TRUE;
        }
        if (i74.m4898a(mr9.m7295c(keyEvent.getKeyCode()), i74.f13991w)) {
            y73Var.mo37c(Float.valueOf(f));
            return Boolean.TRUE;
        }
        float f4 = this.f534o;
        if (z) {
            long jM7295c3 = mr9.m7295c(keyEvent.getKeyCode());
            if (i74.m4898a(jM7295c3, i74.f13972d)) {
                y73Var.mo37c(nv4.m7757p(Float.valueOf(f4 - (i2 * f3)), fb1Var));
                return Boolean.TRUE;
            }
            if (i74.m4898a(jM7295c3, i74.f13973e)) {
                y73Var.mo37c(nv4.m7757p(Float.valueOf((i2 * f3) + f4), fb1Var));
                return Boolean.TRUE;
            }
            if (i74.m4898a(jM7295c3, i74.f13956C)) {
                y73Var.mo37c(nv4.m7757p(Float.valueOf(f4 - ((nv4.m7752k(i / 10, 1, 10) * i2) * f3)), fb1Var));
                return Boolean.TRUE;
            }
            if (!i74.m4898a(jM7295c3, i74.f13957D)) {
                return Boolean.FALSE;
            }
            y73Var.mo37c(nv4.m7757p(Float.valueOf((nv4.m7752k(i / 10, 1, 10) * i2 * f3) + f4), fb1Var));
            return Boolean.TRUE;
        }
        long jM7295c4 = mr9.m7295c(keyEvent.getKeyCode());
        if (i74.m4898a(jM7295c4, i74.f13975g)) {
            y73Var.mo37c(nv4.m7757p(Float.valueOf((i2 * f3) + f4), fb1Var));
            return Boolean.TRUE;
        }
        if (i74.m4898a(jM7295c4, i74.f13974f)) {
            y73Var.mo37c(nv4.m7757p(Float.valueOf(f4 - (i2 * f3)), fb1Var));
            return Boolean.TRUE;
        }
        if (i74.m4898a(jM7295c4, i74.f13956C)) {
            y73Var.mo37c(nv4.m7757p(Float.valueOf((nv4.m7752k(i / 10, 1, 10) * f3) + f4), fb1Var));
            return Boolean.TRUE;
        }
        if (!i74.m4898a(jM7295c4, i74.f13957D)) {
            return Boolean.FALSE;
        }
        y73Var.mo37c(nv4.m7757p(Float.valueOf(f4 - (nv4.m7752k(i / 10, 1, 10) * f3)), fb1Var));
        return Boolean.TRUE;
    }
}
