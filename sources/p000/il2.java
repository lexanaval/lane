package p000;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class il2 {

    /* JADX INFO: renamed from: a */
    public final Context f14720a;

    /* JADX INFO: renamed from: b */
    public final int f14721b;

    /* JADX INFO: renamed from: c */
    public long f14722c = 0;

    /* JADX INFO: renamed from: d */
    public EdgeEffect f14723d;

    /* JADX INFO: renamed from: e */
    public EdgeEffect f14724e;

    /* JADX INFO: renamed from: f */
    public EdgeEffect f14725f;

    /* JADX INFO: renamed from: g */
    public EdgeEffect f14726g;

    /* JADX INFO: renamed from: h */
    public EdgeEffect f14727h;

    /* JADX INFO: renamed from: i */
    public EdgeEffect f14728i;

    /* JADX INFO: renamed from: j */
    public EdgeEffect f14729j;

    /* JADX INFO: renamed from: k */
    public EdgeEffect f14730k;

    public il2(Context context, int i) {
        this.f14720a = context;
        this.f14721b = i;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5131f(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !edgeEffect.isFinished();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5132g(EdgeEffect edgeEffect) {
        if (edgeEffect == null) {
            return false;
        }
        return !((Build.VERSION.SDK_INT >= 31 ? AbstractC0209fk.m3561d(edgeEffect) : 0.0f) == 0.0f);
    }

    /* JADX INFO: renamed from: a */
    public final EdgeEffect m5133a(bv5 bv5Var) {
        int i = Build.VERSION.SDK_INT;
        Context context = this.f14720a;
        EdgeEffect edgeEffectM3558a = i >= 31 ? AbstractC0209fk.m3558a(context) : new yb3(context);
        edgeEffectM3558a.setColor(this.f14721b);
        if (!x04.m11749a(this.f14722c, 0L)) {
            long j = this.f14722c;
            if (bv5Var == bv5.f3294i) {
                edgeEffectM3558a.setSize((int) (j >> 32), (int) (j & 4294967295L));
                return edgeEffectM3558a;
            }
            edgeEffectM3558a.setSize((int) (4294967295L & j), (int) (j >> 32));
        }
        return edgeEffectM3558a;
    }

    /* JADX INFO: renamed from: b */
    public final EdgeEffect m5134b() {
        EdgeEffect edgeEffect = this.f14724e;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM5133a = m5133a(bv5.f3294i);
        this.f14724e = edgeEffectM5133a;
        return edgeEffectM5133a;
    }

    /* JADX INFO: renamed from: c */
    public final EdgeEffect m5135c() {
        EdgeEffect edgeEffect = this.f14725f;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM5133a = m5133a(bv5.f3295j);
        this.f14725f = edgeEffectM5133a;
        return edgeEffectM5133a;
    }

    /* JADX INFO: renamed from: d */
    public final EdgeEffect m5136d() {
        EdgeEffect edgeEffect = this.f14726g;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM5133a = m5133a(bv5.f3295j);
        this.f14726g = edgeEffectM5133a;
        return edgeEffectM5133a;
    }

    /* JADX INFO: renamed from: e */
    public final EdgeEffect m5137e() {
        EdgeEffect edgeEffect = this.f14723d;
        if (edgeEffect != null) {
            return edgeEffect;
        }
        EdgeEffect edgeEffectM5133a = m5133a(bv5.f3294i);
        this.f14723d = edgeEffectM5133a;
        return edgeEffectM5133a;
    }
}
