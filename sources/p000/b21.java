package p000;

import android.os.Bundle;
import android.os.IBinder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b21 {

    /* JADX INFO: renamed from: b */
    public static final int f1959b = o41.f24808a;

    /* JADX INFO: renamed from: a */
    public final y11 f1960a;

    public b21(byte[] bArr) {
        js3 js3Var = ms3.f22705j;
        j15.m5454j(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int length = bArr.length;
        String str = fh9.f9454a;
        int i = f1959b;
        int i2 = ((length + i) - 1) / i;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            Bundle bundle = new Bundle();
            int i5 = i3 * i;
            bundle.putByteArray("bytes", Arrays.copyOfRange(bArr, i5, Math.min(i5 + i, bArr.length)));
            int i6 = i4 + 1;
            int iM5258e = is3.m5258e(objArrCopyOf.length, i6);
            if (iM5258e > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM5258e);
            }
            objArrCopyOf[i4] = bundle;
            i3++;
            i4 = i6;
        }
        this.f1960a = new y11(ms3.m7320j(i4, objArrCopyOf));
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m833a(Bundle bundle) {
        IBinder binder = bundle.getBinder(c21.f3544g);
        if (binder != null) {
            try {
                ms3 ms3VarM12384a = y11.m12384a(binder);
                if (ms3VarM12384a.isEmpty()) {
                    return fh9.f9455b;
                }
                if (ms3VarM12384a.isEmpty()) {
                    bf2.m1136e();
                    return null;
                }
                byte[] byteArray = ((Bundle) ms3VarM12384a.get(ms3VarM12384a.size() - 1)).getByteArray("bytes");
                if (byteArray != null) {
                    int size = ms3VarM12384a.size() - 1;
                    int i = f1959b;
                    int i2 = size * i;
                    byte[] bArr = new byte[byteArray.length + i2];
                    System.arraycopy(byteArray, 0, bArr, i2, byteArray.length);
                    for (int i3 = 0; i3 < size; i3++) {
                        byte[] byteArray2 = ((Bundle) ms3VarM12384a.get(i3)).getByteArray("bytes");
                        if (byteArray2 != null && byteArray2.length == i) {
                            System.arraycopy(byteArray2, 0, bArr, i3 * i, i);
                        }
                    }
                    return bArr;
                }
            } catch (RuntimeException e) {
                C0863x8.m11954b0("BundleableByteArray", "Failed to read byte array from bundle list retriever", e);
                return null;
            }
        }
        return null;
    }
}
