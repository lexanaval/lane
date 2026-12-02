package p000;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fk7 {

    /* JADX INFO: renamed from: a */
    public static final gk7 f9542a;

    static {
        gk7 gk7Var = null;
        try {
            gk7Var = (gk7) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (gk7Var == null) {
            gk7Var = new gk7();
        }
        f9542a = gk7Var;
    }

    /* JADX INFO: renamed from: a */
    public static p91 m3566a(Class cls) {
        f9542a.getClass();
        return new p91(cls);
    }

    /* JADX INFO: renamed from: b */
    public static void m3567b(p99 p99Var, r99 r99Var) {
        gk7 gk7Var = f9542a;
        List listSingletonList = Collections.singletonList(r99Var);
        gk7Var.getClass();
        listSingletonList.getClass();
        if (p99Var.f26977l == null) {
            p99Var.f26977l = listSingletonList;
        } else {
            b85.m937f(p99Var, "' have already been initialized.", "Upper bounds of type parameter '");
        }
    }

    /* JADX INFO: renamed from: c */
    public static r99 m3568c(Class cls) {
        p91 p91VarM3566a = m3566a(cls);
        List list = Collections.EMPTY_LIST;
        f9542a.getClass();
        list.getClass();
        return new r99(p91VarM3566a, list, 0);
    }

    /* JADX INFO: renamed from: d */
    public static r99 m3569d(Class cls, d74 d74Var) {
        p91 p91VarM3566a = m3566a(cls);
        List listSingletonList = Collections.singletonList(d74Var);
        f9542a.getClass();
        listSingletonList.getClass();
        return new r99(p91VarM3566a, listSingletonList, 0);
    }

    /* JADX INFO: renamed from: e */
    public static r99 m3570e(Class cls, d74... d74VarArr) {
        p91 p91VarM3566a = m3566a(cls);
        List listM9104o0 = r00.m9104o0(d74VarArr);
        f9542a.getClass();
        return new r99(p91VarM3566a, listM9104o0, 0);
    }
}
