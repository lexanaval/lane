package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import p000.AbstractC0414l4;
import p000.C0297hy;
import p000.InterfaceC0599q4;
import p000.ViewOnTouchListenerC0377k4;
import p000.a95;
import p000.b95;
import p000.d95;
import p000.i09;
import p000.s95;
import p000.xd7;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C0297hy implements s95, View.OnClickListener, InterfaceC0599q4 {

    /* JADX INFO: renamed from: p */
    public d95 f1154p;

    /* JADX INFO: renamed from: q */
    public CharSequence f1155q;

    /* JADX INFO: renamed from: r */
    public Drawable f1156r;

    /* JADX INFO: renamed from: s */
    public a95 f1157s;

    /* JADX INFO: renamed from: t */
    public ViewOnTouchListenerC0377k4 f1158t;

    /* JADX INFO: renamed from: u */
    public AbstractC0414l4 f1159u;

    /* JADX INFO: renamed from: v */
    public boolean f1160v;

    /* JADX INFO: renamed from: w */
    public boolean f1161w;

    /* JADX INFO: renamed from: x */
    public final int f1162x;

    /* JADX INFO: renamed from: y */
    public int f1163y;

    /* JADX INFO: renamed from: z */
    public final int f1164z;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f1160v = m436g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xd7.f40156c, 0, 0);
        this.f1162x = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f1164z = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f1163y = -1;
        setSaveEnabled(false);
    }

    @Override // p000.s95
    /* JADX INFO: renamed from: a */
    public final void mo433a(d95 d95Var) {
        this.f1154p = d95Var;
        setIcon(d95Var.getIcon());
        setTitle(d95Var.getTitleCondensed());
        setId(d95Var.f5712a);
        setVisibility(d95Var.isVisible() ? 0 : 8);
        setEnabled(d95Var.isEnabled());
        if (d95Var.hasSubMenu() && this.f1158t == null) {
            this.f1158t = new ViewOnTouchListenerC0377k4(this);
        }
    }

    @Override // p000.InterfaceC0599q4
    /* JADX INFO: renamed from: b */
    public final boolean mo434b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p000.InterfaceC0599q4
    /* JADX INFO: renamed from: c */
    public final boolean mo435c() {
        return !TextUtils.isEmpty(getText()) && this.f1154p.getIcon() == null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m436g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // p000.s95
    public d95 getItemData() {
        return this.f1154p;
    }

    /* JADX INFO: renamed from: h */
    public final void m437h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f1155q);
        if (this.f1156r != null && ((this.f1154p.f5736y & 4) != 4 || (!this.f1160v && !this.f1161w))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.f1155q : null);
        CharSequence charSequence = this.f1154p.f5728q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.f1154p.f5716e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f1154p.f5729r;
        if (TextUtils.isEmpty(charSequence2)) {
            i09.m4815a(this, z3 ? null : this.f1154p.f5716e);
        } else {
            i09.m4815a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a95 a95Var = this.f1157s;
        if (a95Var != null) {
            a95Var.mo204a(this.f1154p);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1160v = m436g();
        m437h();
    }

    @Override // p000.C0297hy, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.f1163y) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.f1162x;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.f1156r == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f1156r.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewOnTouchListenerC0377k4 viewOnTouchListenerC0377k4;
        if (this.f1154p.hasSubMenu() && (viewOnTouchListenerC0377k4 = this.f1158t) != null && viewOnTouchListenerC0377k4.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z) {
        if (this.f1161w != z) {
            this.f1161w = z;
            d95 d95Var = this.f1154p;
            if (d95Var != null) {
                b95 b95Var = d95Var.f5725n;
                b95Var.f2327k = true;
                b95Var.m989o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1156r = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f1164z;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        m437h();
    }

    public void setItemInvoker(a95 a95Var) {
        this.f1157s = a95Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.f1163y = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC0414l4 abstractC0414l4) {
        this.f1159u = abstractC0414l4;
    }

    public void setTitle(CharSequence charSequence) {
        this.f1155q = charSequence;
        m437h();
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }
}
