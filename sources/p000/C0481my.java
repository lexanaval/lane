package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: my */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0481my {

    /* JADX INFO: renamed from: l */
    public static final RectF f22971l = new RectF();

    /* JADX INFO: renamed from: m */
    public static final ConcurrentHashMap f22972m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public int f22973a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f22974b = false;

    /* JADX INFO: renamed from: c */
    public float f22975c = -1.0f;

    /* JADX INFO: renamed from: d */
    public float f22976d = -1.0f;

    /* JADX INFO: renamed from: e */
    public float f22977e = -1.0f;

    /* JADX INFO: renamed from: f */
    public int[] f22978f = new int[0];

    /* JADX INFO: renamed from: g */
    public boolean f22979g = false;

    /* JADX INFO: renamed from: h */
    public TextPaint f22980h;

    /* JADX INFO: renamed from: i */
    public final TextView f22981i;

    /* JADX INFO: renamed from: j */
    public final Context f22982j;

    /* JADX INFO: renamed from: k */
    public final C0370jy f22983k;

    public C0481my(TextView textView) {
        this.f22981i = textView;
        this.f22982j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f22983k = new C0407ky();
        } else {
            this.f22983k = new C0370jy();
        }
    }

    /* JADX INFO: renamed from: b */
    public static int[] m7362b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i : iArr) {
                if (i > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i)) < 0) {
                    arrayList.add(Integer.valueOf(i));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i2 = 0; i2 < size; i2++) {
                    iArr2[i2] = ((Integer) arrayList.get(i2)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: d */
    public static Method m7363d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f22972m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m7364e(Object obj, Object obj2, String str) {
        try {
            return m7363d(str).invoke(obj, null);
        } catch (Exception e) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e);
            return obj2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7365a() {
        if (this.f22973a != 0) {
            if (this.f22974b) {
                if (this.f22981i.getMeasuredHeight() <= 0 || this.f22981i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f22983k.mo6418b(this.f22981i) ? 1048576 : (this.f22981i.getMeasuredWidth() - this.f22981i.getTotalPaddingLeft()) - this.f22981i.getTotalPaddingRight();
                int height = (this.f22981i.getHeight() - this.f22981i.getCompoundPaddingBottom()) - this.f22981i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f22971l;
                synchronized (rectF) {
                    rectF.setEmpty();
                    rectF.right = measuredWidth;
                    rectF.bottom = height;
                    float fM7366c = m7366c(rectF);
                    if (fM7366c != this.f22981i.getTextSize()) {
                        m7367f(0, fM7366c);
                    }
                }
            }
            this.f22974b = true;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m7366c(RectF rectF) {
        CharSequence transformation;
        int length = this.f22978f.length;
        if (length == 0) {
            fr2.m3619r("No available text sizes to choose from.");
            return 0;
        }
        int i = length - 1;
        int i2 = 0;
        int i3 = 1;
        while (true) {
            int[] iArr = this.f22978f;
            if (i3 > i) {
                return iArr[i2];
            }
            int i4 = (i3 + i) / 2;
            int i5 = iArr[i4];
            TextView textView = this.f22981i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f22980h;
            if (textPaint == null) {
                this.f22980h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f22980h.set(textView.getPaint());
            this.f22980h.setTextSize(i5);
            StaticLayout staticLayoutM5327a = AbstractC0332iy.m5327a(text, (Layout.Alignment) m7364e(textView, Layout.Alignment.ALIGN_NORMAL, "getLayoutAlignment"), Math.round(rectF.right), maxLines, textView, this.f22980h, this.f22983k);
            if ((maxLines == -1 || (staticLayoutM5327a.getLineCount() <= maxLines && staticLayoutM5327a.getLineEnd(staticLayoutM5327a.getLineCount() - 1) == text.length())) && staticLayoutM5327a.getHeight() <= rectF.bottom) {
                int i6 = i4 + 1;
                i2 = i3;
                i3 = i6;
            } else {
                i2 = i4 - 1;
                i = i2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m7367f(int i, float f) {
        Context context = this.f22982j;
        float fApplyDimension = TypedValue.applyDimension(i, f, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f22981i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f22974b = false;
                try {
                    Method methodM7363d = m7363d("nullLayouts");
                    if (methodM7363d != null) {
                        methodM7363d.invoke(textView, null);
                    }
                } catch (Exception e) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7368g() {
        if (this.f22973a != 1) {
            this.f22974b = false;
            return false;
        }
        if (!this.f22979g || this.f22978f.length == 0) {
            int iFloor = ((int) Math.floor((this.f22977e - this.f22976d) / this.f22975c)) + 1;
            int[] iArr = new int[iFloor];
            for (int i = 0; i < iFloor; i++) {
                iArr[i] = Math.round((i * this.f22975c) + this.f22976d);
            }
            this.f22978f = m7362b(iArr);
        }
        this.f22974b = true;
        return true;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7369h() {
        int[] iArr = this.f22978f;
        int length = iArr.length;
        boolean z = length > 0;
        this.f22979g = z;
        if (z) {
            this.f22973a = 1;
            this.f22976d = iArr[0];
            this.f22977e = iArr[length - 1];
            this.f22975c = -1.0f;
        }
        return z;
    }

    /* JADX INFO: renamed from: i */
    public final void m7370i(float f, float f2, float f3) {
        if (f <= 0.0f) {
            fr2.m3618q(ov6.m8184l(f, "Minimum auto-size text size (", "px) is less or equal to (0px)"));
            return;
        }
        if (f2 <= f) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f + "px)");
        }
        if (f3 <= 0.0f) {
            fr2.m3618q(ov6.m8184l(f3, "The auto-size step granularity (", "px) is less or equal to (0px)"));
            return;
        }
        this.f22973a = 1;
        this.f22976d = f;
        this.f22977e = f2;
        this.f22975c = f3;
        this.f22979g = false;
    }
}
