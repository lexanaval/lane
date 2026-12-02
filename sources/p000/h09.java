package p000;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h09 implements tz1 {

    /* JADX INFO: renamed from: a */
    public Toolbar f12002a;

    /* JADX INFO: renamed from: b */
    public int f12003b;

    /* JADX INFO: renamed from: c */
    public View f12004c;

    /* JADX INFO: renamed from: d */
    public Drawable f12005d;

    /* JADX INFO: renamed from: e */
    public Drawable f12006e;

    /* JADX INFO: renamed from: f */
    public Drawable f12007f;

    /* JADX INFO: renamed from: g */
    public boolean f12008g;

    /* JADX INFO: renamed from: h */
    public CharSequence f12009h;

    /* JADX INFO: renamed from: i */
    public CharSequence f12010i;

    /* JADX INFO: renamed from: j */
    public CharSequence f12011j;

    /* JADX INFO: renamed from: k */
    public int f12012k;

    /* JADX INFO: renamed from: l */
    public Drawable f12013l;

    /* JADX INFO: renamed from: a */
    public final void m4343a(int i) {
        View view;
        Toolbar toolbar = this.f12002a;
        int i2 = this.f12003b ^ i;
        this.f12003b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m4344b();
                }
                if ((this.f12003b & 4) != 0) {
                    Drawable drawable = this.f12007f;
                    if (drawable == null) {
                        drawable = this.f12013l;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i2 & 3) != 0) {
                m4345c();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    toolbar.setTitle(this.f12009h);
                    toolbar.setSubtitle(this.f12010i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.f12004c) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4344b() {
        if ((this.f12003b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f12011j);
            Toolbar toolbar = this.f12002a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f12012k);
            } else {
                toolbar.setNavigationContentDescription(this.f12011j);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4345c() {
        Drawable drawable;
        int i = this.f12003b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f12006e) == null) {
            drawable = this.f12005d;
        }
        this.f12002a.setLogo(drawable);
    }
}
