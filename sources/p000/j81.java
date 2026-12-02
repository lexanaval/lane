package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class j81 implements CharSequence {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15881i = 1;

    /* JADX INFO: renamed from: j */
    public int f15882j;

    /* JADX INFO: renamed from: k */
    public int f15883k;

    /* JADX INFO: renamed from: l */
    public CharSequence f15884l;

    /* JADX INFO: renamed from: m */
    public Object f15885m;

    public j81(l81 l81Var, int i, int i2) {
        this.f15885m = l81Var;
        this.f15882j = i;
        this.f15883k = i2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0114  */
    /* JADX INFO: renamed from: a */
    public final void m5527a(int i, int i2, CharSequence charSequence, int i3, int i4) {
        if (i > i2) {
            vy3.m11157a("start=" + i + " > end=" + i2);
        }
        if (i3 > i4) {
            vy3.m11157a("textStart=" + i3 + " > textEnd=" + i4);
        }
        if (i < 0) {
            vy3.m11157a("start must be non-negative, but was " + i);
        }
        if (i3 < 0) {
            vy3.m11157a("textStart must be non-negative, but was " + i3);
        }
        f93 f93Var = (f93) this.f15885m;
        int i5 = i4 - i3;
        if (f93Var == null) {
            int iMax = Math.max(255, i5 + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i, 64);
            int iMin2 = Math.min(this.f15884l.length() - i2, 64);
            int i6 = i - iMin;
            k15.m5967x(this.f15884l, cArr, 0, i6, i);
            int i7 = iMax - iMin2;
            int i8 = iMin2 + i2;
            k15.m5967x(this.f15884l, cArr, i7, i2, i8);
            k15.m5967x(charSequence, cArr, iMin, i3, i4);
            f93 f93Var2 = new f93((byte) 1);
            f93Var2.f9003b = iMax;
            f93Var2.f9004c = cArr;
            f93Var2.f9005d = iMin + i5;
            f93Var2.f9006e = i7;
            this.f15885m = f93Var2;
            this.f15882j = i6;
            this.f15883k = i8;
            return;
        }
        int i9 = this.f15882j;
        int i10 = i - i9;
        int i11 = i2 - i9;
        if (i10 < 0 || i11 > f93Var.f9003b - f93Var.m3328a()) {
            this.f15884l = toString();
            this.f15885m = null;
            this.f15882j = -1;
            this.f15883k = -1;
            m5527a(i, i2, charSequence, i3, i4);
            return;
        }
        int i12 = i5 - (i11 - i10);
        if (i12 > f93Var.m3328a()) {
            int iM3328a = i12 - f93Var.m3328a();
            int i13 = f93Var.f9003b << 1;
            while (i13 - f93Var.f9003b < iM3328a) {
                i13 <<= 1;
            }
            char[] cArr2 = new char[i13];
            r00.m9111s(f93Var.f9004c, cArr2, 0, 0, f93Var.f9005d);
            int i14 = f93Var.f9003b;
            int i15 = f93Var.f9006e;
            int i16 = i14 - i15;
            int i17 = i13 - i16;
            r00.m9111s(f93Var.f9004c, cArr2, i17, i15, i16 + i15);
            f93Var.f9004c = cArr2;
            f93Var.f9003b = i13;
            f93Var.f9006e = i17;
        }
        int i18 = f93Var.f9005d;
        if (i10 >= i18) {
            int iM3328a2 = f93Var.m3328a() + i10;
            int iM3328a3 = f93Var.m3328a() + i11;
            int i19 = f93Var.f9006e;
            char[] cArr3 = f93Var.f9004c;
            r00.m9111s(cArr3, cArr3, f93Var.f9005d, i19, iM3328a2);
            i10 = f93Var.f9005d + (iM3328a2 - i19);
            f93Var.f9005d = i10;
            f93Var.f9006e = iM3328a3;
        } else if (i11 <= i18) {
            int i20 = i18 - i11;
            char[] cArr4 = f93Var.f9004c;
            r00.m9111s(cArr4, cArr4, f93Var.f9006e - i20, i11, i18);
            f93Var.f9005d = i10;
            f93Var.f9006e -= i20;
        } else if (i11 >= i18) {
            f93Var.f9006e = f93Var.m3328a() + i11;
            f93Var.f9005d = i10;
        } else {
            int iM3328a4 = f93Var.m3328a() + i10;
            int iM3328a5 = f93Var.m3328a() + i11;
            int i110 = f93Var.f9006e;
            char[] cArr5 = f93Var.f9004c;
            r00.m9111s(cArr5, cArr5, f93Var.f9005d, i110, iM3328a4);
            i10 = f93Var.f9005d + (iM3328a4 - i110);
            f93Var.f9005d = i10;
            f93Var.f9006e = iM3328a5;
        }
        k15.m5967x(charSequence, f93Var.f9004c, i10, i3, i4);
        f93Var.f9005d += i5;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        switch (this.f15881i) {
            case 0:
                int i2 = this.f15882j + i;
                if (i < 0) {
                    fr2.m3611j(ov6.m8185m(i, "index is negative: "));
                    return (char) 0;
                }
                if (i2 < this.f15883k) {
                    return ((l81) this.f15885m).m6588c(i2);
                }
                px7.m8569e(length(), tc5.m10175r(i, "index (", ") should be less than length ("));
                return (char) 0;
            default:
                f93 f93Var = (f93) this.f15885m;
                if (f93Var == null) {
                    return this.f15884l.charAt(i);
                }
                if (i < this.f15882j) {
                    return this.f15884l.charAt(i);
                }
                int iM3328a = f93Var.f9003b - f93Var.m3328a();
                int i3 = this.f15882j;
                if (i >= iM3328a + i3) {
                    return this.f15884l.charAt(i - ((iM3328a - this.f15883k) + i3));
                }
                int i4 = i - i3;
                int i5 = f93Var.f9005d;
                char[] cArr = f93Var.f9004c;
                return i4 < i5 ? cArr[i4] : cArr[(i4 - i5) + f93Var.f9006e];
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f15881i) {
            case 0:
                if (!(obj instanceof CharSequence)) {
                    return false;
                }
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence.length() != length()) {
                    return false;
                }
                l81 l81Var = (l81) this.f15885m;
                int i = this.f15882j;
                int length = length();
                for (int i2 = 0; i2 < length; i2++) {
                    if (l81Var.m6588c(i + i2) != charSequence.charAt(i2)) {
                        return false;
                    }
                }
                return true;
            default:
                return super.equals(obj);
        }
    }

    public final int hashCode() {
        switch (this.f15881i) {
            case 0:
                String str = (String) this.f15884l;
                if (str != null) {
                    return str.hashCode();
                }
                l81 l81Var = (l81) this.f15885m;
                int i = this.f15883k;
                int iM6588c = 0;
                for (int i2 = this.f15882j; i2 < i; i2++) {
                    iM6588c = (iM6588c * 31) + l81Var.m6588c(i2);
                }
                return iM6588c;
            default:
                return super.hashCode();
        }
    }

    @Override // java.lang.CharSequence
    public final int length() {
        switch (this.f15881i) {
            case 0:
                return this.f15883k - this.f15882j;
            default:
                f93 f93Var = (f93) this.f15885m;
                CharSequence charSequence = this.f15884l;
                if (f93Var == null) {
                    return charSequence.length();
                }
                return (f93Var.f9003b - f93Var.m3328a()) + (charSequence.length() - (this.f15883k - this.f15882j));
        }
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        switch (this.f15881i) {
            case 0:
                if (i < 0) {
                    fr2.m3611j(ov6.m8185m(i, "start is negative: "));
                    return null;
                }
                if (i > i2) {
                    fr2.m3608d(i, i2, ") should be less or equal to end (", "start (");
                    return null;
                }
                int i3 = this.f15883k;
                int i4 = this.f15882j;
                if (i2 <= i3 - i4) {
                    return i == i2 ? "" : new j81((l81) this.f15885m, i + i4, i4 + i2);
                }
                fr2.m3609e(length(), "end should be less than length (", 41);
                return null;
            default:
                return toString().subSequence(i, i2);
        }
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        switch (this.f15881i) {
            case 0:
                String str = (String) this.f15884l;
                if (str != null) {
                    return str;
                }
                String string = ((l81) this.f15885m).m6587b(this.f15882j, this.f15883k).toString();
                this.f15884l = string;
                return string;
            default:
                f93 f93Var = (f93) this.f15885m;
                if (f93Var == null) {
                    return this.f15884l.toString();
                }
                StringBuilder sb = new StringBuilder((this.f15884l.length() + ((f93Var.f9003b - f93Var.m3328a()) + this.f15882j)) - this.f15883k);
                sb.append(this.f15884l, 0, this.f15882j);
                sb.append(f93Var.f9004c, 0, f93Var.f9005d);
                char[] cArr = f93Var.f9004c;
                int i = f93Var.f9006e;
                sb.append(cArr, i, f93Var.f9003b - i);
                CharSequence charSequence = this.f15884l;
                sb.append(charSequence, this.f15883k, charSequence.length());
                return sb.toString();
        }
    }

    public /* synthetic */ j81() {
    }
}
