package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class io8 {

    /* JADX INFO: renamed from: A */
    public CharSequence f14951A;

    /* JADX INFO: renamed from: D */
    public final /* synthetic */ jo8 f14954D;

    /* JADX INFO: renamed from: a */
    public final Menu f14955a;

    /* JADX INFO: renamed from: h */
    public boolean f14962h;

    /* JADX INFO: renamed from: i */
    public int f14963i;

    /* JADX INFO: renamed from: j */
    public int f14964j;

    /* JADX INFO: renamed from: k */
    public CharSequence f14965k;

    /* JADX INFO: renamed from: l */
    public CharSequence f14966l;

    /* JADX INFO: renamed from: m */
    public int f14967m;

    /* JADX INFO: renamed from: n */
    public char f14968n;

    /* JADX INFO: renamed from: o */
    public int f14969o;

    /* JADX INFO: renamed from: p */
    public char f14970p;

    /* JADX INFO: renamed from: q */
    public int f14971q;

    /* JADX INFO: renamed from: r */
    public int f14972r;

    /* JADX INFO: renamed from: s */
    public boolean f14973s;

    /* JADX INFO: renamed from: t */
    public boolean f14974t;

    /* JADX INFO: renamed from: u */
    public boolean f14975u;

    /* JADX INFO: renamed from: v */
    public int f14976v;

    /* JADX INFO: renamed from: w */
    public int f14977w;

    /* JADX INFO: renamed from: x */
    public String f14978x;

    /* JADX INFO: renamed from: y */
    public String f14979y;

    /* JADX INFO: renamed from: z */
    public CharSequence f14980z;

    /* JADX INFO: renamed from: B */
    public ColorStateList f14952B = null;

    /* JADX INFO: renamed from: C */
    public PorterDuff.Mode f14953C = null;

    /* JADX INFO: renamed from: b */
    public int f14956b = 0;

    /* JADX INFO: renamed from: c */
    public int f14957c = 0;

    /* JADX INFO: renamed from: d */
    public int f14958d = 0;

    /* JADX INFO: renamed from: e */
    public int f14959e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f14960f = true;

    /* JADX INFO: renamed from: g */
    public boolean f14961g = true;

    public io8(jo8 jo8Var, Menu menu) {
        this.f14954D = jo8Var;
        this.f14955a = menu;
    }

    /* JADX INFO: renamed from: a */
    public final Object m5233a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f14954D.f16552c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5234b(MenuItem menuItem) {
        jo8 jo8Var = this.f14954D;
        Context context = jo8Var.f16552c;
        boolean z = false;
        menuItem.setChecked(this.f14973s).setVisible(this.f14974t).setEnabled(this.f14975u).setCheckable(this.f14972r >= 1).setTitleCondensed(this.f14966l).setIcon(this.f14967m);
        int i = this.f14976v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.f14979y != null) {
            if (context.isRestricted()) {
                fr2.m3619r("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            Object objM5820a = jo8Var.f16553d;
            if (objM5820a == null) {
                objM5820a = jo8.m5820a(context);
                jo8Var.f16553d = objM5820a;
            }
            String str = this.f14979y;
            ho8 ho8Var = new ho8();
            ho8Var.f13131a = objM5820a;
            Class<?> cls = objM5820a.getClass();
            try {
                ho8Var.f13132b = cls.getMethod(str, ho8.f13130c);
                menuItem.setOnMenuItemClickListener(ho8Var);
            } catch (Exception e) {
                StringBuilder sbM8188p = ov6.m8188p("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbM8188p.append(cls.getName());
                InflateException inflateException = new InflateException(sbM8188p.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.f14972r >= 2 && (menuItem instanceof d95)) {
            d95 d95Var = (d95) menuItem;
            d95Var.f5735x = (d95Var.f5735x & (-5)) | 4;
        }
        String str2 = this.f14978x;
        if (str2 != null) {
            menuItem.setActionView((View) m5233a(str2, jo8.f16548e, jo8Var.f16550a));
            z = true;
        }
        int i2 = this.f14977w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        CharSequence charSequence = this.f14980z;
        boolean z2 = menuItem instanceof d95;
        if (z2) {
            ((d95) menuItem).m2283c(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f14951A;
        if (z2) {
            ((d95) menuItem).m2285e(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c = this.f14968n;
        int i3 = this.f14969o;
        if (z2) {
            ((d95) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            menuItem.setAlphabeticShortcut(c, i3);
        }
        char c2 = this.f14970p;
        int i4 = this.f14971q;
        if (z2) {
            ((d95) menuItem).setNumericShortcut(c2, i4);
        } else {
            menuItem.setNumericShortcut(c2, i4);
        }
        PorterDuff.Mode mode = this.f14953C;
        if (mode != null) {
            if (z2) {
                ((d95) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.f14952B;
        if (colorStateList != null) {
            if (z2) {
                ((d95) menuItem).setIconTintList(colorStateList);
            } else {
                menuItem.setIconTintList(colorStateList);
            }
        }
    }
}
