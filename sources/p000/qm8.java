package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qm8 extends b95 implements SubMenu {

    /* JADX INFO: renamed from: v */
    public final b95 f29008v;

    /* JADX INFO: renamed from: w */
    public final d95 f29009w;

    public qm8(Context context, b95 b95Var, d95 d95Var) {
        super(context);
        this.f29008v = b95Var;
        this.f29009w = d95Var;
    }

    @Override // p000.b95
    /* JADX INFO: renamed from: d */
    public final boolean mo978d(d95 d95Var) {
        return this.f29008v.mo978d(d95Var);
    }

    @Override // p000.b95
    /* JADX INFO: renamed from: e */
    public final boolean mo979e(b95 b95Var, MenuItem menuItem) {
        return super.mo979e(b95Var, menuItem) || this.f29008v.mo979e(b95Var, menuItem);
    }

    @Override // p000.b95
    /* JADX INFO: renamed from: f */
    public final boolean mo980f(d95 d95Var) {
        return this.f29008v.mo980f(d95Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f29009w;
    }

    @Override // p000.b95
    /* JADX INFO: renamed from: j */
    public final b95 mo984j() {
        return this.f29008v.mo984j();
    }

    @Override // p000.b95
    /* JADX INFO: renamed from: l */
    public final boolean mo986l() {
        return this.f29008v.mo986l();
    }

    @Override // p000.b95
    /* JADX INFO: renamed from: m */
    public final boolean mo987m() {
        return this.f29008v.mo987m();
    }

    @Override // p000.b95
    /* JADX INFO: renamed from: n */
    public final boolean mo988n() {
        return this.f29008v.mo988n();
    }

    @Override // p000.b95, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.f29008v.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m991q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m991q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m991q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f29009w.setIcon(drawable);
        return this;
    }

    @Override // p000.b95, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f29008v.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        m991q(0, null, i, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        m991q(i, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.f29009w.setIcon(i);
        return this;
    }
}
