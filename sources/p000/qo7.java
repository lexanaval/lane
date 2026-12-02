package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.TypedValue;
import com.skiy.lane.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qo7 {

    /* JADX INFO: renamed from: g */
    public static qo7 f29151g;

    /* JADX INFO: renamed from: a */
    public WeakHashMap f29153a;

    /* JADX INFO: renamed from: b */
    public final WeakHashMap f29154b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c */
    public TypedValue f29155c;

    /* JADX INFO: renamed from: d */
    public boolean f29156d;

    /* JADX INFO: renamed from: e */
    public C0953zo f29157e;

    /* JADX INFO: renamed from: f */
    public static final PorterDuff.Mode f29150f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h */
    public static final wj3 f29152h = new wj3(6, (byte) 1);

    /* JADX INFO: renamed from: b */
    public static synchronized qo7 m8814b() {
        qo7 qo7Var;
        qo7Var = f29151g;
        if (qo7Var == null) {
            qo7Var = new qo7();
            f29151g = qo7Var;
        }
        return qo7Var;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized PorterDuffColorFilter m8815e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        wj3 wj3Var = f29152h;
        wj3Var.getClass();
        int i2 = (31 + i) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) wj3Var.m3681c(Integer.valueOf(mode.hashCode() + i2));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
        }
        return porterDuffColorFilter;
    }

    /* JADX INFO: renamed from: h */
    public static void m8816h(Drawable drawable, qk1 qk1Var, int[] iArr) {
        ColorStateList colorStateList;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        PorterDuffColorFilter porterDuffColorFilterM8815e = null;
        if (qk1Var.f28917j) {
            colorStateList = (ColorStateList) qk1Var.f28918k;
        } else {
            if (!qk1Var.f28916i) {
                drawable.clearColorFilter();
                return;
            }
            colorStateList = null;
        }
        PorterDuff.Mode mode = qk1Var.f28916i ? (PorterDuff.Mode) qk1Var.f28919l : f29150f;
        if (colorStateList != null && mode != null) {
            porterDuffColorFilterM8815e = m8815e(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilterM8815e);
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m8817a(Context context, int i) {
        LayerDrawable layerDrawableM13077d;
        WeakReference weakReference;
        Drawable drawableNewDrawable;
        TypedValue typedValue = this.f29155c;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.f29155c = typedValue;
        }
        context.getResources().getValue(i, typedValue, true);
        long j = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            tu4 tu4Var = (tu4) this.f29154b.get(context);
            layerDrawableM13077d = null;
            if (tu4Var != null && (weakReference = (WeakReference) tu4Var.m10406a(j)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    tu4Var.m10409d(j);
                }
            }
            drawableNewDrawable = null;
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        if (this.f29157e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawableM13077d = new LayerDrawable(new Drawable[]{m8818c(context, R.drawable.abc_cab_background_internal_bg), m8818c(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawableM13077d = C0953zo.m13077d(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableM13077d = C0953zo.m13077d(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawableM13077d = C0953zo.m13077d(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableM13077d == null) {
            return layerDrawableM13077d;
        }
        layerDrawableM13077d.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            Drawable.ConstantState constantState2 = layerDrawableM13077d.getConstantState();
            if (constantState2 == null) {
                return layerDrawableM13077d;
            }
            tu4 tu4Var2 = (tu4) this.f29154b.get(context);
            if (tu4Var2 == null) {
                tu4Var2 = new tu4();
                this.f29154b.put(context, tu4Var2);
            }
            tu4Var2.m10408c(j, new WeakReference(constantState2));
            return layerDrawableM13077d;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized Drawable m8818c(Context context, int i) {
        return m8819d(context, i);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Drawable m8819d(Context context, int i) {
        Drawable drawableM8817a;
        if (!this.f29156d) {
            this.f29156d = true;
            Drawable drawableM8818c = m8818c(context, R.drawable.abc_vector_test);
            if (drawableM8818c == null || !"android.graphics.drawable.VectorDrawable".equals(drawableM8818c.getClass().getName())) {
                this.f29156d = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        drawableM8817a = m8817a(context, i);
        if (drawableM8817a == null) {
            drawableM8817a = context.getDrawable(i);
        }
        if (drawableM8817a != null) {
            drawableM8817a = m8821g(context, i, drawableM8817a);
        }
        if (drawableM8817a != null) {
            be2.m1120a(drawableM8817a);
        }
        return drawableM8817a;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized ColorStateList m8820f(Context context, int i) {
        ColorStateList colorStateList;
        jf8 jf8Var;
        WeakHashMap weakHashMap = this.f29153a;
        colorStateList = (weakHashMap == null || (jf8Var = (jf8) weakHashMap.get(context)) == null) ? null : (ColorStateList) j15.m5455k(jf8Var, i);
        if (colorStateList == null) {
            C0953zo c0953zo = this.f29157e;
            ColorStateList colorStateListM13081e = c0953zo != null ? c0953zo.m13081e(context, i) : null;
            if (colorStateListM13081e != null) {
                WeakHashMap weakHashMap2 = this.f29153a;
                if (weakHashMap2 == null) {
                    weakHashMap2 = new WeakHashMap();
                    this.f29153a = weakHashMap2;
                }
                jf8 jf8Var2 = (jf8) weakHashMap2.get(context);
                if (jf8Var2 == null) {
                    jf8Var2 = new jf8(0);
                    this.f29153a.put(context, jf8Var2);
                }
                jf8Var2.m5690a(i, colorStateListM13081e);
            }
            colorStateList = colorStateListM13081e;
        }
        return colorStateList;
    }

    /* JADX INFO: renamed from: g */
    public final Drawable m8821g(Context context, int i, Drawable drawable) {
        int i2;
        PorterDuffColorFilter porterDuffColorFilterM8815e;
        ColorStateList colorStateListM8820f = m8820f(context, i);
        if (colorStateListM8820f != null) {
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setTintList(colorStateListM8820f);
            PorterDuff.Mode mode = null;
            if (this.f29157e != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate.setTintMode(mode);
            }
            return drawableMutate;
        }
        C0953zo c0953zo = this.f29157e;
        int i3 = R.attr.colorControlNormal;
        if (c0953zo != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iM12344c = xx8.m12344c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C0666rx.f31264b;
                C0953zo.m13079n(drawableFindDrawableByLayerId, iM12344c, mode2);
                C0953zo.m13079n(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), xx8.m12344c(context, R.attr.colorControlNormal), mode2);
                C0953zo.m13079n(layerDrawable.findDrawableByLayerId(android.R.id.progress), xx8.m12344c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iM12343b = xx8.m12343b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C0666rx.f31264b;
                C0953zo.m13079n(drawableFindDrawableByLayerId2, iM12343b, mode3);
                C0953zo.m13079n(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), xx8.m12344c(context, R.attr.colorControlActivated), mode3);
                C0953zo.m13079n(layerDrawable2.findDrawableByLayerId(android.R.id.progress), xx8.m12344c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        C0953zo c0953zo2 = this.f29157e;
        if (c0953zo2 != null) {
            PorterDuff.Mode mode4 = C0666rx.f31264b;
            boolean z = true;
            if (C0953zo.m13075a((int[]) c0953zo2.f43661b, i)) {
                i2 = -1;
            } else {
                if (C0953zo.m13075a((int[]) c0953zo2.f43663d, i)) {
                    i3 = R.attr.colorControlActivated;
                } else {
                    boolean zM13075a = C0953zo.m13075a((int[]) c0953zo2.f43664e, i);
                    i3 = android.R.attr.colorBackground;
                    if (zM13075a) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                        i3 = android.R.attr.colorForeground;
                        i2 = 41;
                    } else if (i != R.drawable.abc_dialog_material_background) {
                        i3 = 0;
                        z = false;
                    }
                }
                i2 = -1;
            }
            if (z) {
                Drawable drawableMutate2 = drawable.mutate();
                int iM12344c2 = xx8.m12344c(context, i3);
                synchronized (C0666rx.class) {
                    porterDuffColorFilterM8815e = m8815e(iM12344c2, mode4);
                }
                drawableMutate2.setColorFilter(porterDuffColorFilterM8815e);
                if (i2 != -1) {
                    drawableMutate2.setAlpha(i2);
                }
            }
        }
        return drawable;
    }
}
