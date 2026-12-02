package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: hy */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0297hy extends TextView {

    /* JADX INFO: renamed from: i */
    public final C0628qx f13458i;

    /* JADX INFO: renamed from: j */
    public final C0149dy f13459j;

    /* JADX INFO: renamed from: k */
    public final dz3 f13460k;

    /* JADX INFO: renamed from: l */
    public C0703sx f13461l;

    /* JADX INFO: renamed from: m */
    public boolean f13462m;

    /* JADX INFO: renamed from: n */
    public b0a f13463n;

    /* JADX INFO: renamed from: o */
    public Future f13464o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0297hy(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        qz8.m9042a(context);
        this.f13462m = false;
        this.f13463n = null;
        xx8.m12342a(this, getContext());
        C0628qx c0628qx = new C0628qx(this);
        this.f13458i = c0628qx;
        c0628qx.m9009b(attributeSet, i);
        C0149dy c0149dy = new C0149dy(this);
        this.f13459j = c0149dy;
        c0149dy.m2620d(attributeSet, i);
        c0149dy.m2619b();
        dz3 dz3Var = new dz3((byte) 3);
        dz3Var.f6937j = this;
        this.f13460k = dz3Var;
        C0703sx emojiTextViewHelper = getEmojiTextViewHelper();
        TypedArray typedArrayObtainStyledAttributes = emojiTextViewHelper.f32991a.getContext().obtainStyledAttributes(attributeSet, xd7.f40160g, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            ((ld0) emojiTextViewHelper.f32992b.f16407j).mo6346M(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private C0703sx getEmojiTextViewHelper() {
        C0703sx c0703sx = this.f13461l;
        if (c0703sx != null) {
            return c0703sx;
        }
        C0703sx c0703sx2 = new C0703sx(this);
        this.f13461l = c0703sx2;
        return c0703sx2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0628qx c0628qx = this.f13458i;
        if (c0628qx != null) {
            c0628qx.m9008a();
        }
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            c0149dy.m2619b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (sk9.f32505a) {
            return super.getAutoSizeMaxTextSize();
        }
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            return Math.round(c0149dy.f6882i.f22977e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (sk9.f32505a) {
            return super.getAutoSizeMinTextSize();
        }
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            return Math.round(c0149dy.f6882i.f22976d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (sk9.f32505a) {
            return super.getAutoSizeStepGranularity();
        }
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            return Math.round(c0149dy.f6882i.f22975c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (sk9.f32505a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0149dy c0149dy = this.f13459j;
        return c0149dy != null ? c0149dy.f6882i.f22978f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (sk9.f32505a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            return c0149dy.f6882i.f22973a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof tx8 ? ((tx8) customSelectionActionModeCallback).f34834a : customSelectionActionModeCallback;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC0186ey getSuperCaller() {
        b0a b0aVar = this.f13463n;
        if (b0aVar != null) {
            return b0aVar;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            C0260gy c0260gy = new C0260gy(this);
            this.f13463n = c0260gy;
            return c0260gy;
        }
        if (i >= 28) {
            C0223fy c0223fy = new C0223fy(this);
            this.f13463n = c0223fy;
            return c0223fy;
        }
        b0a b0aVar2 = new b0a(this);
        this.f13463n = b0aVar2;
        return b0aVar2;
    }

    public ColorStateList getSupportBackgroundTintList() {
        qk1 qk1Var;
        C0628qx c0628qx = this.f13458i;
        if (c0628qx == null || (qk1Var = (qk1) c0628qx.f29496e) == null) {
            return null;
        }
        return (ColorStateList) qk1Var.f28918k;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        qk1 qk1Var;
        C0628qx c0628qx = this.f13458i;
        if (c0628qx == null || (qk1Var = (qk1) c0628qx.f29496e) == null) {
            return null;
        }
        return (PorterDuff.Mode) qk1Var.f28919l;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        qk1 qk1Var = this.f13459j.f6881h;
        if (qk1Var != null) {
            return (ColorStateList) qk1Var.f28918k;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        qk1 qk1Var = this.f13459j.f6881h;
        if (qk1Var != null) {
            return (PorterDuff.Mode) qk1Var.f28919l;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.f13464o;
        if (future != null) {
            try {
                this.f13464o = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                bv4.m1355w(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        dz3 dz3Var;
        if (Build.VERSION.SDK_INT >= 28 || (dz3Var = this.f13460k) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) dz3Var.f6938k;
        return textClassifier == null ? AbstractC0851wx.m11701a((C0297hy) dz3Var.f6937j) : textClassifier;
    }

    public wu6 getTextMetricsParamsCompat() {
        return bv4.m1355w(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f13459j.getClass();
        if (Build.VERSION.SDK_INT < 30 && inputConnectionOnCreateInputConnection != null) {
            jo7.m5791N(editorInfo, getText());
        }
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C0149dy c0149dy = this.f13459j;
        if (c0149dy == null || sk9.f32505a) {
            return;
        }
        c0149dy.f6882i.m7365a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        Future future = this.f13464o;
        if (future != null) {
            try {
                this.f13464o = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                bv4.m1355w(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C0149dy c0149dy = this.f13459j;
        if (c0149dy == null || sk9.f32505a) {
            return;
        }
        C0481my c0481my = c0149dy.f6882i;
        if (c0481my.f22973a != 0) {
            c0481my.m7365a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        ((ld0) getEmojiTextViewHelper().f32992b.f16407j).mo6345K(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (sk9.f32505a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            C0481my c0481my = c0149dy.f6882i;
            DisplayMetrics displayMetrics = c0481my.f22982j.getResources().getDisplayMetrics();
            c0481my.m7370i(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (c0481my.m7368g()) {
                c0481my.m7365a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (sk9.f32505a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            C0481my c0481my = c0149dy.f6882i;
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c0481my.f22982j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                c0481my.f22978f = C0481my.m7362b(iArrCopyOf);
                if (!c0481my.m7369h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c0481my.f22979g = false;
            }
            if (c0481my.m7368g()) {
                c0481my.m7365a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (sk9.f32505a) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            C0481my c0481my = c0149dy.f6882i;
            if (i == 0) {
                c0481my.f22973a = 0;
                c0481my.f22976d = -1.0f;
                c0481my.f22977e = -1.0f;
                c0481my.f22975c = -1.0f;
                c0481my.f22978f = new int[0];
                c0481my.f22974b = false;
                return;
            }
            if (i != 1) {
                fr2.m3618q(ov6.m8185m(i, "Unknown auto-size text type: "));
                return;
            }
            DisplayMetrics displayMetrics = c0481my.f22982j.getResources().getDisplayMetrics();
            c0481my.m7370i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c0481my.m7368g()) {
                c0481my.m7365a();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0628qx c0628qx = this.f13458i;
        if (c0628qx != null) {
            c0628qx.f29492a = -1;
            c0628qx.m9013f(null);
            c0628qx.m9008a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0628qx c0628qx = this.f13458i;
        if (c0628qx != null) {
            c0628qx.m9011d(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            c0149dy.m2619b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            c0149dy.m2619b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? e72.m2821o(context, i) : null, i2 != 0 ? e72.m2821o(context, i2) : null, i3 != 0 ? e72.m2821o(context, i3) : null, i4 != 0 ? e72.m2821o(context, i4) : null);
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            c0149dy.m2619b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? e72.m2821o(context, i) : null, i2 != 0 ? e72.m2821o(context, i2) : null, i3 != 0 ? e72.m2821o(context, i3) : null, i4 != 0 ? e72.m2821o(context, i4) : null);
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            c0149dy.m2619b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        if (Build.VERSION.SDK_INT <= 27 && !(callback instanceof tx8) && callback != null) {
            callback = new tx8(callback, this);
        }
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        ((ld0) getEmojiTextViewHelper().f32992b.f16407j).mo6346M(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((ld0) getEmojiTextViewHelper().f32992b.f16407j).mo6348z(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo797c(i);
        } else {
            bv4.m1328B(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo795a(i);
        } else {
            bv4.m1329C(this, i);
        }
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i, float f) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            getSuperCaller().mo800f(i, f);
        } else if (i2 >= 34) {
            AbstractC0337j2.m5487n(this, i, f);
        } else {
            bv4.m1330D(this, Math.round(TypedValue.applyDimension(i, f, getResources().getDisplayMetrics())));
        }
    }

    public void setPrecomputedText(xu6 xu6Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        bv4.m1355w(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0628qx c0628qx = this.f13458i;
        if (c0628qx != null) {
            c0628qx.m9014g(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0628qx c0628qx = this.f13458i;
        if (c0628qx != null) {
            c0628qx.m9015h(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0149dy c0149dy = this.f13459j;
        qk1 qk1Var = c0149dy.f6881h;
        if (qk1Var == null) {
            qk1Var = new qk1();
            c0149dy.f6881h = qk1Var;
        }
        qk1 qk1Var2 = qk1Var;
        qk1Var.f28918k = colorStateList;
        qk1Var.f28917j = colorStateList != null;
        c0149dy.f6875b = qk1Var2;
        c0149dy.f6876c = qk1Var2;
        c0149dy.f6877d = qk1Var2;
        c0149dy.f6878e = qk1Var2;
        c0149dy.f6879f = qk1Var2;
        c0149dy.f6880g = qk1Var2;
        c0149dy.m2619b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0149dy c0149dy = this.f13459j;
        qk1 qk1Var = c0149dy.f6881h;
        if (qk1Var == null) {
            qk1Var = new qk1();
            c0149dy.f6881h = qk1Var;
        }
        qk1 qk1Var2 = qk1Var;
        qk1Var.f28919l = mode;
        qk1Var.f28916i = mode != null;
        c0149dy.f6875b = qk1Var2;
        c0149dy.f6876c = qk1Var2;
        c0149dy.f6877d = qk1Var2;
        c0149dy.f6878e = qk1Var2;
        c0149dy.f6879f = qk1Var2;
        c0149dy.f6880g = qk1Var2;
        c0149dy.m2619b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            c0149dy.m2621e(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        dz3 dz3Var;
        if (Build.VERSION.SDK_INT >= 28 || (dz3Var = this.f13460k) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            dz3Var.f6938k = textClassifier;
        }
    }

    public void setTextFuture(Future<xu6> future) {
        this.f13464o = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(wu6 wu6Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = wu6Var.f39316b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(wu6Var.f39315a);
        setBreakStrategy(wu6Var.f39317c);
        setHyphenationFrequency(wu6Var.f39318d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = sk9.f32505a;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            C0481my c0481my = c0149dy.f6882i;
            if (z || c0481my.f22973a != 0) {
                return;
            }
            c0481my.m7367f(i, f);
        }
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typefaceCreate;
        if (this.f13462m) {
            return;
        }
        if (typeface == null || i <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            ka5 ka5Var = t99.f33588a;
            if (context == null) {
                fr2.m3618q("Context cannot be null");
                return;
            }
            typefaceCreate = Typeface.create(typeface, i);
        }
        this.f13462m = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.f13462m = false;
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        bv4.m1330D(this, i);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            c0149dy.m2619b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0149dy c0149dy = this.f13459j;
        if (c0149dy != null) {
            c0149dy.m2619b();
        }
    }

    public C0297hy(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
