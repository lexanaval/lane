package p000;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qb7 {

    /* JADX INFO: renamed from: b */
    public static final k41 f28577b = new k41(Arrays.copyOf(new byte[]{42}, 1));

    /* JADX INFO: renamed from: c */
    public static final List f28578c = zl5.m13004D("*");

    /* JADX INFO: renamed from: d */
    public static final qb7 f28579d = new qb7(new C0953zo((byte) 2));

    /* JADX INFO: renamed from: a */
    public final C0953zo f28580a;

    public qb7(C0953zo c0953zo) {
        this.f28580a = c0953zo;
    }

    /* JADX INFO: renamed from: b */
    public static List m8693b(String str) {
        List listM7664z0 = nl8.m7664z0(str, new char[]{'.'});
        return z14.m12812k(xb1.m12067r0(listM7664z0), "") ? xb1.m12054e0(listM7664z0) : listM7664z0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX INFO: renamed from: a */
    public final String m8694a(String str) {
        String strM6946e;
        String strM6946e2;
        String strM6946e3;
        List listM7664z0;
        List listM7664z1;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listM8693b = m8693b(unicode);
        C0953zo c0953zo = this.f28580a;
        AtomicBoolean atomicBoolean = (AtomicBoolean) c0953zo.f43661b;
        byte b = 1;
        if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
            try {
                ((CountDownLatch) c0953zo.f43662c).await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        c0953zo.m13085i();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e) {
                        c0953zo.f43665f = e;
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (((k41) c0953zo.f43663d) == null) {
            StringBuilder sb = new StringBuilder("Unable to load ");
            sb.append(c0953zo.f43666g);
            sb.append(" resource.");
            IllegalStateException illegalStateException = new IllegalStateException(sb.toString());
            illegalStateException.initCause((IOException) c0953zo.f43665f);
            throw illegalStateException;
        }
        int size3 = listM8693b.size();
        k41[] k41VarArr = new k41[size3];
        for (int i = 0; i < size3; i++) {
            k41 k41Var = k41.f17258l;
            k41VarArr[i] = C0769up.m10779s((String) listM8693b.get(i));
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strM6946e = null;
                break;
            }
            k41 k41Var2 = (k41) c0953zo.f43663d;
            if (k41Var2 == null) {
                z14.m12800N("bytes");
                throw null;
            }
            strM6946e = lq4.m6946e(k41Var2, k41VarArr, i2);
            if (strM6946e != null) {
                break;
            }
            i2++;
        }
        if (size3 <= 1) {
            strM6946e2 = null;
            break;
        }
        k41[] k41VarArr2 = (k41[]) k41VarArr.clone();
        int length = k41VarArr2.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                strM6946e2 = null;
                break;
            }
            k41VarArr2[i3] = f28577b;
            k41 k41Var3 = (k41) c0953zo.f43663d;
            if (k41Var3 == null) {
                z14.m12800N("bytes");
                throw null;
            }
            strM6946e2 = lq4.m6946e(k41Var3, k41VarArr2, i3);
            if (strM6946e2 != null) {
                break;
            }
            i3++;
        }
        if (strM6946e2 == null) {
            strM6946e3 = null;
            break;
        }
        int i4 = size3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                strM6946e3 = null;
                break;
            }
            k41 k41Var4 = (k41) c0953zo.f43664e;
            if (k41Var4 == null) {
                z14.m12800N("exceptionBytes");
                throw null;
            }
            strM6946e3 = lq4.m6946e(k41Var4, k41VarArr, i5);
            if (strM6946e3 != null) {
                break;
            }
            i5++;
        }
        if (strM6946e3 != null) {
            listM7664z1 = nl8.m7664z0("!".concat(strM6946e3), new char[]{'.'});
        } else {
            List listM7664z2 = wn2.f38991i;
            if (strM6946e != null) {
                listM7664z0 = nl8.m7664z0(strM6946e, new char[]{'.'});
            } else if (strM6946e2 == null) {
                listM7664z1 = f28578c;
            } else {
                listM7664z0 = listM7664z2;
            }
            if (strM6946e2 != null) {
                listM7664z2 = nl8.m7664z0(strM6946e2, new char[]{'.'});
            }
            listM7664z1 = listM7664z0.size() > listM7664z2.size() ? listM7664z0 : listM7664z2;
        }
        if (listM8693b.size() == listM7664z1.size() && ((String) listM7664z1.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listM7664z1.get(0)).charAt(0) == '!') {
            size = listM8693b.size();
            size2 = listM7664z1.size();
        } else {
            size = listM8693b.size();
            size2 = listM7664z1.size() + 1;
        }
        int i6 = size - size2;
        a48 q00Var = new q00(m8693b(str), b);
        if (i6 < 0) {
            fr2.m3611j(tc5.m10168k(i6, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i6 != 0) {
            q00Var = q00Var instanceof oe2 ? ((oe2) q00Var).mo1231b(i6) : new le2(q00Var, i6);
        }
        return d48.m2225F0(q00Var, ".");
    }
}
