package p000;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: renamed from: xx */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0888xx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f41003a = 1;

    /* JADX INFO: renamed from: b */
    public int f41004b;

    /* JADX INFO: renamed from: c */
    public int f41005c;

    /* JADX INFO: renamed from: d */
    public Object f41006d;

    /* JADX INFO: renamed from: e */
    public Object f41007e;

    public C0888xx(CharSequence charSequence, int i, Locale locale) {
        this.f41006d = charSequence;
        if (charSequence.length() < 0) {
            ty3.m10581a("input start index is outside the CharSequence");
        }
        if (i < 0 || i > charSequence.length()) {
            ty3.m10581a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f41007e = wordInstance;
        this.f41004b = 0;
        this.f41005c = Math.min(charSequence.length(), i + 50);
        wordInstance.setText(new v81(charSequence, i));
    }

    /* JADX INFO: renamed from: a */
    public final void m12327a(int i) {
        new Handler(Looper.getMainLooper()).post(new RunnableC0457ma(this, i));
    }

    /* JADX INFO: renamed from: b */
    public final void m12328b(int i) {
        int i2 = this.f41004b;
        int i3 = this.f41005c;
        boolean z = false;
        if (i <= i3 && i2 <= i) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbM10178u = tc5.m10178u("Invalid offset: ", i, ". Valid range is [", i2, " , ");
        sbM10178u.append(i3);
        sbM10178u.append("]");
        ty3.m10581a(sbM10178u.toString());
    }

    /* JADX INFO: renamed from: c */
    public final int m12329c() {
        f93 f93Var = (f93) this.f41007e;
        String str = (String) this.f41006d;
        if (f93Var == null) {
            return str.length();
        }
        return (f93Var.f9003b - f93Var.m3328a()) + (str.length() - (this.f41005c - this.f41004b));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12330d(int i) {
        CharSequence charSequence = (CharSequence) this.f41006d;
        int i2 = this.f41004b + 1;
        if (i > this.f41005c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i))) {
            int i3 = i - 1;
            if (!Character.isSurrogate(charSequence.charAt(i3))) {
                if (!vm2.m11069d()) {
                    return false;
                }
                vm2 vm2VarM11068a = vm2.m11068a();
                if (vm2VarM11068a.m11071c() != 1 || vm2VarM11068a.m11070b(charSequence, i3) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12331e(int i) {
        int i2 = this.f41004b + 1;
        if (i > this.f41005c || i2 > i) {
            return false;
        }
        return f95.m3351s(Character.codePointBefore((CharSequence) this.f41006d, i));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m12332f(int i) {
        m12328b(i);
        if (!((BreakIterator) this.f41007e).isBoundary(i)) {
            return false;
        }
        if (m12334h(i) && m12334h(i - 1) && m12334h(i + 1)) {
            return false;
        }
        return i <= 0 || i >= ((CharSequence) this.f41006d).length() - 1 || !(m12333g(i) || m12333g(i + 1));
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12333g(int i) {
        CharSequence charSequence = (CharSequence) this.f41006d;
        int i2 = i - 1;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i2));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (z14.m12812k(unicodeBlockOf, unicodeBlock) && z14.m12812k(Character.UnicodeBlock.of(charSequence.charAt(i)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return z14.m12812k(Character.UnicodeBlock.of(charSequence.charAt(i)), unicodeBlock) && z14.m12812k(Character.UnicodeBlock.of(charSequence.charAt(i2)), Character.UnicodeBlock.KATAKANA);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m12334h(int i) {
        CharSequence charSequence = (CharSequence) this.f41006d;
        int i2 = this.f41004b;
        if (i >= this.f41005c || i2 > i) {
            return false;
        }
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i)) && !Character.isSurrogate(charSequence.charAt(i))) {
            if (!vm2.m11069d()) {
                return false;
            }
            vm2 vm2VarM11068a = vm2.m11068a();
            if (vm2VarM11068a.m11071c() != 1 || vm2VarM11068a.m11070b(charSequence, i) == -1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m12335i(int i) {
        int i2 = this.f41004b;
        if (i >= this.f41005c || i2 > i) {
            return false;
        }
        return f95.m3351s(Character.codePointAt((CharSequence) this.f41006d, i));
    }

    /* JADX INFO: renamed from: j */
    public final int m12336j(int i) {
        m12328b(i);
        int iFollowing = ((BreakIterator) this.f41007e).following(i);
        return (m12334h(iFollowing + (-1)) && m12334h(iFollowing) && !m12333g(iFollowing)) ? m12336j(iFollowing) : iFollowing;
    }

    /* JADX INFO: renamed from: k */
    public final void m12337k(Typeface typeface) {
        int i;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.f41004b) != -1) {
            typeface = AbstractC0113cy.m2156a(typeface, i, (this.f41005c & 2) != 0);
        }
        C0149dy c0149dy = (C0149dy) this.f41007e;
        WeakReference weakReference = (WeakReference) this.f41006d;
        if (c0149dy.f6886m) {
            c0149dy.f6885l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = c0149dy.f6883j;
                if (zIsAttachedToWindow) {
                    textView.post(new RunnableC0925yx(textView, typeface, i2));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final int m12338l(int i) {
        m12328b(i);
        int iPreceding = ((BreakIterator) this.f41007e).preceding(i);
        return (m12334h(iPreceding) && m12330d(iPreceding) && !m12333g(iPreceding)) ? m12338l(iPreceding) : iPreceding;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00fc  */
    /* JADX INFO: renamed from: m */
    public final void m12339m(int i, String str, int i2) {
        if (i > i2) {
            ty3.m10581a("start index must be less than or equal to end index: " + i + " > " + i2);
        }
        if (i < 0) {
            ty3.m10581a("start must be non-negative, but was " + i);
        }
        f93 f93Var = (f93) this.f41007e;
        if (f93Var == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(((String) this.f41006d).length() - i2, 64);
            String str2 = (String) this.f41006d;
            int i3 = i - iMin;
            str2.getClass();
            str2.getChars(i3, i, cArr, 0);
            String str3 = (String) this.f41006d;
            int i4 = iMax - iMin2;
            int i5 = iMin2 + i2;
            str3.getClass();
            str3.getChars(i2, i5, cArr, i4);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            f93 f93Var2 = new f93((byte) 0);
            f93Var2.f9003b = iMax;
            f93Var2.f9004c = cArr;
            f93Var2.f9005d = length;
            f93Var2.f9006e = i4;
            this.f41007e = f93Var2;
            this.f41004b = i3;
            this.f41005c = i5;
            return;
        }
        int i6 = this.f41004b;
        int i7 = i - i6;
        int i8 = i2 - i6;
        if (i7 < 0 || i8 > f93Var.f9003b - f93Var.m3328a()) {
            this.f41006d = toString();
            this.f41007e = null;
            this.f41004b = -1;
            this.f41005c = -1;
            m12339m(i, str, i2);
            return;
        }
        int length2 = str.length() - (i8 - i7);
        if (length2 > f93Var.m3328a()) {
            int iM3328a = length2 - f93Var.m3328a();
            int i9 = f93Var.f9003b;
            do {
                i9 <<= 1;
            } while (i9 - f93Var.f9003b < iM3328a);
            char[] cArr2 = new char[i9];
            r00.m9111s(f93Var.f9004c, cArr2, 0, 0, f93Var.f9005d);
            int i10 = f93Var.f9003b;
            int i11 = f93Var.f9006e;
            int i12 = i10 - i11;
            int i13 = i9 - i12;
            r00.m9111s(f93Var.f9004c, cArr2, i13, i11, i12 + i11);
            f93Var.f9004c = cArr2;
            f93Var.f9003b = i9;
            f93Var.f9006e = i13;
        }
        int i14 = f93Var.f9005d;
        if (i7 >= i14) {
            int iM3328a2 = f93Var.m3328a() + i7;
            int iM3328a3 = f93Var.m3328a() + i8;
            int i15 = f93Var.f9006e;
            char[] cArr3 = f93Var.f9004c;
            r00.m9111s(cArr3, cArr3, f93Var.f9005d, i15, iM3328a2);
            i7 = f93Var.f9005d + (iM3328a2 - i15);
            f93Var.f9005d = i7;
            f93Var.f9006e = iM3328a3;
        } else if (i8 <= i14) {
            int i16 = i14 - i8;
            char[] cArr4 = f93Var.f9004c;
            r00.m9111s(cArr4, cArr4, f93Var.f9006e - i16, i8, i14);
            f93Var.f9005d = i7;
            f93Var.f9006e -= i16;
        } else if (i8 >= i14) {
            f93Var.f9006e = f93Var.m3328a() + i8;
            f93Var.f9005d = i7;
        } else {
            int iM3328a4 = f93Var.m3328a() + i7;
            int iM3328a5 = f93Var.m3328a() + i8;
            int i17 = f93Var.f9006e;
            char[] cArr5 = f93Var.f9004c;
            r00.m9111s(cArr5, cArr5, f93Var.f9005d, i17, iM3328a4);
            i7 = f93Var.f9005d + (iM3328a4 - i17);
            f93Var.f9005d = i7;
            f93Var.f9006e = iM3328a5;
        }
        str.getChars(0, str.length(), f93Var.f9004c, i7);
        f93Var.f9005d = str.length() + f93Var.f9005d;
    }

    public final String toString() {
        switch (this.f41003a) {
            case 1:
                f93 f93Var = (f93) this.f41007e;
                String str = (String) this.f41006d;
                if (f93Var == null) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                sb.append((CharSequence) str, 0, this.f41004b);
                sb.append(f93Var.f9004c, 0, f93Var.f9005d);
                char[] cArr = f93Var.f9004c;
                int i = f93Var.f9006e;
                sb.append(cArr, i, f93Var.f9003b - i);
                String str2 = (String) this.f41006d;
                sb.append((CharSequence) str2, this.f41005c, str2.length());
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0888xx() {
    }

    public C0888xx(C0149dy c0149dy, int i, int i2, WeakReference weakReference) {
        this.f41007e = c0149dy;
        this.f41004b = i;
        this.f41005c = i2;
        this.f41006d = weakReference;
    }
}
