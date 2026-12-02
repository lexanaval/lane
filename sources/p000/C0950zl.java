package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.MotionEvent;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: zl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class C0950zl implements z83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43515i;

    /* JADX INFO: renamed from: j */
    public int f43516j;

    /* JADX INFO: renamed from: k */
    public Object f43517k;

    /* JADX INFO: renamed from: l */
    public Object f43518l;

    /* JADX WARN: Code duplicated, block: B:26:0x00d9  */
    public C0950zl(s04 s04Var, ld0 ld0Var) {
        Object d12Var;
        this.f43515i = (byte) 7;
        C0950zl c0950zlMo6772A = ld0Var.mo6772A();
        int i = s04Var.f28185i;
        if (i < 0) {
            vy3.m11159c("negative nearestRange.first");
        }
        int iMin = Math.min(s04Var.f28186j, c0950zlMo6772A.f43516j - 1);
        if (iMin < i) {
            le5 le5Var = ap5.f1442a;
            le5Var.getClass();
            this.f43517k = le5Var;
            this.f43518l = new Object[0];
            this.f43516j = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.f43518l = new Object[i2];
        this.f43516j = i;
        le5 le5Var2 = new le5(i2);
        kf5 kf5Var = (kf5) c0950zlMo6772A.f43517k;
        if (i < 0 || i >= c0950zlMo6772A.f43516j) {
            vy3.m11161e("Index " + i + ", size " + c0950zlMo6772A.f43516j);
        }
        if (iMin < 0 || iMin >= c0950zlMo6772A.f43516j) {
            vy3.m11161e("Index " + iMin + ", size " + c0950zlMo6772A.f43516j);
        }
        if (iMin < i) {
            vy3.m11157a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ")");
        }
        int iM6460g = l14.m6460g(i, kf5Var);
        int i3 = ((s14) kf5Var.f17776i[iM6460g]).f31423a;
        while (i3 <= iMin) {
            s14 s14Var = (s14) kf5Var.f17776i[iM6460g];
            y73 key = s14Var.f31425c.getKey();
            int i4 = s14Var.f31423a;
            int iMax = Math.max(i, i4);
            int iMin2 = Math.min(iMin, (s14Var.f31424b + i4) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        d12Var = key.mo37c(Integer.valueOf(iMax - i4));
                        d12Var = d12Var == null ? new d12(iMax) : d12Var;
                    }
                    le5Var2.m6783h(iMax, d12Var);
                    ((Object[]) this.f43518l)[iMax - this.f43516j] = d12Var;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            i3 += s14Var.f31424b;
            iM6460g++;
        }
        this.f43517k = le5Var2;
    }

    /* JADX INFO: renamed from: a */
    public final void m12991a(int i, yg4 yg4Var) {
        if (i < 0) {
            vy3.m11157a("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        s14 s14Var = new s14(this.f43516j, i, yg4Var);
        this.f43516j += i;
        ((kf5) this.f43517k).m6248b(s14Var);
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: b */
    public final void mo2232b(Object obj) {
        List list = (List) obj;
        h75 h75Var = (h75) this.f43518l;
        n65 n65Var = h75Var.f12310i;
        o55 o55Var = (o55) this.f43517k;
        int i = this.f43516j;
        n65Var.getClass();
        n65 n65Var2 = h75Var.f12310i;
        if (i == -1) {
            n65Var2.m7445x();
            n65Var2.f23357t.mo1097v0(list);
        } else {
            n65Var2.m7445x();
            n65Var2.f23357t.mo1051V(i, list);
        }
        wb6 wb6Var = new wb6();
        wb6Var.f38472a.m11993a(20);
        wb6Var.m11452b();
        n65Var2.m7439r(o55Var);
    }

    /* JADX INFO: renamed from: c */
    public final void m12992c() {
        ImageView imageView = (ImageView) this.f43517k;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            be2.m1120a(drawable);
            qk1 qk1Var = (qk1) this.f43518l;
            if (qk1Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = C0666rx.f31264b;
                qo7.m8816h(drawable, qk1Var, drawableState);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final kl7 m12993d(boolean z) {
        kl7 kl7Var;
        ns3 ns3Var;
        ns3 ns3Var2;
        if (z && (ns3Var2 = (ns3) this.f43518l) != null) {
            throw ns3Var2.m7702a();
        }
        int i = this.f43516j;
        Object[] objArrCopyOf = (Object[]) this.f43517k;
        if (i == 0) {
            kl7Var = kl7.f18250o;
        } else if (i == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            kl7Var = new kl7(1, null, objArrCopyOf);
        } else {
            du4.m2558r(i, objArrCopyOf.length >> 1);
            Object objM6327g = kl7.m6327g(objArrCopyOf, i, ps3.m8490j(i), 0);
            if (objM6327g instanceof Object[]) {
                Object[] objArr = (Object[]) objM6327g;
                this.f43518l = (ns3) objArr[2];
                Object obj = objArr[0];
                int iIntValue = ((Integer) objArr[1]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue << 1);
                objM6327g = obj;
                i = iIntValue;
            }
            kl7Var = new kl7(i, objM6327g, objArrCopyOf);
        }
        if (!z || (ns3Var = (ns3) this.f43518l) == null) {
            return kl7Var;
        }
        throw ns3Var.m7702a();
    }

    /* JADX INFO: renamed from: e */
    public final s14 m12994e(int i) {
        if (i < 0 || i >= this.f43516j) {
            vy3.m11161e("Index " + i + ", size " + this.f43516j);
        }
        s14 s14Var = (s14) this.f43518l;
        if (s14Var != null) {
            int i2 = s14Var.f31423a;
            if (i < s14Var.f31424b + i2 && i2 <= i) {
                return s14Var;
            }
        }
        kf5 kf5Var = (kf5) this.f43517k;
        s14 s14Var2 = (s14) kf5Var.f17776i[l14.m6460g(i, kf5Var)];
        this.f43518l = s14Var2;
        return s14Var2;
    }

    /* JADX INFO: renamed from: f */
    public final int m12995f(Object obj) {
        le5 le5Var = (le5) this.f43517k;
        int iM6779d = le5Var.m6779d(obj);
        if (iM6779d >= 0) {
            return le5Var.f19641c[iM6779d];
        }
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public final Object m12996g(int i) {
        Object[] objArr = (Object[]) this.f43518l;
        int i2 = i - this.f43516j;
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final int m12997h(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3) {
        int i8 = i & 33554431;
        long[] jArr = (long[]) this.f43517k;
        int i9 = this.f43516j;
        int i10 = i9 + 3;
        this.f43516j = i10;
        int length = jArr.length;
        if (length <= i10) {
            int iMax = Math.max(length << 1, i10);
            this.f43517k = Arrays.copyOf(jArr, iMax);
            this.f43518l = Arrays.copyOf((long[]) this.f43518l, iMax);
        }
        long[] jArr2 = (long[]) this.f43517k;
        jArr2[i9] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
        jArr2[i9 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
        int i11 = i6 & 33554431;
        jArr2[i9 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | 1152921504606846976L | (((long) i11) << 25) | ((long) (i & 33554431));
        if (i6 == -1) {
            return i9;
        }
        if ((i7 != -4) == false) {
            sy3.m9965b("Inserted child " + i8 + " without valid parent index");
        }
        int i12 = i7 + 2;
        long j = jArr2[i12];
        if (!((((int) j) & 33554431) == i11)) {
            sy3.m9965b("Inserted child " + i8 + " without valid parent index or parent " + i11 + " not found");
        }
        jArr2[i12] = (j & (-1151795604700004353L)) | (((long) Math.min((i9 - i7) / 3, 1023)) << 50);
        return i9;
    }

    /* JADX INFO: renamed from: i */
    public final void m12998i(int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.f43517k;
        Context context = imageView.getContext();
        int[] iArr = xd7.f40158e;
        j05 j05VarM5395w = j05.m5395w(context, null, iArr, i);
        TypedArray typedArray = (TypedArray) j05VarM5395w.f15463k;
        xj9.m12216e(imageView, imageView.getContext(), iArr, null, (TypedArray) j05VarM5395w.f15463k, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = e72.m2821o(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                be2.m1120a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(j05VarM5395w.m5403h(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(be2.m1121b(typedArray.getInt(3, -1), null));
            }
        } finally {
            j05VarM5395w.m5396A();
        }
    }

    /* JADX INFO: renamed from: k */
    public C0950zl mo2452k(Object obj, Object obj2) {
        int i = (this.f43516j + 1) << 1;
        Object[] objArrCopyOf = (Object[]) this.f43517k;
        if (i > objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, is3.m5258e(objArrCopyOf.length, i));
            this.f43517k = objArrCopyOf;
        }
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 == null) {
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
        int i2 = this.f43516j;
        int i3 = i2 << 1;
        objArrCopyOf[i3] = obj;
        objArrCopyOf[i3 + 1] = obj2;
        this.f43516j = i2 + 1;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C0950zl mo2453l(Iterable iterable) {
        if (iterable instanceof Collection) {
            int size = (((Collection) iterable).size() + this.f43516j) << 1;
            Object[] objArr = (Object[]) this.f43517k;
            if (size > objArr.length) {
                this.f43517k = Arrays.copyOf(objArr, is3.m5258e(objArr.length, size));
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            mo2452k(entry.getKey(), entry.getValue());
        }
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final void m12999m(int i, int i2, int i3, long j) {
        long j2;
        char c;
        int i4;
        char c2 = '2';
        if ((((int) (j >> 50)) & 1023) > 0) {
            long j3 = -1125899873288193L;
            int i5 = 33554431;
            char c3 = 25;
            long[] jArr = (long[]) this.f43517k;
            long[] jArr2 = (long[]) this.f43518l;
            int i6 = this.f43516j;
            jArr2[0] = (j & (-1125899873288193L)) | (((long) (i & 33554431)) << 25);
            int i7 = 1;
            while (i7 > 0) {
                i7--;
                long j4 = jArr2[i7];
                int i8 = ((int) j4) & i5;
                int i9 = ((int) (j4 >> c3)) & i5;
                int i10 = ((int) (j4 >> c2)) & 1023;
                int i11 = i10 == 1023 ? i6 : (i10 * 3) + i9;
                if (i9 < 0) {
                    return;
                }
                while (i9 < i6 - 2 && i9 <= i11) {
                    int i12 = i9 + 2;
                    long j5 = jArr[i12];
                    char c4 = c2;
                    int i13 = i5;
                    if ((((int) (j5 >> c3)) & i13) == i8) {
                        long j6 = jArr[i9];
                        int i14 = i9 + 1;
                        j2 = j3;
                        long j7 = jArr[i14];
                        c = c3;
                        i4 = i11;
                        jArr[i9] = (((long) (((int) (j6 >> 32)) + i2)) << 32) | (((long) (((int) j6) + i3)) & 4294967295L);
                        jArr[i14] = (((long) (((int) (j7 >> 32)) + i2)) << 32) | (((long) (((int) j7) + i3)) & 4294967295L);
                        jArr[i12] = (((j5 >> 63) & 1) << 60) | j5;
                        if ((((int) (j5 >> c4)) & 1023) > 0) {
                            jArr2[i7] = (j5 & j2) | (((long) ((i9 + 3) & i13)) << c);
                            i7++;
                        }
                    } else {
                        j2 = j3;
                        c = c3;
                        i4 = i11;
                    }
                    i9 += 3;
                    i11 = i4;
                    c3 = c;
                    i5 = i13;
                    c2 = c4;
                    j3 = j2;
                }
                c3 = c3;
                i5 = i5;
                c2 = c2;
                j3 = j3;
            }
        }
    }

    public final String toString() {
        switch (this.f43515i) {
            case 10:
                StringBuilder sb = new StringBuilder();
                if (((bb7) this.f43517k) == bb7.f2426k) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.f43516j);
                sb.append(' ');
                sb.append((String) this.f43518l);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // p000.z83
    /* JADX INFO: renamed from: j */
    public final void mo2233j(Throwable th) {
    }

    public C0950zl(String str, String[] strArr) {
        String string;
        this.f43515i = (byte) 4;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str2 : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            sb.append("] ");
            string = sb.toString();
        }
        this.f43518l = string;
        this.f43517k = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (length <= 23) {
            int i = 2;
            while (i <= 7 && !Log.isLoggable((String) this.f43517k, i)) {
                i++;
            }
            this.f43516j = i;
            return;
        }
        throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
    }

    public C0950zl(bb7 bb7Var, int i, String str) {
        this.f43515i = (byte) 10;
        this.f43517k = bb7Var;
        this.f43516j = i;
        this.f43518l = str;
    }

    public C0950zl(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.f43515i = (byte) 0;
        this.f43517k = arrayList;
        this.f43516j = i;
        this.f43518l = motionEvent;
        if (arrayList.isEmpty()) {
            fr2.m3618q("changes cannot be empty");
            throw null;
        }
    }

    public C0950zl(ImageView imageView) {
        this.f43515i = (byte) 1;
        this.f43516j = 0;
        this.f43517k = imageView;
    }

    public /* synthetic */ C0950zl(byte b) {
        this.f43515i = b;
    }

    public C0950zl() {
        this.f43515i = (byte) 6;
        this.f43517k = new kf5(0, new s14[16]);
    }

    public C0950zl(zj9 zj9Var) {
        this.f43515i = (byte) 2;
        this.f43517k = zj9Var;
    }

    public C0950zl(int i) {
        this.f43515i = (byte) 3;
        this.f43517k = new Object[i << 1];
        this.f43516j = 0;
    }

    public C0950zl(h75 h75Var, o55 o55Var, int i) {
        this.f43515i = (byte) 5;
        this.f43518l = h75Var;
        this.f43517k = o55Var;
        this.f43516j = i;
    }
}
