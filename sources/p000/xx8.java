package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xx8 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal f41038a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    public static final int[] f41039b = {-16842910};

    /* JADX INFO: renamed from: c */
    public static final int[] f41040c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d */
    public static final int[] f41041d = {R.attr.state_pressed};

    /* JADX INFO: renamed from: e */
    public static final int[] f41042e = {R.attr.state_checked};

    /* JADX INFO: renamed from: f */
    public static final int[] f41043f = new int[0];

    /* JADX INFO: renamed from: g */
    public static final int[] f41044g = new int[1];

    /* JADX INFO: renamed from: a */
    public static void m12342a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(xd7.f40161h);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m12343b(Context context, int i) {
        ColorStateList colorStateListM12345d = m12345d(context, i);
        if (colorStateListM12345d != null && colorStateListM12345d.isStateful()) {
            return colorStateListM12345d.getColorForState(f41039b, colorStateListM12345d.getDefaultColor());
        }
        ThreadLocal threadLocal = f41038a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f = typedValue.getFloat();
        int iM12344c = m12344c(context, i);
        int iRound = Math.round(Color.alpha(iM12344c) * f);
        int i2 = vc1.f36847a;
        if (iRound >= 0 && iRound <= 255) {
            return (iM12344c & 16777215) | (iRound << 24);
        }
        fr2.m3618q("alpha must be between 0 and 255.");
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m12344c(Context context, int i) {
        int[] iArr = f41044g;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: d */
    public static ColorStateList m12345d(Context context, int i) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f41044g;
        iArr[0] = i;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0 || (colorStateList = r00.m9059K(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
            }
            return colorStateList;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
