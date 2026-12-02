package p000;

import android.content.Context;
import android.os.Parcel;
import android.util.SparseIntArray;
import com.google.android.gms.common.internal.AbstractC0102a;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fz9 implements fm7 {

    /* JADX INFO: renamed from: i */
    public final Object f10284i;

    public fz9(byte b) {
        switch (b) {
            case 2:
                this.f10284i = new ArrayDeque(16);
                break;
            default:
                Object obj = ec3.f7503c;
                this.f10284i = new SparseIntArray();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m3872a(Context context, AbstractC0102a abstractC0102a) {
        int i;
        int iM3384b;
        tt4.m10387m(context);
        tt4.m10387m(abstractC0102a);
        int iMo1377f = abstractC0102a.mo1377f();
        SparseIntArray sparseIntArray = (SparseIntArray) this.f10284i;
        synchronized (sparseIntArray) {
            i = sparseIntArray.get(iMo1377f, -1);
        }
        if (i != -1) {
            return i;
        }
        SparseIntArray sparseIntArray2 = (SparseIntArray) this.f10284i;
        synchronized (sparseIntArray2) {
            iM3384b = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= sparseIntArray2.size()) {
                    iM3384b = -1;
                    break;
                }
                int iKeyAt = sparseIntArray2.keyAt(i2);
                if (iKeyAt > iMo1377f && sparseIntArray2.get(iKeyAt) == 0) {
                    break;
                }
                i2++;
            }
            if (iM3384b == -1) {
                iM3384b = ec3.f7504d.m3384b(context, iMo1377f);
            }
            sparseIntArray2.put(iMo1377f, iM3384b);
        }
        return iM3384b;
    }

    @Override // p000.fm7
    public final void accept(Object obj, Object obj2) {
        mz9 mz9Var = new mz9((vq8) obj2, (byte) 1);
        e0a e0aVar = (e0a) ((pz9) obj).m1946h();
        ma3 ma3Var = (ma3) this.f10284i;
        Parcel parcelM12347k = e0aVar.m12347k();
        int i = tz9.f34915a;
        parcelM12347k.writeStrongBinder(mz9Var);
        tz9.m10596c(parcelM12347k, ma3Var);
        e0aVar.m12346P(parcelM12347k, 3);
    }

    /* JADX INFO: renamed from: b */
    public final void m3873b() {
        ArrayDeque arrayDeque = (ArrayDeque) this.f10284i;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + m3875d());
    }

    /* JADX INFO: renamed from: c */
    public final void m3874c(long j) throws IOException {
        long jM3875d = m3875d();
        if (jM3875d != j) {
            if (jM3875d != -1) {
                if (jM3875d != -2) {
                    return;
                } else {
                    jM3875d = -2;
                }
            }
            StringBuilder sbM10176s = tc5.m10176s(j, "expected non-string scope or scope ", " but found ");
            sbM10176s.append(jM3875d);
            throw new IOException(sbM10176s.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public final long m3875d() {
        ArrayDeque arrayDeque = (ArrayDeque) this.f10284i;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public /* synthetic */ fz9(oz9 oz9Var, ma3 ma3Var) {
        this.f10284i = ma3Var;
    }
}
