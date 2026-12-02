package p000;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: wq */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0844wq {

    /* JADX INFO: renamed from: a */
    public int f39122a;

    /* JADX INFO: renamed from: b */
    public int[] f39123b;

    /* JADX INFO: renamed from: c */
    public int f39124c;

    /* JADX INFO: renamed from: d */
    public Object f39125d;

    /* JADX INFO: renamed from: e */
    public Object f39126e;

    /* JADX INFO: renamed from: a */
    public final int m11669a(long j) {
        int i = this.f39122a + 1;
        long[] jArr = (long[]) this.f39125d;
        int length = jArr.length;
        if (i > length) {
            int i2 = length << 1;
            long[] jArr2 = new long[i2];
            int[] iArr = new int[i2];
            r00.m9115u(jArr, jArr2, 0, 0, jArr.length);
            r00.m9117v(0, 0, 14, this.f39123b, iArr);
            this.f39125d = jArr2;
            this.f39123b = iArr;
        }
        int i3 = this.f39122a;
        this.f39122a = i3 + 1;
        int[] iArr2 = (int[]) this.f39126e;
        int length2 = iArr2.length;
        if (this.f39124c >= length2) {
            int i4 = length2 << 1;
            iArr2 = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                iArr2[i5] = i6;
                i5 = i6;
            }
            r00.m9117v(0, 0, 14, (int[]) this.f39126e, iArr2);
            this.f39126e = iArr2;
        }
        int[] iArr3 = iArr2;
        int i7 = this.f39124c;
        this.f39124c = iArr2[i7];
        long[] jArr3 = (long[]) this.f39125d;
        jArr3[i3] = j;
        this.f39123b[i3] = i7;
        iArr3[i7] = i3;
        while (i3 > 0) {
            int i8 = ((i3 + 1) >> 1) - 1;
            if (z14.m12821u(jArr3[i8], j) <= 0) {
                break;
            }
            m11672d(i8, i3);
            i3 = i8;
        }
        return i7;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003f  */
    /* JADX INFO: renamed from: b */
    public final tf1 m11670b(TypedArray typedArray, Resources.Theme theme, String str, int i) throws XmlPullParserException, IOException {
        tf1 tf1Var;
        if (y95.m12506B((XmlResourceParser) this.f39125d, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 < 28 || i2 > 31) {
                try {
                    tf1Var = tf1.m10273h(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
                } catch (Exception e) {
                    Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                    tf1Var = null;
                }
                if (tf1Var == null) {
                    tf1Var = new tf1(null, 0, (byte) 0);
                }
            } else {
                tf1Var = new tf1(null, typedValue.data, (byte) 0);
            }
        } else {
            tf1Var = new tf1(null, 0, (byte) 0);
        }
        m11673e(typedArray.getChangingConfigurations());
        return tf1Var;
    }

    /* JADX INFO: renamed from: c */
    public final float m11671c(TypedArray typedArray, String str, int i, float f) {
        if (y95.m12506B((XmlResourceParser) this.f39125d, str)) {
            f = typedArray.getFloat(i, f);
        }
        m11673e(typedArray.getChangingConfigurations());
        return f;
    }

    /* JADX INFO: renamed from: d */
    public final void m11672d(int i, int i2) {
        long[] jArr = (long[]) this.f39125d;
        int[] iArr = this.f39123b;
        int[] iArr2 = (int[]) this.f39126e;
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        iArr[i] = i4;
        iArr[i2] = i3;
        iArr2[i4] = i;
        iArr2[i3] = i2;
    }

    /* JADX INFO: renamed from: e */
    public final void m11673e(int i) {
        this.f39122a |= i;
    }
}
