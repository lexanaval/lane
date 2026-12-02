package p000;

import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wx9 {

    /* JADX INFO: renamed from: a */
    public static final TimeZone f39436a;

    /* JADX INFO: renamed from: b */
    public static final String f39437b;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        f39436a = timeZone;
        f39437b = nl8.m7662x0(nl8.m7661w0(er5.class.getName(), "okhttp3."), "Client");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m11715a(mp3 mp3Var, mp3 mp3Var2) {
        mp3Var.getClass();
        return z14.m12812k(mp3Var.f22590d, mp3Var2.f22590d) && mp3Var.f22591e == mp3Var2.f22591e && z14.m12812k(mp3Var.f22587a, mp3Var2.f22587a);
    }

    /* JADX INFO: renamed from: b */
    public static final int m11716b(long j) {
        TimeUnit.MILLISECONDS.getClass();
        if (j < 0) {
            fr2.m3619r("timeout < 0");
            return 0;
        }
        if (j > 2147483647L) {
            fr2.m3618q("timeout too large");
            return 0;
        }
        if (j != 0 || j <= 0) {
            return (int) j;
        }
        fr2.m3618q("timeout too small");
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static final void m11717c(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!z14.m12812k(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m11718d(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    /* JADX INFO: renamed from: e */
    public static final long m11719e(dq7 dq7Var) {
        String strM274a = dq7Var.f6526n.m274a("Content-Length");
        if (strM274a == null) {
            return -1L;
        }
        byte[] bArr = ux9.f36267a;
        try {
            return Long.parseLong(strM274a);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m11720f(ze8 ze8Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jMo2738c = ze8Var.mo1812c().mo2740e() ? ze8Var.mo1812c().mo2738c() - jNanoTime : Long.MAX_VALUE;
        ze8Var.mo1812c().mo2739d(Math.min(jMo2738c, timeUnit.toNanos(i)) + jNanoTime);
        try {
            s01 s01Var = new s01();
            while (ze8Var.mo1811L(8192L, s01Var) != -1) {
                s01Var.m9472f();
            }
            if (jMo2738c == Long.MAX_VALUE) {
                ze8Var.mo1812c().mo2736a();
                return true;
            }
            ze8Var.mo1812c().mo2739d(jNanoTime + jMo2738c);
            return true;
        } catch (InterruptedIOException unused) {
            if (jMo2738c == Long.MAX_VALUE) {
                ze8Var.mo1812c().mo2736a();
                return false;
            }
            ze8Var.mo1812c().mo2739d(jNanoTime + jMo2738c);
            return false;
        } catch (Throwable th) {
            if (jMo2738c == Long.MAX_VALUE) {
                ze8Var.mo1812c().mo2736a();
            } else {
                ze8Var.mo1812c().mo2739d(jNanoTime + jMo2738c);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final af3 m11721g(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            te3 te3Var = (te3) it.next();
            k41 k41Var = te3Var.f33808a;
            k41 k41Var2 = te3Var.f33809b;
            String strM6017r = k41Var.m6017r();
            String strM6017r2 = k41Var2.m6017r();
            arrayList.add(strM6017r);
            arrayList.add(nl8.m7639L0(strM6017r2).toString());
        }
        return new af3((String[]) arrayList.toArray(new String[0]));
    }

    /* JADX INFO: renamed from: h */
    public static final String m11722h(mp3 mp3Var, boolean z) {
        int i;
        mp3Var.getClass();
        int i2 = mp3Var.f22591e;
        String strM10166i = mp3Var.f22590d;
        if (nl8.m7641c0(strM10166i, ":", false)) {
            strM10166i = tc5.m10166i(']', "[", strM10166i);
        }
        if (!z) {
            String str = mp3Var.f22587a;
            str.getClass();
            if (str.equals("http")) {
                i = 80;
            } else {
                i = str.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return strM10166i;
            }
        }
        return strM10166i + ':' + i2;
    }

    /* JADX INFO: renamed from: i */
    public static final List m11723i(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return wn2.f38991i;
        }
        if (list.size() == 1) {
            List listSingletonList = Collections.singletonList(list.get(0));
            listSingletonList.getClass();
            return listSingletonList;
        }
        Object[] array = list.toArray();
        array.getClass();
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(listAsList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: j */
    public static final List m11724j(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return wn2.f38991i;
        }
        if (objArr.length == 1) {
            List listSingletonList = Collections.singletonList(objArr[0]);
            listSingletonList.getClass();
            return listSingletonList;
        }
        List listUnmodifiableList = Collections.unmodifiableList(r00.m9087g((Object[]) objArr.clone()));
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }
}
