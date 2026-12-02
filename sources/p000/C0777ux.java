package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageView;

/* JADX INFO: renamed from: ux */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0777ux extends ImageView {

    /* JADX INFO: renamed from: i */
    public final C0628qx f36239i;

    /* JADX INFO: renamed from: j */
    public final C0950zl f36240j;

    /* JADX INFO: renamed from: k */
    public boolean f36241k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0777ux(Context context, int i) {
        super(context, null, i);
        qz8.m9042a(context);
        this.f36241k = false;
        xx8.m12342a(this, getContext());
        C0628qx c0628qx = new C0628qx(this);
        this.f36239i = c0628qx;
        c0628qx.m9009b(null, i);
        C0950zl c0950zl = new C0950zl(this);
        this.f36240j = c0950zl;
        c0950zl.m12998i(i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0628qx c0628qx = this.f36239i;
        if (c0628qx != null) {
            c0628qx.m9008a();
        }
        C0950zl c0950zl = this.f36240j;
        if (c0950zl != null) {
            c0950zl.m12992c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        qk1 qk1Var;
        C0628qx c0628qx = this.f36239i;
        if (c0628qx == null || (qk1Var = (qk1) c0628qx.f29496e) == null) {
            return null;
        }
        return (ColorStateList) qk1Var.f28918k;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        qk1 qk1Var;
        C0628qx c0628qx = this.f36239i;
        if (c0628qx == null || (qk1Var = (qk1) c0628qx.f29496e) == null) {
            return null;
        }
        return (PorterDuff.Mode) qk1Var.f28919l;
    }

    public ColorStateList getSupportImageTintList() {
        qk1 qk1Var;
        C0950zl c0950zl = this.f36240j;
        if (c0950zl == null || (qk1Var = (qk1) c0950zl.f43518l) == null) {
            return null;
        }
        return (ColorStateList) qk1Var.f28918k;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        qk1 qk1Var;
        C0950zl c0950zl = this.f36240j;
        if (c0950zl == null || (qk1Var = (qk1) c0950zl.f43518l) == null) {
            return null;
        }
        return (PorterDuff.Mode) qk1Var.f28919l;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f36240j.f43517k).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0628qx c0628qx = this.f36239i;
        if (c0628qx != null) {
            c0628qx.f29492a = -1;
            c0628qx.m9013f(null);
            c0628qx.m9008a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0628qx c0628qx = this.f36239i;
        if (c0628qx != null) {
            c0628qx.m9011d(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0950zl c0950zl = this.f36240j;
        if (c0950zl != null) {
            c0950zl.m12992c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0950zl c0950zl = this.f36240j;
        if (c0950zl != null && drawable != null && !this.f36241k) {
            c0950zl.f43516j = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c0950zl != null) {
            c0950zl.m12992c();
            if (this.f36241k) {
                return;
            }
            ImageView imageView = (ImageView) c0950zl.f43517k;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c0950zl.f43516j);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.f36241k = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C0950zl c0950zl = this.f36240j;
        if (c0950zl != null) {
            ImageView imageView = (ImageView) c0950zl.f43517k;
            if (i != 0) {
                Drawable drawableM2821o = e72.m2821o(imageView.getContext(), i);
                if (drawableM2821o != null) {
                    be2.m1120a(drawableM2821o);
                }
                imageView.setImageDrawable(drawableM2821o);
            } else {
                imageView.setImageDrawable(null);
            }
            c0950zl.m12992c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0950zl c0950zl = this.f36240j;
        if (c0950zl != null) {
            c0950zl.m12992c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0628qx c0628qx = this.f36239i;
        if (c0628qx != null) {
            c0628qx.m9014g(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0628qx c0628qx = this.f36239i;
        if (c0628qx != null) {
            c0628qx.m9015h(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0950zl c0950zl = this.f36240j;
        if (c0950zl != null) {
            qk1 qk1Var = (qk1) c0950zl.f43518l;
            if (qk1Var == null) {
                qk1Var = new qk1();
                c0950zl.f43518l = qk1Var;
            }
            qk1Var.f28918k = colorStateList;
            qk1Var.f28917j = true;
            c0950zl.m12992c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0950zl c0950zl = this.f36240j;
        if (c0950zl != null) {
            qk1 qk1Var = (qk1) c0950zl.f43518l;
            if (qk1Var == null) {
                qk1Var = new qk1();
                c0950zl.f43518l = qk1Var;
            }
            qk1Var.f28919l = mode;
            qk1Var.f28916i = true;
            c0950zl.m12992c();
        }
    }
}
