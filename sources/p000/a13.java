package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a13 {

    /* JADX INFO: renamed from: a */
    public static final fv4 f34a = new fv4(16);

    /* JADX INFO: renamed from: b */
    public static final ThreadPoolExecutor f35b;

    /* JADX INFO: renamed from: c */
    public static final Object f36c;

    /* JADX INFO: renamed from: d */
    public static final fa8 f37d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new vn7());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f35b = threadPoolExecutor;
        f36c = new Object();
        f37d = new fa8(0);
    }

    /* JADX INFO: renamed from: a */
    public static String m32a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((u03) list.get(i2)).f34937g);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[EDGE_INSN: B:21:0x0040->B:26:0x004a BREAK  A[LOOP:0: B:17:0x0036->B:23:0x0044]] */
    /* JADX INFO: renamed from: b */
    public static z03 m33b(String str, Context context, List list, int i) {
        z03 z03Var;
        int i2;
        Typeface typefaceMo6154j;
        fv4 fv4Var = f34a;
        f95.m3337e("getFontSync");
        try {
            Typeface typeface = (Typeface) fv4Var.m3681c(str);
            if (typeface != null) {
                z03Var = new z03(typeface);
            } else {
                try {
                    xa1 xa1VarM9986a = t03.m9986a(context, list);
                    List list2 = (List) xa1VarM9986a.f40004k;
                    boolean z = xa1VarM9986a.f40003j;
                    if (!z) {
                        r13[] r13VarArr = (r13[]) list2.get(0);
                        if (r13VarArr == null || r13VarArr.length == 0) {
                            i2 = 1;
                        } else {
                            int length = r13VarArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length) {
                                    i2 = 0;
                                    break;
                                }
                                int i4 = r13VarArr[i3].f29728f;
                                if (i4 != 0) {
                                    if (i4 >= 0) {
                                        i2 = i4;
                                        break;
                                    }
                                    i2 = -3;
                                    break;
                                }
                                i3++;
                            }
                        }
                    } else {
                        if (!z) {
                            i2 = -3;
                            break;
                        }
                        i2 = -2;
                    }
                    if (i2 != 0) {
                        z03Var = new z03(i2);
                    } else {
                        if (list2.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                            r13[] r13VarArr2 = (r13[]) list2.get(0);
                            ka5 ka5Var = t99.f33588a;
                            f95.m3337e("TypefaceCompat.createFromFontInfo");
                            try {
                                typefaceMo6154j = t99.f33588a.mo6154j(context, r13VarArr2, i);
                                Trace.endSection();
                            } finally {
                                Trace.endSection();
                            }
                        } else {
                            ka5 ka5Var2 = t99.f33588a;
                            f95.m3337e("TypefaceCompat.createFromFontInfoWithFallback");
                            try {
                                typefaceMo6154j = t99.f33588a.mo6155k(context, list2, i);
                                Trace.endSection();
                            } finally {
                                Trace.endSection();
                            }
                        }
                        if (typefaceMo6154j != null) {
                            fv4Var.m3682d(str, typefaceMo6154j);
                            z03Var = new z03(typefaceMo6154j);
                        } else {
                            z03Var = new z03(-3);
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    z03Var = new z03(-1);
                }
            }
            return z03Var;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
