package p000;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k89 {

    /* JADX INFO: renamed from: e */
    public static volatile vu1 f17428e;

    /* JADX INFO: renamed from: a */
    public final ab1 f17429a;

    /* JADX INFO: renamed from: b */
    public final ab1 f17430b;

    /* JADX INFO: renamed from: c */
    public final g22 f17431c;

    /* JADX INFO: renamed from: d */
    public final sf0 f17432d;

    public k89(ab1 ab1Var, ab1 ab1Var2, g22 g22Var, sf0 sf0Var, s58 s58Var) {
        this.f17429a = ab1Var;
        this.f17430b = ab1Var2;
        this.f17431c = g22Var;
        this.f17432d = sf0Var;
        ((Executor) s58Var.f31635j).execute(new RunnableC0001a0(s58Var, (byte) 25));
    }

    /* JADX INFO: renamed from: a */
    public static k89 m6029a() {
        vu1 vu1Var = f17428e;
        if (vu1Var != null) {
            return (k89) vu1Var.f37585n.get();
        }
        fr2.m3619r("Not initialized!");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m6030b(Context context) {
        if (f17428e == null) {
            synchronized (k89.class) {
                if (f17428e == null) {
                    uu1 uu1Var = new uu1();
                    context.getClass();
                    uu1Var.f36134a = context;
                    f17428e = uu1Var.m10805a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final j89 m6031c(p41 p41Var) {
        Set setUnmodifiableSet = p41Var != null ? Collections.unmodifiableSet(p41.f26791d) : Collections.singleton(new ho2("proto"));
        oa1 oa1VarM3501a = fg0.m3501a();
        p41Var.getClass();
        oa1VarM3501a.f25076j = "cct";
        String str = p41Var.f26794a;
        String str2 = p41Var.f26795b;
        if (str2 == null) {
            str2 = "";
        }
        oa1VarM3501a.f25077k = wv8.m11687f("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        return new j89(setUnmodifiableSet, oa1VarM3501a.m7916l(), this);
    }
}
