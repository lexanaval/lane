package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: qx */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0628qx {

    /* JADX INFO: renamed from: a */
    public int f29492a;

    /* JADX INFO: renamed from: b */
    public Object f29493b;

    /* JADX INFO: renamed from: c */
    public Object f29494c;

    /* JADX INFO: renamed from: d */
    public Object f29495d;

    /* JADX INFO: renamed from: e */
    public Object f29496e;

    /* JADX INFO: renamed from: f */
    public Object f29497f;

    public C0628qx() {
        this.f29493b = new lk3[32];
        this.f29494c = new float[32];
        this.f29495d = new byte[32];
        ye5 ye5Var = hx7.f13446a;
        this.f29496e = new ye5();
        this.f29497f = new ye5();
    }

    /* JADX INFO: renamed from: a */
    public final void m9008a() {
        View view = (View) this.f29493b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((qk1) this.f29495d) != null) {
                qk1 qk1Var = (qk1) this.f29497f;
                if (qk1Var == null) {
                    qk1Var = new qk1();
                    this.f29497f = qk1Var;
                }
                qk1Var.f28918k = null;
                qk1Var.f28917j = false;
                qk1Var.f28919l = null;
                qk1Var.f28916i = false;
                Field field = xj9.f40499a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    qk1Var.f28917j = true;
                    qk1Var.f28918k = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = view.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    qk1Var.f28916i = true;
                    qk1Var.f28919l = backgroundTintMode;
                }
                if (qk1Var.f28917j || qk1Var.f28916i) {
                    int[] drawableState = view.getDrawableState();
                    PorterDuff.Mode mode = C0666rx.f31264b;
                    qo7.m8816h(background, qk1Var, drawableState);
                    return;
                }
            }
            qk1 qk1Var2 = (qk1) this.f29496e;
            if (qk1Var2 != null) {
                int[] drawableState2 = view.getDrawableState();
                PorterDuff.Mode mode2 = C0666rx.f31264b;
                qo7.m8816h(background, qk1Var2, drawableState2);
            } else {
                qk1 qk1Var3 = (qk1) this.f29495d;
                if (qk1Var3 != null) {
                    int[] drawableState3 = view.getDrawableState();
                    PorterDuff.Mode mode3 = C0666rx.f31264b;
                    qo7.m8816h(background, qk1Var3, drawableState3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9009b(AttributeSet attributeSet, int i) {
        ColorStateList colorStateListM8820f;
        View view = (View) this.f29493b;
        Context context = view.getContext();
        int[] iArr = xd7.f40172s;
        j05 j05VarM5395w = j05.m5395w(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) j05VarM5395w.f15463k;
        View view2 = (View) this.f29493b;
        xj9.m12216e(view2, view2.getContext(), iArr, attributeSet, (TypedArray) j05VarM5395w.f15463k, i);
        try {
            if (typedArray.hasValue(0)) {
                this.f29492a = typedArray.getResourceId(0, -1);
                C0666rx c0666rx = (C0666rx) this.f29494c;
                Context context2 = view.getContext();
                int i2 = this.f29492a;
                synchronized (c0666rx) {
                    try {
                        colorStateListM8820f = c0666rx.f31266a.m8820f(context2, i2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (colorStateListM8820f != null) {
                    m9013f(colorStateListM8820f);
                }
            }
            if (typedArray.hasValue(1)) {
                view.setBackgroundTintList(j05VarM5395w.m5403h(1));
            }
            if (typedArray.hasValue(2)) {
                view.setBackgroundTintMode(be2.m1121b(typedArray.getInt(2, -1), null));
            }
            j05VarM5395w.m5396A();
        } catch (Throwable th2) {
            j05VarM5395w.m5396A();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final pi5 m9010c(String str) {
        oi5 oi5Var;
        str.getClass();
        rp8 rp8Var = (rp8) this.f29497f;
        if (rp8Var == null || (oi5Var = (oi5) rp8Var.getValue()) == null) {
            return null;
        }
        int i = qi5.f28866m;
        Uri uri = Uri.parse("android-app://androidx.navigation/".concat(str));
        uri.getClass();
        Bundle bundleM8038d = oi5Var.m8038d(uri, (LinkedHashMap) this.f29495d);
        if (bundleM8038d != null) {
            return new pi5((qi5) this.f29493b, bundleM8038d, oi5Var.f25500l, oi5Var.m8036b(uri), false);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m9011d(int i) {
        ColorStateList colorStateListM8820f;
        this.f29492a = i;
        C0666rx c0666rx = (C0666rx) this.f29494c;
        if (c0666rx != null) {
            Context context = ((View) this.f29493b).getContext();
            synchronized (c0666rx) {
                colorStateListM8820f = c0666rx.f31266a.m8820f(context, i);
            }
        } else {
            colorStateListM8820f = null;
        }
        m9013f(colorStateListM8820f);
        m9008a();
    }

    /* JADX INFO: renamed from: e */
    public final void m9012e(lk3 lk3Var) {
        int iM9067S = r00.m9067S((lk3[]) this.f29493b, lk3Var);
        if (iM9067S >= 0) {
            lk3[] lk3VarArr = (lk3[]) this.f29493b;
            int i = iM9067S + 1;
            r00.m9109r(iM9067S, i, this.f29492a, lk3VarArr, lk3VarArr);
            lk3[] lk3VarArr2 = (lk3[]) this.f29493b;
            int i2 = this.f29492a;
            lk3VarArr2[i2 - 1] = null;
            float[] fArr = (float[]) this.f29494c;
            r00.m9113t(fArr, fArr, iM9067S, i, i2);
            byte[] bArr = (byte[]) this.f29495d;
            r00.m9105p(iM9067S, i, this.f29492a, bArr, bArr);
            this.f29492a--;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m9013f(ColorStateList colorStateList) {
        if (colorStateList != null) {
            qk1 qk1Var = (qk1) this.f29495d;
            if (qk1Var == null) {
                qk1Var = new qk1();
                this.f29495d = qk1Var;
            }
            qk1Var.f28918k = colorStateList;
            qk1Var.f28917j = true;
        } else {
            this.f29495d = null;
        }
        m9008a();
    }

    /* JADX INFO: renamed from: g */
    public final void m9014g(ColorStateList colorStateList) {
        qk1 qk1Var = (qk1) this.f29496e;
        if (qk1Var == null) {
            qk1Var = new qk1();
            this.f29496e = qk1Var;
        }
        qk1Var.f28918k = colorStateList;
        qk1Var.f28917j = true;
        m9008a();
    }

    /* JADX INFO: renamed from: h */
    public final void m9015h(PorterDuff.Mode mode) {
        qk1 qk1Var = (qk1) this.f29496e;
        if (qk1Var == null) {
            qk1Var = new qk1();
            this.f29496e = qk1Var;
        }
        qk1Var.f28919l = mode;
        qk1Var.f28916i = true;
        m9008a();
    }

    public C0628qx(View view) {
        C0666rx c0666rx;
        this.f29492a = -1;
        this.f29493b = view;
        PorterDuff.Mode mode = C0666rx.f31264b;
        synchronized (C0666rx.class) {
            if (C0666rx.f31265c == null) {
                C0666rx.m9437b();
            }
            c0666rx = C0666rx.f31265c;
        }
        this.f29494c = c0666rx;
    }
}
