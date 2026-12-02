package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: dy */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0149dy {

    /* JADX INFO: renamed from: a */
    public final TextView f6874a;

    /* JADX INFO: renamed from: b */
    public qk1 f6875b;

    /* JADX INFO: renamed from: c */
    public qk1 f6876c;

    /* JADX INFO: renamed from: d */
    public qk1 f6877d;

    /* JADX INFO: renamed from: e */
    public qk1 f6878e;

    /* JADX INFO: renamed from: f */
    public qk1 f6879f;

    /* JADX INFO: renamed from: g */
    public qk1 f6880g;

    /* JADX INFO: renamed from: h */
    public qk1 f6881h;

    /* JADX INFO: renamed from: i */
    public final C0481my f6882i;

    /* JADX INFO: renamed from: j */
    public int f6883j = 0;

    /* JADX INFO: renamed from: k */
    public int f6884k = -1;

    /* JADX INFO: renamed from: l */
    public Typeface f6885l;

    /* JADX INFO: renamed from: m */
    public boolean f6886m;

    public C0149dy(TextView textView) {
        this.f6874a = textView;
        this.f6882i = new C0481my(textView);
    }

    /* JADX INFO: renamed from: c */
    public static qk1 m2617c(Context context, C0666rx c0666rx, int i) {
        ColorStateList colorStateListM8820f;
        synchronized (c0666rx) {
            colorStateListM8820f = c0666rx.f31266a.m8820f(context, i);
        }
        if (colorStateListM8820f == null) {
            return null;
        }
        qk1 qk1Var = new qk1();
        qk1Var.f28917j = true;
        qk1Var.f28918k = colorStateListM8820f;
        return qk1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m2618a(Drawable drawable, qk1 qk1Var) {
        if (drawable == null || qk1Var == null) {
            return;
        }
        int[] drawableState = this.f6874a.getDrawableState();
        PorterDuff.Mode mode = C0666rx.f31264b;
        qo7.m8816h(drawable, qk1Var, drawableState);
    }

    /* JADX INFO: renamed from: b */
    public final void m2619b() {
        qk1 qk1Var = this.f6875b;
        TextView textView = this.f6874a;
        if (qk1Var != null || this.f6876c != null || this.f6877d != null || this.f6878e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            m2618a(compoundDrawables[0], this.f6875b);
            m2618a(compoundDrawables[1], this.f6876c);
            m2618a(compoundDrawables[2], this.f6877d);
            m2618a(compoundDrawables[3], this.f6878e);
        }
        if (this.f6879f == null && this.f6880g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        m2618a(compoundDrawablesRelative[0], this.f6879f);
        m2618a(compoundDrawablesRelative[2], this.f6880g);
    }

    /* JADX WARN: Code duplicated, block: B:219:0x039b  */
    /* JADX WARN: Code duplicated, block: B:221:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:224:0x03a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:225:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:227:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:229:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:231:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final void m2620d(AttributeSet attributeSet, int i) {
        C0666rx c0666rx;
        boolean z;
        boolean z2;
        String string;
        String string2;
        float f;
        float fApplyDimension;
        int i2;
        float dimensionPixelSize;
        int i3;
        ColorStateList colorStateList;
        int resourceId;
        int i4;
        int resourceId2;
        int[] iArr = xd7.f40160g;
        int[] iArr2 = xd7.f40170q;
        C0481my c0481my = this.f6882i;
        TextView textView = this.f6874a;
        Context context = textView.getContext();
        PorterDuff.Mode mode = C0666rx.f31264b;
        synchronized (C0666rx.class) {
            if (C0666rx.f31265c == null) {
                C0666rx.m9437b();
            }
            c0666rx = C0666rx.f31265c;
        }
        int[] iArr3 = xd7.f40159f;
        j05 j05VarM5395w = j05.m5395w(context, attributeSet, iArr3, i);
        TextView textView2 = this.f6874a;
        xj9.m12216e(textView2, textView2.getContext(), iArr3, attributeSet, (TypedArray) j05VarM5395w.f15463k, i);
        TypedArray typedArray = (TypedArray) j05VarM5395w.f15463k;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f6875b = m2617c(context, c0666rx, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f6876c = m2617c(context, c0666rx, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f6877d = m2617c(context, c0666rx, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f6878e = m2617c(context, c0666rx, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f6879f = m2617c(context, c0666rx, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f6880g = m2617c(context, c0666rx, typedArray.getResourceId(6, 0));
        }
        j05VarM5395w.m5396A();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            j05 j05Var = new j05(context, typedArrayObtainStyledAttributes);
            if (z3 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z2 = true;
            }
            m2622f(context, j05Var);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = typedArrayObtainStyledAttributes.hasValue(13) ? typedArrayObtainStyledAttributes.getString(13) : null;
            j05Var.m5396A();
        } else {
            z = false;
            z2 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        j05 j05Var2 = new j05(context, typedArrayObtainStyledAttributes2);
        if (!z3 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z2 = true;
        }
        boolean z4 = z;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (Build.VERSION.SDK_INT >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m2622f(context, j05Var2);
        j05Var2.m5396A();
        if (!z3 && z2) {
            this.f6874a.setAllCaps(z4);
        }
        Typeface typeface = this.f6885l;
        if (typeface != null) {
            if (this.f6884k == -1) {
                textView.setTypeface(typeface, this.f6883j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            AbstractC0038ay.m702d(textView, string);
        }
        if (string2 != null) {
            AbstractC0962zx.m13152b(textView, AbstractC0962zx.m13151a(string2));
        }
        Context context2 = c0481my.f22982j;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr, i, 0);
        TextView textView3 = c0481my.f22981i;
        xj9.m12216e(textView3, textView3.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes3, i);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            c0481my.f22973a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(1)) {
            fApplyDimension = typedArrayObtainStyledAttributes3.getDimension(1, -1.0f);
            f = -1.0f;
        } else {
            f = -1.0f;
            fApplyDimension = -1.0f;
        }
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i5 = 0; i5 < length; i5++) {
                    iArr4[i5] = typedArrayObtainTypedArray.getDimensionPixelSize(i5, -1);
                }
                c0481my.f22978f = C0481my.m7362b(iArr4);
                c0481my.m7369h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (c0481my.f22973a == 1) {
            if (!c0481my.f22979g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == f) {
                    i4 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i4 = 2;
                }
                if (fApplyDimension == f) {
                    fApplyDimension = TypedValue.applyDimension(i4, 112.0f, displayMetrics);
                }
                if (dimension == f) {
                    dimension = 1.0f;
                }
                c0481my.m7370i(dimension2, fApplyDimension, dimension);
            }
            c0481my.m7368g();
        }
        if (sk9.f32505a && c0481my.f22973a != 0) {
            int[] iArr5 = c0481my.f22978f;
            if (iArr5.length > 0) {
                if (AbstractC0038ay.m699a(textView) != f) {
                    AbstractC0038ay.m700b(textView, Math.round(c0481my.f22976d), Math.round(c0481my.f22977e), Math.round(c0481my.f22975c), 0);
                } else {
                    AbstractC0038ay.m701c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableM9438a = resourceId4 != -1 ? c0666rx.m9438a(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableM9438a2 = resourceId5 != -1 ? c0666rx.m9438a(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableM9438a3 = resourceId6 != -1 ? c0666rx.m9438a(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableM9438a4 = resourceId7 != -1 ? c0666rx.m9438a(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableM9438a5 = resourceId8 != -1 ? c0666rx.m9438a(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableM9438a6 = resourceId9 != -1 ? c0666rx.m9438a(context, resourceId9) : null;
        if (drawableM9438a5 != null || drawableM9438a6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableM9438a5 == null) {
                drawableM9438a5 = compoundDrawablesRelative[0];
            }
            if (drawableM9438a2 == null) {
                drawableM9438a2 = compoundDrawablesRelative[1];
            }
            if (drawableM9438a6 == null) {
                drawableM9438a6 = compoundDrawablesRelative[2];
            }
            if (drawableM9438a4 == null) {
                drawableM9438a4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableM9438a5, drawableM9438a2, drawableM9438a6, drawableM9438a4);
        } else if (drawableM9438a != null || drawableM9438a2 != null || drawableM9438a3 != null || drawableM9438a4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableM9438a == null) {
                    drawableM9438a = compoundDrawables[0];
                }
                if (drawableM9438a2 == null) {
                    drawableM9438a2 = compoundDrawables[1];
                }
                if (drawableM9438a3 == null) {
                    drawableM9438a3 = compoundDrawables[2];
                }
                if (drawableM9438a4 == null) {
                    drawableM9438a4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableM9438a, drawableM9438a2, drawableM9438a3, drawableM9438a4);
            } else {
                if (drawableM9438a2 == null) {
                    drawableM9438a2 = compoundDrawablesRelative2[1];
                }
                if (drawableM9438a4 == null) {
                    drawableM9438a4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableM9438a2, compoundDrawablesRelative2[2], drawableM9438a4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = r00.m9059K(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(be2.m1121b(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                i2 = -1;
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
            } else {
                int i6 = typedValuePeekValue.data;
                int i7 = i6 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i6);
                i3 = i7;
                i2 = -1;
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != i2) {
                bv4.m1328B(textView, dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != i2) {
                bv4.m1329C(textView, dimensionPixelSize3);
            }
            if (dimensionPixelSize != f) {
                if (i3 == i2) {
                    bv4.m1330D(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    AbstractC0337j2.m5487n(textView, i3, dimensionPixelSize);
                } else {
                    bv4.m1330D(textView, Math.round(TypedValue.applyDimension(i3, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        i2 = -1;
        dimensionPixelSize = f;
        i3 = i2;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != i2) {
            bv4.m1328B(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i2) {
            bv4.m1329C(textView, dimensionPixelSize3);
        }
        if (dimensionPixelSize != f) {
            if (i3 == i2) {
                bv4.m1330D(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                AbstractC0337j2.m5487n(textView, i3, dimensionPixelSize);
            } else {
                bv4.m1330D(textView, Math.round(TypedValue.applyDimension(i3, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2621e(Context context, int i) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, xd7.f40170q);
        j05 j05Var = new j05(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f6874a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        m2622f(context, j05Var);
        if (typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            AbstractC0038ay.m702d(textView, string);
        }
        j05Var.m5396A();
        Typeface typeface = this.f6885l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f6883j);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2622f(Context context, j05 j05Var) {
        String string;
        int i = this.f6883j;
        TypedArray typedArray = (TypedArray) j05Var.f15463k;
        this.f6883j = typedArray.getInt(2, i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = typedArray.getInt(11, -1);
            this.f6884k = i3;
            if (i3 != -1) {
                this.f6883j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f6886m = false;
                int i4 = typedArray.getInt(1, 1);
                if (i4 == 1) {
                    this.f6885l = Typeface.SANS_SERIF;
                    return;
                } else if (i4 == 2) {
                    this.f6885l = Typeface.SERIF;
                    return;
                } else {
                    if (i4 == 3) {
                        this.f6885l = Typeface.MONOSPACE;
                        return;
                    }
                    return;
                }
            }
            return;
        }
        this.f6885l = null;
        int i5 = typedArray.hasValue(12) ? 12 : 10;
        int i6 = this.f6884k;
        int i7 = this.f6883j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM5406l = j05Var.m5406l(i5, this.f6883j, new C0888xx(this, i6, i7, new WeakReference(this.f6874a)));
                if (typefaceM5406l != null) {
                    if (i2 < 28 || this.f6884k == -1) {
                        this.f6885l = typefaceM5406l;
                    } else {
                        this.f6885l = AbstractC0113cy.m2156a(Typeface.create(typefaceM5406l, 0), this.f6884k, (this.f6883j & 2) != 0);
                    }
                }
                this.f6886m = this.f6885l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f6885l != null || (string = typedArray.getString(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f6884k == -1) {
            this.f6885l = Typeface.create(string, this.f6883j);
        } else {
            this.f6885l = AbstractC0113cy.m2156a(Typeface.create(string, 0), this.f6884k, (this.f6883j & 2) != 0);
        }
    }
}
