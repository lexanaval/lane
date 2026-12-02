package p000;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d95 implements MenuItem {

    /* JADX INFO: renamed from: A */
    public MenuItem.OnActionExpandListener f5710A;

    /* JADX INFO: renamed from: a */
    public final int f5712a;

    /* JADX INFO: renamed from: b */
    public final int f5713b;

    /* JADX INFO: renamed from: c */
    public final int f5714c;

    /* JADX INFO: renamed from: d */
    public final int f5715d;

    /* JADX INFO: renamed from: e */
    public CharSequence f5716e;

    /* JADX INFO: renamed from: f */
    public CharSequence f5717f;

    /* JADX INFO: renamed from: g */
    public Intent f5718g;

    /* JADX INFO: renamed from: h */
    public char f5719h;

    /* JADX INFO: renamed from: j */
    public char f5721j;

    /* JADX INFO: renamed from: l */
    public Drawable f5723l;

    /* JADX INFO: renamed from: n */
    public final b95 f5725n;

    /* JADX INFO: renamed from: o */
    public qm8 f5726o;

    /* JADX INFO: renamed from: p */
    public MenuItem.OnMenuItemClickListener f5727p;

    /* JADX INFO: renamed from: q */
    public CharSequence f5728q;

    /* JADX INFO: renamed from: r */
    public CharSequence f5729r;

    /* JADX INFO: renamed from: z */
    public View f5737z;

    /* JADX INFO: renamed from: i */
    public int f5720i = 4096;

    /* JADX INFO: renamed from: k */
    public int f5722k = 4096;

    /* JADX INFO: renamed from: m */
    public int f5724m = 0;

    /* JADX INFO: renamed from: s */
    public ColorStateList f5730s = null;

    /* JADX INFO: renamed from: t */
    public PorterDuff.Mode f5731t = null;

    /* JADX INFO: renamed from: u */
    public boolean f5732u = false;

    /* JADX INFO: renamed from: v */
    public boolean f5733v = false;

    /* JADX INFO: renamed from: w */
    public boolean f5734w = false;

    /* JADX INFO: renamed from: x */
    public int f5735x = 16;

    /* JADX INFO: renamed from: B */
    public boolean f5711B = false;

    /* JADX INFO: renamed from: y */
    public int f5736y = 0;

    public d95(b95 b95Var, int i, int i2, int i3, int i4, CharSequence charSequence) {
        this.f5725n = b95Var;
        this.f5712a = i2;
        this.f5713b = i;
        this.f5714c = i3;
        this.f5715d = i4;
        this.f5716e = charSequence;
    }

    /* JADX INFO: renamed from: a */
    public static void m2281a(StringBuilder sb, int i, int i2, String str) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Drawable m2282b(Drawable drawable) {
        if (drawable != null && this.f5734w && (this.f5732u || this.f5733v)) {
            drawable = drawable.mutate();
            if (this.f5732u) {
                drawable.setTintList(this.f5730s);
            }
            if (this.f5733v) {
                drawable.setTintMode(this.f5731t);
            }
            this.f5734w = false;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: c */
    public final d95 m2283c(CharSequence charSequence) {
        this.f5728q = charSequence;
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f5736y & 8) == 0) {
            return false;
        }
        if (this.f5737z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f5710A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f5725n.mo978d(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m2284d(boolean z) {
        int i = this.f5735x;
        if (z) {
            this.f5735x = i | 32;
        } else {
            this.f5735x = i & (-33);
        }
    }

    /* JADX INFO: renamed from: e */
    public final d95 m2285e(CharSequence charSequence) {
        this.f5729r = charSequence;
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if ((this.f5736y & 8) == 0 || this.f5737z == null) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f5710A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f5725n.mo980f(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f5737z;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f5722k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f5721j;
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f5728q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f5713b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f5723l;
        if (drawable != null) {
            return m2282b(drawable);
        }
        int i = this.f5724m;
        if (i == 0) {
            return null;
        }
        Drawable drawableM2821o = e72.m2821o(this.f5725n.f2317a, i);
        this.f5724m = 0;
        this.f5723l = drawableM2821o;
        return m2282b(drawableM2821o);
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f5730s;
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f5731t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f5718g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f5712a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f5720i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f5719h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f5714c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f5726o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f5716e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f5717f;
        return charSequence != null ? charSequence : this.f5716e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f5729r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f5726o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f5711B;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f5735x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f5735x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f5735x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f5735x & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        int i2;
        b95 b95Var = this.f5725n;
        Context context = b95Var.f2317a;
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false);
        this.f5737z = viewInflate;
        if (viewInflate != null && viewInflate.getId() == -1 && (i2 = this.f5712a) > 0) {
            viewInflate.setId(i2);
        }
        b95Var.f2327k = true;
        b95Var.m989o(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c, int i) {
        if (this.f5721j == c && this.f5722k == i) {
            return this;
        }
        this.f5721j = Character.toLowerCase(c);
        this.f5722k = KeyEvent.normalizeMetaState(i);
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z) {
        int i = this.f5735x;
        int i2 = (i & (-2)) | (z ? 1 : 0);
        this.f5735x = i2 == true ? 1 : 0;
        if (i != i2) {
            this.f5725n.m989o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z) {
        int i = this.f5735x;
        int i2 = i & 4;
        b95 b95Var = this.f5725n;
        if (i2 == 0) {
            int i3 = (i & (-3)) | (z ? 2 : 0);
            this.f5735x = i3;
            if (i != i3) {
                b95Var.m989o(false);
            }
            return this;
        }
        ArrayList arrayList = b95Var.f2322f;
        int size = arrayList.size();
        b95Var.m993s();
        for (int i4 = 0; i4 < size; i4++) {
            d95 d95Var = (d95) arrayList.get(i4);
            if (d95Var.f5713b == this.f5713b && (d95Var.f5735x & 4) != 0 && d95Var.isCheckable()) {
                boolean z2 = d95Var == this;
                int i5 = d95Var.f5735x;
                int i6 = (i5 & (-3)) | (z2 ? 2 : 0);
                d95Var.f5735x = i6;
                if (i5 != i6) {
                    d95Var.f5725n.m989o(false);
                }
            }
        }
        b95Var.m992r();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        m2283c(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z) {
        int i = this.f5735x;
        if (z) {
            this.f5735x = i | 16;
        } else {
            this.f5735x = i & (-17);
        }
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f5723l = null;
        this.f5724m = i;
        this.f5734w = true;
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5730s = colorStateList;
        this.f5732u = true;
        this.f5734w = true;
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5731t = mode;
        this.f5733v = true;
        this.f5734w = true;
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f5718g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c, int i) {
        if (this.f5719h == c && this.f5720i == i) {
            return this;
        }
        this.f5719h = c;
        this.f5720i = KeyEvent.normalizeMetaState(i);
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f5710A = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f5727p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2, int i, int i2) {
        this.f5719h = c;
        this.f5720i = KeyEvent.normalizeMetaState(i);
        this.f5721j = Character.toLowerCase(c2);
        this.f5722k = KeyEvent.normalizeMetaState(i2);
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            fr2.m3618q("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
            return;
        }
        this.f5736y = i;
        b95 b95Var = this.f5725n;
        b95Var.f2327k = true;
        b95Var.m989o(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f5716e = charSequence;
        this.f5725n.m989o(false);
        qm8 qm8Var = this.f5726o;
        if (qm8Var != null) {
            qm8Var.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5717f = charSequence;
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        m2285e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z) {
        int i = this.f5735x;
        int i2 = (i & (-9)) | (z ? 0 : 8);
        this.f5735x = i2;
        if (i != i2) {
            b95 b95Var = this.f5725n;
            b95Var.f2324h = true;
            b95Var.m989o(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f5716e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f5724m = 0;
        this.f5723l = drawable;
        this.f5734w = true;
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        setTitle(this.f5725n.f2317a.getString(i));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c) {
        if (this.f5719h == c) {
            return this;
        }
        this.f5719h = c;
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c, char c2) {
        this.f5719h = c;
        this.f5721j = Character.toLowerCase(c2);
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c) {
        if (this.f5721j == c) {
            return this;
        }
        this.f5721j = Character.toLowerCase(c);
        this.f5725n.m989o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i;
        this.f5737z = view;
        if (view != null && view.getId() == -1 && (i = this.f5712a) > 0) {
            view.setId(i);
        }
        b95 b95Var = this.f5725n;
        b95Var.f2327k = true;
        b95Var.m989o(true);
        return this;
    }
}
