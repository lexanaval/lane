package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: renamed from: px */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0591px extends AutoCompleteTextView {

    /* JADX INFO: renamed from: l */
    public static final int[] f28035l = {R.attr.popupBackground};

    /* JADX INFO: renamed from: i */
    public final C0628qx f28036i;

    /* JADX INFO: renamed from: j */
    public final C0149dy f28037j;

    /* JADX INFO: renamed from: k */
    public final jl9 f28038k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0591px(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.skiy.lane.R.attr.autoCompleteTextViewStyle);
        qz8.m9042a(context);
        xx8.m12342a(this, getContext());
        j05 j05VarM5395w = j05.m5395w(getContext(), attributeSet, f28035l, com.skiy.lane.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) j05VarM5395w.f15463k).hasValue(0)) {
            setDropDownBackgroundDrawable(j05VarM5395w.m5404i(0));
        }
        j05VarM5395w.m5396A();
        C0628qx c0628qx = new C0628qx(this);
        this.f28036i = c0628qx;
        c0628qx.m9009b(attributeSet, com.skiy.lane.R.attr.autoCompleteTextViewStyle);
        C0149dy c0149dy = new C0149dy(this);
        this.f28037j = c0149dy;
        c0149dy.m2620d(attributeSet, com.skiy.lane.R.attr.autoCompleteTextViewStyle);
        c0149dy.m2619b();
        jl9 jl9Var = new jl9(this);
        this.f28038k = jl9Var;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, xd7.f40160g, com.skiy.lane.R.attr.autoCompleteTextViewStyle, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            jl9Var.m5741l(z);
            KeyListener keyListener = getKeyListener();
            if (keyListener instanceof NumberKeyListener) {
                return;
            }
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerM5737c = jl9Var.m5737c(keyListener);
            if (keyListenerM5737c != keyListener) {
                super.setKeyListener(keyListenerM5737c);
                super.setRawInputType(inputType);
                super.setFocusable(zIsFocusable);
                super.setClickable(zIsClickable);
                super.setLongClickable(zIsLongClickable);
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0628qx c0628qx = this.f28036i;
        if (c0628qx != null) {
            c0628qx.m9008a();
        }
        C0149dy c0149dy = this.f28037j;
        if (c0149dy != null) {
            c0149dy.m2619b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof tx8 ? ((tx8) customSelectionActionModeCallback).f34834a : customSelectionActionModeCallback;
    }

    public ColorStateList getSupportBackgroundTintList() {
        qk1 qk1Var;
        C0628qx c0628qx = this.f28036i;
        if (c0628qx == null || (qk1Var = (qk1) c0628qx.f29496e) == null) {
            return null;
        }
        return (ColorStateList) qk1Var.f28918k;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        qk1 qk1Var;
        C0628qx c0628qx = this.f28036i;
        if (c0628qx == null || (qk1Var = (qk1) c0628qx.f29496e) == null) {
            return null;
        }
        return (PorterDuff.Mode) qk1Var.f28919l;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        qk1 qk1Var = this.f28037j.f6881h;
        if (qk1Var != null) {
            return (ColorStateList) qk1Var.f28918k;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        qk1 qk1Var = this.f28037j.f6881h;
        if (qk1Var != null) {
            return (PorterDuff.Mode) qk1Var.f28919l;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        vk1 vk1Var = (vk1) this.f28038k.f16407j;
        if (inputConnectionOnCreateInputConnection == null) {
            return null;
        }
        return inputConnectionOnCreateInputConnection instanceof bn2 ? inputConnectionOnCreateInputConnection : new bn2((AbstractC0591px) ((dz3) vk1Var.f37208i).f6937j, inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0628qx c0628qx = this.f28036i;
        if (c0628qx != null) {
            c0628qx.f29492a = -1;
            c0628qx.m9013f(null);
            c0628qx.m9008a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C0628qx c0628qx = this.f28036i;
        if (c0628qx != null) {
            c0628qx.m9011d(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0149dy c0149dy = this.f28037j;
        if (c0149dy != null) {
            c0149dy.m2619b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0149dy c0149dy = this.f28037j;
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

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(e72.m2821o(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.f28038k.m5741l(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f28038k.m5737c(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C0628qx c0628qx = this.f28036i;
        if (c0628qx != null) {
            c0628qx.m9014g(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C0628qx c0628qx = this.f28036i;
        if (c0628qx != null) {
            c0628qx.m9015h(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0149dy c0149dy = this.f28037j;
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
        C0149dy c0149dy = this.f28037j;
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
        C0149dy c0149dy = this.f28037j;
        if (c0149dy != null) {
            c0149dy.m2621e(context, i);
        }
    }
}
