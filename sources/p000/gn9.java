package p000;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class gn9 {

    /* JADX INFO: renamed from: b */
    public static final jn9 f11533b;

    /* JADX INFO: renamed from: a */
    public final jn9 f11534a;

    static {
        xm9 rm9Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            rm9Var = new wm9();
        } else if (i >= 35) {
            rm9Var = new vm9();
        } else if (i >= 34) {
            rm9Var = new um9();
        } else if (i >= 31) {
            rm9Var = new tm9();
        } else if (i >= 30) {
            rm9Var = new sm9();
        } else {
            rm9Var = i >= 29 ? new rm9() : new qm9();
        }
        f11533b = rm9Var.mo8781b().f16496a.mo430a().f16496a.mo4201b().f16496a.mo4202c();
    }

    public gn9(jn9 jn9Var) {
        this.f11534a = jn9Var;
    }

    /* JADX INFO: renamed from: a */
    public jn9 mo430a() {
        return this.f11534a;
    }

    /* JADX INFO: renamed from: b */
    public jn9 mo4201b() {
        return this.f11534a;
    }

    /* JADX INFO: renamed from: c */
    public jn9 mo4202c() {
        return this.f11534a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gn9)) {
            return false;
        }
        gn9 gn9Var = (gn9) obj;
        return mo4207t() == gn9Var.mo4207t() && mo4206s() == gn9Var.mo4206s() && Objects.equals(mo4205n(), gn9Var.mo4205n()) && Objects.equals(mo4204l(), gn9Var.mo4204l()) && Objects.equals(mo431h(), gn9Var.mo431h());
    }

    /* JADX INFO: renamed from: f */
    public List<Rect> mo3592f(int i) {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: g */
    public List<Rect> mo3593g(int i) {
        return Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: h */
    public q92 mo431h() {
        return null;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(mo4207t()), Boolean.valueOf(mo4206s()), mo4205n(), mo4204l(), mo431h());
    }

    /* JADX INFO: renamed from: i */
    public nz3 mo1826i(int i) {
        return nz3.f24591e;
    }

    /* JADX INFO: renamed from: j */
    public nz3 mo1827j(int i) {
        if ((i & 8) == 0) {
            return nz3.f24591e;
        }
        fr2.m3618q("Unable to query the maximum insets for IME");
        return null;
    }

    /* JADX INFO: renamed from: k */
    public nz3 mo1225k() {
        return mo4205n();
    }

    /* JADX INFO: renamed from: l */
    public nz3 mo4204l() {
        return nz3.f24591e;
    }

    /* JADX INFO: renamed from: m */
    public nz3 mo1226m() {
        return mo4205n();
    }

    /* JADX INFO: renamed from: n */
    public nz3 mo4205n() {
        return nz3.f24591e;
    }

    /* JADX INFO: renamed from: o */
    public nz3 mo1227o() {
        return mo4205n();
    }

    /* JADX INFO: renamed from: r */
    public jn9 mo1228r(int i, int i2, int i3, int i4) {
        return f11533b;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo4206s() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo4207t() {
        return false;
    }

    /* JADX INFO: renamed from: u */
    public boolean mo1828u(int i) {
        return true;
    }

    /* JADX INFO: renamed from: q */
    public void mo3594q() {
    }

    /* JADX INFO: renamed from: A */
    public void mo4198A(int i) {
    }

    /* JADX INFO: renamed from: B */
    public void mo4199B(Rect[][] rectArr) {
    }

    /* JADX INFO: renamed from: C */
    public void mo4200C(Rect[][] rectArr) {
    }

    /* JADX INFO: renamed from: d */
    public void mo1825d(View view) {
    }

    /* JADX INFO: renamed from: e */
    public void mo4203e(jn9 jn9Var) {
    }

    /* JADX INFO: renamed from: p */
    public void mo3038p(View view) {
    }

    /* JADX INFO: renamed from: v */
    public void mo4208v(s92 s92Var) {
    }

    /* JADX INFO: renamed from: w */
    public void mo4209w(nz3[] nz3VarArr) {
    }

    /* JADX INFO: renamed from: x */
    public void mo4210x(nz3 nz3Var) {
    }

    /* JADX INFO: renamed from: y */
    public void mo4211y(jn9 jn9Var) {
    }

    /* JADX INFO: renamed from: z */
    public void mo1229z(nz3 nz3Var) {
    }
}
