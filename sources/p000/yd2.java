package p000;

import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yd2 extends lx5 implements yl7 {

    /* JADX INFO: renamed from: n */
    public final Drawable f41702n;

    /* JADX INFO: renamed from: o */
    public final ky5 f41703o;

    /* JADX INFO: renamed from: p */
    public final ky5 f41704p;

    /* JADX INFO: renamed from: q */
    public final rp8 f41705q;

    public yd2(Drawable drawable) {
        drawable.getClass();
        this.f41702n = drawable;
        this.f41703o = i15.m4847q(0);
        this.f41704p = i15.m4847q(new ib8(zd2.m12918a(drawable)));
        this.f41705q = new rp8(new C0083c6(this, (byte) 28));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // p000.yl7
    /* JADX INFO: renamed from: a */
    public final void mo1110a() {
        mo1111b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.yl7
    /* JADX INFO: renamed from: b */
    public final void mo1111b() {
        Drawable drawable = this.f41702n;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.yl7
    /* JADX INFO: renamed from: c */
    public final void mo1112c() {
        Drawable.Callback callback = (Drawable.Callback) this.f41705q.getValue();
        Drawable drawable = this.f41702n;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: d */
    public final boolean mo710d(float f) {
        this.f41702n.setAlpha(nv4.m7752k(j15.m5435C(f * 255.0f), 0, 255));
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: e */
    public final boolean mo711e(fc1 fc1Var) {
        this.f41702n.setColorFilter(fc1Var != null ? fc1Var.f9182a : null);
        return true;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: f */
    public final void mo712f(ce4 ce4Var) {
        int i;
        ce4Var.getClass();
        int iOrdinal = ce4Var.ordinal();
        if (iOrdinal != 0) {
            i = 1;
            if (iOrdinal != 1) {
                fr2.m3615n();
                return;
            }
        } else {
            i = 0;
        }
        this.f41702n.setLayoutDirection(i);
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: i */
    public final long mo713i() {
        return ((ib8) this.f41704p.getValue()).f14199a;
    }

    @Override // p000.lx5
    /* JADX INFO: renamed from: j */
    public final void mo714j(md2 md2Var) {
        x61 x61VarM7923v = md2Var.mo194y0().m7923v();
        ((Number) this.f41703o.getValue()).intValue();
        try {
            x61VarM7923v.mo9341i();
            int i = Build.VERSION.SDK_INT;
            Drawable drawable = this.f41702n;
            if (i < 28 || i >= 31 || !wd2.m11483u(drawable)) {
                drawable.setBounds(0, 0, j15.m5435C(ib8.m4955d(md2Var.mo7155h())), j15.m5435C(ib8.m4953b(md2Var.mo7155h())));
            } else {
                x61VarM7923v.mo9333a(ib8.m4955d(md2Var.mo7155h()) / ib8.m4955d(mo713i()), ib8.m4953b(md2Var.mo7155h()) / ib8.m4953b(mo713i()));
            }
            Canvas canvas = AbstractC0762ui.f35681a;
            drawable.draw(((C0725ti) x61VarM7923v).f33971a);
        } finally {
            x61VarM7923v.mo9349q();
        }
    }
}
