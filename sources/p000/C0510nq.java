package p000;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;

/* JADX INFO: renamed from: nq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0510nq extends TextPaint {

    /* JADX INFO: renamed from: a */
    public C0617qm f24208a;

    /* JADX INFO: renamed from: b */
    public ms8 f24209b;

    /* JADX INFO: renamed from: c */
    public byte f24210c;

    /* JADX INFO: renamed from: d */
    public g78 f24211d;

    /* JADX INFO: renamed from: e */
    public bc1 f24212e;

    /* JADX INFO: renamed from: f */
    public o01 f24213f;

    /* JADX INFO: renamed from: g */
    public q42 f24214g;

    /* JADX INFO: renamed from: h */
    public ib8 f24215h;

    /* JADX INFO: renamed from: i */
    public nd2 f24216i;

    /* JADX INFO: renamed from: a */
    public final C0617qm m7681a() {
        C0617qm c0617qm = this.f24208a;
        if (c0617qm != null) {
            return c0617qm;
        }
        C0617qm c0617qm2 = new C0617qm(this);
        this.f24208a = c0617qm2;
        return c0617qm2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m7682b(int i) {
        if (i == this.f24210c) {
            return;
        }
        m7681a().m8758i(i);
        this.f24210c = i;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX INFO: renamed from: c */
    public final void m7683c(o01 o01Var, long j, float f) {
        if (o01Var == null) {
            this.f24214g = null;
            this.f24213f = null;
            this.f24215h = null;
            setShader(null);
            return;
        }
        if (o01Var instanceof te8) {
            m7684d(fy4.m3770p0(f, ((te8) o01Var).f33868a));
            return;
        }
        if (!(o01Var instanceof d78)) {
            fr2.m3615n();
            return;
        }
        if (z14.m12812k(this.f24213f, o01Var)) {
            ib8 ib8Var = this.f24215h;
            if (!(ib8Var == null ? false : ib8.m4952a(ib8Var.f14199a, j))) {
                if (j != 9205357640488583168L) {
                    this.f24213f = o01Var;
                    this.f24215h = new ib8(j);
                    this.f24214g = ae8.m271b(new C0473mq(o01Var, j, (byte) 0));
                }
            }
        } else if (j != 9205357640488583168L) {
            this.f24213f = o01Var;
            this.f24215h = new ib8(j);
            this.f24214g = ae8.m271b(new C0473mq(o01Var, j, (byte) 0));
        }
        C0617qm c0617qmM7681a = m7681a();
        q42 q42Var = this.f24214g;
        c0617qmM7681a.m8763n(q42Var != null ? (Shader) q42Var.getValue() : null);
        this.f24212e = null;
        ld0.m6743L(this, f);
    }

    /* JADX INFO: renamed from: d */
    public final void m7684d(long j) {
        bc1 bc1Var = this.f24212e;
        if ((bc1Var == null ? false : ua9.m10669a(bc1Var.f2457a, j)) || j == 16) {
            return;
        }
        this.f24212e = new bc1(j);
        setColor(jo7.m5793P(j));
        this.f24214g = null;
        this.f24213f = null;
        this.f24215h = null;
        setShader(null);
    }

    /* JADX INFO: renamed from: e */
    public final void m7685e(nd2 nd2Var) {
        if (nd2Var == null || z14.m12812k(this.f24216i, nd2Var)) {
            return;
        }
        this.f24216i = nd2Var;
        if (nd2Var.equals(uu2.f36135a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(nd2Var instanceof vl8)) {
            fr2.m3615n();
            return;
        }
        m7681a().m8767r(1);
        vl8 vl8Var = (vl8) nd2Var;
        m7681a().m8766q(vl8Var.f37252a);
        C0617qm c0617qmM7681a = m7681a();
        ((Paint) c0617qmM7681a.f28970b).setStrokeMiter(vl8Var.f37253b);
        m7681a().m8765p(vl8Var.f37255d);
        m7681a().m8764o(vl8Var.f37254c);
        m7681a().m8762m(vl8Var.f37256e);
    }

    /* JADX INFO: renamed from: f */
    public final void m7686f(g78 g78Var) {
        if (g78Var == null || z14.m12812k(this.f24211d, g78Var)) {
            return;
        }
        this.f24211d = g78Var;
        if (g78Var.equals(g78.f10681d)) {
            clearShadowLayer();
            return;
        }
        g78 g78Var2 = this.f24211d;
        float f = g78Var2.f10684c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (g78Var2.f10683b >> 32)), Float.intBitsToFloat((int) (this.f24211d.f10683b & 4294967295L)), jo7.m5793P(this.f24211d.f10682a));
    }

    /* JADX INFO: renamed from: g */
    public final void m7687g(ms8 ms8Var) {
        if (ms8Var == null || z14.m12812k(this.f24209b, ms8Var)) {
            return;
        }
        this.f24209b = ms8Var;
        int i = ms8Var.f22730a;
        setUnderlineText((i | 1) == i);
        int i2 = this.f24209b.f22730a;
        setStrikeThruText((i2 | 2) == i2);
    }
}
