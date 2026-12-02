package p000;

import android.graphics.Path;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iz5 extends xh9 {

    /* JADX INFO: renamed from: b */
    public o01 f15414b;

    /* JADX INFO: renamed from: c */
    public float f15415c = 1.0f;

    /* JADX INFO: renamed from: d */
    public List f15416d;

    /* JADX INFO: renamed from: e */
    public float f15417e;

    /* JADX INFO: renamed from: f */
    public float f15418f;

    /* JADX INFO: renamed from: g */
    public o01 f15419g;

    /* JADX INFO: renamed from: h */
    public byte f15420h;

    /* JADX INFO: renamed from: i */
    public byte f15421i;

    /* JADX INFO: renamed from: j */
    public float f15422j;

    /* JADX INFO: renamed from: k */
    public float f15423k;

    /* JADX INFO: renamed from: l */
    public float f15424l;

    /* JADX INFO: renamed from: m */
    public float f15425m;

    /* JADX INFO: renamed from: n */
    public boolean f15426n;

    /* JADX INFO: renamed from: o */
    public boolean f15427o;

    /* JADX INFO: renamed from: p */
    public boolean f15428p;

    /* JADX INFO: renamed from: q */
    public vl8 f15429q;

    /* JADX INFO: renamed from: r */
    public final C0951zm f15430r;

    /* JADX INFO: renamed from: s */
    public C0951zm f15431s;

    /* JADX INFO: renamed from: t */
    public C0951zm f15432t;

    /* JADX INFO: renamed from: u */
    public final kf4 f15433u;

    public iz5() {
        int i = hi9.f12865a;
        this.f15416d = wn2.f38991i;
        this.f15417e = 1.0f;
        this.f15420h = (byte) 0;
        this.f15421i = (byte) 0;
        this.f15422j = 4.0f;
        this.f15424l = 1.0f;
        this.f15426n = true;
        this.f15427o = true;
        C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
        this.f15430r = c0951zmM1818a;
        this.f15431s = c0951zmM1818a;
        this.f15433u = o99.m7840K(hj4.f12911k, new ci5((byte) 9));
    }

    @Override // p000.xh9
    /* JADX INFO: renamed from: a */
    public final void mo2409a(md2 md2Var) {
        vl8 vl8Var;
        if (this.f15426n) {
            i15.m4826D(this.f15416d, this.f15430r);
            m5383e();
        } else if (this.f15428p) {
            m5383e();
        }
        this.f15426n = false;
        this.f15428p = false;
        o01 o01Var = this.f15414b;
        if (o01Var != null) {
            md2.m7153t(md2Var, this.f15431s, o01Var, this.f15415c, null, null, 0, 56);
        }
        o01 o01Var2 = this.f15419g;
        if (o01Var2 != null) {
            vl8 vl8Var2 = this.f15429q;
            if (this.f15427o || vl8Var2 == null) {
                vl8 vl8Var3 = new vl8(this.f15418f, this.f15422j, this.f15420h, this.f15421i, null, 16);
                this.f15429q = vl8Var3;
                this.f15427o = false;
                vl8Var = vl8Var3;
            } else {
                vl8Var = vl8Var2;
            }
            md2.m7153t(md2Var, this.f15431s, o01Var2, this.f15417e, vl8Var, null, 0, 48);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5383e() {
        float f = this.f15423k;
        C0951zm c0951zm = this.f15430r;
        if (f == 0.0f && this.f15424l == 1.0f) {
            this.f15431s = c0951zm;
            return;
        }
        C0951zm c0951zm2 = this.f15431s;
        if (c0951zm2 != c0951zm) {
            int i = c0951zm2.f43576a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.f15431s.m13059k();
            this.f15431s.m13060l(i);
        } else {
            this.f15431s = AbstractC0100cn.m1818a();
        }
        kf4 kf4Var = this.f15433u;
        ((C0064bn) kf4Var.getValue()).f2956a.setPath(c0951zm.f43576a, false);
        float length = ((C0064bn) kf4Var.getValue()).f2956a.getLength();
        float f2 = this.f15423k;
        float f3 = this.f15425m;
        float f4 = ((f2 + f3) % 1.0f) * length;
        float f5 = ((this.f15424l + f3) % 1.0f) * length;
        if (f4 <= f5) {
            ((C0064bn) kf4Var.getValue()).m1223a(f4, f5, this.f15431s);
            return;
        }
        C0951zm c0951zmM1818a = this.f15432t;
        if (c0951zmM1818a == null) {
            c0951zmM1818a = AbstractC0100cn.m1818a();
            this.f15432t = c0951zmM1818a;
        }
        c0951zmM1818a.m13058j();
        ((C0064bn) kf4Var.getValue()).m1223a(f4, length, c0951zmM1818a);
        C0951zm.m13049a(this.f15431s, c0951zmM1818a);
        c0951zmM1818a.m13058j();
        ((C0064bn) kf4Var.getValue()).m1223a(0.0f, f5, c0951zmM1818a);
        C0951zm.m13049a(this.f15431s, c0951zmM1818a);
    }

    public final String toString() {
        return this.f15430r.toString();
    }
}
